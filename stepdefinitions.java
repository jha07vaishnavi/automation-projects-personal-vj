package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ToDoListAPISteps {
    private Response response;

    @Given("the to-do list is empty")
    public void the_to_do_list_is_empty() {
        // Assuming DELETE "/tasks" clears all tasks
        response = when().delete("/tasks");
        response.then().statusCode(204);
    }

    @Given("a task exists with the title {string}")
    public void a_task_exists_with_the_title(String title) {
        Map<String, Object> task = new HashMap<>();
        task.put("title", title);
        task.put("dueDate", "2024-08-20");
        task.put("completed", false);

        response = given().contentType("application/json")
                .body(task)
                .when().post("/tasks");
        response.then().statusCode(201);
    }

    @When("I send a POST request to {string} with the task details:")
    public void i_send_a_POST_request_to_with_the_task_details(String endpoint, Map<String, String> taskDetails) {
        response = given().contentType("application/json")
                .body(taskDetails)
                .when().post(endpoint);
    }

    @When("I send a GET request to {string}")
    public void i_send_a_GET_request_to(String endpoint) {
        response = when().get(endpoint);
    }

    @When("I send a PUT request to {string} with the updated details:")
    public void i_send_a_PUT_request_to_with_the_updated_details(String endpoint, Map<String, String> taskDetails) {
        response = given().contentType("application/json")
                .body(taskDetails)
                .when().put(endpoint);
    }

    @When("I send a DELETE request to {string}")
    public void i_send_a_DELETE_request_to(String endpoint) {
        response = when().delete(endpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(int statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("the response should contain the task with the title {string}")
    public void the_response_should_contain_the_task_with_the_title(String title) {
        response.then().body("title", equalTo(title));
    }

    @Then("the task with ID {int} should be marked as completed")
    public void the_task_with_ID_should_be_marked_as_completed(int id) {
        response = when().get("/tasks/" + id);
        response.then().body("completed", equalTo(true));
    }

    @Then("the task should no longer exist when I send a GET request to {string}")
    public void the_task_should_no_longer_exist_when_I_send_a_GET_request_to(String endpoint) {
        response = when().get(endpoint);
        response.then().statusCode(404);
    }
}
