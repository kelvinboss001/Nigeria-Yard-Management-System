package com.nigerianyard.services;

import com.nigerianyard.data.models.Contribution;
import com.nigerianyard.data.repositories.ContributionRepository;

import java.util.List;

public class ContributionService {

    private ContributionRepository contributionRepository;

    public ContributionService(ContributionRepository contributionRepository) {
        this.contributionRepository = contributionRepository;
    }

    public Contribution addContribution(Contribution contribution) {
        return contributionRepository.save(contribution);
    }

    public Contribution findContributionById(String contributionId) {
        return contributionRepository.findById(contributionId);
    }

    public List<Contribution> getAllContributions() {
        return contributionRepository.findAll();
    }

    public void deleteContribution(String contributionId) {
        contributionRepository.delete(contributionId);
    }

    public void deleteContribution(Contribution contribution) {
        contributionRepository.delete(contribution);
    }

    public long countContributions() {
        return contributionRepository.count();
    }

    public void deleteAllContributions() {
        contributionRepository.deleteAll();
    }
}