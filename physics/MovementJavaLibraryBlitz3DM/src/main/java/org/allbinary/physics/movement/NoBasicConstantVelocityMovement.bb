; jpackage org.allbinary.physics.movement
; jclass NoBasicConstantVelocityMovement extends BasicConstantVelocityMovement
Global NoBasicConstantVelocityMovement__sinit% = 0
Function NoBasicConstantVelocityMovement__clinit%()
    If (NoBasicConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    NoBasicConstantVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function NoBasicConstantVelocityMovement__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoBasicConstantVelocityMovement__init_0%(this%)
    BasicConstantVelocityMovement__init_2(this, BasicDecimal__sget_ZERO_BIGDECIMAL(), BasicVelocityProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoBasicConstantVelocityMovement__initFields(this)
    Return 0
    Return 0
End Function
Function NoBasicConstantVelocityMovement__new_0%()
    Local this%
    NoBasicConstantVelocityMovement__clinit()
    this = jnew(jcid_NoBasicConstantVelocityMovement, jsize_NoBasicConstantVelocityMovement)
    NoBasicConstantVelocityMovement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoBasicConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    Return 0
    Return 0
End Function

