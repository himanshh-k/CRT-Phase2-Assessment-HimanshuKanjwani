// Example usage in a service
@Service
public class OrderService {

    @Autowired
    private RestTemplate restTemplate;

    public String callUserService(Long userId) {
        // Eureka resolves "user-service" to the actual host and port
        return restTemplate.getForObject(
                "http://user-service/api/users/" + userId,
                String.class
        );
    }
}