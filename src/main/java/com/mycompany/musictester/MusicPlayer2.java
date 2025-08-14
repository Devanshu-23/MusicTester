/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.musictester;
import javax.sound.midi.*;
/**
 *
 * @author DEVANSHU
 */
public class MusicPlayer2 implements ControllerEventListener{
    public void play(){
        try{
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();
            
            int[] eventsIWant = {127};
            sequencer.addControllerEventListener(this, eventsIWant);
            
            Sequence seq= new Sequence(Sequence.PPQ,4);
            Track track = seq.createTrack();
            for(int i = 1;i<127;i++){
                track.add(makeEvent(144,1,i,100,i));
                track.add(makeEvent(176,1,127,0,i));
                track.add(makeEvent(128,1,i,100,i+2));
            }
            sequencer.setSequence(seq);
            sequencer.setTempoInBPM(220);
            sequencer.start();
            while(sequencer.isRunning()){ }
            sequencer.close();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }
    public void controlChange(ShortMessage event){
        System.out.println("la");
    }
    public static MidiEvent makeEvent(int mt,int ch,int one,int two,int tick){
        MidiEvent event = null;
        try{
            ShortMessage a = new ShortMessage();
            a.setMessage(mt,ch,one,two);
            event= new MidiEvent(a,tick);
        }catch(Exception ex){
            ex.printStackTrace();
        }
        return event;
    }
}
