package com.researchersajid.sydra.care;

import com.intellij.notification.NotificationGroupManager;
import com.intellij.notification.NotificationType;
import com.intellij.openapi.Disposable;
import com.intellij.openapi.application.ApplicationManager;
import java.awt.Toolkit;
import java.util.concurrent.*;
public final class SydraCareService implements Disposable {
    private final ScheduledExecutorService exec=Executors.newSingleThreadScheduledExecutor(r->{Thread t=new Thread(r,"SydraCare");t.setDaemon(true);return t;});
    private volatile boolean paused=false;
    private volatile long eyeNext,waterNext,focusNext;
    public SydraCareService(){ resetAll(); exec.scheduleAtFixedRate(this::tick,5,5,TimeUnit.SECONDS); }
    public static SydraCareService getInstance(){return ApplicationManager.getApplication().getService(SydraCareService.class);}
    private long after(int minutes){return System.currentTimeMillis()+Math.max(1,minutes)*60_000L;}
    public synchronized void resetAll(){SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        eyeNext=after(s.eyeMinutes);waterNext=after(s.waterMinutes);focusNext=after(s.focusMinutes);}
    public void pauseAll(){paused=true;}
    public void resumeAll(){paused=false;resetAll();}
    public boolean isPaused(){return paused;}
    private void tick(){
        if(paused)return;
        SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        long now=System.currentTimeMillis();
        if(s.eyeEnabled&&now>=eyeNext){eyeNext=after(s.eyeMinutes);remind("Eye rest","Look 20 feet away for 20 seconds (20-20-20).","It's time for eye care");}
        if(s.waterEnabled&&now>=waterNext){waterNext=after(s.waterMinutes);remind("Drink water","Time to drink some water.","It's time to drink water");}
        if(s.focusEnabled&&now>=focusNext){focusNext=after(s.focusMinutes);remind("Focus session done","Your focus session is complete. Take a short break.","Focus session complete");}
    }
    public void remind(String title,String body,String spoken){
        SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        ApplicationManager.getApplication().invokeLater(()->
            NotificationGroupManager.getInstance().getNotificationGroup("Sydra Care")
                .createNotification(title,body,NotificationType.INFORMATION).notify(null));
        if(s.soundEnabled)testSound();
        if(s.voiceEnabled)speak(spoken);
    }
    public void testSound(){try{Toolkit.getDefaultToolkit().beep();}catch(Exception ignored){}}
    public void speak(String text){
        try{
            String os=System.getProperty("os.name","").toLowerCase();
            ProcessBuilder pb;
            if(os.contains("win"))pb=new ProcessBuilder("powershell","-NoProfile","-Command","Add-Type -AssemblyName System.Speech; (New-Object System.Speech.Synthesis.SpeechSynthesizer).Speak('"+text.replace("'","")+"')");
            else if(os.contains("mac"))pb=new ProcessBuilder("say",text);
            else pb=new ProcessBuilder("espeak",text);
            pb.redirectErrorStream(true).start();
        }catch(Exception ignored){/* no speech engine: stay silent */}
    }
    public String statusText(){
        if(paused)return "Sydra Care: paused";
        SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        long now=System.currentTimeMillis(); long best=Long.MAX_VALUE; String name="";
        if(s.eyeEnabled&&eyeNext<best){best=eyeNext;name="Eye";}
        if(s.waterEnabled&&waterNext<best){best=waterNext;name="Water";}
        if(s.focusEnabled&&focusNext<best){best=focusNext;name="Focus";}
        if(best==Long.MAX_VALUE)return "Sydra Care: off";
        long mins=Math.max(0,(best-now+59_999)/60_000);
        return "Sydra Care: "+name+" in "+mins+"m";
    }
    public long[] remainingMinutes(){long now=System.currentTimeMillis();
        return new long[]{Math.max(0,(eyeNext-now+59_999)/60_000),Math.max(0,(waterNext-now+59_999)/60_000),Math.max(0,(focusNext-now+59_999)/60_000)};}
    @Override public void dispose(){exec.shutdownNow();}
}
