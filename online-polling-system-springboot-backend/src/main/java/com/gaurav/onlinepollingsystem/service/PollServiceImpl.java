package com.gaurav.onlinepollingsystem.service;

import com.gaurav.onlinepollingsystem.model.PollOption;
import com.gaurav.onlinepollingsystem.model.PollTable;
import com.gaurav.onlinepollingsystem.repository.OptionRepo;
import com.gaurav.onlinepollingsystem.repository.PollRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollServiceImpl implements PollService {
    private PollRepo pollRepo;

    public PollRepo getPollRepo() {
        return pollRepo;
    }

    @Autowired
    public void setPollRepo(PollRepo pollRepo) {
        this.pollRepo = pollRepo;
    }


    private OptionRepo optionRepo;

    public OptionRepo getOptionRepo() {
        return optionRepo;
    }

    @Autowired
    public void setOptionRepo(OptionRepo optionRepo) {
        this.optionRepo = optionRepo;
    }

    //================================== CREATE POLL ==================================
    @Override
    public PollTable createPoll(PollTable poll) {

        return pollRepo.save(poll);
    }

    //==================================GET POLL LIST==================================
    @Override
    public List<PollTable> getAllPolls() {
        return pollRepo.findAll();
    }


    //==================================SET POLL OUTPUT==================================
    @Override
    public PollTable pollOutput(long pollId, int optionNo) {
        PollTable poll = pollRepo.findById(pollId).orElseThrow();

        PollOption option = poll.getOption();

        if (optionNo == 1) {
            option.setOption1_count(option.getOption1_count()+1);
        } else if (optionNo ==2) {
            option.setOption2_count(option.getOption2_count()+1);
        }
        pollRepo.save(poll);
        return poll;
    }
}
