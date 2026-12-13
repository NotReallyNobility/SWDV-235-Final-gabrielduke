package edu.cwi.data;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface OrderItemMapper {
    @Select("SELECT order_item_id as id, order_id as orderId, item_name as itemName, item_description as itemDescription, item_price as itemPrice, quantity, total, created_at as createdAt FROM order_items")
    List<OrderItem> getAll();

    @Select("SELECT order_item_id as id, order_id as orderId, item_name as itemName, item_description as itemDescription, item_price as itemPrice, quantity, total, created_at as createdAt FROM order_items WHERE order_item_id = #{id}")
    OrderItem getById(int id);

    @Insert("INSERT INTO order_items (order_id, item_name, item_description, item_price, quantity, total, created_at) VALUES (#{orderId}, #{itemName}, #{itemDescription}, #{itemPrice}, #{quantity}, #{total}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(OrderItem orderItem);

    @Update("UPDATE order_items SET order_id = #{orderId}, item_name = #{itemName}, item_description = #{itemDescription}, item_price = #{itemPrice}, quantity = #{quantity}, total = #{total}, created_at = #{createdAt} WHERE order_item_id = #{id}")
    void update(OrderItem orderItem);

    @Delete("DELETE FROM order_items WHERE order_item_id = #{id}")
    void delete(int id);
}
