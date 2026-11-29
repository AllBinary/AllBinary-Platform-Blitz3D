; jpackage org.allbinary.logic.visual.dhtml.html.name
; jclass HtmlNameMathData extends Object
; jfield HtmlNameMathData EQUALS PLUS MINUS DIVIDE MULTIPLY
Global HtmlNameMathData__sinit% = 0
Global HtmlNameMathData__sv_instance% = 0
Function HtmlNameMathData__sget_instance%()
    HtmlNameMathData__clinit()
    Return HtmlNameMathData__sv_instance
    Return 0
End Function
Function HtmlNameMathData__sset_instance%(v%)
    HtmlNameMathData__clinit()
    HtmlNameMathData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlNameMathData__clinit%()
    If (HtmlNameMathData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__sinit = 1
    Object__clinit()
    HtmlNameMathData__sv_instance = HtmlNameMathData__new_0()
    Return 0
    Return 0
End Function
Function HtmlNameMathData__initFields%(this%)
    HtmlNameMathData__uset_EQUALS(this, jr_str(jls_c77aba0f39ec23e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__uset_PLUS(this, jr_str(jls_a164cc59c18b4736))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__uset_MINUS(this, jr_str(jls_06ed1b4add8b460d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__uset_DIVIDE(this, jr_str(jls_6a13df1d3e60ec0b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__uset_MULTIPLY(this, jr_str(jls_ff92bba588293beb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlNameMathData__s_getInstance_0%()
    HtmlNameMathData__clinit()
    Return HtmlNameMathData__sget_instance()
    Return 0
    Return 0
End Function
Function HtmlNameMathData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlNameMathData__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlNameMathData__new_0%()
    Local this%
    HtmlNameMathData__clinit()
    this = jnew(jcid_HtmlNameMathData, jsize_HtmlNameMathData)
    HtmlNameMathData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_06ed1b4add8b460d "_MINUS_"
; jstr jls_6a13df1d3e60ec0b "_DIVIDE_"
; jstr jls_a164cc59c18b4736 "_PLUS_"
; jstr jls_c77aba0f39ec23e0 "_EQUALS_"
; jstr jls_ff92bba588293beb "_MULTIPLY_"

