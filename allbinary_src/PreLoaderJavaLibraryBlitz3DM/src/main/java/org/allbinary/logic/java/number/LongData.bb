; jpackage org.allbinary.logic.java.number
; jclass LongData extends Object
Global LongData__sinit% = 0
Global LongData__sv_MAX_LONG_LENGTH% = 0
Function LongData__sget_MAX_LONG_LENGTH%()
    LongData__clinit()
    Return LongData__sv_MAX_LONG_LENGTH
    Return 0
End Function
Function LongData__sset_MAX_LONG_LENGTH%(v%)
    LongData__clinit()
    LongData__sv_MAX_LONG_LENGTH = v
    Return v
    Return 0
End Function
Function LongData__clinit%()
    If (LongData__sinit <> 0) Then
        Return 0
    EndIf
    LongData__sinit = 1
    Object__clinit()
    LongData__sv_MAX_LONG_LENGTH = jm_length_0(jm_toString_0(Long__new_1(Long__sget_MAX_VALUE())))
    Return 0
    Return 0
End Function
Function LongData__initFields%(this%)
    Return 0
    Return 0
End Function
Function LongData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LongData__initFields(this)
    Return 0
    Return 0
End Function
Function LongData__new_0%()
    Local this%
    LongData__clinit()
    this = jnew(jcid_LongData, jsize_LongData)
    LongData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

