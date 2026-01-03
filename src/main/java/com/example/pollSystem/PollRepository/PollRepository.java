package com.example.pollSystem.PollRepository;






import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pollSystem.PollEntity.Poll;

public interface PollRepository extends JpaRepository<Poll, Long> {
}

