package stepDefinition;
 
import base.Base;
import pages.ToDoPage;
 
import io.cucumber.java.en.*;
import org.testng.Assert;
 
public class ToDoSteps extends Base {
 
    ToDoPage page;
 
    @Given("User opens the application")
    public void openApp() {
        setup();
        page = new ToDoPage(driver, wait);
    }
 
    @When("User creates tasks from Excel")
 
    public void createTasks() {
        page.createTasksFromExcel();
    }
 
    @When("User updates a task")
    public void updateTask() {
 
        page.clickEdit();
        pause(2000);
 
        page.enterTask("Updated Meeting");
        page.selectPriority("Medium");
        page.clickAdd();
    }
 
    @When("User marks task as complete")
    public void completeTask() {
        page.clickComplete();
    }
 
    @When("User calculates total duration")
    public void calcTotal() {
        page.calculateTotal();
    }
 
    @Then("Total duration should be displayed")
    public void validateTotal() {
 
        String total = page.getTotal();
        System.out.println("Total: " + total);
 
        Assert.assertNotNull(total);
    }
 
    @Then("Countdown should be visible")
    public void checkCountdown() {
 
        String text = page.getCountdown();
 
        System.out.println("Countdown: " + text);
 
        Assert.assertTrue(text.length() > 0);
    }
 
    @Then("User deletes a task")
    public void deleteTask() {
    	pause(3000);
        page.clickDelete();
        pause(2000);
        tearDown();
    }
}