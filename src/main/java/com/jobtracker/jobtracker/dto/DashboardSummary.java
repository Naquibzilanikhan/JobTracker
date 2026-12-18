
package com.jobtracker.jobtracker.dto;

public class DashboardSummary {

    private long totalApplications;
    private long applied;
    private long interview;
    private long selected;
    private long rejected;

    public DashboardSummary(long totalApplications, long applied,
            long interview, long selected, long rejected) {

        this.totalApplications = totalApplications;
        this.applied = applied;
        this.interview = interview;
        this.selected = selected;
        this.rejected = rejected;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public long getApplied() {
        return applied;
    }

    public long getInterview() {
        return interview;
    }

    public long getSelected() {
        return selected;
    }

    public long getRejected() {
        return rejected;
    }
}
