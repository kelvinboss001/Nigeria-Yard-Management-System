package com.nigerianyard.data.repositories;

import com.nigerianyard.data.models.Tenant;
import com.nigerianyard.data.models.Tenants;
import java.util.ArrayList;
import java.util.List;

public class TenantRepository implements Tenants{

    private List<Tenant> tenants = new ArrayList<>();

    @Override
    public Tenant save(Tenant tenant) {
        tenants.add(tenant);
        return tenant;
    }

    @Override
    public void delete(String tenantId) {
        for (int index = 0; index < tenants.size(); index++) {
            if (tenants.get(index).getId().equals(tenantId)) {
                tenants.remove(index);
                break;
            }
        }
    }

    @Override
    public void delete(Tenant tenant) {
        tenants.remove(tenant);
    }

    @Override
    public long count() {
        return tenants.size();
    }

    @Override
    public Tenant findById(String tenantId) {
        for (Tenant tenant : tenants) {
            if (tenant.getId().equals(tenantId)) {
                return tenant;
            }
        }
        return null;
    }

    @Override
    public List<Tenant> findAll() {
        return tenants;
    }

    @Override
    public void deleteAll() {
        tenants.clear();
    }
}