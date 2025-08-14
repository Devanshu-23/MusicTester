/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.musictester;
import javax.sound.midi.*;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author DEVANSHU
 */
public class MusicPlayer3 implements ControllerEventListener{
    static JFrame f = new JFrame("Music Animation");
    static MyDrawPanel ml;
    public void setUpGui(){
        ml = new MyDrawPanel();
        f.getContentPane().add(BorderLayout.CENTER,ml);
//        f.setContentPane(ml);
        f.setBounds(30,30,700,700);
        f.setVisible(true);
    }
    public void play(){
        setUpGui();
        try{
            Sequencer sequencer = MidiSystem.getSequencer();
            sequencer.open();
            
            int[] eventsIWant = {127};
            sequencer.addControllerEventListener(ml, new int[] {127});
            
            Sequence seq= new Sequence(Sequence.PPQ,4);
            Track track = seq.createTrack();
            int r=0;
            for(int i = 0;i<60;i++){
                r=(int)(Math.random()*128);
                track.add(makeEvent(144,1,r,100,i));
                track.add(makeEvent(176,1,127,0,i));
                track.add(makeEvent(128,1,r,100,i+2));
            }
            sequencer.setSequence(seq);
            sequencer.setTempoInBPM(120);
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
    class MyDrawPanel extends JPanel implements ControllerEventListener {     
      boolean msg = false;
      public void controlChange(ShortMessage event) {
         msg = true;       
         repaint();         
      }
      public void paintComponent(Graphics g) {
       if (msg) {
            
         int r = (int) (Math.random() * 250);
         int gr = (int) (Math.random() * 250);
         int b = (int) (Math.random() * 250);
         g.setColor(new Color(r,gr,b));
         int ht = (int) ((Math.random() * 300) + 300);
         int width = (int) ((Math.random() * 300) + 300);
         int x = (int) ((Math.random() * 100) + 10);
         int y = (int) ((Math.random() * 100) + 10);
         
         g.fillRect(x,y,ht, width);
         msg = false;
       }
      }
    }
}
