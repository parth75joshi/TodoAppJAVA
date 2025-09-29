package com.example.todo_app.controller;

import com.example.todo_app.model.Todo;
import com.example.todo_app.repository.TodoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@AllArgsConstructor
public class TodoController {

    private final TodoRepository todoRepository;

    @GetMapping({"", "/", "/home"})
    public String showHomePage(Model model){
        model.addAttribute("todos",todoRepository.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title){
            if (title.equals(""))
                throw new RuntimeException("Blank title is not allowed!");

            Todo newTodo = Todo.builder()
                    .title(title)
                    .completed(false)
                    .build();

            Todo existingTodo = todoRepository.findByTitle(title).orElse(new Todo());
            if (existingTodo.getTitle() == null) todoRepository.save(newTodo);

        return "redirect:/";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id){
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found: " + id));
        existingTodo.setCompleted(!existingTodo.getCompleted());
        todoRepository.save(existingTodo);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        Todo existingTodo = todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found: " + id));
        todoRepository.delete(existingTodo);
        return "redirect:/";
    }
}
