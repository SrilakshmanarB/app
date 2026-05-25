package latchu.user.controller;

import latchu.user.entity.User;
import latchu.user.service.serviceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class userController {
@Autowired
    private serviceInterface serviceInterface;

    @GetMapping("/users")
    public List<User> findall() {
       return serviceInterface.findall();
    }

    @GetMapping("/user/{id}")
    public User getid(@PathVariable int id){
        return serviceInterface.getid(id);
    }

    @PostMapping("/save")
    public User save(@RequestBody User user){
        return  serviceInterface.save(user);
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable int id,@RequestBody User user){
        return serviceInterface.update(id,user);
    }
}
