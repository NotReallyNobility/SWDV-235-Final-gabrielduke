package edu.cwi;

import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.mindrot.jbcrypt.BCrypt;

import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.User;
import edu.cwi.data.UserMapper;
import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

public class UserController implements CrudHandler {
    
    public UserController() {
    }

    @Override 
    public void getAll(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            ctx.json(mapper.getAll());
        }
    }

    @Override
    public void getOne(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            ctx.json(mapper.getById(Integer.parseInt(resourceId)));
        }
    }

    @Override
    public void create(Context ctx) {
        // Implement the logic to create a new user
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            
            User user = ctx.bodyAsClass(User.class);
            
            String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
            user.setPassword(hashedPassword);
            
            mapper.insert(user);

            session.commit();

            ctx.json(user);
        }
    }

    @Override
    public void update(Context ctx, String resourceId) {
        // Implement the logic to update a user
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = ctx.bodyAsClass(User.class);
            mapper.update(user);
            session.commit();
            ctx.json(user);
        }
    }

    @Override
    public void delete(Context ctx, String resourceId) {
        // Implement the logic to delete a user
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.delete(Integer.parseInt(resourceId));
            session.commit();
            ctx.json(Map.of("id", resourceId, "deleted", true));
        }
    }

    //Used for login checks
    public User authenticateUser(Context ctx, String username, String password) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.getByUsername(username);

            if(user != null) {
                if (BCrypt.checkpw(password, user.getPassword())) {
                    return user;
                }
            }
            
            return null;
        }
    }

    //Used for registration checks
    public User checkUserExists(Context ctx, String username) {
        System.out.println("Starting check for user existence with username: " + username);
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            System.out.println("Checking if user exists with username: " + username);
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.getByUsername(username);
            if(user != null) {
                return user;
            }
            return null;
        }
    }
}
