package app;

import controller.ExcursionsController;
import service.ExcursionService;
import service.GroupService;
import service.ReviewService;
import service.TeacherService;
import view.ConsolaView;

// Where application starts
public class Application {
    public static void main(String[] args) {
        var view = new ConsolaView();
        var serviceTeacher = new TeacherService();
        var serviceGroup = new GroupService();
        var serviceExcursion = new ExcursionService();
        var serviceReview = new ReviewService();
        var controller = new ExcursionsController(view, serviceTeacher, serviceGroup, serviceExcursion, serviceReview);

        controller.run();
    }
}

