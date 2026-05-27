// ProductService.java
@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product getById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}