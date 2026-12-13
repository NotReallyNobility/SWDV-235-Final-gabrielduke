package edu.cwi;

import edu.cwi.data.User;
import io.javalin.http.Context;

public class AuthController {
    public static void authenticate(Context ctx) {
        System.out.println("Authenticating user...");
        UserController userController = new UserController();
        
        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        User user = userController.authenticateUser(ctx, username, password);

		if(user != null) {
            ctx.cookieStore().set("user-id", user.getId());
            ctx.cookieStore().set("user-role", user.getRole());
            ctx.cookieStore().set("user-username", user.getUsername());
            //No role specific difference as is.
            System.out.println(user.getRole() + " user");
            ctx.redirect("/orders");
        }
        else {
            ctx.cookieStore().clear();
            ctx.status(401);
            ctx.redirect("/error.html");
        }
    }

    public static void register(Context ctx) {
        System.out.println("Registering user...");
        UserController userController = new UserController();
        String username = ctx.formParam("username");

        User existingUser = userController.checkUserExists(ctx, username);
        if(existingUser != null) {
            ctx.status(409);
            ctx.redirect("/error.html");
            return;
        }

        User user = new User();
        user.setUsername(username);

        userController.create(ctx);
        ctx.redirect("/orders");
    }
}