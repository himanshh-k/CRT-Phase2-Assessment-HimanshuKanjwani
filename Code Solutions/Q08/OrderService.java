// Usage — showing the problem and the fix
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    // PROBLEM: causes N+1 queries
    public void printItemCountsBad() {
        List<Order> orders = orderRepo.findAll();
        for (Order o : orders) {
            System.out.println(o.getItems().size()); // separate query per order
        }
    }

    // FIX: loads everything in one query
    public void printItemCountsGood() {
        List<Order> orders = orderRepo.findAllWithItems();
        for (Order o : orders) {
            System.out.println(o.getItems().size());
        }
    }
}