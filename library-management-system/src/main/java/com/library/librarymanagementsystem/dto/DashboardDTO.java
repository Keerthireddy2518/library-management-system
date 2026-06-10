package com.library.librarymanagementsystem.dto;

public class DashboardDTO {

    private long totalBooks;
    private long totalMembers;
    private long issuedBooks;
    private long overdueBooks;
    private long totalFine;

    public DashboardDTO() {
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public long getTotalMembers() {
        return totalMembers;
    }

    public void setTotalMembers(long totalMembers) {
        this.totalMembers = totalMembers;
    }

    public long getIssuedBooks() {
        return issuedBooks;
    }

    public void setIssuedBooks(long issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public long getOverdueBooks() {
        return overdueBooks;
    }

    public void setOverdueBooks(long overdueBooks) {
        this.overdueBooks = overdueBooks;
    }

    public long getTotalFine() {
        return totalFine;
    }

    public void setTotalFine(long totalFine) {
        this.totalFine = totalFine;
    }
}