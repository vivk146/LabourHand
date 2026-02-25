package com.labourhand.controller;

import com.labourhand.dto.BidDTO;
import com.labourhand.entity.Bid;
import com.labourhand.service.BidService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bids")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BidController {

    private final BidService bidService;

    @PostMapping
    public ResponseEntity<Bid> submitBid(@Valid @RequestBody BidDTO bidDTO, @RequestParam Long workerId) {
        Bid bid = bidService.submitBid(bidDTO, workerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(bid);
    }

    @GetMapping("/{bidId}")
    public ResponseEntity<Bid> getBidById(@PathVariable Long bidId) {
        Bid bid = bidService.getBidById(bidId);
        return ResponseEntity.ok(bid);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Bid>> getBidsByProject(@PathVariable Long projectId) {
        List<Bid> bids = bidService.getBidsByProject(projectId);
        return ResponseEntity.ok(bids);
    }

    @GetMapping("/worker/{workerId}")
    public ResponseEntity<List<Bid>> getBidsByWorker(@PathVariable Long workerId) {
        List<Bid> bids = bidService.getBidsByWorker(workerId);
        return ResponseEntity.ok(bids);
    }

    @PutMapping("/{bidId}/accept")
    public ResponseEntity<String> acceptBid(@PathVariable Long bidId, @RequestParam Long ownerId) {
        bidService.acceptBid(bidId, ownerId);
        return ResponseEntity.ok("Bid accepted successfully");
    }

    @PutMapping("/{bidId}/reject")
    public ResponseEntity<String> rejectBid(@PathVariable Long bidId, @RequestParam Long ownerId) {
        bidService.rejectBid(bidId, ownerId);
        return ResponseEntity.ok("Bid rejected successfully");
    }

    @PutMapping("/{bidId}/complete")
    public ResponseEntity<String> completeBid(@PathVariable Long bidId, @RequestParam Long workerId) {
        bidService.completeBid(bidId, workerId);
        return ResponseEntity.ok("Bid completed successfully");
    }

}