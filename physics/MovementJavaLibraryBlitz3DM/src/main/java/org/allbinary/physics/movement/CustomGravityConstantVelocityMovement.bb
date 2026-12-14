; jpackage org.allbinary.physics.movement
; jclass CustomGravityConstantVelocityMovement extends BasicConstantVelocityMovement
; jfield CustomGravityConstantVelocityMovement customGravity gravityUtil
Global CustomGravityConstantVelocityMovement__sinit% = 0
Function CustomGravityConstantVelocityMovement__clinit%()
    If (CustomGravityConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    CustomGravityConstantVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function CustomGravityConstantVelocityMovement__initFields%(this%)
    CustomGravityConstantVelocityMovement__uset_gravityUtil(this, GravityUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CustomGravityConstantVelocityMovement__init_2%(this%, p_speedBasicDecimal%, p_customGravity%)
    Local l_speedBasicDecimal%, l_customGravity%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_customGravity = p_customGravity
    BasicConstantVelocityMovement__init_2(this, l_speedBasicDecimal, VelocityProperties__new_2(jm_getUnscaled_0(l_speedBasicDecimal), jm_getUnscaled_0(l_speedBasicDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomGravityConstantVelocityMovement__initFields(this)
    CustomGravityConstantVelocityMovement__uset_customGravity(this, l_customGravity)
    Return 0
    Return 0
End Function
Function CustomGravityConstantVelocityMovement__new_2%(p_speedBasicDecimal%, p_customGravity%)
    Local this%
    CustomGravityConstantVelocityMovement__clinit()
    this = jnew(jcid_CustomGravityConstantVelocityMovement, jsize_CustomGravityConstantVelocityMovement)
    CustomGravityConstantVelocityMovement__init_2(this, p_speedBasicDecimal, p_customGravity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomGravityConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%, l_velocityProperties%
    l_layer = p_layer
    BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_2__hUI(CustomGravityConstantVelocityMovement__uget_gravityUtil(this), jm_getVelocityProperties_0(this), CustomGravityConstantVelocityMovement__uget_customGravity(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_velocityProperties = jm_getVelocityProperties_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_limitMaxYForwardVelocity_0(l_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

