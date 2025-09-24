package ru.netology.springBootDemo.service;

import org.springframework.stereotype.Service;
import ru.netology.springBootDemo.exception.InvalidCredentials;
import ru.netology.springBootDemo.exception.UnauthorizedUser;
import ru.netology.springBootDemo.repository.UserRepository;
import java.util.List;

@Service
public class AuthorizationService {

    public enum Authorities {
        READ, WRITE, DELETE
    }

    private final UserRepository repository;

    public AuthorizationService (UserRepository repository) {
        this.repository = repository;
    }

    public List<Authorities> getAuthorities(String user, String password)  {
            if (isEmpty(user) || isEmpty(password)) {
                throw new InvalidCredentials("User name or password is empty");
            }
            List<Authorities> userAuthorities = repository.getUserAuthorities(user, password);
            if (isEmpty(userAuthorities)) {
                throw new UnauthorizedUser("Unknown user " + user);
            }
        return repository.getUserAuthorities(user, password);
        }

    private boolean isEmpty(String str) {
            return str == null || str.isEmpty();
        }

    private boolean isEmpty(List<?> str) {
            return str == null || str.isEmpty();
        }


}

