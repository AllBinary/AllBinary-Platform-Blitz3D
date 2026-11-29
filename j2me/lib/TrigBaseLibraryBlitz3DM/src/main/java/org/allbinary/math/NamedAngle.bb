; jpackage org.allbinary.math
; jclass NamedAngle extends Angle
; jfield NamedAngle name
Global NamedAngle__sinit% = 0
Function NamedAngle__clinit%()
    If (NamedAngle__sinit <> 0) Then
        Return 0
    EndIf
    NamedAngle__sinit = 1
    Angle__clinit()
    Return 0
    Return 0
End Function
Function NamedAngle__initFields%(this%)
    Return 0
    Return 0
End Function
Function NamedAngle__init_2%(this%, p_angle%, p_name%)
    Local l_angle%, l_name%
    l_angle = p_angle
    l_name = p_name
    Angle__init_1(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NamedAngle__initFields(this)
    NamedAngle__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function NamedAngle__new_2%(p_angle%, p_name%)
    Local this%
    NamedAngle__clinit()
    this = jnew(jcid_NamedAngle, jsize_NamedAngle)
    NamedAngle__init_2(this, p_angle, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

