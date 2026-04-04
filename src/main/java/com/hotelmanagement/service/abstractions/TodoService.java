package com.hotelmanagement.service.abstractions;

import com.hotelmanagement.request.TodoRequest;
import com.hotelmanagement.response.TodoResponse;

import java.util.List;

public interface TodoService {
    List<TodoResponse> getAllTodos();
    TodoResponse createTodo(TodoRequest todoRequest);
    TodoResponse toggleTodoCompletion(long id);
    void deleteTodo(long id);
}
