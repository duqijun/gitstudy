package com.library.mapper;

import com.library.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user WHERE username=#{username} AND password=#{password}")
    @Results({
        @Result(property = "birth_day", column = "birth_date"),
        @Result(property = "isAdmin", column = "is_admin")
    })
    User login(@Param("username") String username, @Param("password") String password);

    @Select("SELECT * FROM user WHERE username=#{username}")
    User findUserByName(@Param("username") String username);

    @Insert("INSERT INTO user(name,username,email,password,gender,birth_date) VALUES(#{name},#{username},#{email},#{password},#{gender},#{birth_day})")
    int addUser(User user);

    @Select("SELECT * FROM user ORDER BY id")
    @Results({
        @Result(property = "birth_day", column = "birth_date"),
        @Result(property = "isAdmin", column = "is_admin")
    })
    List<User> getAllUsers();

    @Update("UPDATE user SET name=#{name}, email=#{email}, gender=#{gender}, birth_date=#{birth_day} WHERE id=#{id}")
    int updateUser(User user);

    @Delete("DELETE FROM user WHERE id=#{id} AND is_admin=0")
    int deleteUser(@Param("id") int id);
}
