package dev.springexample.HelloWorld;

import dev.springexample.HelloWorld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServices {
    @Autowired
    public   TodoRespository todoRespository;
//    public  TodoServices(){
//        todoRespository=new TodoRespository();
//    }
    public Todo create(Todo todo){
        return todoRespository.save(todo);
    }
    public  Todo getTodoId(Long id){
        return  todoRespository.findById(id).orElseThrow(()-> new RuntimeException("todo not found"));
    }
    public List<Todo> getAllTodo(){
        return  todoRespository.findAll();
    }
    public  Todo updateTodo(Long id,Todo todo){
        return  todoRespository.save(todo);
    }

    public  void deleteTodoById(Long id){
        todoRespository.delete(getTodoId(id));
    }
    public void deleteTodo(Todo todo){
        todoRespository.delete(todo);
    }

    public Page<Todo> getAllTodoPage(int page,int size){
        Pageable pageable = PageRequest.of( page ,size);
        return todoRespository.findAll(pageable);
    }
}
