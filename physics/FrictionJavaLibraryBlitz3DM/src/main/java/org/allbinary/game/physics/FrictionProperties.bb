; jpackage org.allbinary.game.physics
; jclass FrictionProperties extends Object
Global FrictionProperties__sinit% = 0
Function FrictionProperties__clinit%()
    If (FrictionProperties__sinit <> 0) Then
        Return 0
    EndIf
    FrictionProperties__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FrictionProperties__initFields%(this%)
    Return 0
    Return 0
End Function
Function FrictionProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FrictionProperties__initFields(this)
    Return 0
    Return 0
End Function
Function FrictionProperties__new_0%()
    Local this%
    FrictionProperties__clinit()
    this = jnew(jcid_FrictionProperties, jsize_FrictionProperties)
    FrictionProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FrictionProperties__m_friction_2__pOI%(this%, p_velocityProperties%, p_nominator%)
    Local l_velocityProperties%, l_nominator%
    l_velocityProperties = p_velocityProperties
    l_nominator = p_nominator
    jm_reduce_3__hOII__xVelocityProperties_int_int(DragVelocityBehavior__sget_instance(), l_velocityProperties, l_nominator, FrictionData__s_getFrictionDenominator_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

