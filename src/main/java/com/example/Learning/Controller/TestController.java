package com.example.Learning.Controller;


import com.example.Learning.JwtUtil.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/token")
    public String getToken() {

        return jwtUtil.generateToken("sunil");
    }


    private static final Logger logger =
            LoggerFactory.getLogger(TestController.class);

    @GetMapping
    public String test() {

        try {

            int result = 10 / 0;

            return "Success";

        } catch (Exception e) {

            logger.error(
                    "Exception occurred",
                    e
            );

            return "Error Occurred";
        }
    }
}