package ru.netology.springBootDemo.repository;

import org.springframework.stereotype.Repository;
import ru.netology.springBootDemo.service.AuthorizationService;
import java.util.List;


@Repository
public class UserRepository {
    public List<AuthorizationService.Authorities> getUserAuthorities(String user, String password) {
        // проверка логина и пароля
        if ("admin".equals(user) && "12345".equals(password)) {
            return List.of(
                    AuthorizationService.Authorities.READ,
                    AuthorizationService.Authorities.WRITE,
                    AuthorizationService.Authorities.DELETE
            );
        } else if ("user".equals(user) && "1111".equals(password)) {
            return List.of(AuthorizationService.Authorities.READ);
        }
        return List.of(); // пусто → нет прав
    }
}

