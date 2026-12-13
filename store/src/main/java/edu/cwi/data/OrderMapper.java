package edu.cwi.data;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface OrderMapper {
    @Select("SELECT order_id as id, user_id as userId, order_date as orderDate, total_amount as totalAmount FROM orders")
    List<Order> getAll();

    @Select("SELECT order_id as id, user_id as userId, order_date as orderDate, total_amount as totalAmount FROM orders1 WHERE order_id = #{id}")
    Order getById(int id);

    @Insert("INSERT INTO orders (user_id, order_date, total_amount) VALUES (#{userId}, #{orderDate}, #{totalAmount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Order order);

    @Update("UPDATE orders SET user_id = #{userId}, order_date = #{orderDate}, total_amount = #{totalAmount} WHERE order_id = #{id}")
    void update(Order order);

    @Delete("DELETE FROM orders WHERE order_id = #{id}")
    void delete(int id);
}
