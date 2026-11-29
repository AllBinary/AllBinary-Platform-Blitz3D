; jpackage org.allbinary.math
; jclass Angle extends Object
; jfield Angle value
Global Angle__sinit% = 0
Function Angle__clinit%()
    If (Angle__sinit <> 0) Then
        Return 0
    EndIf
    Angle__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Angle__initFields%(this%)
    Return 0
    Return 0
End Function
Function Angle__init_1%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Angle__initFields(this)
    Angle__uset_value(this, l_angle)
    Return 0
    Return 0
End Function
Function Angle__new_1%(p_angle%)
    Local this%
    Angle__clinit()
    this = jnew(jcid_Angle, jsize_Angle)
    Angle__init_1(this, p_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Angle__m_getValue_0%(this%)
    Return Angle__uget_value(this)
    Return 0
    Return 0
End Function

