package com.researchersajid.sydra.language;

import com.intellij.lexer.LexerBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
public final class SydraLexer extends LexerBase {
    static final Set<String> KEYWORDS = Set.of("if","else","elif","while","do","for","in","of","return","break","continue","async","await","defer","pass","try","catch","except","finally","throw","raise","switch","case","default","assert","class","extends","implements","import","from","as","new","function","def","fn","lambda","enum","static","get","set","super","global","del","abstract","interface","typedef","export","nonlocal","is","var","let","const","final","late","and","or","not","this","true","false","null","undefined","True","False","None","spawn","match","sealed","data","with","yield","void");
    static final Set<String> TYPES = Set.of("int","double","float","num","string","String","bool","list","List","map","Map","dynamic","DataFrame","Series","NDArray","GroupBy","Result","Option","Channel","Task","Ok","Err","Some","None_");
    private CharSequence buffer=""; private int start,end,tokenStart,tokenEnd; private IElementType type;
    @Override public void start(@NotNull CharSequence b,int s,int e,int state){buffer=b;start=s;end=e;tokenStart=s;advance();}
    @Override public int getState(){return 0;}
    @Override public IElementType getTokenType(){return type;}
    @Override public int getTokenStart(){return tokenStart;}
    @Override public int getTokenEnd(){return tokenEnd;}
    @Override public @NotNull CharSequence getBufferSequence(){return buffer;}
    @Override public int getBufferEnd(){return end;}
    @Override public void advance(){
        tokenStart=tokenEnd;
        if(tokenStart>=end){type=null;return;}
        char c=buffer.charAt(tokenStart);
        if(Character.isWhitespace(c)){int i=tokenStart+1;while(i<end&&Character.isWhitespace(buffer.charAt(i)))i++;tokenEnd=i;type=com.intellij.psi.TokenType.WHITE_SPACE;return;}
        if(c=='/'&&tokenStart+1<end&&buffer.charAt(tokenStart+1)=='/'){int i=tokenStart;while(i<end&&buffer.charAt(i)!='\n')i++;tokenEnd=i;type=SydraTokenTypes.COMMENT;return;}
        if(c=='#' ){int i=tokenStart;while(i<end&&buffer.charAt(i)!='\n')i++;tokenEnd=i;type=SydraTokenTypes.COMMENT;return;}
        if(c=='/'&&tokenStart+1<end&&buffer.charAt(tokenStart+1)=='*'){int i=tokenStart+2;while(i+1<end&&!(buffer.charAt(i)=='*'&&buffer.charAt(i+1)=='/'))i++;tokenEnd=Math.min(end,i+2);type=SydraTokenTypes.COMMENT;return;}
        if(c=='"'||c=='\''||c=='`'){int i=tokenStart+1;while(i<end){char d=buffer.charAt(i);if(d=='\\'){i+=2;continue;}if(d==c){i++;break;}if(d=='\n'&&c!='`')break;i++;}tokenEnd=Math.min(end,i);type=SydraTokenTypes.STRING;return;}
        if(Character.isDigit(c)){int i=tokenStart;while(i<end&&(Character.isLetterOrDigit(buffer.charAt(i))||buffer.charAt(i)=='_'||buffer.charAt(i)=='.')){if(buffer.charAt(i)=='.'&&i+1<end&&buffer.charAt(i+1)=='.')break;i++;}tokenEnd=i;type=SydraTokenTypes.NUMBER;return;}
        if(Character.isLetter(c)||c=='_'||c=='$'){int i=tokenStart+1;while(i<end&&(Character.isLetterOrDigit(buffer.charAt(i))||buffer.charAt(i)=='_'))i++;String word=buffer.subSequence(tokenStart,i).toString();tokenEnd=i;
            if(KEYWORDS.contains(word))type=SydraTokenTypes.KEYWORD;
            else if(TYPES.contains(word)||Character.isUpperCase(word.charAt(0)))type=SydraTokenTypes.TYPE;
            else {int j=i;while(j<end&&buffer.charAt(j)==' ')j++;type=(j<end&&buffer.charAt(j)=='(')?SydraTokenTypes.FUNCTION:SydraTokenTypes.IDENTIFIER;}
            return;}
        if("(){}[]".indexOf(c)>=0){tokenEnd=tokenStart+1;type=SydraTokenTypes.BRACE;return;}
        int i=tokenStart+1;while(i<end&&"+-*/%<>=!&|?:.".indexOf(buffer.charAt(i))>=0)i++;tokenEnd=i;type=SydraTokenTypes.OPERATOR;
    }
}
