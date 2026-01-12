package jbell.user.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jbell.user.dto.UserDTO;


@Mapper
public interface UserMapper {
    // 단일 사용자 조회 (아이디 기준)
    UserDTO selectUserById(@Param("userId") String userId);
}
