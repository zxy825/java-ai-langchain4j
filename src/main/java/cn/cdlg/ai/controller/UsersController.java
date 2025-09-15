package cn.cdlg.ai.controller;

import cn.cdlg.ai.model.Users;
import cn.cdlg.ai.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsersService usersService;

    /**
     * 查询所有用户
     * @return
     */
    @GetMapping("/getUsersAll")
    public List<Users> getUsersAll(){
        return usersService.list();
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    @GetMapping("/getUsersById/{id}")
    public Users getUsersById(@PathVariable("id") Integer id){
        return usersService.selectAll(id);
    }

    /**
     * 保存用户
     * @param user
     * @return
     */
    @PutMapping("/saveUser")
    public String saveUser(@RequestBody Users user){
        return usersService.save(user) ? "保存成功" : "保存失败";
    }

    /**
     * 根据用户id删除用户
     * @param id
     * @return
     */
    @DeleteMapping("/deleteUser")
    public String deleteUser(@RequestParam("id") Integer id){
        return usersService.removeById(id) ? "删除成功" : "删除失败";
    }

}
