; jpackage org.allbinary.physics.movement
; jclass ConstantVelocityNotifyViewChangeMovement extends Movement
; jfield ConstantVelocityNotifyViewChangeMovement basicVelocityProperties speedBasicDecimal axisMathVectorUtil
Global ConstantVelocityNotifyViewChangeMovement__sinit% = 0
Function ConstantVelocityNotifyViewChangeMovement__clinit%()
    If (ConstantVelocityNotifyViewChangeMovement__sinit <> 0) Then
        Return 0
    EndIf
    ConstantVelocityNotifyViewChangeMovement__sinit = 1
    Movement__clinit()
    Return 0
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__initFields%(this%)
    ConstantVelocityNotifyViewChangeMovement__uset_axisMathVectorUtil(this, AxisMathVectorUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__init_0%(this%)
    Movement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ConstantVelocityNotifyViewChangeMovement__initFields(this)
    ConstantVelocityNotifyViewChangeMovement__uset_speedBasicDecimal(this, BasicDecimal__sget_ZERO_BIGDECIMAL())
    ConstantVelocityNotifyViewChangeMovement__uset_basicVelocityProperties(this, BasicVelocityProperties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__new_0%()
    Local this%
    ConstantVelocityNotifyViewChangeMovement__clinit()
    this = jnew(jcid_ConstantVelocityNotifyViewChangeMovement, jsize_ConstantVelocityNotifyViewChangeMovement)
    ConstantVelocityNotifyViewChangeMovement__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%, l_angleFactory%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    ConstantVelocityNotifyViewChangeMovement__uset_speedBasicDecimal(this, l_speedBasicDecimal)
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVelocityWithBigDecimal_3__hOUU(ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties(this), l_speedBasicDecimal, jm_getAt_1__hI(l_angleFactory, l_angle), jm_getAt_1__hI(l_angleFactory, l_otherAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__m_moveOutsideRadius_4__pOLII%(this%, p_layer%, p_radius%, p_angle%, p_otherAngle%)
    Local l_layer%, l_radius%, l_angle%, l_otherAngle%, l_scaleFactorValue%, l_xVector%, l_yVector%
    Local l_zVector%
    l_layer = p_layer
    l_radius = p_radius
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_scaleFactorValue = jm_getScaledFactorValue_0(ConstantVelocityNotifyViewChangeMovement__uget_speedBasicDecimal(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xVector = (jldiv(jm_calculateX_2__hLI(ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yVector = (jldiv(jm_calculateY_2__hLI(ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil(this), l_radius, l_angle), l_scaleFactorValue))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zVector = (jldiv(jm_calculateZ_2__hLI(ConstantVelocityNotifyViewChangeMovement__uget_axisMathVectorUtil(this), l_radius, l_otherAngle), l_scaleFactorValue))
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
Function ConstantVelocityNotifyViewChangeMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%, l_x%, l_y%, l_z%
    l_layer = p_layer
    l_x = jm_getScaled_0(jm_getVelocityXBasicDecimalP_0(ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_getScaled_0(jm_getVelocityYBasicDecimalP_0(ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_z = jm_getScaled_0(jm_getVelocityZBasicDecimalP_0(ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveDXYZ_3__hIII(l_layer, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (((l_x <> 0) Or (l_y <> 0)) Or (l_z <> 0)) Then
        jm_onViewPositionChangeEvent_0(l_layer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ConstantVelocityNotifyViewChangeMovement__m_stop_0%(this%)
    jm_zero_0(ConstantVelocityNotifyViewChangeMovement__uget_basicVelocityProperties(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

