package com.researchersajid.sydra.language;

import com.intellij.lang.Language;
public final class SydraLanguage extends Language {
    public static final SydraLanguage INSTANCE = new SydraLanguage();
    private SydraLanguage(){ super("Sydra"); }
}
