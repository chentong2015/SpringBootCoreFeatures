package swagger.config;

import swagger.resources.SwaggerResourceConfig;

import java.lang.annotation.*;

/**
 * Marks a controller handler method as part of the public automation API.
 * Only methods carrying this annotation are published in the OpenAPI specification
 * (see {@link SwaggerResourceConfig}).
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AutomationApi {

    String TAG_IMPORTS = "Automation - Imports";
    String TAG_EXPORTS = "Automation - Exports";
    String TAG_MIGRATIONS = "Automation - Migrations";
}
