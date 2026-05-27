// OrderService.java
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    public void printItemCounts() {
        // FIX: use findAllWithItems() instead of findAll()
        List<Order> orders = orderRepo.findAllWithItems();
        for (Order o : orders) {
            System.out.println(o.getItems().size());
        }
    }
}