package com.researchersajid.sydra.care;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.components.*;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@State(name="SydraCareSettings",storages=@Storage("sydra-care.xml"))
public final class SydraCareSettings implements PersistentStateComponent<SydraCareSettings.State> {
    public static final class State{
        public boolean eyeEnabled=true; public int eyeMinutes=20;
        public boolean waterEnabled=true; public int waterMinutes=45;
        public boolean focusEnabled=true; public int focusMinutes=25;
        public boolean soundEnabled=true; public boolean voiceEnabled=true;
    }
    private State state=new State();
    public static SydraCareSettings getInstance(){return ApplicationManager.getApplication().getService(SydraCareSettings.class);}
    @Override public @Nullable State getState(){return state;}
    @Override public void loadState(@NotNull State s){state=s;}
}
