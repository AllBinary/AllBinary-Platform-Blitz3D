; jpackage org.allbinary.animation.image
; jclass ImageArraySpecialAnimation extends ImageArrayAnimation implements SpecialAnimationInterface
; jfield ImageArraySpecialAnimation timeDelayHelper loopCount loopCountTotal
Global ImageArraySpecialAnimation__sinit% = 0
Function ImageArraySpecialAnimation__clinit%()
    If (ImageArraySpecialAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageArraySpecialAnimation__sinit = 1
    ImageArrayAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__initFields%(this%)
    ImageArraySpecialAnimation__uset_timeDelayHelper(this, TimeDelayHelper__new_1(270))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArraySpecialAnimation__uset_loopCount(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArraySpecialAnimation__uset_loopCountTotal(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__init_2%(this%, p_imageArray%, p_animationBehavior%)
    Local l_imageArray%, l_animationBehavior%
    l_imageArray = p_imageArray
    l_animationBehavior = p_animationBehavior
    ImageArrayAnimation__init_2(this, l_imageArray, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArraySpecialAnimation__initFields(this)
    jm_reset_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__new_2%(p_imageArray%, p_animationBehavior%)
    Local this%
    ImageArraySpecialAnimation__clinit()
    this = jnew(jcid_ImageArraySpecialAnimation, jsize_ImageArraySpecialAnimation)
    ImageArraySpecialAnimation__init_2(this, p_imageArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArraySpecialAnimation__m_getLoopCount_0%(this%)
    Return ImageArraySpecialAnimation__uget_loopCount(this)
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__m_setLastFrame_0%(this%)
    jm_setIndex_1__hI(ImageArraySpecialAnimation__uget_circularIndexUtil(this), (jm_getSize_0(ImageArraySpecialAnimation__uget_circularIndexUtil(this)) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__m_reset_0%(this%)
    jm_setFrame_1__hI(this, (jm_getSize_0(this) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArraySpecialAnimation__uset_loopCount(this, 0)
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__m_nextFrame_0%(this%)
    If (jm_getFrame_0(this) > 0) Then
        If (jm_isTime_1__hL(ImageArraySpecialAnimation__uget_timeDelayHelper(this), jgetf_startTime(GameTickTimeDelayHelperFactory__s_getInstance_0())) <> 0) Then
            jm_previousFrame_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_getFrame_0(this) = 0) Then
                ImageArraySpecialAnimation__uset_loopCount(this, (ImageArraySpecialAnimation__uget_loopCount(this) + 1))
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__m_isComplete_0%(this%)
    Local jt_0%
    jt_0 = (ImageArraySpecialAnimation__uget_loopCount(this) < ImageArraySpecialAnimation__uget_loopCountTotal(this))
    If Not jt_0 Then
        jt_0 = (jm_getFrame_0(this) <> 0)
    EndIf
    If jt_0 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function ImageArraySpecialAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_x = (jm_getLastHalfWidth_0(DisplayInfoSingleton__s_getInstance_0()) - (jishr(jm_getWidth_0(jm_getImage_1__hI(this, jm_getIndex_0(ImageArraySpecialAnimation__uget_circularIndexUtil(this)))), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = 5
    ImageArrayAnimation__m_paintXY_3__hOII__xGraphics_int_int(this, l_graphics, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

