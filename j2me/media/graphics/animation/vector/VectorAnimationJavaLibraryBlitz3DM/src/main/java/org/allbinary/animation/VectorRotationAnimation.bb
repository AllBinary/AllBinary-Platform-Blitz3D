; jpackage org.allbinary.animation
; jclass VectorRotationAnimation extends VectorBaseRotationAnimation
Global VectorRotationAnimation__sinit% = 0
Function VectorRotationAnimation__clinit%()
    If (VectorRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimation__sinit = 1
    VectorBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__init_3%(this%, p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local l_currentPoints%, l_basicColor%, l_animationBehavior%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehavior = p_animationBehavior
    VectorBaseRotationAnimation__init_4(this, AngleInfo__s_getInstance_1__hI(jr_i16((jidiv(jgetf_TOTAL_ANGLE(AngleFactory__s_getInstance_0()), jr_alen(l_currentPoints))))), l_currentPoints, l_basicColor, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorRotationAnimation__initFields(this)
    jm_adjustAngle_1__hI(VectorRotationAnimation__uget_angleInfo(this), jm_getFrame_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__new_3%(p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local this%
    VectorRotationAnimation__clinit()
    this = jnew(jcid_VectorRotationAnimation, jsize_VectorRotationAnimation)
    VectorRotationAnimation__init_3(this, p_currentPoints, p_basicColor, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorRotationAnimation__m_setFrameByDirection_1__pO%(this%, p_direction%)
    Local l_direction%, l_angle%
    l_direction = p_direction
    l_angle = jm_getFrameAngle_1__hO__xDirection(VectorRotationAnimation__uget_directionUtil(this), l_direction)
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
Function VectorRotationAnimation__m_setFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrameToAngle_1__hO__xAngle(this, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    VectorBaseRotationAnimation__m_setFrame_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(VectorRotationAnimation__uget_angleInfo(this), jm_getFrame_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__m_adjustFrame_1__pI%(this%, p_newAngle%)
    Local l_newAngle%
    l_newAngle = p_newAngle
    jm_setFrame_1__hI(this, jm_getFrameForAngle_2__hII(VectorRotationAnimation__uget_frameUtil(this), l_newAngle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(VectorRotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorRotationAnimation__m_adjustFrameToAngle_1__pO%(this%, p_newAngle%)
    Local l_newAngle%
    l_newAngle = p_newAngle
    jm_adjustFrame_1__hI(this, jm_getValue_0(l_newAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

