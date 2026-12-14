; jpackage org.allbinary.animation
; jclass VectorAnimation extends IndexedAnimation implements VectorAnimationInterface
; jfield VectorAnimation currentPoints circularIndexUtil
Global VectorAnimation__sinit% = 0
Function VectorAnimation__clinit%()
    If (VectorAnimation__sinit <> 0) Then
        Return 0
    EndIf
    VectorAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function VectorAnimation__initFields%(this%)
    VectorAnimation__uset_currentPoints(this, jgetf_NULL_INT_ARRAY_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__s_createVectorAnimation_3__pAOO%(p_currentPoints2%, p_basicColor%, p_animationBehavior%)
    Local l_currentPoints2%, l_basicColor%, l_animationBehavior%, l_currentPoints%, l_size%
    Local l_index%, jfirst_N69151%
    VectorAnimation__clinit()
    l_currentPoints2 = p_currentPoints2
    l_basicColor = p_basicColor
    l_animationBehavior = p_animationBehavior
    l_currentPoints = jr_newArray3(1, jr_alen(l_currentPoints2), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_currentPoints2)
    l_index = 0
    jfirst_N69151 = 1
    Repeat
        If (Not jfirst_N69151) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69151 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(jr_aget(jr_aget(l_currentPoints, 0), l_index), 0, jr_aget(jr_aget(l_currentPoints2, l_index), 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(jr_aget(jr_aget(l_currentPoints, 0), l_index), 1, jr_aget(jr_aget(l_currentPoints2, l_index), 1))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VectorAnimation__new_3(l_currentPoints, l_basicColor, l_animationBehavior)
    Return 0
    Return 0
End Function
Function VectorAnimation__init_3%(this%, p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local l_currentPoints%, l_basicColor%, l_animationBehavior%
    l_currentPoints = p_currentPoints
    l_basicColor = p_basicColor
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorAnimation__initFields(this)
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
Function VectorAnimation__new_3%(p_currentPoints%, p_basicColor%, p_animationBehavior%)
    Local this%
    VectorAnimation__clinit()
    this = jnew(jcid_VectorAnimation, jsize_VectorAnimation)
    VectorAnimation__init_3(this, p_currentPoints, p_basicColor, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getChangeBasicColor_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getChangeBasicColor_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_changeBasicColor_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (VectorAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    IndexedAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_updateModifiers_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setMaxScale_2__pDD%(this%, p_maxScaleX%, p_maxScaleY%)
    Local l_maxScaleX%, l_maxScaleY%
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    Return 0
    Return 0
End Function
Function VectorAnimation__m_updateModifiers_0%(this%)
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getSize_0%(this%)
    Return jr_alen(VectorAnimation__uget_currentPoints(this))
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function VectorAnimation__m_nextFrame_0%(this%)
    jm_next_0(VectorAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_previousFrame_0%(this%)
    jm_previous_0(VectorAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_paintVectors_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_nextPointX%, l_nextPointY%, l_nextPoint%, l_point%, l_currentPointsFrame%
    Local l_size%, l_index%, jt_0%, l_e%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Repeat
        l_nextPointX = 0
        l_nextPointY = 0
        l_nextPoint = 0
        l_point = 0
        l_currentPointsFrame = jr_aget(VectorAnimation__uget_currentPoints(this), jm_getIndex_0(VectorAnimation__uget_circularIndexUtil(this)))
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
        jm_put_4__hSOSU(VectorAnimation__uget_logUtil(this), jgetf_EXCEPTION(VectorAnimation__uget_commonStrings(this)), this, jr_str(jls_15a3e2b2ad3dc004), l_e)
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
Function VectorAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_setBasicColorP_2__hOU(VectorAnimation__uget_basicSetColorUtil(this), l_graphics, VectorAnimation__uget_basicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintVectors_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(VectorAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setIndex_1__hI(VectorAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getPoints_1__pI%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    Return jr_aget(VectorAnimation__uget_currentPoints(this), l_frame)
    Return 0
    Return 0
End Function
Function VectorAnimation__m_setPoints_1__pA%(this%, p_currentPoints%)
    Local l_currentPoints%
    l_currentPoints = p_currentPoints
    VectorAnimation__uset_currentPoints(this, l_currentPoints)
    VectorAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(jr_alen(l_currentPoints)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorAnimation__m_getBasicColorP_0%(this%)
    Return IndexedAnimation__m_getBasicColorP_0(this)
    Return 0
    Return 0
End Function
; jstr jls_15a3e2b2ad3dc004 "paintVectors"

