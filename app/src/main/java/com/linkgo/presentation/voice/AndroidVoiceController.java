package com.linkgo.presentation.voice;
public class AndroidVoiceController implements VoiceController {
    private Listener listener;
    @Override public void init(){} @Override public void startListening(){} @Override public void stopListening(){}
    @Override public void speak(String text){} @Override public void setListener(Listener l){ this.listener=l; } }
