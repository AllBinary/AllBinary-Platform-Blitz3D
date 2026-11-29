; jpackage org.allbinary.animation.image
; jclass ImageArrayAnimation extends IndexedAnimation
; jfield ImageArrayAnimation imageArray totalFrames circularIndexUtil anchor
Global ImageArrayAnimation__sinit% = 0
Function ImageArrayAnimation__clinit%()
    If (ImageArrayAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__initFields%(this%)
    ImageArrayAnimation__uset_imageArray(this, NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimation__uset_circularIndexUtil(this, CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__init_2%(this%, p_imageArray%, p_animationBehavior%)
    Local l_imageArray%, l_animationBehavior%
    l_imageArray = p_imageArray
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimation__initFields(this)
    jm_setImageArray_1__hA(this, l_imageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__new_2%(p_imageArray%, p_animationBehavior%)
    Local this%
    ImageArrayAnimation__clinit()
    this = jnew(jcid_ImageArrayAnimation, jsize_ImageArrayAnimation)
    ImageArrayAnimation__init_2(this, p_imageArray, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_nextFrame_0%(this%)
    jm_next_0(ImageArrayAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_previousFrame_0%(this%)
    jm_previous_0(ImageArrayAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    jm_setIndex_1__hI(ImageArrayAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_getFrame_0%(this%)
    Return jm_getIndex_0(ImageArrayAnimation__uget_circularIndexUtil(this))
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_getSize_0%(this%)
    Return ImageArrayAnimation__uget_totalFrames(this)
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_getImage_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(ImageArrayAnimation__uget_imageArray(this), l_index)
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_getImageArray_0%(this%)
    Return ImageArrayAnimation__uget_imageArray(this)
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_setImageArray_1__pA%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    ImageArrayAnimation__uset_imageArray(this, l_imageArray)
    ImageArrayAnimation__uset_totalFrames(this, jr_alen(l_imageArray))
    ImageArrayAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(ImageArrayAnimation__uget_totalFrames(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIII(l_graphics, jr_aget(ImageArrayAnimation__uget_imageArray(this), jm_getIndex_0(ImageArrayAnimation__uget_circularIndexUtil(this))), l_x, l_y, ImageArrayAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

