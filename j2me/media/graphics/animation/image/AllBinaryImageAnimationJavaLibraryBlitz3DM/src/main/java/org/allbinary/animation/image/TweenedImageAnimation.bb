; jpackage org.allbinary.animation.image
; jclass TweenedImageAnimation extends IndexedAnimation
; jfield TweenedImageAnimation image dx dy totalFrames circularIndexUtil anchor
Global TweenedImageAnimation__sinit% = 0
Function TweenedImageAnimation__clinit%()
    If (TweenedImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    TweenedImageAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__initFields%(this%)
    TweenedImageAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__init_5%(this%, p_image%, p_dx%, p_dy%, p_totalFrames%, p_animationBehavior%)
    Local l_image%, l_dx%, l_dy%, l_totalFrames%, l_animationBehavior%
    l_image = p_image
    l_dx = p_dx
    l_dy = p_dy
    l_totalFrames = p_totalFrames
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TweenedImageAnimation__initFields(this)
    TweenedImageAnimation__uset_image(this, l_image)
    TweenedImageAnimation__uset_dx(this, l_dx)
    TweenedImageAnimation__uset_dy(this, l_dy)
    TweenedImageAnimation__uset_totalFrames(this, l_totalFrames)
    TweenedImageAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(TweenedImageAnimation__uget_totalFrames(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__new_5%(p_image%, p_dx%, p_dy%, p_totalFrames%, p_animationBehavior%)
    Local this%
    TweenedImageAnimation__clinit()
    this = jnew(jcid_TweenedImageAnimation, jsize_TweenedImageAnimation)
    TweenedImageAnimation__init_5(this, p_image, p_dx, p_dy, p_totalFrames, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TweenedImageAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_nextFrame_0%(this%)
    jm_next_0(TweenedImageAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_previousFrame_0%(this%)
    jm_previous_0(TweenedImageAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setIndex_1__hI(TweenedImageAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(TweenedImageAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_getSize_0%(this%)
    Return TweenedImageAnimation__uget_totalFrames(this)
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%, l_frame%, l_currentX%, l_currentY%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    l_frame = jm_getFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_currentX = (TweenedImageAnimation__uget_dx(this) * l_frame)
    l_currentY = (TweenedImageAnimation__uget_dy(this) * l_frame)
    jm_drawImage_4__hOIII(l_graphics, TweenedImageAnimation__uget_image(this), (l_x + l_currentX), (l_y + l_currentY), TweenedImageAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_close_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), TweenedImageAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TweenedImageAnimation__m_finalize_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), TweenedImageAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

