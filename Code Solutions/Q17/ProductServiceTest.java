// ProductServiceTest.java
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repo;

    @InjectMocks
    private ProductService productService;

    @Test
    void getById_shouldReturnProduct_whenProductExists() {
        // Arrange
        Product mockProduct = new Product();
        mockProduct.setId(1L);
        mockProduct.setName("Laptop");

        when(repo.findById(1L)).thenReturn(Optional.of(mockProduct));

        // Act
        Product result = productService.getById(1L);

        // Assert
        assertEquals("Laptop", result.getName());
        verify(repo, times(1)).findById(1L);
    }
}