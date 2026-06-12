package com.gaurav.onlinepollingsystem.repository;

import com.gaurav.onlinepollingsystem.model.PollTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollRepo extends JpaRepository<PollTable,Long> {
}
