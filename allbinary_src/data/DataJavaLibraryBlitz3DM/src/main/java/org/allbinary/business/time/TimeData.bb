; jpackage org.allbinary.business.time
; jclass TimeData extends Object
; jfield TimeData NAME START END
Global TimeData__sinit% = 0
Global TimeData__sv_instance% = 0
Function TimeData__sget_instance%()
    TimeData__clinit()
    Return TimeData__sv_instance
    Return 0
End Function
Function TimeData__sset_instance%(v%)
    TimeData__clinit()
    TimeData__sv_instance = v
    Return v
    Return 0
End Function
Function TimeData__clinit%()
    If (TimeData__sinit <> 0) Then
        Return 0
    EndIf
    TimeData__sinit = 1
    Object__clinit()
    TimeData__sv_instance = TimeData__new_0()
    Return 0
    Return 0
End Function
Function TimeData__initFields%(this%)
    TimeData__uset_NAME(this, jr_str(jls_c5edd879a056b00f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeData__uset_START(this, jr_str(jls_2be21bfb7b241d7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeData__uset_END(this, jr_str(jls_57adcb2bc8750cfe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeData__s_getInstance_0%()
    TimeData__clinit()
    Return TimeData__sget_instance()
    Return 0
    Return 0
End Function
Function TimeData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeData__initFields(this)
    Return 0
    Return 0
End Function
Function TimeData__new_0%()
    Local this%
    TimeData__clinit()
    this = jnew(jcid_TimeData, jsize_TimeData)
    TimeData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_2be21bfb7b241d7b "TIME_START"
; jstr jls_57adcb2bc8750cfe "TIME_END"
; jstr jls_c5edd879a056b00f "TIME_NAME"

