package cn.cdlg.ai.service;

import cn.cdlg.ai.model.Users;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UsersService extends IService<Users> {
    Users selectAll(Integer id);
}
