package dev.springexample.HelloWorld;

import dev.springexample.HelloWorld.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

//crud
public interface TodoRespository  extends JpaRepository<Todo,Long> {

}
