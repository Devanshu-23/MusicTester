/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.musictester;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import javax.sound.midi.*;
import java.awt.event.*;

/**
 *
 * @author DEVANSHU
 */
public class BeatBox {
    JPanel mainPanel;
    ArrayList<JCheckBox> checkboxList;
    JFrame frame;
    Sequencer sequencer;
    Sequence sequence;
    Track track;
    
    String[] instrumentNames = {
        "Bass Drum","Closed Hi-Hat", "Open Hi-Hat","Acoustic Snare", "Crash Cymbal", "Hand Clap", 
       "High Tom", "Hi Bongo", "Maracas", "Whistle", "Low Conga", 
       "Cowbell", "Vibraslap", "Low-mid Tom", "High Agogo", 
       "Open Hi Conga"
    };
    int[] instruments = {35,42,46,38,49,39,50,60,70,72,64,56,58,47,67,63};
    
    public void buildGUI(){
        frame = new JFrame("Cyber BeatBox");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        BorderLayout layout = new BorderLayout();
        JPanel background = new JPanel(layout);
        background.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        checkboxList = new ArrayList<JCheckBox>();
        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JButton start = new JButton("Start");
        
        buttonBox.add(start);
        start.addActionListener(new MyStartListener());
        JButton stop = new JButton("Stop");
        buttonBox.add(stop);
        stop.addActionListener(new MyStopListener());
        JButton tempoUp = new JButton("Tempo Up");
        buttonBox.add(tempoUp);
        tempoUp.addActionListener(new MyTempoUpListener());
        JButton tempoDown = new JButton("Tempo Down");
        buttonBox.add(tempoDown);
        tempoDown.addActionListener(new MyTempoDownListener());
        
        Box nameBox = new Box(BoxLayout.Y_AXIS);
        for(int i=0;i<16;i++){
            nameBox.add(new Label(instrumentNames[i]));
        }
        background.add(BorderLayout.WEST,nameBox);
        background.add(BorderLayout.EAST,buttonBox);
        frame.getContentPane().add(background);
        GridLayout grid = new GridLayout(16,16);
        grid.setVgap(1);
        grid.setHgap(2);
        mainPanel = new JPanel(grid);
        background.add(BorderLayout.CENTER,mainPanel);
        
        for(int i=0;i<256;i++){
            JCheckBox c = new JCheckBox();
            c.setSelected(false);
            checkboxList.add(c);
            mainPanel.add(c);
        }
        setUpMidi();
        frame.setBounds(50,50,300,300);
        frame.pack();
        frame.setVisible(true);
        
    }
    public void setUpMidi(){
        try {
            sequencer = MidiSystem.getSequencer();
            sequencer.open();
            sequence = new Sequence(Sequence.PPQ,4);
            track = sequence.createTrack();
            sequencer.setTempoInBPM(120);
        }catch(Exception ex){
            
        }
    }
    public void buildTrackAndStart(){
        int [] trackList=null;
        sequence.deleteTrack(track);
        track = sequence.createTrack();
        for (int i = 0; i < 16; i++) {
            trackList = new int[16];
 
            int key = instruments[i];   
            for (int j = 0; j < 16; j++ ) {         
              
                JCheckBox jc = checkboxList.get(16*i + j);
                if ( jc.isSelected()) {
                    trackList[j] = key;
                } else {
                    trackList[j] = 0;
                }                    
            } // close inner loop
            makeTracks(trackList);
            track.add(makeEvent(176,1,127,0,16));  
        } // close outer
        track.add(makeEvent(192,9,1,0,15));      
        try {
            sequencer.setSequence(sequence); 
            sequencer.setLoopCount(sequencer.LOOP_CONTINUOUSLY);                   
            sequencer.start();
            sequencer.setTempoInBPM(120);
        } catch(Exception e) {e.printStackTrace();}
    } 
    public void makeTracks(int[] list) {        
       
        for (int i = 0; i < 16; i++) {
            int key = list[i];
            if (key != 0) {
                track.add(makeEvent(144,9,key, 100, i));
                track.add(makeEvent(128,9,key, 100, i+1));
            }
        }
    }
        
    public  MidiEvent makeEvent(int comd, int chan, int one, int two, int tick) {
        MidiEvent event = null;
        try {
            ShortMessage a = new ShortMessage();
            a.setMessage(comd, chan, one, two);
            event = new MidiEvent(a, tick);
        } catch(Exception e) {e.printStackTrace(); }
        return event;
    }
    
    
    public class MyStartListener implements ActionListener{
        public void actionPerformed(ActionEvent event){
            buildTrackAndStart();
        }
    }
    public class MyStopListener implements ActionListener{
        public void actionPerformed(ActionEvent event){
            sequencer.stop();
        }
    }
    public class MyTempoUpListener implements ActionListener{
        public void actionPerformed(ActionEvent event){
            float tempoFactor = sequencer.getTempoFactor(); 
            sequencer.setTempoFactor((float)(tempoFactor * 1.03));
        }
    }
    public class MyTempoDownListener implements ActionListener{
        public void actionPerformed(ActionEvent event){
            float tempoFactor = sequencer.getTempoFactor(); 
            sequencer.setTempoFactor((float)(tempoFactor * 0.97));
        }
    }
}
