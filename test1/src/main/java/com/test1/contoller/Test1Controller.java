package com.test1.contoller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/test1")
@RequiredArgsConstructor
public class Test1Controller {

    @GetMapping("/message")
    public String getMessage(){
        return "It is Test 1";
    }
}
