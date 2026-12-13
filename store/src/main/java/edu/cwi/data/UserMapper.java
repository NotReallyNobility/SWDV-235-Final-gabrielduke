package edu.cwi.data;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface UserMapper {
    @Select("SELECT user_id as id, username, '' as password, email, first_name as firstName, last_name as lastName, role FROM users")
    List<User> getAll();

    @Select("SELECT user_id as id, username, '' as password, email, first_name as firstName, last_name as lastName, role FROM users WHERE user_id = #{id}")
    User getById(int id);

    @Select("SELECT user_id as id, username, '' as password, email, first_name as firstName, last_name as lastName, role FROM users WHERE username = #{username}")
    User getByUsername(String username);

    @Insert("INSERT INTO users (username, email, first_name, last_name, role) VALUES (#{username}, #{email}, #{firstName}, #{lastName}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(User user);

    @Update("UPDATE users SET username = #{username}, email = #{email}, first_name = #{firstName}, last_name = #{lastName}, role = #{role} WHERE user_id = #{id}")
    void update(User user);

    @Delete("DELETE FROM users WHERE user_id = #{id}")
    void delete(int id);
}
