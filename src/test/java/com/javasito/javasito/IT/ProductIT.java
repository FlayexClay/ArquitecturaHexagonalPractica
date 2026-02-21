package com.javasito.javasito.IT;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@Slf4j
@AutoConfigureMockMvc
public class ProductIT {

//    @Autowired
//    private TestRestTemplate restTemplate;
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ProductRepository productRepository;
//
//    @BeforeEach
//    void setUp() {
//        log.info("Setting up test data");
//        productRepository.upsert(
//                Product.builder().id(1L).name("Product 1").description("Description 1").price(100.00).build()
//        );
//    }
//
//    @AfterEach
//    void tearDown() {
//        log.info("Cleaning up test data");
//        productRepository.deleteById(1L);
//    }
//
//    @Test
//    public void getProductByIdExist(){
//        ResponseEntity<ProductDto> response = restTemplate.getForEntity("/api/v1/products/1", ProductDto.class);
//
//        assertEquals(HttpStatus.OK, response.getStatusCode());
//        Assertions.assertNotNull(response.getBody());
//        assertEquals("Product 1", response.getBody().getName());
//        assertEquals("Description 1", response.getBody().getDescription());
//        assertEquals(100.0, response.getBody().getPrice());
//    }
//
//    @Test
//    public void saveProduct() throws Exception{
//        MockMultipartFile file = new MockMultipartFile("file", "image.jpeg", "image/jpeg", "image".getBytes());
//
//        mockMvc.perform(
//                multipart(HttpMethod.POST,"/api/v1/products")
//                        .file(file)
//                        .param("id", "2")
//                        .param("name", "Name 2")
//                        .param("description", "Description 2")
//                        .param("price", "200.00")
//                        .contentType(MediaType.MULTIPART_FORM_DATA)
//                ).andExpect(status().isCreated());
//    }
}
