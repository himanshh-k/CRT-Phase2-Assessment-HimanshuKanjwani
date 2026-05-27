// OrderRepository.java — with the N+1 fix
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // This is the fix: JOIN FETCH loads items in the same query
    @Query("SELECT o FROM Order o JOIN FETCH o.items")
    List<Order> findAllWithItems();
}