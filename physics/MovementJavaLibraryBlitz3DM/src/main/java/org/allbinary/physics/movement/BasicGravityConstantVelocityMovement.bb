; jpackage org.allbinary.physics.movement
; jclass BasicGravityConstantVelocityMovement extends BasicConstantVelocityMovement
; jfield BasicGravityConstantVelocityMovement gravityUtil
Global BasicGravityConstantVelocityMovement__sinit% = 0
Function BasicGravityConstantVelocityMovement__clinit%()
    If (BasicGravityConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    BasicGravityConstantVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function BasicGravityConstantVelocityMovement__initFields%(this%)
    BasicGravityConstantVelocityMovement__uset_gravityUtil(this, GravityUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicGravityConstantVelocityMovement__init_1%(this%, p_speedBasicDecimal%)
    Local l_speedBasicDecimal%
    l_speedBasicDecimal = p_speedBasicDecimal
    BasicConstantVelocityMovement__init_2(this, l_speedBasicDecimal, VelocityProperties__new_2(jm_getUnscaled_0(l_speedBasicDecimal), jm_getUnscaled_0(l_speedBasicDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGravityConstantVelocityMovement__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGravityConstantVelocityMovement__new_1%(p_speedBasicDecimal%)
    Local this%
    BasicGravityConstantVelocityMovement__clinit()
    this = jnew(jcid_BasicGravityConstantVelocityMovement, jsize_BasicGravityConstantVelocityMovement)
    BasicGravityConstantVelocityMovement__init_1(this, p_speedBasicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGravityConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_2__hUI(BasicGravityConstantVelocityMovement__uget_gravityUtil(this), jm_getVelocityProperties_0(this), jgetf_GAME_GRAVITY_VELOCITY(BasicGravityConstantVelocityMovement__uget_gravityUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

