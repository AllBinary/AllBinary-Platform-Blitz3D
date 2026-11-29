; jpackage org.allbinary.animation.image
; jclass ImageArrayBaseRotationAnimation extends RotationAnimation
; jfield ImageArrayBaseRotationAnimation imageModifierUtil originalImageArray imageArray currentImage totalFrames anchor
Global ImageArrayBaseRotationAnimation__sinit% = 0
Function ImageArrayBaseRotationAnimation__clinit%()
    If (ImageArrayBaseRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__sinit = 1
    RotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__initFields%(this%)
    ImageArrayBaseRotationAnimation__uset_imageModifierUtil(this, ImageModifierUtil__s_getInstanceOrCreate_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_imageArray(this, NullImage__sget_NULL_IMAGE_ARRAY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_anchor(this, Anchor__sget_TOP_LEFT())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__init_3%(this%, p_originalImageArray%, p_angleInfo%, p_animationBehavior%)
    Local l_originalImageArray%, l_angleInfo%, l_animationBehavior%
    l_originalImageArray = p_originalImageArray
    l_angleInfo = p_angleInfo
    l_animationBehavior = p_animationBehavior
    RotationAnimation__init_3(this, l_angleInfo, CircularIndexUtil__s_createInstance_1__hI(jidiv(360, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo)))), l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__initFields(this)
    ImageArrayBaseRotationAnimation__uset_originalImageArray(this, l_originalImageArray)
    jm_setImageArray_1__hU(this, jm_getImageArray_1__hA(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this), l_originalImageArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_currentImage(this, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), jm_getIndex_0(ImageArrayBaseRotationAnimation__uget_circularIndexUtil(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__new_3%(p_originalImageArray%, p_angleInfo%, p_animationBehavior%)
    Local this%
    ImageArrayBaseRotationAnimation__clinit()
    this = jnew(jcid_ImageArrayBaseRotationAnimation, jsize_ImageArrayBaseRotationAnimation)
    ImageArrayBaseRotationAnimation__init_3(this, p_originalImageArray, p_angleInfo, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_getAnimationSize_0%(this%)
    Return jm_getSize_0(this)
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_index%
    l_alpha = p_alpha
    If (ImageArrayBaseRotationAnimation__uget_alphaP(this) <> l_alpha) Then
        RotationAnimation__m_setAlpha_1__hI(this, l_alpha)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_reset_0(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = jm_getIndex_0(ImageArrayBaseRotationAnimation__uget_circularIndexUtil(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setAlpha_4__hOOIU(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this), jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index), jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index), l_index, ImageArrayBaseRotationAnimation__uget_alphaP(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_nextRotation_0%(this%)
    Local l_index%
    RotationAnimation__m_nextRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getIndex_0(ImageArrayBaseRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOOIU(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this), jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index), jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index), l_index, ImageArrayBaseRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_currentImage(this, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_previousRotation_0%(this%)
    Local l_index%
    RotationAnimation__m_previousRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getIndex_0(ImageArrayBaseRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOOIU(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this), jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index), jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index), l_index, ImageArrayBaseRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_currentImage(this, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_setFrame_1__pI%(this%, p_index2%)
    Local l_index2%, l_index%
    l_index2 = p_index2
    RotationAnimation__m_setFrame_1__hI(this, l_index2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jm_getIndex_0(ImageArrayBaseRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOOIU(ImageArrayBaseRotationAnimation__uget_imageModifierUtil(this), jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index), jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index), l_index, ImageArrayBaseRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayBaseRotationAnimation__uset_currentImage(this, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_setSequence_1__pA%(this%, p_sequence%)
    Local l_sequence%
    l_sequence = p_sequence
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_getSequence_0%(this%)
    Return PrimitiveIntUtil__s_getArrayInstance_0()
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_setImageArray_1__pA%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    ImageArrayBaseRotationAnimation__uset_imageArray(this, l_imageArray)
    ImageArrayBaseRotationAnimation__uset_totalFrames(this, jr_alen(l_imageArray))
    ImageArrayBaseRotationAnimation__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(ImageArrayBaseRotationAnimation__uget_totalFrames(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIII(l_graphics, ImageArrayBaseRotationAnimation__uget_currentImage(this), l_x, l_y, ImageArrayBaseRotationAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_close_0%(this%)
    Local l_disposalUtil%, l_size2%, l_index%, jfirst_N75155%, l_size%, jfirst_N75324%
    l_disposalUtil = DisposalUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(ImageArrayBaseRotationAnimation__uget_imageArray(this))
    l_index = 0
    jfirst_N75155 = 1
    Repeat
        If (Not jfirst_N75155) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75155 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(ImageArrayBaseRotationAnimation__uget_originalImageArray(this))
    l_index = 0
    jfirst_N75324 = 1
    Repeat
        If (Not jfirst_N75324) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75324 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, ImageArrayBaseRotationAnimation__uget_currentImage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayBaseRotationAnimation__m_finalize_0%(this%)
    Local l_disposalUtil%, l_size2%, l_index%, jfirst_N75613%, l_size%, jfirst_N75782%
    l_disposalUtil = DisposalUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(ImageArrayBaseRotationAnimation__uget_imageArray(this))
    l_index = 0
    jfirst_N75613 = 1
    Repeat
        If (Not jfirst_N75613) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75613 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(ImageArrayBaseRotationAnimation__uget_imageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(ImageArrayBaseRotationAnimation__uget_originalImageArray(this))
    l_index = 0
    jfirst_N75782 = 1
    Repeat
        If (Not jfirst_N75782) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75782 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(ImageArrayBaseRotationAnimation__uget_originalImageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, ImageArrayBaseRotationAnimation__uget_currentImage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

