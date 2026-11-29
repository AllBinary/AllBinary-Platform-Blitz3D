; jpackage org.allbinary.math
; jclass AngleIncrementInfo extends Object
; jfield AngleIncrementInfo angleIncrement DOWN_FRAME UP_FRAME LEFT_FRAME RIGHT_FRAME frameUtil
Global AngleIncrementInfo__sinit% = 0
Global AngleIncrementInfo__sv_INCREMENT% = 0
Function AngleIncrementInfo__sget_INCREMENT%()
    AngleIncrementInfo__clinit()
    Return AngleIncrementInfo__sv_INCREMENT
    Return 0
End Function
Function AngleIncrementInfo__sset_INCREMENT%(v%)
    AngleIncrementInfo__clinit()
    AngleIncrementInfo__sv_INCREMENT = v
    Return v
    Return 0
End Function
Function AngleIncrementInfo__clinit%()
    If (AngleIncrementInfo__sinit <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__sinit = 1
    Object__clinit()
    AngleIncrementInfo__sv_INCREMENT = jr_str(jls_8936a2634459ea6f)
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__initFields%(this%)
    AngleIncrementInfo__uset_frameUtil(this, FrameUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__init_1%(this%, p_angleIncrement%)
    Local l_angleIncrement%, l_angleFactory%, l_smallIntegerSingletonFactory%
    l_angleIncrement = p_angleIncrement
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__initFields(this)
    AngleIncrementInfo__uset_angleIncrement(this, l_angleIncrement)
    l_angleFactory = AngleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__uset_DOWN_FRAME(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, jidiv(jm_getValue_0(jgetf_DOWN(l_angleFactory)), AngleIncrementInfo__uget_angleIncrement(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__uset_UP_FRAME(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, jm_getValue_0(jgetf_UP(l_angleFactory))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__uset_LEFT_FRAME(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, jidiv(jm_getValue_0(jgetf_LEFT(l_angleFactory)), AngleIncrementInfo__uget_angleIncrement(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AngleIncrementInfo__uset_RIGHT_FRAME(this, jm_getAt_1__hI(l_smallIntegerSingletonFactory, jidiv(jm_getValue_0(jgetf_RIGHT(l_angleFactory)), AngleIncrementInfo__uget_angleIncrement(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__new_1%(p_angleIncrement%)
    Local this%
    AngleIncrementInfo__clinit()
    this = jnew(jcid_AngleIncrementInfo, jsize_AngleIncrementInfo)
    AngleIncrementInfo__init_1(this, p_angleIncrement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AngleIncrementInfo__m_getFrameAngle_1__pI%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    Return jm_getFrameAngle_2__hII(AngleIncrementInfo__uget_frameUtil(this), l_frame, AngleIncrementInfo__uget_angleIncrement(this))
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__m_getAngleIncrement_0%(this%)
    Return AngleIncrementInfo__uget_angleIncrement(this)
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__m_toString_0%(this%)
    Return jm_toString_0(jm_appendshort_1__hI(jm_append_1__hS(StringMaker__new_0(), AngleIncrementInfo__sget_INCREMENT()), AngleIncrementInfo__uget_angleIncrement(this)))
    Return 0
    Return 0
End Function
Function AngleIncrementInfo__m_getClosestGeneralDirection_1__pI%(this%, p_angle%)
    Local l_angle%, l_closestDirection%
    l_angle = p_angle
    l_closestDirection = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 360)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((jm_intValue_0(AngleIncrementInfo__uget_UP_FRAME(this)) - l_angle) < (jm_intValue_0(l_closestDirection) - l_angle)) Then
        l_closestDirection = AngleIncrementInfo__uget_UP_FRAME(this)
    EndIf
    If ((jm_intValue_0(AngleIncrementInfo__uget_DOWN_FRAME(this)) - l_angle) < (jm_intValue_0(l_closestDirection) - l_angle)) Then
        l_closestDirection = AngleIncrementInfo__uget_DOWN_FRAME(this)
    EndIf
    If ((jm_intValue_0(AngleIncrementInfo__uget_LEFT_FRAME(this)) - l_angle) < (jm_intValue_0(l_closestDirection) - l_angle)) Then
        l_closestDirection = AngleIncrementInfo__uget_LEFT_FRAME(this)
    EndIf
    If ((jm_intValue_0(AngleIncrementInfo__uget_RIGHT_FRAME(this)) - l_angle) < (jm_intValue_0(l_closestDirection) - l_angle)) Then
        l_closestDirection = AngleIncrementInfo__uget_RIGHT_FRAME(this)
    EndIf
    Return jm_intValue_0(l_closestDirection)
    Return 0
    Return 0
End Function
; jstr jls_8936a2634459ea6f "Inc: "

