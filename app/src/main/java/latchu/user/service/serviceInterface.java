package latchu.user.service;

import latchu.user.entity.User;

import java.util.List;

public interface serviceInterface {
    List<User> findall();

    User getid(int id);


    User save(User user);

    User update(int id, User user);
}
