; jpackage org.allbinary.business.time
; jclass Time extends Object
; jfield Time timeLong
Global Time__sinit% = 0
Function Time__clinit%()
    If (Time__sinit <> 0) Then
        Return 0
    EndIf
    Time__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Time__initFields%(this%)
    Return 0
    Return 0
End Function
Function Time__init_1%(this%, p_time%)
    Local l_time%
    l_time = p_time
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Time__initFields(this)
    Time__uset_timeLong(this, Long__new_1(l_time))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Time__new_1%(p_time%)
    Local this%
    Time__clinit()
    this = jnew(jcid_Time, jsize_Time)
    Time__init_1(this, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Time__init_b_1%(this%, p_time%)
    Local l_time%
    l_time = p_time
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Time__initFields(this)
    Time__uset_timeLong(this, Long__new_1(l_time))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Time__new_b_1%(p_time%)
    Local this%
    Time__clinit()
    this = jnew(jcid_Time, jsize_Time)
    Time__init_b_1(this, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Time__m_getLong_0%(this%)
    Return Time__uget_timeLong(this)
    Return 0
    Return 0
End Function
Function Time__m_getlong_0%(this%)
    Return jm_longValue_0(Time__uget_timeLong(this))
    Return 0
    Return 0
End Function
Function Time__m_toString_0%(this%)
    Return jm_toString_0(jm_getLong_0(this))
    Return 0
    Return 0
End Function

