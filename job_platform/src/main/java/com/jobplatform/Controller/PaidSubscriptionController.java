package com.jobplatform.Controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.PaidSubscriptionDTO;
import com.jobplatform.Service.PaidSubscriptionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/paid-subscriptions")
@RequiredArgsConstructor
public class PaidSubscriptionController {

    private final PaidSubscriptionService paidSubscriptionService;

    // ---------------- CREATE SUBSCRIPTION ----------------
    @PostMapping("/create-simple")
    public PaidSubscriptionDTO createSubscriptionSimple(
            @RequestParam Long planId,
            @RequestParam Long userId,
            @RequestParam String userType,
            @RequestParam Double amount) {
        return paidSubscriptionService.createSubscriptionSimple(planId, userId, userType, amount);
    }

    // ---------------- GET SUBSCRIPTIONS BY PAYMENT STATUS ----------------
    @GetMapping("/status")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByStatus(@RequestParam String status) {
        List<PaidSubscriptionDTO> list = paidSubscriptionService.getSubscriptionsByPaymentStatus(status);
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    // ---------------- GET SUBSCRIPTIONS BY EMPLOYEE ID ----------------
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByEmployeeId(@PathVariable Long employeeId) {
        List<PaidSubscriptionDTO> list = paidSubscriptionService.getSubByEmployeeId(employeeId);
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    // ---------------- GET SUBSCRIPTIONS BY RECRUITER ID ----------------
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByRecruiterId(@PathVariable Long recruiterId) {
        List<PaidSubscriptionDTO> list = paidSubscriptionService.getSubByRecruiterId(recruiterId);
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    // ---------------- DOWNLOAD INVOICE ----------------
    @GetMapping("/{id}/invoice")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long id) {
        ByteArrayInputStream bis = paidSubscriptionService.generateInvoice(id);
        try {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=invoice_" + id + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(bis.readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException("Error generating invoice PDF");
        }
    }
}
