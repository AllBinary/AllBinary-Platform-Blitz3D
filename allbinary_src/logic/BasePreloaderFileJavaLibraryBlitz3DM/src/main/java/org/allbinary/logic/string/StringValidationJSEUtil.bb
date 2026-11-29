; jpackage org.allbinary.logic.string
; jclass StringValidationJSEUtil extends Object
Global StringValidationJSEUtil__sinit% = 0
Function StringValidationJSEUtil__clinit%()
    If (StringValidationJSEUtil__sinit <> 0) Then
        Return 0
    EndIf
    StringValidationJSEUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StringValidationJSEUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function StringValidationJSEUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringValidationJSEUtil__initFields(this)
    Return 0
    Return 0
End Function
Function StringValidationJSEUtil__new_0%()
    Local this%
    StringValidationJSEUtil__clinit()
    this = jnew(jcid_StringValidationJSEUtil, jsize_StringValidationJSEUtil)
    StringValidationJSEUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringValidationJSEUtil__s_isBlank_1__pS%(p_string%)
    Local l_string%, l_len%, l_i%, jfirst_N66168%, l_c%
    StringValidationJSEUtil__clinit()
    l_string = p_string
    l_len = jm_length_0(l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N66168 = 1
    Repeat
        If (Not jfirst_N66168) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N66168 = 0
        If (Not (l_i < l_len)) Then
            Exit
        EndIf
        l_c = jm_charAt_1__hI(l_string, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (Character__s_isWhitespace_1__hC(l_c) = 0) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function

