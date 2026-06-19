//package com.example.Learning.Controller;
//
//import com.example.Learning.Entity.Student;
//import com.example.Learning.Repository.StudentRepository;
////import com.example.Learning.service.StudentService;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Sort;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/students")
//public class StudentController {
//
//    @Autowired
////    private StudentService service;
//    private StudentRepository s;
//
////    @GetMapping
////    public List<Student> getStudents() {
////        return service.gtAllStudents();
////    }
//
////    @GetMapping("/{id}")
////    public Student getStudentById(@PathVariable("id") Integer d) {
////        return service.getById(d);
////    }
//
//    @GetMapping("/age/{age}")
//    public List<Student> getByAge(
//            @PathVariable int age) {
//
//        return s.getStudentsByAge(age);
//    }
//
//    @GetMapping("/native/{name}")
//    public List<Student> getStudentAge(
//            @PathVariable String name) {
//
//        return s.getStudentAge(name);
//    }
//
//    @GetMapping("/page")
//    public Page<Student> getStudents(
//
//            @RequestParam int page,
//            @RequestParam int size
//
//    ) {
//
//        return s.findAll(
//                PageRequest.of(page,size)
//        );
//    }
//    @GetMapping("/sort")
//    public List<Student> sortStudents() {
//
//        return s.findAll(
//                Sort.by("name")
//        );
//    }
//
//    private static final Logger logger =
//            LoggerFactory.getLogger(StudentController.class);
//
//    @GetMapping("/{id}")
//    public String getStudent(
//            @PathVariable int id) {
//
//        logger.info("Request received for student id={}", id);
//
//        if (id <= 0) {
//
//            logger.warn(
//                    "Invalid student id={}",
//                    id
//            );
//
//            return "Invalid Student Id";
//        }
//
//        logger.info(
//                "Student found successfully for id={}",
//                id
//        );
//
//        return "Student Id = " + id;
//    }
//}