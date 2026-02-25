package com.labourhand.service;

import com.labourhand.dto.BidDTO;
import com.labourhand.entity.Bid;
import com.labourhand.entity.Project;
import com.labourhand.entity.User;
import com.labourhand.exception.ResourceNotFoundException;
import com.labourhand.exception.UnauthorizedException;
import com.labourhand.exception.ValidationException;
import com.labourhand.repository.BidRepository;
import com.labourhand.repository.ProjectRepository;
import com.labourhand.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BidService {

    private final BidRepository bidRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public Bid submitBid(BidDTO bidDTO, Long workerId) {
        User worker = userRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));

        if (!worker.getRole().equals(User.UserRole.WORKER)) {
            throw new UnauthorizedException("Only workers can submit bids");
        }

        Project project = projectRepository.findById(bidDTO.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getStatus().equals(Project.ProjectStatus.OPEN)) {
            throw new ValidationException("Project is not open for bidding");
        }

        // Check if worker has already bid on this project
        List<Bid> existingBids = bidRepository.findByProjectAndWorker(project, worker);
        if (!existingBids.isEmpty()) {
            throw new ValidationException("You have already submitted a bid for this project");
        }

        Bid bid = new Bid();
        bid.setProject(project);
        bid.setWorker(worker);
        bid.setBidAmount(bidDTO.getBidAmount());
        bid.setTimeline(bidDTO.getTimeline());
        bid.setProposal(bidDTO.getProposal());
        bid.setStatus(Bid.BidStatus.PENDING);

        return bidRepository.save(bid);
    }

    public Bid getBidById(Long bidId) {
        return bidRepository.findById(bidId)
                .orElseThrow(() -> new ResourceNotFoundException("Bid not found with id: " + bidId));
    }

    public List<Bid> getBidsByProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        return bidRepository.findByProjectOrderByBidAmountAsc(project);
    }

    public List<Bid> getBidsByWorker(Long workerId) {
        User worker = userRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException("Worker not found"));
        return bidRepository.findByWorker(worker);
    }

    public void acceptBid(Long bidId, Long ownerId) {
        Bid bid = getBidById(bidId);
        Project project = bid.getProject();

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only accept bids for your own projects");
        }

        bid.setStatus(Bid.BidStatus.ACCEPTED);
        bidRepository.save(bid);
    }

    public void rejectBid(Long bidId, Long ownerId) {
        Bid bid = getBidById(bidId);
        Project project = bid.getProject();

        if (!project.getOwner().getId().equals(ownerId)) {
            throw new UnauthorizedException("You can only reject bids for your own projects");
        }

        bid.setStatus(Bid.BidStatus.REJECTED);
        bidRepository.save(bid);
    }

    public void completeBid(Long bidId, Long workerId) {
        Bid bid = getBidById(bidId);

        if (!bid.getWorker().getId().equals(workerId)) {
            throw new UnauthorizedException("You can only complete your own bids");
        }

        bid.setStatus(Bid.BidStatus.COMPLETED);
        bidRepository.save(bid);
    }

}