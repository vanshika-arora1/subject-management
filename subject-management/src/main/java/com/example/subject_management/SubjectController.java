package com.example.subject_management;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class SubjectController {

    private List<com.example.subject_management.Subject> subjects = new ArrayList<>();
    private int idCounter = 1;

    @PostMapping("/subjects")
    public com.example.subject_management.Subject addSubject(@RequestBody com.example.subject_management.Subject subject) {
        subject.setId(idCounter++);
        subjects.add(subject);
        return subject;
    }

    @GetMapping("/subjects")
    public List<com.example.subject_management.Subject> getSubjects() {
        return subjects;
    }

    @PutMapping("/subjects/{id}")
    public com.example.subject_management.Subject updateSubject(@PathVariable int id,
                                                                @RequestBody com.example.subject_management.Subject updatedSubject) {

        for (com.example.subject_management.Subject s : subjects) {
            if (s.getId() == id) {
                s.setName(updatedSubject.getName());
                s.setCode(updatedSubject.getCode());
                return s;
            }
        }
        return null;
    }

    @DeleteMapping("/subjects/{id}")
    public String deleteSubject(@PathVariable int id) {
        subjects.removeIf(s -> s.getId() == id);
        return "Subject deleted";
    }
}

