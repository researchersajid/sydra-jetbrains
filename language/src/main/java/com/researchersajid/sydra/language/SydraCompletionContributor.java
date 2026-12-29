package com.researchersajid.sydra.language;

import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;
import java.util.List;
public final class SydraCompletionContributor extends CompletionContributor {
    static final List<String> WORDS=List.of("print","len","range","append","class","fn","function","def","if","else","elif","for","while","return","import","from","var","let","const","async","await","try","catch","finally","match","enum","interface","extends","new","this","true","false","null","Ok","Err","Some","spawn","defer","readFile","writeFile","server","DataFrame","NDArray");
    public SydraCompletionContributor(){
        extend(CompletionType.BASIC,PlatformPatterns.psiElement(),new CompletionProvider<>() {
            @Override protected void addCompletions(@NotNull CompletionParameters p,@NotNull ProcessingContext c,@NotNull CompletionResultSet r){
                for(String word:WORDS)r.addElement(LookupElementBuilder.create(word).withTypeText("Sydra"));
            }
        });
    }
}
