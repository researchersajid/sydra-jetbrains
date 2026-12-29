package com.researchersajid.sydra.care;

import javax.swing.*;
import java.awt.*;
public final class SydraCarePanel extends JPanel {
    private final JLabel status=new JLabel();
    private final JCheckBox eyeOn=new JCheckBox("Eye rest"),waterOn=new JCheckBox("Water"),focusOn=new JCheckBox("Focus");
    private final JSpinner eyeMin=new JSpinner(new SpinnerNumberModel(20,1,720,1));
    private final JSpinner waterMin=new JSpinner(new SpinnerNumberModel(45,1,720,1));
    private final JSpinner focusMin=new JSpinner(new SpinnerNumberModel(25,1,720,1));
    private final JCheckBox soundOn=new JCheckBox("Sound"),voiceOn=new JCheckBox("Voice reminder");
    public SydraCarePanel(){
        super(new BorderLayout(8,8));
        load();
        JPanel rows=new JPanel(new GridLayout(0,3,8,8));
        rows.add(eyeOn);rows.add(new JLabel("every (minutes)"));rows.add(eyeMin);
        rows.add(waterOn);rows.add(new JLabel("every (minutes)"));rows.add(waterMin);
        rows.add(focusOn);rows.add(new JLabel("every (minutes)"));rows.add(focusMin);
        rows.add(soundOn);rows.add(voiceOn);rows.add(new JLabel());
        JButton apply=new JButton("Apply & reset timers");
        apply.addActionListener(e->{save();SydraCareService.getInstance().resetAll();refresh();});
        JButton pause=new JButton("Pause all");pause.addActionListener(e->{SydraCareService.getInstance().pauseAll();refresh();});
        JButton resume=new JButton("Resume");resume.addActionListener(e->{SydraCareService.getInstance().resumeAll();refresh();});
        JButton test=new JButton("Test sound");test.addActionListener(e->SydraCareService.getInstance().testSound());
        JPanel buttons=new JPanel(new FlowLayout(FlowLayout.LEFT));buttons.add(apply);buttons.add(pause);buttons.add(resume);buttons.add(test);
        add(status,BorderLayout.NORTH);add(rows,BorderLayout.CENTER);add(buttons,BorderLayout.SOUTH);
        new Timer(5000,e->refresh()).start();refresh();
    }
    private void load(){SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        eyeOn.setSelected(s.eyeEnabled);waterOn.setSelected(s.waterEnabled);focusOn.setSelected(s.focusEnabled);
        eyeMin.setValue(s.eyeMinutes);waterMin.setValue(s.waterMinutes);focusMin.setValue(s.focusMinutes);
        soundOn.setSelected(s.soundEnabled);voiceOn.setSelected(s.voiceEnabled);}
    private void save(){SydraCareSettings.State s=SydraCareSettings.getInstance().getState();
        s.eyeEnabled=eyeOn.isSelected();s.waterEnabled=waterOn.isSelected();s.focusEnabled=focusOn.isSelected();
        s.eyeMinutes=(Integer)eyeMin.getValue();s.waterMinutes=(Integer)waterMin.getValue();s.focusMinutes=(Integer)focusMin.getValue();
        s.soundEnabled=soundOn.isSelected();s.voiceEnabled=voiceOn.isSelected();}
    private void refresh(){long[] r=SydraCareService.getInstance().remainingMinutes();
        status.setText("<html><b>Sydra Care</b> — "+SydraCareService.getInstance().statusText()
            +"<br/>Eye in "+r[0]+"m · Water in "+r[1]+"m · Focus in "+r[2]+"m</html>");}
}
