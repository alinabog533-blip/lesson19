package com.lesson.lesson;

import com.lesson.lesson.models.User;
import org.springframework.web.bind.annotation.*;

public class Lesson20Class {

    @PutMapping("/api/data/{id}")
    public User getParamsOnPut(@PathVariable long id, @RequestBody User user){
        user.setId(id);
        return user;
    }

    @PatchMapping("/api/data/{id}")
    public String getParamsOnPatch(@PathVariable long id, @RequestBody User password){
        return "User with id: " + id  + " changed password " + password.getPassword();
    }

    @DeleteMapping("/api/data/{id}")
    public String getParamsOnDelete(@PathVariable long id){
        return "Delete user with id: " + id;
    }


}
