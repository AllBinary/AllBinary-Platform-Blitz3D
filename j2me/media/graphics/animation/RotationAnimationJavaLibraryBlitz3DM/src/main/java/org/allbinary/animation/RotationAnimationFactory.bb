; jpackage org.allbinary.animation
; jclass RotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
; jfield RotationAnimationFactory totalAngle angleIncrement
Global RotationAnimationFactory__sinit% = 0
Function RotationAnimationFactory__clinit%()
    If (RotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    RotationAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__s_createFactory_0%()
    Local l_totalAngle%
    RotationAnimationFactory__clinit()
    l_totalAngle = jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RotationAnimationFactory__new_2(l_totalAngle, jr_i16((jidiv(l_totalAngle, jm_getGameControlFidelity_0(GameConfigurationCentral__s_getInstance_0())))))
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__init_2%(this%, p_totalAngle%, p_angleIncrement%)
    Local l_totalAngle%, l_angleIncrement%
    l_totalAngle = p_totalAngle
    l_angleIncrement = p_angleIncrement
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationAnimationFactory__initFields(this)
    RotationAnimationFactory__uset_totalAngle(this, l_totalAngle)
    RotationAnimationFactory__uset_angleIncrement(this, l_angleIncrement)
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__new_2%(p_totalAngle%, p_angleIncrement%)
    Local this%
    RotationAnimationFactory__clinit()
    this = jnew(jcid_RotationAnimationFactory, jsize_RotationAnimationFactory)
    RotationAnimationFactory__init_2(this, p_totalAngle, p_angleIncrement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return NullRotationAnimation__s_createTotalAngle_3__hUIU(AngleInfo__s_getInstance_1__hI(RotationAnimationFactory__uget_angleIncrement(this)), RotationAnimationFactory__uget_totalAngle(this), AnimationBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return NullRotationAnimation__s_createTotalAngle_3__hUIU(AngleInfo__s_getInstance_1__hI(RotationAnimationFactory__uget_angleIncrement(this)), RotationAnimationFactory__uget_totalAngle(this), AnimationBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RotationAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

