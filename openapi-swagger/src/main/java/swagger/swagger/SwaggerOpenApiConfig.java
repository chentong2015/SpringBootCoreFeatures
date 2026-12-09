package swagger.swagger;

import org.springdoc.core.filters.GlobalOpenApiMethodFilter;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiOAuthProperties;
import org.springdoc.core.providers.ObjectMapperProvider;
import org.springdoc.webmvc.ui.SwaggerIndexTransformer;
import org.springdoc.webmvc.ui.SwaggerWelcomeCommon;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Publishes the automation API (endpoints annotated with {@link AutomationApi})
 * as an OpenAPI specification at {@code /v3/api-docs/automation-api}.
 * <p>
 * Every generated OpenAPI specification is restricted to the automation endpoints,
 * so no internal/front-end endpoint is exposed in the API documentation.
 */
@Configuration
@ConditionalOnProperty(name = "swagger.enabled", havingValue = "true")
public class SwaggerOpenApiConfig {

    public static final String AUTOMATION_API_GROUP = "automation-api";
    public static final String AUTOMATION_API_TITLE = "Automation API";
    public static final String AUTOMATION_API_DESCRIPTION = "API used by the automation scripts (imports, exports, migrations)";

    @Bean
    public SwaggerIndexTransformer swaggerIndexTransformer(
            SwaggerUiConfigProperties swaggerUiConfig,
            SwaggerUiOAuthProperties swaggerUiOAuthProperties,
            SwaggerWelcomeCommon swaggerWelcomeCommon,
            ObjectMapperProvider objectMapperProvider) {
        return new CustomSwaggerIndexPageTransformer(swaggerUiConfig, swaggerUiOAuthProperties, swaggerWelcomeCommon, objectMapperProvider);
    }

    // TODO. 全局过滤并暴露特定的API端口
    @Bean
    public GlobalOpenApiMethodFilter automationApiOnlyMethodFilter() {
        return method -> method.isAnnotationPresent(AutomationApi.class);
    }

    // TODO.
    //  不创建分组则暴露到/swagger-ui/index.html和/v3/api-docs路径
    //  创建分组则暴露到/swagger-ui/index.html和/v3/api-docs/automation-api路径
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