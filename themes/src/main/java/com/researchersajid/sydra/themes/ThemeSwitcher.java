package com.researchersajid.sydra.themes;

import com.intellij.ide.ui.LafManager;
import com.intellij.ide.ui.laf.UIThemeLookAndFeelInfo;
import java.util.*;
final class ThemeSwitcher {
    static List<UIThemeLookAndFeelInfo> sydraThemes(){
        List<UIThemeLookAndFeelInfo> out=new ArrayList<>();
        java.util.Iterator<UIThemeLookAndFeelInfo> it=LafManager.getInstance().getInstalledThemes().iterator();
        while(it.hasNext()){UIThemeLookAndFeelInfo info=it.next();
            if(info.getName()!=null&&info.getName().startsWith("Sydra "))out.add(info);}
        out.sort(Comparator.comparing(UIThemeLookAndFeelInfo::getName));
        return out;
    }
    static void step(int dir){
        List<UIThemeLookAndFeelInfo> themes=sydraThemes(); if(themes.isEmpty())return;
        UIThemeLookAndFeelInfo current=LafManager.getInstance().getCurrentUIThemeLookAndFeel();
        int idx=0; for(int i=0;i<themes.size();i++)if(themes.get(i).getId().equals(current.getId()))idx=i;
        LafManager.getInstance().setCurrentLookAndFeel(themes.get(Math.floorMod(idx+dir,themes.size())),true);
    }
    static void toggleDarkLight(){
        List<UIThemeLookAndFeelInfo> themes=sydraThemes(); if(themes.isEmpty())return;
        boolean dark=LafManager.getInstance().getCurrentUIThemeLookAndFeel().isDark();
        for(UIThemeLookAndFeelInfo t:themes)if(t.isDark()!=dark){LafManager.getInstance().setCurrentLookAndFeel(t,true);return;}
    }
}
