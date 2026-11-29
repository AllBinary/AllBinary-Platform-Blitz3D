; jpackage org.allbinary.animation.image
; jclass BottomToTopImageAnimation extends ImageSegmentAnimation
; jfield BottomToTopImageAnimation startHeight currentHeight anchor
Global BottomToTopImageAnimation__sinit% = 0
Function BottomToTopImageAnimation__clinit%()
    If (BottomToTopImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    BottomToTopImageAnimation__sinit = 1
    ImageSegmentAnimation__clinit()
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__initFields%(this%)
    BottomToTopImageAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__init_2%(this%, p_image%, p_animationBehavior%)
    Local l_image%, l_animationBehavior%
    l_image = p_image
    l_animationBehavior = p_animationBehavior
    ImageSegmentAnimation__init_3(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BottomToTopImageAnimation__initFields(this)
    jm_setFrame_1__hI(this, (jm_getSize_0(this) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__new_2%(p_image%, p_animationBehavior%)
    Local this%
    BottomToTopImageAnimation__clinit()
    this = jnew(jcid_BottomToTopImageAnimation, jsize_BottomToTopImageAnimation)
    BottomToTopImageAnimation__init_2(this, p_image, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BottomToTopImageAnimation__m_nextFrame_0%(this%)
    ImageSegmentAnimation__m_previousFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__m_previousFrame_0%(this%)
    ImageSegmentAnimation__m_nextFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    ImageSegmentAnimation__m_setFrame_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__m_update_0%(this%)
    BottomToTopImageAnimation__uset_startHeight(this, jidiv((jm_getDrawHeight_0(this) * jm_getFrame_0(this)), jm_getSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BottomToTopImageAnimation__uset_currentHeight(this, (jm_getDrawHeight_0(this) - BottomToTopImageAnimation__uget_startHeight(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BottomToTopImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawRegion_9__hUIIIIIIII(l_graphics, jm_getImage_0(this), jm_getStartX_0(this), BottomToTopImageAnimation__uget_startHeight(this), jm_getDrawWidth_0(this), BottomToTopImageAnimation__uget_currentHeight(this), Sprite__sget_TRANS_NONE(), l_x, (l_y + BottomToTopImageAnimation__uget_startHeight(this)), BottomToTopImageAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

