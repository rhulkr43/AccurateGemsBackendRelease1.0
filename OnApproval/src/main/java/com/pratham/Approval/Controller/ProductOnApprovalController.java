package com.pratham.Approval.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pratham.Approval.Entity.ProductOnApproval;
import com.pratham.Approval.Entity.UpdateBulk;
import com.pratham.Approval.Service.ProductOnApprovalService;

import java.util.List;

@RestController
@RequestMapping("/api/approvals")
public class ProductOnApprovalController {

    @Autowired
    private ProductOnApprovalService service;

    @GetMapping
    public ApiResponse getAllApprovals() {
        return service.getAllApprovals();
    }

    @GetMapping("/ByUserId/{userId}/{status}")
    public ApiResponse getAllApprovalsListFromUser(@PathVariable("userId") long userId,@PathVariable("status") String status) {
        return service.getAllApprovalsByUserId(userId,status);
    }
    @GetMapping("/OwnerId/{userId}/{status}")
    public ApiResponse getAllApprovalsListFromOwnerId(@PathVariable("userId") long userId,@PathVariable("status") String  status) {
        return service.getAllApprovalsByOwnerId(userId,status);
    }
    
    @GetMapping("/groupbydetails/{userId}/{productUserId}")
    public ApiResponse getAllApprovalsListFromOwnerId(@PathVariable("userId") long userId,@PathVariable("productUserId") long productUserId) {
        return service.getAllApprovalsByUserIdDetails(userId, productUserId);
    }
    @GetMapping("/groupbydetailsMemoIdforUser")
    public ApiResponse getAllApprovalsListFromOwnerId() {
        return service.getProductByUserApprovalMemoId();
    }
    @GetMapping("/MemoIdforUser/{approval_memo_id}")
    public ApiResponse getProductByApprovalMemoId(@PathVariable("approval_memo_id") Long approval_memo_id) {
        return service.getProductByApprovalMemoId(approval_memo_id);
    }
    
    @GetMapping("/{id}")
    public ApiResponse getApprovalById(@PathVariable Long id) {
        return service.getApprovalById(id);
    }

    @PostMapping
    public ProductOnApproval createApproval(@RequestBody ProductOnApproval approval) {
        return service.createApproval(approval);
    }

    @PostMapping("/ApprovedOrReject")
    public ApiResponse updateApproval(@RequestBody UpdateBulk bulkupdate) {
       return service.ApprovedOrReject(bulkupdate);
    }
    @PostMapping("/ReturnProduct/{id}")
    public ApiResponse ReturnProduct(@PathVariable("id") Long id) {
       return service.ReturnByTheUser(id);
    }
    @PostMapping("/ReturnProductByAdmin/{id}")
    public ApiResponse ReturnProductByAdmin(@PathVariable("id") Long id) {
       return service.ReturnByAccept(id);
    }
    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteApproval(@PathVariable("id") Long id) {
       
        return  service.deleteApproval(id);
    }
}
