; jpackage org.allbinary.animation
; jclass VectorBaseRotationAnimation extends RotationAnimation implements VectorAnimationInterface
; jfield VectorBaseRotationAnimation currentPoints
Global VectorBaseRotationAnimation__sinit% = 0
Function VectorBaseRotationAnimation__clinit%()
    If (VectorBaseRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    VectorBaseRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__initFields%(this%)
    VectorBaseRotationAnimation__uset_currentPoints(this, jgetf_NULL_INT_ARRAY_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__init_4%(this%, p_angleInfo%, p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local l_angleInfo%, l_currentPoints%, l_basicColor%, l_animationBehavior%
    l_angleInfo = p_angleInfo
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, l_angleInfo, CircularIndexUtil__s_createInstance_1__hI(jidiv(360, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo)))), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorBaseRotationAnimation__initFields(this)
    jm_setPoints_1__hA(this, l_currentPoints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__new_4%(p_angleInfo%, p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local this%
    VectorBaseRotationAnimation__clinit()
    this = jnew(jcid_VectorBaseRotationAnimation, jsize_VectorBaseRotationAnimation)
    VectorBaseRotationAnimation__init_4(this, p_angleInfo, p_currentPoints, p_basicColor, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(VectorBaseRotationAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setIndex_1__hI(VectorBaseRotationAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_nextFrame_0%(this%)
    jm_next_0(VectorBaseRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_previousFrame_0%(this%)
    jm_previous_0(VectorBaseRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getSize_0%(this%)
    Return jr_alen(VectorBaseRotationAnimation__uget_currentPoints(this))
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_nextPointX%, l_nextPointY%, l_nextPoint%, l_point%, l_currentPointsFrame%
    Local l_size%, l_index%, jt_0%, l_e%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP_2__hOU(VectorBaseRotationAnimation__uget_basicSetColorUtil(this), l_graphics, VectorBaseRotationAnimation__uget_basicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_nextPointX = 0
        l_nextPointY = 0
        l_nextPoint = 0
        l_point = 0
        l_currentPointsFrame = jr_aget(VectorBaseRotationAnimation__uget_currentPoints(this), jm_getIndex_0(VectorBaseRotationAnimation__uget_circularIndexUtil(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_currentPointsFrame)
        l_index = (l_size - 2)
        Repeat
            l_index = l_index - 1
            If Not (l_index >= 0) Then Exit
            l_nextPoint = jr_aget(l_currentPointsFrame, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_point = jr_aget(l_currentPointsFrame, (l_index + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nextPointX = jr_aget(l_nextPoint, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_nextPointY = jr_aget(l_nextPoint, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_nextPointX <> 1000) Then
                jm_drawLine_4__hIIII(l_graphics, (jr_aget(l_point, 0) + l_x), (jr_aget(l_point, 1) + l_y), (l_nextPointX + l_x), (l_nextPointY + l_y))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_index = (l_index - 1)
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(VectorBaseRotationAnimation__uget_logUtil(this), jgetf_EXCEPTION(VectorBaseRotationAnimation__uget_commonStrings(this)), this, jr_str(jls_15a3e2b2ad3dc004), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getPoints_1__pI%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    Return jr_aget(VectorBaseRotationAnimation__uget_currentPoints(this), l_frame)
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_setPoints_1__pA%(this%, p_currentPoints%)
    Local l_currentPoints%
    l_currentPoints = p_currentPoints
    VectorBaseRotationAnimation__uset_currentPoints(this, l_currentPoints)
    VectorBaseRotationAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(VectorBaseRotationAnimation__uget_currentPoints(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_getBasicColorP_0%(this%)
    Return RotationAnimation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
Function VectorBaseRotationAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    RotationAnimation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_15a3e2b2ad3dc004 "paintVectors"

