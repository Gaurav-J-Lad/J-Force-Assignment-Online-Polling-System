package com.gaurav.onlinepollingsystem.service;


import com.gaurav.onlinepollingsystem.model.PollTable;

import java.util.List;

public interface PollService {

    public PollTable createPoll(PollTable poll);

    public List<PollTable> getAllPolls();

    public PollTable pollOutput(long pollId,int optionNo);
}
