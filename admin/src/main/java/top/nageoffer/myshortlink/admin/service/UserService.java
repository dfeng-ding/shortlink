package top.nageoffer.myshortlink.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import top.nageoffer.myshortlink.admin.dao.entity.UserDO;
import top.nageoffer.myshortlink.admin.dto.resp.UserRespDTO;

/**
 * 用户接口层
 */
public interface UserService extends IService<UserDO> {

    UserRespDTO getUserByUsername(String username);
}
