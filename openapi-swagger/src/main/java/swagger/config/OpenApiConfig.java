package swagger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.filters.GlobalOpenApiMethodFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "swagger.enabled", havingValue = "true")
public class OpenApiConfig {

    @Value("${springdoc.version}")
    private String appVersion;

    @Bean
    public OpenAPI customOpenAPI() {
        License license = new License().name("Apache 2.0").url("http://springdoc.org");
        Info info = new Info()
                .title("My Open API Doc")
                .version(appVersion)
                .description("This is a sample Open API Doc")
                .termsOfService("http://swagger.io/terms/")
                .license(license);
        return new OpenAPI().info(info);
    }

    // TODO. 配置全局API端口过滤器
    @Bean
    public GlobalOpenApiMethodFilter automationApiOnlyMethodFilter() {
        return method -> method.isAnnotationPresent(AutomationApi.class);
    }

    // TODO. 默认暴露到/swagger-ui/index.html和/v3/api-docs路径
    //  创建分组则暴露到/v3/api-docs/automation-api特定路径
    // @Bean
    // public GroupedOpenApi automationApiGroup() {
    //     return GroupedOpenApi.builder()
    //             .group(AUTOMATION_API_GROUP)
    //             .pathsToMatch("/v1/**")
    //             // .addOpenApiMethodFilter(method -> method.isAnnotationPresent(AutomationApi.class))
    //             .addOpenApiCustomizer(openApi -> {
    //                 // Copy rather than mutate: the base Info instance may be shared with other groups
    //                 Info base = openApi.getInfo() != null ? openApi.getInfo() : new Info();
    //                 openApi.info(new Info()
    //                         .title(AUTOMATION_API_TITLE)
    //                         .description(AUTOMATION_API_DESCRIPTION)
    //                         .version(base.getVersion())
    //                         .contact(base.getContact())
    //                         .license(base.getLicense()));
    //             }).build();
    // }

    // @Bean
    // public GroupedOpenApi automationApiGroup(@Value("${rest.path-root}") String pathRoot) {
    //     return GroupedOpenApi.builder()
    //             .group(AUTOMATION_API_GROUP)
    //             .pathsToMatch(pathRoot + "/v1/**")
    //             .addOpenApiCustomizer(...).build();
    // }
}