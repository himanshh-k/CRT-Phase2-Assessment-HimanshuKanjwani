// ProductRepository.java
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.price < :price AND p.category = :category")
    List<Product> findByPriceAndCategory(
            @Param("price") double price,
            @Param("category") String category);
}