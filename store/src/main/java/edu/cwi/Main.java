package edu.cwi;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.MyBatisConfig;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;
import io.javalin.rendering.template.JavalinJte;


public class Main {
    public static void main(String[] args) {
        var app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
            config.staticFiles.add("/public/registration.html", Location.CLASSPATH);

            config.fileRenderer(new JavalinJte());

            config.routes.get("/registration", ctx -> {
                ctx.redirect("/registration.html");
            });

            config.routes.post("/login", AuthController::authenticate);

            config.routes.post("/register", ctx -> {
                try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
                    UserController userController = new UserController();
                    userController.create(ctx);
                }
                ctx.redirect("/orders");
            });
            //AuthController::register);

            config.routes.get("/orders", ctx -> {
                ctx.render("ordersPage.jte");
            });
        }).start(7070);
    }
}
