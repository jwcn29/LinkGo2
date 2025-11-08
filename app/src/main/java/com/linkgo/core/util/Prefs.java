package com.linkgo.core.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.linkgo.domain.value.VoiceMode;

public final class Prefs {
    private Prefs() {}

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static void setVoiceMode(Context ctx, VoiceMode mode) {
        prefs(ctx).edit().putString(Constants.KEY_VOICE_MODE, mode.name()).apply();
    }

    public static VoiceMode getVoiceMode(Context ctx) {
        String raw = prefs(ctx).getString(Constants.KEY_VOICE_MODE, VoiceMode.MANUAL.name());
        return VoiceMode.fromString(raw);
    }

    public static boolean isVoiceEnabled(Context ctx) {
        return getVoiceMode(ctx) == VoiceMode.VOICE;
    }
}
