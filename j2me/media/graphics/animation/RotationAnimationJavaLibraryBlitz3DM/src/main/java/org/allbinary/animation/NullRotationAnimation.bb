; jpackage org.allbinary.animation
; jclass NullRotationAnimation extends RotationAnimation
Global NullRotationAnimation__sinit% = 0
Function NullRotationAnimation__clinit%()
    If (NullRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    NullRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function NullRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullRotationAnimation__s_createTotalAngle_3__pOIO%(p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_angleInfo%, l_totalAngle%, l_animationBehavior%
    NullRotationAnimation__clinit()
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    Return NullRotationAnimation__new_3(l_angleInfo, CircularIndexUtil__s_createInstance_1__hI(jidiv(l_totalAngle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo)))), l_animationBehavior)
    Return 0
    Return 0
End Function
Function NullRotationAnimation__s_createQuarter_1__pO%(p_animationBehavior%)
    Local l_animationBehavior%
    NullRotationAnimation__clinit()
    l_animationBehavior = p_animationBehavior
    Return NullRotationAnimation__new_3(AngleInfo__s_getInstance_1__hI(jgetf_QUARTER_TOTAL_ANGLE(AngleFactory__s_getInstance_0())), CircularIndexUtil__s_createInstance_1__hI(4), l_animationBehavior)
    Return 0
    Return 0
End Function
Function NullRotationAnimation__init_3%(this%, p_angleInfo%, p_circularIndexUtil%, p_animationBehavior%)
    Local l_angleInfo%, l_circularIndexUtil%, l_animationBehavior%
    l_angleInfo = p_angleInfo
    l_circularIndexUtil = p_circularIndexUtil
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, l_angleInfo, l_circularIndexUtil, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRotationAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function NullRotationAnimation__new_3%(p_angleInfo%, p_circularIndexUtil%, p_animationBehavior%)
    Local this%
    NullRotationAnimation__clinit()
    this = jnew(jcid_NullRotationAnimation, jsize_NullRotationAnimation)
    NullRotationAnimation__init_3(this, p_angleInfo, p_circularIndexUtil, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRotationAnimation__m_getAnimationSize_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

