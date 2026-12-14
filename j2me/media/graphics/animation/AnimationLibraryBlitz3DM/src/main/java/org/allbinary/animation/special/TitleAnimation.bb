; jpackage org.allbinary.animation.special
; jclass TitleAnimation extends SpecialAnimation
; jfield TitleAnimation systemWrapper deltaX deltaY deltaZ basicColorArray dxArray dyArray widthP animationInterfaceArray sizeP y lastFrameStartTime displayInfoSingleton CLEAR_COLOR
Global TitleAnimation__sinit% = 0
Function TitleAnimation__clinit%()
    If (TitleAnimation__sinit <> 0) Then
        Return 0
    EndIf
    TitleAnimation__sinit = 1
    SpecialAnimation__clinit()
    Return 0
    Return 0
End Function
Function TitleAnimation__initFields%(this%)
    TitleAnimation__uset_systemWrapper(this, ABSystemWrapper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleAnimation__uset_displayInfoSingleton(this, DisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleAnimation__uset_CLEAR_COLOR(this, jgetf_CLEAR_COLOR(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__s_createAnimation_6__pAAAAII%(p_animationInterfaceArray%, p_basicColorArray%, p_dxArray%, p_dyArray%, p_y%, p_width%)
    Local l_animationInterfaceArray%, l_basicColorArray%, l_dxArray%, l_dyArray%, l_y%, l_width%
    TitleAnimation__clinit()
    l_animationInterfaceArray = p_animationInterfaceArray
    l_basicColorArray = p_basicColorArray
    l_dxArray = p_dxArray
    l_dyArray = p_dyArray
    l_y = p_y
    l_width = p_width
    Return TitleAnimation__new_7(l_animationInterfaceArray, l_basicColorArray, l_dxArray, l_dyArray, l_y, l_width, IndexedAnimationBehavior__new_2(1, 250))
    Return 0
    Return 0
End Function
Function TitleAnimation__init_7%(this%, p_animationInterfaceArray%, p_basicColorArray%, p_dxArray%, p_dyArray%, p_y%, p_width%, p_animationBehavior%)
    Local l_animationInterfaceArray%, l_basicColorArray%, l_dxArray%, l_dyArray%, l_y%, l_width%
    Local l_animationBehavior%
    l_animationInterfaceArray = p_animationInterfaceArray
    l_basicColorArray = p_basicColorArray
    l_dxArray = p_dxArray
    l_dyArray = p_dyArray
    l_y = p_y
    l_width = p_width
    l_animationBehavior = p_animationBehavior
    SpecialAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleAnimation__initFields(this)
    TitleAnimation__uset_lastFrameStartTime(this, jm_currentTimeMillis_0(TitleAnimation__uget_systemWrapper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleAnimation__uset_animationInterfaceArray(this, l_animationInterfaceArray)
    TitleAnimation__uset_sizeP(this, jr_alen(TitleAnimation__uget_animationInterfaceArray(this)))
    TitleAnimation__uset_basicColorArray(this, l_basicColorArray)
    TitleAnimation__uset_dxArray(this, l_dxArray)
    TitleAnimation__uset_dyArray(this, l_dyArray)
    TitleAnimation__uset_y(this, l_y)
    TitleAnimation__uset_widthP(this, l_width)
    jm_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__new_7%(p_animationInterfaceArray%, p_basicColorArray%, p_dxArray%, p_dyArray%, p_y%, p_width%, p_animationBehavior%)
    Local this%
    TitleAnimation__clinit()
    this = jnew(jcid_TitleAnimation, jsize_TitleAnimation)
    TitleAnimation__init_7(this, p_animationInterfaceArray, p_basicColorArray, p_dxArray, p_dyArray, p_y, p_width, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleAnimation__m_nextFrame_0%(this%)
    Local l_currentTime%, l_totalTimeElapsed%, l_indexedAnimationBehavior%
    l_currentTime = jm_currentTimeMillis_0(TitleAnimation__uget_systemWrapper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalTimeElapsed = (l_currentTime - TitleAnimation__uget_lastFrameStartTime(this))
    l_indexedAnimationBehavior = jm_getAnimationBehavior_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_totalTimeElapsed > jgetf_frameDelayTime(l_indexedAnimationBehavior)) Then
        jm_previousFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        TitleAnimation__uset_lastFrameStartTime(this, l_currentTime)
    EndIf
    If (jm_getFrame_0(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), 0)) = 0) Then
        jsetf_loopIndex(l_indexedAnimationBehavior, (jgetf_loopIndex(l_indexedAnimationBehavior) + 1))
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__m_isComplete_0%(this%)
    Local l_indexedAnimationBehavior%, jt_0%, jt_1%
    l_indexedAnimationBehavior = jm_getAnimationBehavior_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jgetf_loopTotal(l_indexedAnimationBehavior) = ($FFFFFFFF))
    If Not jt_0 Then
        jt_0 = (jgetf_loopIndex(l_indexedAnimationBehavior) < jgetf_loopTotal(l_indexedAnimationBehavior))
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_getFrame_0(this) <> 0)
    EndIf
    If jt_1 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function TitleAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function TitleAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), 0))
    Return 0
    Return 0
End Function
Function TitleAnimation__m_getFrame_0%(this%)
    Return jm_getFrame_0(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), 0))
    Return 0
    Return 0
End Function
Function TitleAnimation__m_setFrame_1__pI%(this%, p_frame%)
    Local l_frame%, l_index%, jfirst_N71363%
    l_frame = p_frame
    l_index = 0
    jfirst_N71363 = 1
    Repeat
        If (Not jfirst_N71363) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71363 = 0
        If (Not (l_index < TitleAnimation__uget_sizeP(this))) Then
            Exit
        EndIf
        jm_setFrame_1__hI(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), l_index), l_frame)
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
Function TitleAnimation__m_setLastFrame_0%(this%)
    jm_setFrame_1__hI(this, (jm_getSize_0(this) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__m_reset_0%(this%)
    Local l_indexedAnimationBehavior%
    jm_setLastFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_indexedAnimationBehavior = (jm_getAnimationBehavior_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_reset_0(l_indexedAnimationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__m_previousFrame_0%(this%)
    Local l_index%, jfirst_N71755%
    l_index = 0
    jfirst_N71755 = 1
    Repeat
        If (Not jfirst_N71755) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71755 = 0
        If (Not (l_index < TitleAnimation__uget_sizeP(this))) Then
            Exit
        EndIf
        jm_previousFrame_0(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), l_index))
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
Function TitleAnimation__m_paintFrameXY_4__pOIII%(this%, p_graphics%, p_frame%, p_x%, p_y%)
    Local l_graphics%, l_frame%, l_x%, l_y%
    l_graphics = p_graphics
    l_frame = p_frame
    l_x = p_x
    l_y = p_y
    jm_setFrame_1__hI(this, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_ax%, p_ay%)
    Local l_graphics%, l_ax%, l_ay%, l_x%, l_deltaX%, l_deltaY%, l_index%, jfirst_N72338%
    l_graphics = p_graphics
    l_ax = p_ax
    l_ay = p_ay
    l_x = 0
    If (TitleAnimation__uget_widthP(this) <> Integer__sget_MIN_VALUE()) Then
        l_x = (jidiv(((jm_getLastWidth_0(TitleAnimation__uget_displayInfoSingleton(this)) - TitleAnimation__uget_widthP(this))), 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_deltaX = 0
    l_deltaY = 0
    l_index = 0
    jfirst_N72338 = 1
    Repeat
        If (Not jfirst_N72338) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72338 = 0
        If (Not (l_index < TitleAnimation__uget_sizeP(this))) Then
            Exit
        EndIf
        l_deltaX = (jr_aget(TitleAnimation__uget_dxArray(this), l_index) + l_x)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_deltaY = (jr_aget(TitleAnimation__uget_dyArray(this), l_index) + TitleAnimation__uget_y(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jr_aget(TitleAnimation__uget_basicColorArray(this), l_index) <> TitleAnimation__uget_CLEAR_COLOR(this)) Then
            jm_setBasicColorP_2__hOO(TitleAnimation__uget_basicSetColorUtil(this), l_graphics, jr_aget(TitleAnimation__uget_basicColorArray(this), l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_paintXY_3__hOII__xGraphics_int_int(jr_aget(TitleAnimation__uget_animationInterfaceArray(this), l_index), l_graphics, l_deltaX, l_deltaY)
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

