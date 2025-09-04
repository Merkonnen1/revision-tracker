package com.example.Revision.Tracker.Controllers;

import com.example.Revision.Tracker.Repository.SubjectRepository;
import com.example.Revision.Tracker.Repository.TopicRepository;
import com.example.Revision.Tracker.Subject;
import com.example.Revision.Tracker.Topic;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;


@Controller
@RequestMapping("/subjects/{subjectId}/topics")
@AllArgsConstructor
public class TopicController {
    private final SubjectRepository subjectRepo;
    private final TopicRepository topicRepo;

    @GetMapping
    public String listTopics(@PathVariable Long subjectId, Model model){
        Subject subject = subjectRepo.findById(subjectId).orElseThrow();
        List<Topic> topics = subject.getTopics()
                .stream()
                .sorted(Comparator.comparing(Topic::isCompleted))
                .toList();
        model.addAttribute("subject",subject);
        model.addAttribute("topics",topics);
        return "topics";
    }

    @PostMapping("/add")
    public String addTopic(@PathVariable Long subjectId, @RequestParam String title){
        Subject subject = subjectRepo.findById(subjectId).orElseThrow();
        topicRepo.save(new Topic(null,title,false,subject));
        return "redirect:/subjects/" + subjectId + "/topics";
    }

    @PostMapping("/delete/{topicId}")
    public String deleteTopic(@PathVariable Long subjectId,@PathVariable Long topicId){
        topicRepo.deleteById(topicId);
        return "redirect:/subjects/" + subjectId + "/topics";
    }
    @PostMapping("/toggle/{topicId}")
    public String toggleTopic(@PathVariable Long subjectId, @PathVariable Long topicId){
        Topic topic = topicRepo.findById(topicId).orElseThrow();
        topic.setCompleted(!topic.isCompleted());
        topicRepo.save(topic);
        return "redirect:/subjects/" + subjectId + "/topics";
    }
}
