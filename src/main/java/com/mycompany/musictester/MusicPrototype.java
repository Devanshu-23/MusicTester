/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.musictester;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.sound.midi.*;


/**
 *
 * @author DEVANSHU
 */
public class MusicPrototype {
    JFrame frame ;
    JPanel panel;
    ArrayList<JCheckBox> checkboxList;
    Sequencer sequencer;
    Sequence seq;
    Track track;
    String[] instrumentNames = {
        "Bass Drum","Closed Hi-Hat", "Open Hi-Hat","Acoustic Snare", "Crash Cymbal", "Hand Clap", 
       "High Tom", "Hi Bongo", "Maracas", "Whistle", "Low Conga", 
       "Cowbell", "Vibraslap", "Low-mid Tom", "High Agogo", 
       "Open Hi Conga"
    };
    int[] instruments = {35,42,46,38,49,39,50,60,70,72,64,56,58,47,67,63};
    public void go(){
        frame = new JFrame("BEATBOX");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BorderLayout layout = new BorderLayout();
        JPanel background = new JPanel(layout);
        background.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        frame.getContentPane().add(background);
//        frame.setContentPane(background);
        GridLayout grid = new GridLayout(16,16);
        grid.setHgap(2);
        grid.setVgap(1);
        panel = new JPanel(grid);
        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        Box nameBox = new Box(BoxLayout.Y_AXIS);
        for(int i = 0;i<16;i++){
            nameBox.add(new Label(instrumentNames[i]));
        }
        checkboxList = new ArrayList<JCheckBox>();
        for(int i = 0;i<256;i++){
            JCheckBox c = new JCheckBox();
            panel.add(c);
            checkboxList.add(c);
        }
        Button start = new Button("Start");
        buttonBox.add(start);
        start.addActionListener(new MyStartListener());
        Button stop = new Button("Stop");
        buttonBox.add(stop);
        stop.addActionListener(new MyStopListener());
        Button tempoUp = new Button("TempoUp");
        buttonBox.add(tempoUp);
        tempoUp.addActionListener(new MyTempoUpListener());
        Button tempoDown = new Button("TempoDown");
        buttonBox.add(tempoDown);
        tempoDown.addActionListener(new MyTempoDownListener());
        background.add(BorderLayout.EAST,buttonBox);
        background.add(BorderLayout.WEST,nameBox);
        background.add(BorderLayout.CENTER,panel);
        setUpMidi();
        frame.setBounds(50,50,300,300);
        frame.pack();
        frame.setVisible(true);
    }
    public void setUpMidi(){
        try{
           sequencer = MidiSystem.getSequencer();
           sequencer.open();
           seq = new Sequence(Sequence.PPQ,4);
           track = seq.createTrack();
        }catch(Exception ex){
            
        }
    }
    public void setUpTrackAndStart(){
        seq.deleteTrack(track);
        track = seq.createTrack();
        int[] trackList=null;
        for(int i=0;i<16;i++){
            trackList = new int[16];
            int key = instruments[i];
            for(int j = 0;j<16;j++){
                if(checkboxList.get(i*16+j).isSelected()){
                    trackList[j]=key;
                }else{
                    trackList[j]=0;
                }
            }
            setTrack(trackList);
        }
        try {
            sequencer.setSequence(seq);
            sequencer.setLoopCount(sequencer.LOOP_CONTINUOUSLY);
            sequencer.start();
           sequencer.setTempoInBPM(120);
        }catch(Exception ex){
            
        }
        
        
    }
    public void setTrack(int[] trackList){
        for(int i=0;i<16;i++){
            int key =trackList[i];
            if(key!=0){
                track.add(makeEvent(144,2,key,100,i));
                track.add(makeEvent(126,2,key,100,i+1));
            }
        }
    }
    public static MidiEvent makeEvent(int mgt,int ch,int one,int two,int beat){
        MidiEvent event = null;
        try{
            ShortMessage a = new ShortMessage();
            a.setMessage(mgt,ch,one,two);
            event = new MidiEvent(a,beat);
        }catch(Exception ex){
            
        }
        return event;
    }
    public class MyStartListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent event){
            setUpTrackAndStart();
        }
    }
    public class MyStopListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent event){
            sequencer.stop();
        }
    }
    public class MyTempoUpListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent event){
            
        }
    }
    public class MyTempoDownListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent event){
            
        }
    }
}
