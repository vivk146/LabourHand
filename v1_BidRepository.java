package com.labourhand.repository;

import com.labourhand.entity.Bid;
import com.labourhand.entity.Project;
import com.labourhand.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {

    List<Bid> findByProject(Project project);

    List<Bid> findByWorker(User worker);

    List<Bid> findByProjectAndWorker(Project project, User worker);

    List<Bid> findByStatus(Bid.BidStatus status);

    List<Bid> findByProjectOrderByBidAmountAsc(Project project);

}