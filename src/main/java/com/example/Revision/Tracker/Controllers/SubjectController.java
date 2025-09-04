package com.example.Revision.Tracker.Controllers;

import com.example.Revision.Tracker.Repository.SubjectRepository;
import com.example.Revision.Tracker.Subject;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
@RequestMapping("/subjects")
public class SubjectController {
    private final SubjectRepository subjectRepo;
    @GetMapping()
    public String listSubjects(Model model){
        model.addAttribute("subjects",subjectRepo.findAll());
        return "subjects";
    }
    @PostMapping("/add")
    public String addSubject(@RequestParam String name){
        subjectRepo.save(new Subject(null,name,null));
        return "redirect:/subjects";
    }
    @PostMapping("/delete/{id}")
    public String deleteSubject(@PathVariable Long id){
        subjectRepo.deleteById(id);
        return "redirect:/subjects";
    }
}