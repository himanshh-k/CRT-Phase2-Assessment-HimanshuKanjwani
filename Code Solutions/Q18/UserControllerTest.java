// UserControllerTest.java
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

    @MockBean
    private UserService userService; // replaces the real UserService in the Spring context

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getUser_shouldReturnUser_whenUserExists() throws Exception {
        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setName("Alice");

        when(userService.findById(1L)).thenReturn(mockUser);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice"));
    }
}