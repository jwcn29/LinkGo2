package com.linkgo.presentation.voice;
import android.app.Service; import android.content.Intent; import android.os.IBinder;
public class VoiceService extends Service { @Override public IBinder onBind(Intent intent){ return null; } }
