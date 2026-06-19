package com.example.Hello;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http:localhost:3000")
public class LoginController {
    @PostMapping("/login")
    public String display(@RequestBody Login login){
        if(login.getName().equals("Dhivya")){
            if(login.getPass().equals("Admin@123")){
                return "Login Successful";
            }else{
                return "Login UnSuccessful";
            }
        }
        else{
            return "Invalid UserName.Try again!";
        }
    }

}