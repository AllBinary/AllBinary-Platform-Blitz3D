; jpackage org.allbinary.logic.math
; jclass J2SEMath extends Object
Global J2SEMath__sinit% = 0
Global J2SEMath__sv_instance% = 0
Function J2SEMath__sget_instance%()
    J2SEMath__clinit()
    Return J2SEMath__sv_instance
    Return 0
End Function
Function J2SEMath__sset_instance%(v%)
    J2SEMath__clinit()
    J2SEMath__sv_instance = v
    Return v
    Return 0
End Function
Function J2SEMath__clinit%()
    If (J2SEMath__sinit <> 0) Then
        Return 0
    EndIf
    J2SEMath__sinit = 1
    Object__clinit()
    J2SEMath__sv_instance = J2SEMath__new_0()
    Return 0
    Return 0
End Function
Function J2SEMath__initFields%(this%)
    Return 0
    Return 0
End Function
Function J2SEMath__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return J2SEMath__initFields(this)
    Return 0
End Function
Function J2SEMath__new_0%()
    Local this%
    J2SEMath__clinit()
    this = jnew(jcid_J2SEMath, jsize_J2SEMath)
    J2SEMath__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function J2SEMath__s_getInstance_0%()
    J2SEMath__clinit()
    Return J2SEMath__sget_instance()
    Return 0
    Return 0
End Function
Function J2SEMath__m_round_1__pD%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return Math__s_roundFloat_1(l_value)
    Return 0
    Return 0
End Function
Function J2SEMath__m_abs_1__pD%(this%, p_value%)
    Local l_value%, jt_0%
    l_value = p_value
    If ((jf(l_value) < jf(0))) Then
        jt_0 = jd((0.0 - jf(l_value)))
    Else
        jt_0 = l_value
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function J2SEMath__m_absdouble_1__pD%(this%, p_value%)
    Local l_value%, jt_0%
    l_value = p_value
    If ((jf(l_value) < jf(0))) Then
        jt_0 = jd((0.0 - jf(l_value)))
    Else
        jt_0 = l_value
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function

