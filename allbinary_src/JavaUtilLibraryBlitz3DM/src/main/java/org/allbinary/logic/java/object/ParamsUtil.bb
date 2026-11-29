; jpackage org.allbinary.logic.java.anyType
; jclass ParamsUtil extends Object
Global ParamsUtil__sinit% = 0
Function ParamsUtil__clinit%()
    If (ParamsUtil__sinit <> 0) Then
        Return 0
    EndIf
    ParamsUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ParamsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ParamsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ParamsUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ParamsUtil__new_0%()
    Local this%
    ParamsUtil__clinit()
    this = jnew(jcid_ParamsUtil, jsize_ParamsUtil)
    ParamsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ParamsUtil__s_viewParams_1__pA%(p_params%)
    Local l_params%, l_stringBuffer%, l_index%, jfirst_N66550%
    ParamsUtil__clinit()
    l_params = p_params
    If (l_params <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N66550 = 1
        Repeat
            If (Not jfirst_N66550) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66550 = 0
            If (Not (l_index < jr_alen(l_params))) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_7215ee9c7d9dc229))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_aget(l_params, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_toString_0(l_stringBuffer)
    Else
        Return jr_str(jls_45275d8b78a87f1b)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_45275d8b78a87f1b "Params Null"
; jstr jls_7215ee9c7d9dc229 " "

