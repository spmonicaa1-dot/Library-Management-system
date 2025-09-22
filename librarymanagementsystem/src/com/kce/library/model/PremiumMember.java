package com.kce.library.model;



public class PremiumMember extends Member {
    public PremiumMember(int memberId, String name) {
        super(memberId, name);
        this.borrowLimit = 5;
        this.borrowDays = 14;
    }
}

