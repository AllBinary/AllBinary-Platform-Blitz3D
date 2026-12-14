; jpackage org.allbinary.physics.movement
; jclass BasicConstantVelocityMovement extends Movement implements VelocityInterfaceCompositeInterface
; jfield BasicConstantVelocityMovement velocityProperties speedBasicDecimal axisMathVectorUtil
Global BasicConstantVelocityMovement__sinit% = 0
Function BasicConstantVelocityMovement__clinit%()
    If (BasicConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    BasicConstantVelocityMovement__sinit = 1
    Movement__clinit()
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__initFields%(this%)
    BasicConstantVelocityMovement__uset_speedBasicDecimal(this, BasicDecimal__sget_ZERO_BIGDECIMAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicConstantVelocityMovement__uset_axisMathVectorUtil(this, AxisMathVectorUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__init_2%(this%, p_basicDecimal%, p_velocityProperties%)
    Local l_basicDecimal%, l_velocityProperties%
    l_basicDecimal = p_basicDecimal
    l_velocityProperties = p_velocityProperties
    Movement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicConstantVelocityMovement__initFields(this)
    jm_setSpeedBasicDecimal_1__hO__xBasicDecimal(this, l_basicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicConstantVelocityMovement__uset_velocityProperties(this, l_velocityProperties)
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__new_2%(p_basicDecimal%, p_velocityProperties%)
    Local this%
    BasicConstantVelocityMovement__clinit()
    this = jnew(jcid_BasicConstantVelocityMovement, jsize_BasicConstantVelocityMovement)
    BasicConstantVelocityMovement__init_2(this, p_basicDecimal, p_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicConstantVelocityMovement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%, l_angleFactory%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    BasicConstantVelocityMovement__uset_speedBasicDecimal(this, l_speedBasicDecimal)
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocityWithBigDecimal_3__hOUU(BasicConstantVelocityMovement__uget_velocityProperties(this), l_speedBasicDecimal, jm_getAt_1__hI(l_angleFactory, l_angle), jm_getAt_1__hI(l_angleFactory, l_otherAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_moveOutsideRadius_4__pOLII%(this%, p_layer%, p_radius%, p_angle%, p_otherAngle%)
    Local l_layer%, l_radius%, l_angle%, l_otherAngle%, l_scaleFactorValue%, l_xVector%, l_yVector%
    Local l_zVector%
    l_layer = p_layer
    l_radius = p_radius
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_scaleFactorValue = jm_getScaledFactorValue_0(BasicConstantVelocityMovement__uget_speedBasicDecimal(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xVector = (jldiv(jm_calculateX_2__hLI(BasicConstantVelocityMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yVector = (jldiv(jm_calculateY_2__hLI(BasicConstantVelocityMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zVector = (jldiv(jm_calculateZ_2__hLI(BasicConstantVelocityMovement__uget_axisMathVectorUtil(this), l_radius, l_otherAngle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveDXYZ_3__hIII(l_layer, l_xVector, l_yVector, l_zVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    jm_moveDXYZ_3__hIII(l_layer, jm_getScaled_0(jm_getVelocityXBasicDecimalP_0(BasicConstantVelocityMovement__uget_velocityProperties(this))), jm_getScaled_0(jm_getVelocityYBasicDecimalP_0(BasicConstantVelocityMovement__uget_velocityProperties(this))), jm_getScaled_0(jm_getVelocityZBasicDecimalP_0(BasicConstantVelocityMovement__uget_velocityProperties(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_toString_0%(this%)
    Return jm_toString_0(BasicConstantVelocityMovement__uget_velocityProperties(this))
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_stop_0%(this%)
    jm_zero_0(BasicConstantVelocityMovement__uget_velocityProperties(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_getVelocityProperties_0%(this%)
    Return BasicConstantVelocityMovement__uget_velocityProperties(this)
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_setVelocityProperties_1__pO%(this%, p_velocityProperties%)
    Local l_velocityProperties%
    l_velocityProperties = p_velocityProperties
    BasicConstantVelocityMovement__uset_velocityProperties(this, l_velocityProperties)
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_setSpeedBasicDecimal_1__pO%(this%, p_speedBasicDecimal%)
    Local l_speedBasicDecimal%
    l_speedBasicDecimal = p_speedBasicDecimal
    BasicConstantVelocityMovement__uset_speedBasicDecimal(this, l_speedBasicDecimal)
    Return 0
    Return 0
End Function
Function BasicConstantVelocityMovement__m_getSpeedBasicDecimal_0%(this%)
    Return BasicConstantVelocityMovement__uget_speedBasicDecimal(this)
    Return 0
    Return 0
End Function

