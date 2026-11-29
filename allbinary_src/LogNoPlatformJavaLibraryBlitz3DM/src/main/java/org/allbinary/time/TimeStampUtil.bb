; jpackage org.allbinary.time
; jclass TimeStampUtil extends Object
Global TimeStampUtil__sinit% = 0
Global TimeStampUtil__sv_instance% = 0
Function TimeStampUtil__sget_instance%()
    TimeStampUtil__clinit()
    Return TimeStampUtil__sv_instance
    Return 0
End Function
Function TimeStampUtil__sset_instance%(v%)
    TimeStampUtil__clinit()
    TimeStampUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TimeStampUtil__clinit%()
    If (TimeStampUtil__sinit <> 0) Then
        Return 0
    EndIf
    TimeStampUtil__sinit = 1
    Object__clinit()
    TimeStampUtil__sv_instance = TimeStampUtil__new_0()
    Return 0
    Return 0
End Function
Function TimeStampUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeStampUtil__s_getInstance_0%()
    TimeStampUtil__clinit()
    Return TimeStampUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TimeStampUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeStampUtil__initFields(this)
    Return 0
    Return 0
End Function
Function TimeStampUtil__new_0%()
    Local this%
    TimeStampUtil__clinit()
    this = jnew(jcid_TimeStampUtil, jsize_TimeStampUtil)
    TimeStampUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeStampUtil__m_getAsString_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

