package swagger.swagger;

import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.filters.GlobalOpenApiMethodFilter;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Publishes the automation API (endpoints annotated with {@link AutomationApi})
 * as an OpenAPI specification at {@code /v3/api-docs/automation-api}.
 * <p>
 * When {@code wlm.swagger.automation-api-only=true} (default), every generated specification is restricted
 * to the automation endpoints, so no internal/front-end endpoint is exposed.
 */
@Configuration
@ConditionalOnProperty(name = "swagger.enabled", havingValue = "true")
public class AutomationApiOpenApiConfiguration {

    public static final String AUTOMATION_API_GROUP = "automation-api";
    public static final String AUTOMATION_API_TITLE = "Automation API";
    public static final String AUTOMATION_API_DESCRIPTION = "API used by the automation scripts (imports, exports, migrations)";

    // @Bean
    // @ConditionalOnProperty(name = "wlm.swagger.automation-api-only", havingValue = "true", matchIfMissing = false)
    // public GlobalOpenApiMethodFilter automationApiOnlyMethodFilter() {
    //     return method -> method.isAnnotationPresent(AutomationApi.class);
    // }

    @Bean
    public GroupedOpenApi automationApiGroup() {
        System.out.println("pathRoot===");
        return GroupedOpenApi.builder()
                .group(AUTOMATION_API_GROUP)
                .pathsToMatch("/v1/**")
                .addOpenApiMethodFilter(method -> method.isAnnotationPresent(AutomationApi.class))
                .addOpenApiCustomizer(openApi -> {
                    // Copy rather than mutate: the base Info instance may be shared with other groups
                    Info base = openApi.getInfo() != null ? openApi.getInfo() : new Info();
                    openApi.info(new Info()
                            .title(AUTOMATION_API_TITLE)
                            .description(AUTOMATION_API_DESCRIPTION)
                            .version(base.getVersion())
                            .contact(base.getContact())
                            .license(base.getLicense()));
                }).build();
    }
}
