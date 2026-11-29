; jpackage org.allbinary.logic.java.anyType
; jclass MethodUtil extends Object
Global MethodUtil__sinit% = 0
Function MethodUtil__clinit%()
    If (MethodUtil__sinit <> 0) Then
        Return 0
    EndIf
    MethodUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MethodUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function MethodUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MethodUtil__initFields(this)
    Return 0
    Return 0
End Function
Function MethodUtil__new_0%()
    Local this%
    MethodUtil__clinit()
    this = jnew(jcid_MethodUtil, jsize_MethodUtil)
    MethodUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MethodUtil__s_viewAll_2__pOS%(p_myClass%, p_lineBreak%)
    Local l_myClass%, l_lineBreak%, l_stringBuffer%, l_method%, l_index%, jfirst_N67152%
    MethodUtil__clinit()
    l_myClass = p_myClass
    l_lineBreak = p_lineBreak
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_method = jm_getMethods_0(l_myClass)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9d13b64f79af6212))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_lineBreak)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67152 = 1
    Repeat
        If (Not jfirst_N67152) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67152 = 0
        If (Not (l_index < jr_alen(l_method))) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getReturnType_0(jr_aget(l_method, l_index))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7215ee9c7d9dc229))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_method, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_84c40473414caf2e))
        If (jexc <> 0) Then
            Exit
        EndIf
        ParamsUtil__s_viewParams_1__hU(jm_getParameterTypes_0(jr_aget(l_method, l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_9371d7a2e3ae86a0))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_lineBreak)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_7215ee9c7d9dc229 " "
; jstr jls_84c40473414caf2e "("
; jstr jls_9371d7a2e3ae86a0 ")"
; jstr jls_9d13b64f79af6212 "Methods: "

