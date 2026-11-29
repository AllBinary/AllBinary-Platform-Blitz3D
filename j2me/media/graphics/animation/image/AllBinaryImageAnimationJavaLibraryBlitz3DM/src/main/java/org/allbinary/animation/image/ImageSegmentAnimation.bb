; jpackage org.allbinary.animation.image
; jclass ImageSegmentAnimation extends ImageAnimation
; jfield ImageSegmentAnimation startX startY drawWidth drawHeight circularIndexUtil sequenceArray
Global ImageSegmentAnimation__sinit% = 0
Function ImageSegmentAnimation__clinit%()
    If (ImageSegmentAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageSegmentAnimation__sinit = 1
    ImageAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__init_3%(this%, p_image%, p_sequenceArray%, p_animationBehavior%)
    Local l_image%, l_sequenceArray%, l_animationBehavior%
    l_image = p_image
    l_sequenceArray = p_sequenceArray
    l_animationBehavior = p_animationBehavior
    ImageAnimation__init_2(this, l_image, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSegmentAnimation__initFields(this)
    ImageSegmentAnimation__uset_startX(this, 0)
    ImageSegmentAnimation__uset_startY(this, 0)
    ImageSegmentAnimation__uset_drawWidth(this, jm_getWidth_0(jm_getImage_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSegmentAnimation__uset_drawHeight(this, jm_getHeight_0(jm_getImage_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSegmentAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(ImageSegmentAnimation__uget_drawHeight(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageSegmentAnimation__uset_sequenceArray(this, l_sequenceArray)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__new_3%(p_image%, p_sequenceArray%, p_animationBehavior%)
    Local this%
    ImageSegmentAnimation__clinit()
    this = jnew(jcid_ImageSegmentAnimation, jsize_ImageSegmentAnimation)
    ImageSegmentAnimation__init_3(this, p_image, p_sequenceArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageSegmentAnimation__m_nextFrame_0%(this%)
    jm_next_0(ImageSegmentAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_previousFrame_0%(this%)
    jm_previous_0(ImageSegmentAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setIndex_1__hI(ImageSegmentAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(ImageSegmentAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getSize_0%(this%)
    Return jm_getSize_0(ImageSegmentAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setSequence_1__pA%(this%, p_sequenceArray%)
    Local l_sequenceArray%
    l_sequenceArray = p_sequenceArray
    ImageSegmentAnimation__uset_sequenceArray(this, l_sequenceArray)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getSequence_0%(this%)
    Return ImageSegmentAnimation__uget_sequenceArray(this)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getStartX_0%(this%)
    Return ImageSegmentAnimation__uget_startX(this)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setStartX_1__pI%(this%, p_startX%)
    Local l_startX%
    l_startX = p_startX
    ImageSegmentAnimation__uset_startX(this, l_startX)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getStartY_0%(this%)
    Return ImageSegmentAnimation__uget_startY(this)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setStartY_1__pI%(this%, p_startY%)
    Local l_startY%
    l_startY = p_startY
    ImageSegmentAnimation__uset_startY(this, l_startY)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getDrawWidth_0%(this%)
    Return ImageSegmentAnimation__uget_drawWidth(this)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setDrawWidth_1__pI%(this%, p_drawWidth%)
    Local l_drawWidth%
    l_drawWidth = p_drawWidth
    ImageSegmentAnimation__uset_drawWidth(this, l_drawWidth)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_getDrawHeight_0%(this%)
    Return ImageSegmentAnimation__uget_drawHeight(this)
    Return 0
    Return 0
End Function
Function ImageSegmentAnimation__m_setDrawHeight_1__pI%(this%, p_drawHeight%)
    Local l_drawHeight%
    l_drawHeight = p_drawHeight
    ImageSegmentAnimation__uset_drawHeight(this, l_drawHeight)
    Return 0
    Return 0
End Function

