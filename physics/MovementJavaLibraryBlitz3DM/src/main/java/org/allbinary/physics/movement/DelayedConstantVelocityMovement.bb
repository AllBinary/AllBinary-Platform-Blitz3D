; jpackage org.allbinary.physics.movement
; jclass DelayedConstantVelocityMovement extends BasicConstantVelocityMovement
; jfield DelayedConstantVelocityMovement timeDelayHelper
Global DelayedConstantVelocityMovement__sinit% = 0
Function DelayedConstantVelocityMovement__clinit%()
    If (DelayedConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    DelayedConstantVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function DelayedConstantVelocityMovement__initFields%(this%)
    DelayedConstantVelocityMovement__uset_timeDelayHelper(this, TimeDelayHelper__new_1(60))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DelayedConstantVelocityMovement__init_2%(this%, p_basicDecimal%, p_velocityProperties%)
    Local l_basicDecimal%, l_velocityProperties%
    l_basicDecimal = p_basicDecimal
    l_velocityProperties = p_velocityProperties
    BasicConstantVelocityMovement__init_2(this, l_basicDecimal, l_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DelayedConstantVelocityMovement__initFields(this)
    Return 0
    Return 0
End Function
Function DelayedConstantVelocityMovement__new_2%(p_basicDecimal%, p_velocityProperties%)
    Local this%
    DelayedConstantVelocityMovement__clinit()
    this = jnew(jcid_DelayedConstantVelocityMovement, jsize_DelayedConstantVelocityMovement)
    DelayedConstantVelocityMovement__init_2(this, p_basicDecimal, p_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DelayedConstantVelocityMovement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    Return 0
    Return 0
End Function
Function DelayedConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    If (jm_isTime_1__hL(DelayedConstantVelocityMovement__uget_timeDelayHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
        BasicConstantVelocityMovement__m_process_1__hO__xAllBinaryGameLayer(this, l_layer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

