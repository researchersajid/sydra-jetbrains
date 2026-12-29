package com.researchersajid.sydra.language;

import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
public final class SydraSyntaxHighlighter extends SyntaxHighlighterBase {
    private static TextAttributesKey k(String n,TextAttributesKey f){return TextAttributesKey.createTextAttributesKey(n,f);}
    public static final TextAttributesKey KEYWORD=k("SYDRA_KEYWORD",DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey STRING=k("SYDRA_STRING",DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey NUMBER=k("SYDRA_NUMBER",DefaultLanguageHighlighterColors.NUMBER);
    public static final TextAttributesKey COMMENT=k("SYDRA_COMMENT",DefaultLanguageHighlighterColors.LINE_COMMENT);
    public static final TextAttributesKey FUNCTION=k("SYDRA_FUNCTION",DefaultLanguageHighlighterColors.FUNCTION_CALL);
    public static final TextAttributesKey TYPE=k("SYDRA_TYPE",DefaultLanguageHighlighterColors.CLASS_NAME);
    public static final TextAttributesKey OPERATOR=k("SYDRA_OPERATOR",DefaultLanguageHighlighterColors.OPERATION_SIGN);
    @Override public @NotNull Lexer getHighlightingLexer(){return new SydraLexer();}
    @Override public TextAttributesKey @NotNull [] getTokenHighlights(IElementType t){
        if(t==SydraTokenTypes.KEYWORD)return pack(KEYWORD);
        if(t==SydraTokenTypes.STRING)return pack(STRING);
        if(t==SydraTokenTypes.NUMBER)return pack(NUMBER);
        if(t==SydraTokenTypes.COMMENT)return pack(COMMENT);
        if(t==SydraTokenTypes.FUNCTION)return pack(FUNCTION);
        if(t==SydraTokenTypes.TYPE)return pack(TYPE);
        if(t==SydraTokenTypes.OPERATOR)return pack(OPERATOR);
        return TextAttributesKey.EMPTY_ARRAY;
    }
}
