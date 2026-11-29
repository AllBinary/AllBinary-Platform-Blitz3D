; jpackage org.allbinary.logic.java.number
; jclass LongUtil extends Object
Global LongUtil__sinit% = 0
Function LongUtil__clinit%()
    If (LongUtil__sinit <> 0) Then
        Return 0
    EndIf
    LongUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LongUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LongUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LongUtil__initFields(this)
    Return 0
    Return 0
End Function
Function LongUtil__new_0%()
    Local this%
    LongUtil__clinit()
    this = jnew(jcid_LongUtil, jsize_LongUtil)
    LongUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LongUtil__s_fillIn_1__pS%(p_end%)
    Local l_end%, l_frameStringBuffer%, l_commonPhoneStrings%, l_size%, l_index%, jfirst_N66401%
    LongUtil__clinit()
    l_end = p_end
    l_frameStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_length_0(l_frameStringBuffer) < LongData__sget_MAX_LONG_LENGTH()) Then
        l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = (LongData__sget_MAX_LONG_LENGTH() - jm_length_0(l_frameStringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N66401 = 1
        Repeat
            If (Not jfirst_N66401) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N66401 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_append_1__hS(l_frameStringBuffer, jgetf_ZERO(l_commonPhoneStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_frameStringBuffer, l_end)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_frameStringBuffer)
    Return 0
    Return 0
End Function

