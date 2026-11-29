; jpackage org.allbinary.physics.movement
; jclass Movement extends Object implements MovementInterface
Global Movement__sinit% = 0
Function Movement__clinit%()
    If (Movement__sinit <> 0) Then
        Return 0
    EndIf
    Movement__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Movement__initFields%(this%)
    Return 0
    Return 0
End Function
Function Movement__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Movement__initFields(this)
    Return 0
    Return 0
End Function
Function Movement__new_0%()
    Local this%
    Movement__clinit()
    this = jnew(jcid_Movement, jsize_Movement)
    Movement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Movement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    Return 0
    Return 0
End Function
Function Movement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    Return 0
    Return 0
End Function
Function Movement__m_stop_0%(this%)
    Return 0
    Return 0
End Function

