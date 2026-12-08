package com.example.studentcrud;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Controller
public class StudentController {
    private final StudentRepository repository;
    public StudentController(StudentRepository repository) { this.repository=repository; }
    @GetMapping("/") public String home() { return "redirect:/students"; }
    @GetMapping("/students") public ModelAndView list() {
        ModelAndView mv = new ModelAndView("students");
        mv.addObject("students", repository.findAll());
        return mv;
    }
    @GetMapping("/students/new") public ModelAndView add() { return form(new Student()); }
    @GetMapping("/students/edit/{id}") public ModelAndView edit(@PathVariable Long id) {
        return form(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }
    private ModelAndView form(Student student) { return new ModelAndView("student-form", "student", student); }
    @PostMapping("/students/save") public String save(@ModelAttribute Student student) {
        if (student.getName()==null || student.getName().isBlank() || student.getEmail()==null || student.getEmail().isBlank() || student.getCourse()==null || student.getCourse().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "All fields are required");
        if (student.getId()!=null && !repository.existsById(student.getId())) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        repository.save(student); return "redirect:/students";
    }
    @PostMapping("/students/delete/{id}") public String delete(@PathVariable Long id) { repository.deleteById(id); return "redirect:/students"; }
}
