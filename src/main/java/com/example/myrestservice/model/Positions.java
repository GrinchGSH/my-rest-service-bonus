package com.example.myrestservice.model;

/**
 * Должность сотрудника.
 */
public enum Positions {

    DEV("Developer", 10, false),
    HR("HR-specialist", 8, false),
    TL("Manager", 15, true),
    PO("Product Owner", 12, true),
    TPM("Technical Product Manager", 14, true),
    CTO("Chief Technical Officer", 20, true);

    /** Название должности. */
    private final String title;

    /** Процент годовой премии. */
    private final int bonusPercent;

    /** Признак менеджера/управленца. */
    private final boolean isManager;

    Positions(String title, int bonusPercent, boolean isManager) {
        this.title = title;
        this.bonusPercent = bonusPercent;
        this.isManager = isManager;
    }

    public String getTitle() {
        return title;
    }

    public int getBonusPercent() {
        return bonusPercent;
    }

    public boolean isManager() {
        return isManager;
    }
}
