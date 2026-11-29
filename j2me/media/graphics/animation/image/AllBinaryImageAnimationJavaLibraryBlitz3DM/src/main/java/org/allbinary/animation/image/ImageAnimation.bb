; jpackage org.allbinary.animation.image
; jclass ImageAnimation extends IndexedAnimation
; jfield ImageAnimation image anchor
Global ImageAnimation__sinit% = 0
Function ImageAnimation__clinit%()
    If (ImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageAnimation__initFields%(this%)
    ImageAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnimation__init_2%(this%, p_image%, p_animationBehavior%)
    Local l_image%, l_animationBehavior%
    l_image = p_image
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnimation__initFields(this)
    ImageAnimation__uset_image(this, l_image)
    Return 0
    Return 0
End Function
Function ImageAnimation__new_2%(p_image%, p_animationBehavior%)
    Local this%
    ImageAnimation__clinit()
    this = jnew(jcid_ImageAnimation, jsize_ImageAnimation)
    ImageAnimation__init_2(this, p_image, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function ImageAnimation__m_nextFrame_0%(this%)
    Return 0
    Return 0
End Function
Function ImageAnimation__m_previousFrame_0%(this%)
    Return 0
    Return 0
End Function
Function ImageAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return 0
    Return 0
End Function
Function ImageAnimation__m_getFrame_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ImageAnimation__m_getSize_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function ImageAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function ImageAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function ImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIII(l_graphics, ImageAnimation__uget_image(this), l_x, l_y, ImageAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnimation__m_getImage_0%(this%)
    Return ImageAnimation__uget_image(this)
    Return 0
    Return 0
End Function
Function ImageAnimation__m_close_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), ImageAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnimation__m_finalize_0%(this%)
    jm_disposeImage_1__hO(DisposalUtil__s_getInstance_0(), ImageAnimation__uget_image(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

