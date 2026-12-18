package com.nigerianyard.data.repositories;

import com.nigerianyard.data.models.Contribution;

import java.util.ArrayList;
import java.util.List;

public class ContributionRepository {

    private List<Contribution> contributions = new ArrayList<>();

    public Contribution save(Contribution contribution) {
        contributions.add(contribution);
        return contribution;
    }

    public void delete(String contributionId) {
        for (int index = 0; index < contributions.size(); index++) {
            if (contributions.get(index).getId().equals(contributionId)) {
                contributions.remove(index);
                break;
            }
        }
    }

    public void delete(Contribution contribution) {
        contributions.remove(contribution);
    }

    public long count() {
        return contributions.size();
    }

    public Contribution findById(String contributionId) {
        for (Contribution contribution : contributions) {
            if (contribution.getId().equals(contributionId)) {
                return contribution;
            }
        }
        return null;
    }

    public List<Contribution> findAll() {
        return contributions;
    }

    public void deleteAll() {
        contributions.clear();
    }
}