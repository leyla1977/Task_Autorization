package ru.netology.springBootDemo.config;

import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.Configuration;
import ru.netology.springBootDemo.resolver.FromRequestResolver;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final FromRequestResolver.UserArgumentResolver userArgumentResolver;

    public WebConfig(FromRequestResolver.UserArgumentResolver userArgumentResolver) {
        this.userArgumentResolver = userArgumentResolver;
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(userArgumentResolver);
    }
}
