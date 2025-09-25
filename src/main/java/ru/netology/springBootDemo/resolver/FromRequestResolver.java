package ru.netology.springBootDemo.resolver;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import ru.netology.springBootDemo.annotation.FromRequest;
import ru.netology.springBootDemo.dto.User;

@Component
public class FromRequestResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(FromRequest.class)
                && parameter.getParameterType().equals(User.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  WebDataBinderFactory binderFactory) {

        String user = webRequest.getParameter("user");
        String password = webRequest.getParameter("password");

        return new User(user, password);
    }

    @Component
    public static class UserArgumentResolver implements HandlerMethodArgumentResolver {

        @Override
        public boolean supportsParameter(MethodParameter parameter) {
            return parameter.getParameterType().equals(User.class) &&
                    parameter.hasParameterAnnotation(FromRequest.class);
        }

        @Override
        public Object resolveArgument(MethodParameter parameter,
                                      ModelAndViewContainer mavContainer,
                                      NativeWebRequest webRequest,
                                      WebDataBinderFactory binderFactory) {

            HttpServletRequest request = webRequest.getNativeRequest(HttpServletRequest.class);
            String user = request.getParameter("user");
            String password = request.getParameter("password");

            return new User(user, password);
        }
    }
}
