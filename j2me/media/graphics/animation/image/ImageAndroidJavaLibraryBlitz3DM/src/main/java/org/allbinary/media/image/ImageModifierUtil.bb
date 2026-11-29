; jpackage org.allbinary.media.image
; jclass ImageModifierUtil extends Object
; jfield ImageModifierUtil paint
Global ImageModifierUtil__sinit% = 0
Function ImageModifierUtil__clinit%()
    If (ImageModifierUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageModifierUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__initFields%(this%)
    ImageModifierUtil__uset_paint(this, Paint__new_1(Paint__sget_ANTI_ALIAS_FLAG()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageModifierUtil__initFields(this)
    Return 0
End Function
Function ImageModifierUtil__new_0%()
    Local this%
    ImageModifierUtil__clinit()
    this = jnew(jcid_ImageModifierUtil, jsize_ImageModifierUtil)
    ImageModifierUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageModifierUtil__s_getInstanceOrCreate_0%()
    ImageModifierUtil__clinit()
    Return ImageModifierUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    jm_setColorFilter_1__hO(ImageModifierUtil__uget_paint(this), PorterDuffColorFilter__new_2(jm_intValue_0(l_basicColor), jgetf_SRC_IN(PorterDuff__sget_Mode())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_changeColor_4__pOOIO%(this%, p_unusedOriginalImage%, p_image%, p_imageIndex%, p_basicColor%)
    Local l_unusedOriginalImage%, l_image%, l_imageIndex%, l_basicColor%
    l_unusedOriginalImage = p_unusedOriginalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_basicColor = p_basicColor
    jm_setColorFilter_1__hO(ImageModifierUtil__uget_paint(this), PorterDuffColorFilter__new_2(jm_intValue_0(l_basicColor), jgetf_SRC_IN(PorterDuff__sget_Mode())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_setAlpha_4__pOOII%(this%, p_originalImage%, p_image%, p_imageIndex%, p_alphaInt%)
    Local l_originalImage%, l_image%, l_imageIndex%, l_alphaInt%
    l_originalImage = p_originalImage
    l_image = p_image
    l_imageIndex = p_imageIndex
    l_alphaInt = p_alphaInt
    If (l_alphaInt <> jm_getAlpha_0(ImageModifierUtil__uget_paint(this))) Then
        jm_setAlpha_1__hI(ImageModifierUtil__uget_paint(this), l_alphaInt)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_getImageArray_1__pA%(this%, p_originalImageArray%)
    Local l_originalImageArray%
    l_originalImageArray = p_originalImageArray
    Return l_originalImageArray
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_handleImage_3__pAIO%(this%, p_imageArray%, p_index%, p_image%)
    Local l_imageArray%, l_index%, l_image%
    l_imageArray = p_imageArray
    l_index = p_index
    l_image = p_image
    Return 0
    Return 0
End Function
Function ImageModifierUtil__m_reset_0%(this%)
    Return 0
    Return 0
End Function

