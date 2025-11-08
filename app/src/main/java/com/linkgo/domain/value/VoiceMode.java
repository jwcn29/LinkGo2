package com.linkgo.domain.value;

public enum VoiceMode {
    MANUAL,
    VOICE;

    public static VoiceMode fromString(String raw) {
        if (raw == null) return MANUAL;
        try {
            return VoiceMode.valueOf(raw);
        } catch (IllegalArgumentException ex) {
            return MANUAL;
        }
    }
}
