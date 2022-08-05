package kr.co.mindone.intelligent.common.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.ui.ModelMap;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.context.request.WebRequestInterceptor;
import org.springframework.web.servlet.config.annotation.*;


@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${log.config.path}")
    String log_config_path;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .exposedHeaders(HttpHeaders.AUTHORIZATION)
                .maxAge(60*60)
                .allowedMethods(
                        HttpMethod.GET.name(),
                        HttpMethod.POST.name(),
                        HttpMethod.DELETE.name(),
                        HttpMethod.PUT.name(),
                        HttpMethod.PATCH.name()
                );
    }
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addWebRequestInterceptor(new WebRequestInterceptor() {
//            @Override
//            public void preHandle(WebRequest request) throws Exception {
//                log.debug("preHandle");
//            }
//
//            @Override
//            public void postHandle(WebRequest request, ModelMap model) throws Exception {
//                log.debug("postHandle");
//            }
//
//            @Override
//            public void afterCompletion(WebRequest request, Exception ex) throws Exception {
//                log.debug("afterCompletion");
//            }
//        });
//        WebMvcConfigurer.super.addInterceptors(registry);
//    }
}

