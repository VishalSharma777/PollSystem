package com.example.pollSystem.PollController;



import org.springframework.web.bind.annotation.*;

import com.example.pollSystem.PollEntity.Poll;
import com.example.pollSystem.PollService.PollService;

import java.util.List;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin(origins = "http://localhost:3000")
public class PollController {
    private final PollService pollService;

    public PollController(PollService pollService) {
        this.pollService = pollService;
    }

    @GetMapping
    public List<Poll> getAllPolls() {
        return pollService.getAllPolls();
    }

    @PostMapping
    public String createPoll(@RequestBody Poll poll) {
      pollService.createPoll(poll);
      return "thankyou for voting , your vote succesfully submited";
    }

    @GetMapping("/{id}{name}")
    public Poll getPollById(@PathVariable Long id , String name) {
        return pollService.getPollById(id);
    }

    @PutMapping("/{id}/vote")
    public Poll vote(@PathVariable Long id) {
        return pollService.vote(id);
    }
}
