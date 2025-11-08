package com.linkgo.presentation.voice;
import com.linkgo.domain.voice.VoiceCommand;
public class CommandParser {
    public VoiceCommand parse(String input){
        String s = input==null? "": input.toLowerCase();
        if(s.contains("pedir") && s.contains("viaje")) return VoiceCommand.REQUEST_RIDE;
        if(s.contains("cancelar")) return VoiceCommand.CANCEL_RIDE;
        if(s.contains("perfil")) return VoiceCommand.OPEN_PROFILE;
        if(s.contains("aceptar") && s.contains("viaje")) return VoiceCommand.ACCEPT_RIDE;
        if(s.contains("modo") && s.contains("voz")) return VoiceCommand.SWITCH_TO_VOICE;
        if(s.contains("modo") && s.contains("manual")) return VoiceCommand.SWITCH_TO_MANUAL;
        return VoiceCommand.UNKNOWN; } }
