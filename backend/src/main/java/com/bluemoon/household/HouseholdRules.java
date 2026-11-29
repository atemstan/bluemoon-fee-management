package com.bluemoon.household;

import java.util.Set;

/**
 * Shared codes for the residents module. Values match the seed data and
 * docs/HUONG_DAN_NHOM.md so other modules can rely on the same strings.
 */
public final class HouseholdRules {

    public static final Set<String> APARTMENT_TYPES = Set.of("RESIDENTIAL", "KIOT");
    public static final Set<String> RESIDENCY_STATUSES = Set.of("THUONG_TRU", "TAM_TRU", "TAM_VANG");
    /** Status changes recorded from the "tạm trú / tạm vắng" form. */
    public static final Set<String> EVENT_TYPES = Set.of("TAM_TRU", "TAM_VANG", "KET_THUC_TAM");

    private HouseholdRules() {}

    public static String clean(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    public static String upperCode(String value) {
        String cleaned = clean(value);
        return cleaned == null ? null : cleaned.toUpperCase();
    }
}
