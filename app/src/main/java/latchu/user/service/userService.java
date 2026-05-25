package latchu.user.service;

import latchu.user.entity.User;
import latchu.user.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService implements serviceInterface {
    @Autowired
    private userRepository userRepository;

    @Override
    public List<User> findall() {
        return userRepository.findAll();
    }

    @Override
    public User getid(int id) {
        return userRepository.findById(id).orElseThrow(() -> {
            throw new RuntimeException("Given id not found");
        });
    }

    @Override
    public User save(User user) {
        User u = new User();
        u.setUsername(user.getUsername());
        u.setPassword(user.getPassword());
        return userRepository.save(u);
    }

    @Override
    public User update(int id, User user) {
        User existense = userRepository.findById(id).orElseThrow(() -> {
            throw new RuntimeException("data not found");
        });
existense.setUsername(user.getUsername());
existense.setPassword(user.getPassword());
return userRepository.save(existense);
    }
}
