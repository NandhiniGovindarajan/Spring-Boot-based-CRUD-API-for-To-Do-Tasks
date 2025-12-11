package dev.springexample.HelloWorld;

import dev.springexample.HelloWorld.models.Todo;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@Slf4j
public class TodoController {
    private static final Logger log = LoggerFactory.getLogger(TodoController.class);
    @Autowired
    TodoServices todoServices;
    @GetMapping("/get")
    String todoget(){
        return "todo app";
    }

    //path variable
//    @GetMapping("/{id}")
//    String todoid(@PathVariable int id){
//        return "todo app with id    "+id ;
//    }

    //request param
    @GetMapping("")
    String todoIdParam(@RequestParam("todoId") int id){
        return  "here todo id Param  "+id;
    }

//    @GetMapping("/create")
//    String userinfo(@RequestParam String username,@RequestParam String password){
//        return "username:  "+username+"\n password:  "+password;
//    }
    @PostMapping("/create")
    ResponseEntity<Todo>createUser(@RequestBody Todo todo){
       return new ResponseEntity<>( todoServices.create(todo), HttpStatus.CREATED);

    }
    @GetMapping("/{id}")
    ResponseEntity<Todo> gettodoid(@PathVariable Long id){
        try{
            Todo getting=todoServices.getTodoId(id);
            return  new ResponseEntity<>(getting,HttpStatus.OK);
        } catch (RuntimeException e) {
            log.info("error");
//            log.info("error");
            return  new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }

   @GetMapping("/all")
    ResponseEntity<List<Todo>> getAllTodo(){
        return  new ResponseEntity<List<Todo>>(todoServices.getAllTodo(),HttpStatus.OK);
   }

   @PutMapping("/{id}")
    ResponseEntity<Todo> updateTodoByid(@PathVariable Long id, @RequestBody Todo todo){
        return  new ResponseEntity<>(todoServices.updateTodo(id, todo), HttpStatus.OK);
   }

   @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable Long id){
        todoServices.deleteTodoById(id);
   }


   @GetMapping("/page")
    ResponseEntity <Page<Todo>> getTodoByPage(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoServices.getAllTodoPage(page, size),HttpStatus.OK);
   }
}
