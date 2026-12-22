package com.bidsphere.model;

public class AdminDashboard {

    private int totalUsers;
    private int activeUsers;
    private int blockedUsers;

    private int totalAuctions;
    private int activeAuctions;
    private int pendingAuctions;
    private int endedAuctions;
    private int cancelledAuctions;

    private int totalBids;
    private int totalCategories;

    public int getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(int totalUsers) {
        this.totalUsers = totalUsers;
    }

    public int getActiveUsers() {
        return activeUsers;
    }

    public void setActiveUsers(int activeUsers) {
        this.activeUsers = activeUsers;
    }

    public int getBlockedUsers() {
        return blockedUsers;
    }

    public void setBlockedUsers(int blockedUsers) {
        this.blockedUsers = blockedUsers;
    }

    public int getTotalAuctions() {
        return totalAuctions;
    }

    public void setTotalAuctions(int totalAuctions) {
        this.totalAuctions = totalAuctions;
    }

    public int getActiveAuctions() {
        return activeAuctions;
    }

    public void setActiveAuctions(int activeAuctions) {
        this.activeAuctions = activeAuctions;
    }

    public int getPendingAuctions() {
        return pendingAuctions;
    }

    public void setPendingAuctions(int pendingAuctions) {
        this.pendingAuctions = pendingAuctions;
    }

    public int getEndedAuctions() {
        return endedAuctions;
    }

    public void setEndedAuctions(int endedAuctions) {
        this.endedAuctions = endedAuctions;
    }

    public int getCancelledAuctions() {
        return cancelledAuctions;
    }

    public void setCancelledAuctions(int cancelledAuctions) {
        this.cancelledAuctions = cancelledAuctions;
    }

    public int getTotalBids() {
        return totalBids;
    }

    public void setTotalBids(int totalBids) {
        this.totalBids = totalBids;
    }

    public int getTotalCategories() {
        return totalCategories;
    }

    public void setTotalCategories(int totalCategories) {
        this.totalCategories = totalCategories;
    }
}