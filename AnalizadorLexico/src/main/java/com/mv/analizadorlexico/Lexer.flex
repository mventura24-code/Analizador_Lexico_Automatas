package com.mv.analizadorlexico;
import java_cup.runtime.Symbol;
%%

%class Lexer
%unicode
%public
%cup
%line
%column

%{
    // Podés agregar aquí variables auxiliares si las necesitás
%}

%%

/* === ETIQUETAS XML COMO PALABRAS CLAVE === */
"<funcion>"         { return new Symbol(sym.FUNCION yyline + 1); }
"</funcion>"        { return new Symbol(sym.FIN_FUNCION yyline + 1); }

"<parametros>"      { return new Symbol(sym.PARAMETROS yyline + 1); }
"</parametros>"     { return new Symbol(sym.FIN_PARAMETROS yyline + 1); }

"<codigo>"          { return new Symbol(sym.CODIGO yyline + 1); }
"</codigo>"         { return new Symbol(sym.FIN_CODIGO yyline + 1); }

"<if>"              { return new Symbol(sym.IF yyline + 1); }
"</if>"             { return new Symbol(sym.FIN_IF yyline + 1); }

"<do>"              { return new Symbol(sym.DO yyline + 1); }
"</do>"             { return new Symbol(sym.FIN_DO yyline + 1); }

"<condicion>"       { return new Symbol(sym.CONDICION yyline + 1); }
"</condicion>"      { return new Symbol(sym.FIN_CONDICION yyline + 1); }

/* === OPERADORES Y SÍMBOLOS === */
"="                 { return new Symbol(sym.IGUAL yyline + 1); }
">"                 { return new Symbol(sym.MAYOR yyline + 1); }
"<"                 { return new Symbol(sym.MENOR yyline + 1); }
"+"                 { return new Symbol(sym.SUMA yyline + 1); }
"-"                 { return new Symbol(sym.RESTA yyline + 1); }
"*"                 { return new Symbol(sym.MULT yyline + 1); }
"/"                 { return new Symbol(sym.DIV yyline + 1); }
"("                 { return new Symbol(sym.PAR_IZQ yyline + 1); }
")"                 { return new Symbol(sym.PAR_DER yyline + 1); }
"{"                 { return new Symbol(sym.LLAVE_IZQ yyline + 1); }
"}"                 { return new Symbol(sym.LLAVE_DER yyline + 1); }
","                 { return new Symbol(sym.COMA yyline + 1); }
";"                 { return new Symbol(sym.PUNTOYCOMA yyline + 1); }

/* === PALABRAS CLAVE === */
"and"               { return new Symbol(sym.AND yyline + 1); }
"or"                { return new Symbol(sym.OR yyline + 1); }

/* === IDENTIFICADORES Y NÚMEROS === */
[a-zA-Z_][a-zA-Z0-9_]*   { return new Symbol(sym.ID, yytext()); }
[0-9]+                  { return new Symbol(sym.NUM, Integer.parseInt(yytext())); }

/* === ESPACIOS Y SALTOS DE LÍNEA === */
[ \t\r\n]+              { /* ignorar */ }

/* === CUALQUIER OTRO CARÁCTER NO RECONOCIDO === */
.                       { System.err.println("Error léxico en línea " + (yyline + 1) + ": carácter inesperado '" + yytext() + "'"); return new Symbol(sym.ERROR); }
