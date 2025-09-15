package cn.cdlg.ai.service.impl;

import cn.cdlg.ai.mapper.UsersMapper;
import cn.cdlg.ai.model.Users;
import cn.cdlg.ai.service.UsersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersServcieImpl extends ServiceImpl<UsersMapper, Users> implements UsersService {

    @Autowired
    private  UsersMapper usersMapper;

    /**
     * 根据用户id查询用户信息
     * @param id
     * @return
     */
    @Override
    public Users selectAll(Integer id) {
        return usersMapper.selectAll(id);
    }

}
