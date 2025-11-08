package com.linkgo.presentation.voice;
public interface VoiceController {
    void init(); void startListening(); void stopListening(); void speak(String text);
    interface Listener { void onCommandText(String text); } void setListener(Listener l); }
