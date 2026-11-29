; jpackage org.allbinary.animation.image
; jclass TopToBottomImageAnimation extends ImageSegmentAnimation
; jfield TopToBottomImageAnimation currentHeight anchor
Global TopToBottomImageAnimation__sinit% = 0
Function TopToBottomImageAnimation__clinit%()
    If (TopToBottomImageAnimation__sinit <> 0) Then
        Return 0
    EndIf
    TopToBottomImageAnimation__sinit = 1
    ImageSegmentAnimation__clinit()
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__initFields%(this%)
    TopToBottomImageAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__init_3%(this%, p_image%, p_sequenceArray%, p_animationBehavior%)
    Local l_image%, l_sequenceArray%, l_animationBehavior%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_animationBehavior = p_animationBehavior
    ImageSegmentAnimation__init_3(this, l_image, l_sequenceArray, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TopToBottomImageAnimation__initFields(this)
    TopToBottomImageAnimation__uset_currentHeight(this, 0)
    If (jr_aget(jm_getSequence_0(this), 0) = ($FFFFFFFF)) Then
        jm_setFrame_1__hI(this, (jm_getSize_0(this) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__new_3%(p_image%, p_sequenceArray%, p_animationBehavior%)
    Local this%
    TopToBottomImageAnimation__clinit()
    this = jnew(jcid_TopToBottomImageAnimation, jsize_TopToBottomImageAnimation)
    TopToBottomImageAnimation__init_3(this, p_image, p_sequenceArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TopToBottomImageAnimation__m_nextFrame_0%(this%)
    If (jr_aget(jm_getSequence_0(this), 0) = ($FFFFFFFF)) Then
        ImageSegmentAnimation__m_previousFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        ImageSegmentAnimation__m_nextFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__m_previousFrame_0%(this%)
    If (jr_aget(jm_getSequence_0(this), 0) = ($FFFFFFFF)) Then
        ImageSegmentAnimation__m_nextFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        ImageSegmentAnimation__m_previousFrame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__m_setFrame_1__pI%(this%, p_index%)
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
Function TopToBottomImageAnimation__m_update_0%(this%)
    TopToBottomImageAnimation__uset_currentHeight(this, jidiv((jm_getDrawHeight_0(this) * jm_getFrame_0(this)), jm_getSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TopToBottomImageAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawRegion_9__hUIIIIIIII(l_graphics, jm_getImage_0(this), jm_getStartX_0(this), jm_getStartY_0(this), jm_getDrawWidth_0(this), TopToBottomImageAnimation__uget_currentHeight(this), Sprite__sget_TRANS_NONE(), l_x, l_y, TopToBottomImageAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

