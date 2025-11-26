package com.example.backserver.controller;
import com.example.backserver.model.LoginRequest;
import com.example.backserver.model.LoginResponse;
import org.springframework.web.bind.annotation.*;


@RestController
public class LoginController {

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        LoginResponse response = new LoginResponse();
        if ("hh".equals(request.getUser_name()) && "123456".equals(request.getPwd())) {

            response.setCode(200);
            response.setMessage("登录成功");
            LoginResponse.Data data = new LoginResponse.Data();
            data.setToken("abcdefg123456");
            response.setData(data);
        }else {
            response.setCode(401);
            response.setMessage("密码或用户名错误");
        }
        return response;
    }
}



