; jpackage org.allbinary.physics.movement
; jclass PreciseConstantVelocityMovement extends BasicConstantVelocityMovement
; jfield PreciseConstantVelocityMovement accumulatedX accumulatedY accumulatedZ factorValue
Global PreciseConstantVelocityMovement__sinit% = 0
Function PreciseConstantVelocityMovement__clinit%()
    If (PreciseConstantVelocityMovement__sinit <> 0) Then
        Return 0
    EndIf
    PreciseConstantVelocityMovement__sinit = 1
    BasicConstantVelocityMovement__clinit()
    Return 0
    Return 0
End Function
Function PreciseConstantVelocityMovement__initFields%(this%)
    PreciseConstantVelocityMovement__uset_factorValue(this, jgetf_DEFAULT_SCALE_VALUE(ScaleFactorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreciseConstantVelocityMovement__init_2%(this%, p_basicDecimal%, p_velocityProperties%)
    Local l_basicDecimal%, l_velocityProperties%
    l_basicDecimal = p_basicDecimal
    l_velocityProperties = p_velocityProperties
    BasicConstantVelocityMovement__init_2(this, l_basicDecimal, l_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreciseConstantVelocityMovement__initFields(this)
    Return 0
    Return 0
End Function
Function PreciseConstantVelocityMovement__new_2%(p_basicDecimal%, p_velocityProperties%)
    Local this%
    PreciseConstantVelocityMovement__clinit()
    this = jnew(jcid_PreciseConstantVelocityMovement, jsize_PreciseConstantVelocityMovement)
    PreciseConstantVelocityMovement__init_2(this, p_basicDecimal, p_velocityProperties)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreciseConstantVelocityMovement__m_init_3__pOII%(this%, p_speedBasicDecimal%, p_angle%, p_otherAngle%)
    Local l_speedBasicDecimal%, l_angle%, l_otherAngle%
    l_speedBasicDecimal = p_speedBasicDecimal
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    Return 0
    Return 0
End Function
Function PreciseConstantVelocityMovement__m_process_1__pO%(this%, p_layer%)
    Local l_layer%, l_mathUtil%, l_velocityProperties%
    l_layer = p_layer
    l_mathUtil = MathUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_velocityProperties = jm_getVelocityProperties_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreciseConstantVelocityMovement__uset_accumulatedX(this, ((PreciseConstantVelocityMovement__uget_accumulatedX(this) + jm_getUnscaled_0(jm_getVelocityXBasicDecimalP_0(l_velocityProperties)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreciseConstantVelocityMovement__uset_accumulatedY(this, ((PreciseConstantVelocityMovement__uget_accumulatedY(this) + jm_getUnscaled_0(jm_getVelocityYBasicDecimalP_0(l_velocityProperties)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreciseConstantVelocityMovement__uset_accumulatedZ(this, ((PreciseConstantVelocityMovement__uget_accumulatedZ(this) + jm_getUnscaled_0(jm_getVelocityZBasicDecimalP_0(l_velocityProperties)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_moveDXYZ_3__hIII(l_layer, jidiv(PreciseConstantVelocityMovement__uget_accumulatedX(this), PreciseConstantVelocityMovement__uget_factorValue(this)), jidiv(PreciseConstantVelocityMovement__uget_accumulatedY(this), PreciseConstantVelocityMovement__uget_factorValue(this)), jidiv(PreciseConstantVelocityMovement__uget_accumulatedZ(this), PreciseConstantVelocityMovement__uget_factorValue(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_abs_1__hI(l_mathUtil, PreciseConstantVelocityMovement__uget_accumulatedX(this)) > PreciseConstantVelocityMovement__uget_factorValue(this)) Then
        PreciseConstantVelocityMovement__uset_accumulatedX(this, 0)
    EndIf
    If (jm_abs_1__hI(l_mathUtil, PreciseConstantVelocityMovement__uget_accumulatedY(this)) > PreciseConstantVelocityMovement__uget_factorValue(this)) Then
        PreciseConstantVelocityMovement__uset_accumulatedY(this, 0)
    EndIf
    If (jm_abs_1__hI(l_mathUtil, PreciseConstantVelocityMovement__uget_accumulatedZ(this)) > PreciseConstantVelocityMovement__uget_factorValue(this)) Then
        PreciseConstantVelocityMovement__uset_accumulatedZ(this, 0)
    EndIf
    Return 0
    Return 0
End Function

