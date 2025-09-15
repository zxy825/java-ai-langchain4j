package cn.cdlg.ai.mapper;

import cn.cdlg.ai.model.Users;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UsersMapper extends BaseMapper<Users> {
    /**
     * 根据用户id查询用户信息
     * @param id
     * @return
     */
    Users selectAll(Integer id);

}
