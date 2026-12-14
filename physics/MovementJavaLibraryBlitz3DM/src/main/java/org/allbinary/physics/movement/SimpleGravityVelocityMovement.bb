; jpackage org.allbinary.physics.movement
; jclass SimpleGravityVelocityMovement extends BasicConstantVelocityMovement
; jfield SimpleGravityVelocityMovement gravityUtil
Global SimpleGravityVelocityMovement__sinit% = 0
Function SimpleGravityVelocityMovement__clinit%()
    If (SimpleGravityVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    SimpleGravityVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function SimpleGravityVelocityMovement__initFields%(this%)
    SimpleGravityVelocityMovement__uset_gravityUtil(this, GravityUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SimpleGravityVelocityMovement__init_1%(this%, p_speedBasicDecimal%)
    Local l_speedBasicDecimal%
    l_speedBasicDecimal = p_speedBasicDecimal
    BasicConstantVelocityMovement__init_2(this, l_speedBasicDecimal, VelocityProperties__new_2(jm_getUnscaled_0(l_speedBasicDecimal), jm_getUnscaled_0(l_speedBasicDecimal)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimpleGravityVelocityMovement__initFields(this)
    Return 0
    Return 0
End Function
Function SimpleGravityVelocityMovement__new_1%(p_speedBasicDecimal%)
    Local this%
    SimpleGravityVelocityMovement__clinit()
    this = jnew(jcid_SimpleGravityVelocityMovement, jsize_SimpleGravityVelocityMovement)
    SimpleGravityVelocityMovement__init_1(this, p_speedBasicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleGravityVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    jm_process_2__hUI(SimpleGravityVelocityMovement__uget_gravityUtil(this), jm_getVelocityProperties_0(this), jgetf_GAME_GRAVITY_VELOCITY(SimpleGravityVelocityMovement__uget_gravityUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

