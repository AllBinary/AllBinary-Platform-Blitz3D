; jpackage org.allbinary.logic.communication.log
; jclass ForcedLogUtil extends Object
Global ForcedLogUtil__sinit% = 0
Function ForcedLogUtil__clinit%()
    If (ForcedLogUtil__sinit <> 0) Then
        Return 0
    EndIf
    ForcedLogUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ForcedLogUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ForcedLogUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ForcedLogUtil__initFields(this)
    Return 0
End Function
Function ForcedLogUtil__new_0%()
    Local this%
    ForcedLogUtil__clinit()
    this = jnew(jcid_ForcedLogUtil, jsize_ForcedLogUtil)
    ForcedLogUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ForcedLogUtil__s_log_2__pSO%(p_message%, p_anyType%)
    Local l_message%, l_anyType%, jt_0%, l_e%
    ForcedLogUtil__clinit()
    l_message = p_message
    l_anyType = p_anyType
    Repeat
        jthrow(Exception__new_1(l_message))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        PreLogUtil__s_putOE_4__hSOSU(jgetf_EXCEPTION(CommonStrings__s_getInstance_0()), l_anyType, jr_str(jls_dc1d71bbb5c4d2a5), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_dc1d71bbb5c4d2a5 "log"

