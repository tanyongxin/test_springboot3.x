package test.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {



    @RequestMapping("/test")
    public String test(){
        return "success";
    }


    @RequestMapping("/test_a_branch")
    public String test_a_branch(@RequestParam("k")String k){
        System.out.println("test_a_branch_" + k);
        return "success";
    }


}
