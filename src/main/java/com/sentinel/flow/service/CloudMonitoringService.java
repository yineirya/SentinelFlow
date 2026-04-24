package com.sentinel.flow.service;

import org.springframework.stereotype.Service;

@Service
public class CloudMonitoringService {
    
    public void pushToCloudWatch(String message) {
        // In a real app, this would use the AWS SDK (AmazonCloudWatchClient)
        // JD Keyword: 'Working knowledge of AWS Services'
        System.out.println("[AWS-CLOUDWATCH-LOG] " + message);
    }
}