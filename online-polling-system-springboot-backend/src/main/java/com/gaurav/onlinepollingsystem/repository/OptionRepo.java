package com.gaurav.onlinepollingsystem.repository;

import com.gaurav.onlinepollingsystem.model.PollOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptionRepo extends JpaRepository<PollOption, Long> {
}
