; jpackage org.allbinary.animation.compound
; jclass AutoCompoundRotationAnimation extends RotationAnimation implements CompoundAnimationInterface
; jfield AutoCompoundRotationAnimation animationInterfaceArray
Global AutoCompoundRotationAnimation__sinit% = 0
Function AutoCompoundRotationAnimation__clinit%()
    If (AutoCompoundRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AutoCompoundRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__init_2%(this%, p_animationInterfaceArray%, p_animationBehavior%)
    Local l_animationInterfaceArray%, l_animationBehavior%
    l_animationInterfaceArray = p_animationInterfaceArray
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, AngleInfo__s_getInstance_1__hI(jgetf_QUARTER_TOTAL_ANGLE(AngleFactory__s_getInstance_0())), CircularIndexUtil__s_createInstance_1__hI(4), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AutoCompoundRotationAnimation__initFields(this)
    AutoCompoundRotationAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    AutoCompoundRotationAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__new_2%(p_animationInterfaceArray%, p_animationBehavior%)
    Local this%
    AutoCompoundRotationAnimation__clinit()
    this = jnew(jcid_AutoCompoundRotationAnimation, jsize_AutoCompoundRotationAnimation)
    AutoCompoundRotationAnimation__init_2(this, p_animationInterfaceArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setFrame_1__hI(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getAnimationSize_0%(this%)
    Return jm_getAnimationSize_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_previousFrame_0%(this%)
    jm_previous_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previousFrame_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_nextFrame_0%(this%)
    jm_next_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextFrame_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_previousRotation_0%(this%)
    jm_previousRotation_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_nextRotation_0%(this%)
    jm_nextRotation_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_paintThreedXYZ_4__pOIII%(this%, p_graphics%, p_x%, p_y%, p_z%)
    Local l_graphics%, l_x%, l_y%, l_z%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_z = p_z
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_graphics, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getCurrentAnimation_0%(this%)
    Return jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this)))
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_nextAnimation_0%(this%)
    Local l_frame%
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_previousAnimation_0%(this%)
    Local l_frame%
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_previous_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setAnimation_1__pI%(this%, p_index%)
    Local l_index%, l_frame%
    l_index = p_index
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIndex_1__hI(AutoCompoundRotationAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setFrameByDirection_1__pO%(this%, p_direction%)
    Local l_direction%
    l_direction = p_direction
    jm_setFrameByDirection_1__hO__xDirection(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_direction)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setFrameToAngle_1__pO%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setFrameToAngle_1__hO__xAngle(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_adjustFrameToAngle_1__pO%(this%, p_newAngle%)
    Local l_newAngle%
    l_newAngle = p_newAngle
    jm_adjustFrame_1__hI(this, jm_getValue_0(l_newAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_adjustFrame_1__pI%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_adjustFrame_1__hI(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))), l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getAngleInfoP_0%(this%)
    Return jm_getAngleInfoP_0(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), jm_getIndex_0(AutoCompoundRotationAnimation__uget_circularIndexUtil(this))))
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_getAnimationInterfaceArray_0%(this%)
    Return AutoCompoundRotationAnimation__uget_animationInterfaceArray(this)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_setAnimationInterfaceArray_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    AutoCompoundRotationAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function
Function AutoCompoundRotationAnimation__m_set_1__pO%(this%, p_gl%)
    Local l_gl%, l_index%, jfirst_N71643%
    l_gl = p_gl
    l_index = jr_alen(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this))
    jfirst_N71643 = 1
    Repeat
        jfirst_N71643 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_set_1__hO__xGL(jr_aget(AutoCompoundRotationAnimation__uget_animationInterfaceArray(this), l_index), l_gl)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

