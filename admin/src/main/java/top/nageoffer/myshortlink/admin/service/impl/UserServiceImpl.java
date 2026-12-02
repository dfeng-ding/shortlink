package top.nageoffer.myshortlink.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import top.nageoffer.myshortlink.admin.dao.entity.UserDO;
import top.nageoffer.myshortlink.admin.dao.mapper.UserMapper;
import top.nageoffer.myshortlink.admin.dto.resp.UserRespDTO;
import top.nageoffer.myshortlink.admin.service.UserService;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, UserDO> implements UserService {

    @Override
    public UserRespDTO getUserByUsername(String username) {
        LambdaQueryWrapper<UserDO> queryWrapper = Wrappers.lambdaQuery(UserDO.class)
                .eq(UserDO::getUsername, username);
        UserDO userDO = baseMapper.selectOne(queryWrapper);
//        if (userDO == null) {
//            throw new ServiceException(UserErrorCodeEnum.USER_NULL);
//        }
        UserRespDTO result = new UserRespDTO();
        BeanUtils.copyProperties(userDO, result);
        return result;
    }
}
