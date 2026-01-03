package com.example.pollSystem.PollService;


import org.springframework.stereotype.Service;

import com.example.pollSystem.PollEntity.Poll;
import com.example.pollSystem.PollRepository.PollRepository;

import java.util.List;

@Service
public class PollService {
    private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public String createPoll(Poll poll) {
         pollRepository.save(poll);
         return "thankyou for voting , your vote succesfully submited";
    }

    public Poll getPollById(Long id) {
        return pollRepository.findById(id).orElseThrow(() -> new RuntimeException("Poll not found"));
    }

    public Poll vote(Long id) {
        Poll poll = getPollById(id);
        poll.setVotes(poll.getVotes() + 1);
        return pollRepository.save(poll);
    }
}
