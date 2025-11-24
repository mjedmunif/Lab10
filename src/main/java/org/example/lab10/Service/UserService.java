package org.example.lab10.Service;

import lombok.RequiredArgsConstructor;
import org.example.lab10.Model.User;
import org.example.lab10.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void addNewUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id , User user){
        List<User> checkedId = userRepository.findAll();
        boolean checkId = false;
        User oldUser = userRepository.getById(id);
       for (User u : checkedId){
           if (u.getId().equals(oldUser.getId())){
               checkId = true;
               break;
           }
       }
       if (!checkId){
           return false;
       }
        oldUser.setAge(user.getAge());
        oldUser.setEmail(user.getEmail());
        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());
        oldUser.setRole(user.getRole());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User deleted = userRepository.getById(id);
        boolean checkedId = false;
       for (User u : userRepository.findAll()){
           if (u.getId().equals(deleted.getId())){
               checkedId = true;
               break;
           }
       }
       if (!checkedId){
           return false;
       }
        userRepository.delete(deleted);
        return true;
    }
}
