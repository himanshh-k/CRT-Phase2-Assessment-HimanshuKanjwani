// BankService.java
@Service
public class BankService {

    @Autowired
    private AccountRepository repo;

    @Transactional // added: ensures both saves succeed or both are rolled back
    public void transfer(Long fromId, Long toId, double amount) {
        Account from = repo.findById(fromId).orElseThrow();
        Account to = repo.findById(toId).orElseThrow();
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        repo.save(from);
        repo.save(to);
    }
}