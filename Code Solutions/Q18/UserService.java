// UserService.java
@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User findById(Long id) {
        return repo.findById(id).orElseThrow();
    }
}