package com.gaurav.onlinepollingsystem.controller;

import com.gaurav.onlinepollingsystem.model.PollTable;
import com.gaurav.onlinepollingsystem.service.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class PollController {

    private PollService pollService;

    public PollService getPollService() {
        return pollService;
    }

    @Autowired
    public void setPollService(PollService pollService) {
        this.pollService = pollService;
    }



//==================================CREATE POLL==================================
    @PostMapping("post-poll/")
    public PollTable createPoll(@RequestBody PollTable poll){
        return pollService.createPoll(poll);
    }

    //==================================CREATE POLL==================================
    @PostMapping("poll-output/{pollId}/{optionNo}")
    public PollTable pollOutput(@PathVariable long pollId,@PathVariable int optionNo){


        return pollService.pollOutput(pollId,optionNo);
    }


    //==================================GET POLL LIST==================================
    @GetMapping("get-poll")
    public List<PollTable> getAllPolls(){
        return pollService.getAllPolls();
    }
}
