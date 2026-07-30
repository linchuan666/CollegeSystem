package com.junjie.controller.user;

import com.junjie.domain.vo.resp.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @ResponseBody
    public String hello(@RequestBody User user) {
        System.out.println("hello "+user.getName());
        System.out.println("you age "+user.getAge());
        return "Hello " + user.getName();

    }
    /*
    新增用户
     */
    @PostMapping
    public String save(@RequestBody User user) {
        return "新增用户成功";
    }
    /*
    查询用户
     */
    @GetMapping
    public String getall() {
        return "查询所有用户成功";
    }
    @GetMapping("/{id}")
    public String update(@PathVariable("id") String id, @RequestBody User user) {
        return "查询单个用户成功";
    }
    /*
    修改用户
         */
    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody User user) {
        return "修改用户成功";
    }
    /*
    删除用户
     */
    @DeleteMapping("/{id}")
    public String delete(@RequestBody User user) {
        return "删除用户成功";
    }
}
