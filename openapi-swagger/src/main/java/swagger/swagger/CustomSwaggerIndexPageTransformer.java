package swagger.swagger;

import jakarta.servlet.http.HttpServletRequest;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springdoc.core.properties.SwaggerUiOAuthProperties;
import org.springdoc.core.providers.ObjectMapperProvider;
import org.springdoc.webmvc.ui.SwaggerIndexPageTransformer;
import org.springdoc.webmvc.ui.SwaggerWelcomeCommon;
import org.springframework.core.io.Resource;
import org.springframework.web.servlet.resource.ResourceTransformerChain;
import org.springframework.web.servlet.resource.TransformedResource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class CustomSwaggerIndexPageTransformer extends SwaggerIndexPageTransformer {

    public CustomSwaggerIndexPageTransformer(SwaggerUiConfigProperties swaggerUiConfig,
                                             SwaggerUiOAuthProperties swaggerUiOAuthProperties,
                                             SwaggerWelcomeCommon swaggerWelcomeCommon,
                                             ObjectMapperProvider objectMapperProvider) {
        super(swaggerUiConfig, swaggerUiOAuthProperties, swaggerWelcomeCommon, objectMapperProvider);
    }

    // TODO. 在SwaggerUI的CSS被浏览器加载之前, 移除CSS中的Source Map声明, 避免NOT_FOUND异常
    @Override
    public Resource transform(HttpServletRequest request, Resource resource, ResourceTransformerChain transformer) throws IOException {

        if ("swagger-ui.css".equals(resource.getFilename())) {
            String css = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            css = css.replace("/*# sourceMappingURL=swagger-ui.css.map */", "");

            return new TransformedResource(resource, css.getBytes(StandardCharsets.UTF_8));
        }
        return super.transform(request, resource, transformer);
    }
}
