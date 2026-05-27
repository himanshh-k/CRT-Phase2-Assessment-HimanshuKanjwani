// PaymentService.java
@Service
public class PaymentService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallbackPayment")
    public PaymentResponse processPayment(PaymentRequest request) {
        return restTemplate.postForObject(
                "http://payment-service/api/pay",
                request,
                PaymentResponse.class
        );
    }

    public PaymentResponse fallbackPayment(PaymentRequest request, Throwable t) {
        PaymentResponse fallback = new PaymentResponse();
        fallback.setStatus("SERVICE_UNAVAILABLE");
        fallback.setMessage("Payment service is currently unavailable. Please try again later.");
        return fallback;
    }
}