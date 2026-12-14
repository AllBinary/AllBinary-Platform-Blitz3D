; jpackage org.allbinary.physics.movement
; jclass NoZBasicConstantVelocityMovement extends Movement implements VelocityInterfaceCompositeInterface
; jfield NoZBasicConstantVelocityMovement velocityProperties speedBasicDecimal axisMathVectorUtil
Global NoZBasicConstantVelocityMovement__sinit% = 0
Function NoZBasicConstantVelocityMovement__clinit%()
    If (NoZBasicConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    NoZBasicConstantVelocityMovement__sinit = 1
    Movement__clinit()
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__initFields%(this%)
    NoZBasicConstantVelocityMovement__uset_speedBasicDecimal(this, BasicDecimal__sget_ZERO_BIGDECIMAL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoZBasicConstantVelocityMovement__uset_axisMathVectorUtil(this, AxisMathVectorUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__init_2%(this%, p_basicDecimal%, p_velocityProperties%)
    Local l_basicDecimal%, l_velocityProperties%
    l_basicDecimal = p_basicDecimal
    l_velocityProperties = p_velocityProperties
    Movement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoZBasicConstantVelocityMovement__initFields(this)
    jm_setSpeedBasicDecimal_1__hO__xBasicDecimal(this, l_basicDecimal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NoZBasicConstantVelocityMovement__uset_velocityProperties(this, l_velocityProperties)
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__new_2%(p_basicDecimal%, p_velocityProperties%)
    Local this%
    NoZBasicConstantVelocityMovement__clinit()
    this = jnew(jcid_NoZBasicConstantVelocityMovement, jsize_NoZBasicConstantVelocityMovement)
    NoZBasicConstantVelocityMovement__init_2(this, p_basicDecimal, p_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%, l_angleFactory%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    NoZBasicConstantVelocityMovement__uset_speedBasicDecimal(this, l_speedBasicDecimal)
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocityWithBigDecimal_3__hOUU(NoZBasicConstantVelocityMovement__uget_velocityProperties(this), l_speedBasicDecimal, jm_getAt_1__hI(l_angleFactory, l_angle), jm_getAt_1__hI(l_angleFactory, l_otherAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_moveOutsideRadius_4__pOLII%(this%, p_layer%, p_radius%, p_angle%, p_otherAngle%)
    Local l_layer%, l_radius%, l_angle%, l_otherAngle%, l_scaleFactorValue%, l_xVector%, l_yVector%
    l_layer = p_layer
    l_radius = p_radius
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_scaleFactorValue = jm_getScaledFactorValue_0(NoZBasicConstantVelocityMovement__uget_speedBasicDecimal(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xVector = (jldiv(jm_calculateX_2__hLI(NoZBasicConstantVelocityMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yVector = (jldiv(jm_calculateY_2__hLI(NoZBasicConstantVelocityMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveDXYZ_3__hIII(l_layer, l_xVector, l_yVector, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%
    l_layer = p_layer
    jm_moveDXYZ_3__hIII(l_layer, jm_getScaled_0(jm_getVelocityXBasicDecimalP_0(NoZBasicConstantVelocityMovement__uget_velocityProperties(this))), jm_getScaled_0(jm_getVelocityYBasicDecimalP_0(NoZBasicConstantVelocityMovement__uget_velocityProperties(this))), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_toString_0%(this%)
    Return jm_toString_0(NoZBasicConstantVelocityMovement__uget_velocityProperties(this))
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_stop_0%(this%)
    jm_zero_0(NoZBasicConstantVelocityMovement__uget_velocityProperties(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_getVelocityProperties_0%(this%)
    Return NoZBasicConstantVelocityMovement__uget_velocityProperties(this)
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_setVelocityProperties_1__pO%(this%, p_velocityProperties%)
    Local l_velocityProperties%
    l_velocityProperties = p_velocityProperties
    NoZBasicConstantVelocityMovement__uset_velocityProperties(this, l_velocityProperties)
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_setSpeedBasicDecimal_1__pO%(this%, p_speedBasicDecimal%)
    Local l_speedBasicDecimal%
    l_speedBasicDecimal = p_speedBasicDecimal
    NoZBasicConstantVelocityMovement__uset_speedBasicDecimal(this, l_speedBasicDecimal)
    Return 0
    Return 0
End Function
Function NoZBasicConstantVelocityMovement__m_getSpeedBasicDecimal_0%(this%)
    Return NoZBasicConstantVelocityMovement__uget_speedBasicDecimal(this)
    Return 0
    Return 0
End Function

