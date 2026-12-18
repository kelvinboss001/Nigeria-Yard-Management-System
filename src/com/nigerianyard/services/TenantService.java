package com.nigerianyard.services;

import com.nigerianyard.data.models.Tenant;
import com.nigerianyard.data.repositories.TenantRepository;

import java.util.List;

public class TenantService {

    private TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant registerTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public Tenant findTenantById(String tenantId) {
        return tenantRepository.findById(tenantId);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public void deleteTenant(String tenantId) {
        tenantRepository.delete(tenantId);
    }

    public void deleteTenant(Tenant tenant) {
        tenantRepository.delete(tenant);
    }

    public long countTenants() {
        return tenantRepository.count();
    }

    public void deleteAllTenants() {
        tenantRepository.deleteAll();
    }
}