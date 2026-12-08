package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.restdocs.RestDocumentationContextProvider;
import org.springframework.restdocs.RestDocumentationExtension;
import org.springframework.restdocs.constraints.ConstraintDescriptions;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import swagger.SwaggerApiApplication;
import swagger.model.Product;

import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.documentationConfiguration;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.operation.preprocess.Preprocessors.*;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.responseFields;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith({ RestDocumentationExtension.class, SpringExtension.class })
@SpringBootTest(classes = SwaggerApiApplication.class)
public class ApiDocControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup(WebApplicationContext webApplicationContext, RestDocumentationContextProvider restDocumentation) {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .apply(documentationConfiguration(restDocumentation))
                .build();
    }

    // TODO. 测试带有注释的Endpoints, 自动生成.adoc结果文档(名称为getProduct)
    @Test
    public void whenGetProduct_thenSuccessful() throws Exception {
        ConstraintDescriptions desc = new ConstraintDescriptions(Product.class);

        this.mockMvc.perform(get("/product"))
                .andExpect(status().isOk())
                .andDo(document("getProduct",
                        preprocessRequest(prettyPrint()),
                        preprocessResponse(prettyPrint()),
                        responseFields(fieldWithPath("id").description("The id of the Product"),
                                fieldWithPath("name").description("The name of the Product"),
                                fieldWithPath("detail").description("The detail of the Product"))));
    }

    @Test
    public void openApiDocumentsOnlyAutomationApiEndpoints() throws Exception {
        this.mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/v1/imports']").exists())
                .andExpect(jsonPath("$.paths['/home']").doesNotExist())
                .andExpect(jsonPath("$.paths['/users']").doesNotExist());

        this.mockMvc.perform(get("/v3/api-docs/automation-api"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/v1/imports']").exists())
                .andExpect(jsonPath("$.paths['/home']").doesNotExist())
                .andExpect(jsonPath("$.paths['/users']").doesNotExist());
    }
}
