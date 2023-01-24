package ui;

import model.Task;
import model.Todo;

public class Main {

    public static void main(String[] args) {
        Task getFlour = new Task("Buy flour", "09/12/2017", "Whole Foods");
        Task getEggs = new Task("Buy a dozen eggs", "09/12/2017", "Farmer's Market");
        Task getTin = new Task("Get a new cake tin", "09/13/2017", "Williams Sonoma");
        Task mixFlour = new Task("Mix flour", "09/14/2017", "Anna's house");
        Task grillFish = new Task("Grill fillet of sole", "09/14/2017", "Anna's grill");
        Todo holdParty = new Todo("Throw party");
        Todo sendInvites = new Todo("Send out invitations");
        Todo acquireCake = new Todo("Get cake ingredients");
        Todo makeFood = new Todo("Bake cake and food");

        holdParty.addTodo(sendInvites);
        holdParty.addTodo(acquireCake);
        holdParty.addTodo(makeFood);
        makeFood.addTask(mixFlour);
        makeFood.addTask(grillFish);
        acquireCake.addTask(getFlour);
        acquireCake.addTask(getTin);
        acquireCake.addTask(getEggs);

        holdParty.display();
    }


}