@Service
public class BookingService {

    @Autowired
    private StringRedisTemplate redisTemplate; // Accessing Redis

    @Transactional
    public BookingResponse bookTickets(BookingRequest request) {
        String lockKey = "lock:show:" + request.getShowId() + ":seat:" + request.getSeatId();
        
        // 1. Attempt to acquire a distributed lock in Redis for 10 mins
        Boolean acquired = redisTemplate.opsForValue()
            .setIfAbsent(lockKey, "LOCKED", Duration.ofMinutes(10));

        if (Boolean.FALSE.equals(acquired)) {
            throw new SeatAlreadyLockedException("This seat is currently being booked by someone else.");
        }

        try {
            // 2. Proceed to check DB for final availability and save transaction
            return processDatabaseBooking(request);
        } catch (Exception e) {
            // 3. If DB fails, release the lock immediately
            redisTemplate.delete(lockKey);
            throw e;
        }
    }
}