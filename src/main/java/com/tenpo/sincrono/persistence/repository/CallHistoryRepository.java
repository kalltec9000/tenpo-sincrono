package com.tenpo.sincrono.persistence.repository;

import com.tenpo.sincrono.persistence.entity.CallHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CallHistoryRepository extends JpaRepository<CallHistory, Integer> { }

