package com.shutterwave.service;

import com.shutterwave.model.AuditLog;
import com.shutterwave.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuditLogService {
    @Autowired
    private AuditLogRepository auditLogRepository;

    public AuditLog logAction(String action, String user) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setUser(user);
        return auditLogRepository.save(log);
    }
}