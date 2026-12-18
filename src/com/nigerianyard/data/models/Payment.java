package com.nigerianyard.data.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {

    private String id;
    private String tenantid;
    private String contributionid;
    private BigDecimal amount;
    private LocalDateTime date = LocalDateTime.now();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTenantid() {
        return tenantid;
    }

    public void setTenantid(String tenantid) {
        this.tenantid = tenantid;
    }

    public String getContributionid() {
        return contributionid;
    }

    public void setContributionid(String contributionid) {
        this.contributionid = contributionid;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}