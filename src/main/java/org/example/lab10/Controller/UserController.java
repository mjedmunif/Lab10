package org.example.lab10.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.Api.ApiResponse;
import org.example.lab10.Model.User;
import org.example.lab10.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {


    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNewUsers(@RequestBody @Valid User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addNewUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("added new user successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id , @RequestBody @Valid User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean updated = userService.updateUser(id, user);
        if (updated){
            return ResponseEntity.status(200).body(new ApiResponse("updated user successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user Not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        boolean deleted = userService.deleteUser(id);
        if (deleted){
            return ResponseEntity.status(200).body(new ApiResponse("deleted user successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("user not found"));
    }
}
