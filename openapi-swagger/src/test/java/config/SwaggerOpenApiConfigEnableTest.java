package config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import swagger.SwaggerApiApplication;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest(
   classes = SwaggerApiApplication.class,
   properties = {"swagger.enabled=true"}
)
@AutoConfigureMockMvc
public class SwaggerOpenApiConfigEnableTest {

    @Autowired
    private MockMvc mockMvc;

    // 从/v3/api-docs路径中找到标记暴露的URL Path
    @Test
    public void shouldOnlyPublishEndpointsAnnotatedWithAutomationApi() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                // Endpoint with @AutomationApi should be published
                .andExpect(jsonPath("$.paths['/v1/test/automation']").exists())

                // Endpoint without @AutomationApi should not be published
                .andExpect(jsonPath("$.paths['/v1/test/normal']").doesNotExist());
    }
}