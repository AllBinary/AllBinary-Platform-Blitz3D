; jpackage org.allbinary.animation
; jclass RotationAnimation extends IndexedAnimation implements RotationAnimationInterface
; jfield RotationAnimation frameUtil directionUtil angleInfo circularIndexUtil
Global RotationAnimation__sinit% = 0
Function RotationAnimation__clinit%()
    If (RotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RotationAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function RotationAnimation__initFields%(this%)
    RotationAnimation__uset_frameUtil(this, FrameUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationAnimation__uset_directionUtil(this, DirectionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__init_3%(this%, p_angleInfo%, p_circularIndexUtil%, p_animationBehavior%)
    Local l_angleInfo%, l_circularIndexUtil%, l_animationBehavior%
    l_angleInfo = p_angleInfo
    l_circularIndexUtil = p_circularIndexUtil
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationAnimation__initFields(this)
    RotationAnimation__uset_angleInfo(this, l_angleInfo)
    RotationAnimation__uset_circularIndexUtil(this, l_circularIndexUtil)
    Return 0
    Return 0
End Function
Function RotationAnimation__new_3%(p_angleInfo%, p_circularIndexUtil%, p_animationBehavior%)
    Local this%
    RotationAnimation__clinit()
    this = jnew(jcid_RotationAnimation, jsize_RotationAnimation)
    RotationAnimation__init_3(this, p_angleInfo, p_circularIndexUtil, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationAnimation__m_nextRotationX_0%(this%)
    Return 0
    Return 0
End Function
Function RotationAnimation__m_previousRotationX_0%(this%)
    Return 0
    Return 0
End Function
Function RotationAnimation__m_nextRotation_0%(this%)
    jm_adjustAngle_1__hI(RotationAnimation__uget_angleInfo(this), jm_next_0(RotationAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_previousRotation_0%(this%)
    jm_adjustAngle_1__hI(RotationAnimation__uget_angleInfo(this), jm_previous_0(RotationAnimation__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_nextRotationZ_0%(this%)
    Return 0
    Return 0
End Function
Function RotationAnimation__m_previousRotationZ_0%(this%)
    Return 0
    Return 0
End Function
Function RotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%, l_newFrame%
    l_index = p_index
    jm_setIndex_1__hI(RotationAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newFrame = jm_getIndex_0(RotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(RotationAnimation__uget_angleInfo(this), l_newFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_setFrameByDirection_1__pO%(this%, p_direction%)
    Local l_direction%, l_angle%
    l_direction = p_direction
    l_angle = jm_getFrameAngle_1__hO__xDirection(RotationAnimation__uget_directionUtil(this), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustFrameToAngle_1__hO__xAngle(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_setFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrameToAngle_1__hO__xAngle(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_adjustFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrame_1__hI(this, jm_getValue_0(l_angle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_adjustFrame_1__pI%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setFrame_1__hI(this, jm_getFrameForAngle_2__hII(RotationAnimation__uget_frameUtil(this), l_angle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(RotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(RotationAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function RotationAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(RotationAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function RotationAnimation__m_getAngleInfoP_0%(this%)
    Return RotationAnimation__uget_angleInfo(this)
    Return 0
    Return 0
End Function
Function RotationAnimation__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), IndexedAnimation__m_toString_0(this)), jr_str(jls_aa8c7c1dd339f8dc)), jm_toString_0(RotationAnimation__uget_circularIndexUtil(this))), jr_str(jls_4a6c6682c05a5826)), jm_toString_0(RotationAnimation__uget_angleInfo(this))))
    Return 0
    Return 0
End Function
; jstr jls_4a6c6682c05a5826 "angleInfo: "
; jstr jls_aa8c7c1dd339f8dc "circularIndexUtil: "

