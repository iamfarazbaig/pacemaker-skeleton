package controllers;

import io.javalin.Javalin;

public class RestMain {

	public static void main(String[] args) throws Exception {
        createApp().start(getAssignedPort());
    }

    static Javalin createApp() {
        PacemakerRestService service = new PacemakerRestService();
        return Javalin.create(config -> {

		config.routes.get("/users", ctx -> {
			service.listUsers(ctx);
		});

		config.routes.post("/users", ctx -> {
			service.createUser(ctx);
		});

		config.routes.get("/users/{id}", ctx -> {
			service.listUser(ctx);
		});

		config.routes.get("/users/{id}/activities", ctx -> {
			service.getActivities(ctx);
		});

		config.routes.post("/users/{id}/activities", ctx -> {
			service.createActivity(ctx);
		});

		config.routes.get("/users/{id}/activities/{activityid}", ctx -> {
			service.getActivity(ctx);
		});

		config.routes.get("/users/{id}/activities/{activityid}/locations", ctx -> {
			service.getActivityLocations(ctx);
		});

		config.routes.post("/users/{id}/activities/{activityid}/locations", ctx -> {
			service.addLocation(ctx);
		});

		config.routes.delete("/users", ctx -> {
			service.deleteUsers(ctx);
		});

		config.routes.delete("/users/{id}", ctx -> {
			service.deleteUser(ctx);
		});

		config.routes.delete("/users/{id}/activities", ctx -> {
			service.deleteActivities(ctx);
		});
        });
	}

	private static int getAssignedPort() {
		ProcessBuilder processBuilder = new ProcessBuilder();
		if (processBuilder.environment().get("PORT") != null) {
			return Integer.parseInt(processBuilder.environment().get("PORT"));
		}
		return 7500;
	}
}