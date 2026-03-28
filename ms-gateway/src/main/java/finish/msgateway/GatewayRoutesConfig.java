package finish.msgateway;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.stripPrefix;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    RouterFunction<ServerResponse> gatewayRoutes() {
        return route("juegos_route")
                .route(RequestPredicates.path("/juegos/**"), http())
                .before(uri("http://host.docker.internal:8081"))
                .build()

                .and(route("tienda_route")
                        .route(RequestPredicates.path("/tienda/**"), http())
                        .before(uri("http://host.docker.internal:8082"))
                        .build()
                )

                .and(route("productos_route")
                        .route(RequestPredicates.path("/productos/**"), http())
                        .before(uri("http://host.docker.internal:8083"))
                        .build()
                );
    }
}
