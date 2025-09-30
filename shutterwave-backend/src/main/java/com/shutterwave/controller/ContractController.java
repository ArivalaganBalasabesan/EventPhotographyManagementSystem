package com.shutterwave.controller;

import com.shutterwave.entity.Contract;
import com.shutterwave.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {
    @Autowired
    private ContractRepository contractRepository;

    @GetMapping
    public List<Contract> getAllContracts() {
        return contractRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contract> getContractById(@PathVariable Long id) {
        Optional<Contract> contract = contractRepository.findById(id);
        return contract.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contract createContract(@RequestBody Contract contract) {
        return contractRepository.save(contract);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contract> updateContract(@PathVariable Long id, @RequestBody Contract contractDetails) {
        Optional<Contract> contract = contractRepository.findById(id);
        if (contract.isPresent()) {
            Contract updatedContract = contract.get();
            updatedContract.setVendorId(contractDetails.getVendorId());
            updatedContract.setContractDetails(contractDetails.getContractDetails());
            updatedContract.setPurchaseOrderNumber(contractDetails.getPurchaseOrderNumber());
            updatedContract.setStatus(contractDetails.getStatus());
            return ResponseEntity.ok(contractRepository.save(updatedContract));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContract(@PathVariable Long id) {
        if (contractRepository.existsById(id)) {
            contractRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}