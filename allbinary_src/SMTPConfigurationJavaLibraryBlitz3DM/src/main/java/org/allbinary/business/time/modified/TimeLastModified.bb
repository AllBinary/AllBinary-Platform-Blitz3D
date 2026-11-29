; jpackage org.allbinary.business.time.modified
; jclass TimeLastModified extends Time
Global TimeLastModified__sinit% = 0
Function TimeLastModified__clinit%()
    If (TimeLastModified__sinit <> 0) Then
        Return 0
    EndIf
    TimeLastModified__sinit = 1
    Time__clinit()
    Return 0
    Return 0
End Function
Function TimeLastModified__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeLastModified__init_1%(this%, p_time%)
    Local l_time%
    l_time = p_time
    Time__init_1(this, Long__s_parseLong_1__hS(l_time))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeLastModified__initFields(this)
    Return 0
    Return 0
End Function
Function TimeLastModified__new_1%(p_time%)
    Local this%
    TimeLastModified__clinit()
    this = jnew(jcid_TimeLastModified, jsize_TimeLastModified)
    TimeLastModified__init_1(this, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeLastModified__init_b_1%(this%, p_time%)
    Local l_time%
    l_time = p_time
    Time__init_1(this, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeLastModified__initFields(this)
    Return 0
    Return 0
End Function
Function TimeLastModified__new_b_1%(p_time%)
    Local this%
    TimeLastModified__clinit()
    this = jnew(jcid_TimeLastModified, jsize_TimeLastModified)
    TimeLastModified__init_b_1(this, p_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

