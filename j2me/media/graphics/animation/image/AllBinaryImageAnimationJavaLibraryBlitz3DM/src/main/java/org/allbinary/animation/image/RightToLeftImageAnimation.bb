; jpackage org.allbinary.animation.image
; jclass RightToLeftImageAnimation extends ImageSegmentAnimation
; jfield RightToLeftImageAnimation startWidth currentWidth anchor
Global RightToLeftImageAnimation__sinit% = 0
Function RightToLeftImageAnimation__clinit%()
    If (RightToLeftImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    RightToLeftImageAnimation__sinit = 1
    ImageSegmentAnimation__clinit()
    Return 0
    Return 0
End Function
Function RightToLeftImageAnimation__initFields%(this%)
    RightToLeftImageAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RightToLeftImageAnimation__init_2%(this%, p_image%, p_animationBehavior%)
    Local l_image%, l_animationBehavior%
    l_image = p_image
    l_animationBehavior = p_animationBehavior
    ImageSegmentAnimation__init_3(this, l_image, PrimitiveIntUtil__s_getArrayInstance_0(), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RightToLeftImageAnimation__initFields(this)
    jm_setFrame_1__hI(this, (jm_getSize_0(this) - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RightToLeftImageAnimation__new_2%(p_image%, p_animationBehavior%)
    Local this%
    RightToLeftImageAnimation__clinit()
    this = jnew(jcid_RightToLeftImageAnimation, jsize_RightToLeftImageAnimation)
    RightToLeftImageAnimation__init_2(this, p_image, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RightToLeftImageAnimation__m_nextFrame_0%(this%)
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
Function RightToLeftImageAnimation__m_previousFrame_0%(this%)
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
Function RightToLeftImageAnimation__m_setFrame_1__pI%(this%, p_index%)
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
Function RightToLeftImageAnimation__m_update_0%(this%)
    RightToLeftImageAnimation__uset_startWidth(this, jidiv((jm_getDrawWidth_0(this) * jm_getFrame_0(this)), jm_getSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RightToLeftImageAnimation__uset_currentWidth(this, (jm_getDrawWidth_0(this) - RightToLeftImageAnimation__uget_startWidth(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RightToLeftImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawRegion_9__hUIIIIIIII(l_graphics, jm_getImage_0(this), RightToLeftImageAnimation__uget_startWidth(this), jm_getStartY_0(this), RightToLeftImageAnimation__uget_currentWidth(this), jm_getDrawHeight_0(this), Sprite__sget_TRANS_NONE(), (l_x + RightToLeftImageAnimation__uget_startWidth(this)), l_y, RightToLeftImageAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

