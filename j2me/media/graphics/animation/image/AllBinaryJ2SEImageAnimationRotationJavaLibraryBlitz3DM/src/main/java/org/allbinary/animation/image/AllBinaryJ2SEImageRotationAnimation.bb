; jpackage org.allbinary.animation.image
; jclass AllBinaryJ2SEImageRotationAnimation extends ImageBaseRotationAnimation
; jfield AllBinaryJ2SEImageRotationAnimation imageRotationUtil imageModifierUtil realOriginalImage originalImageArray twoImages imageToShow bufferedImageIndex lastScaleX lastScaleY scaleX scaleY maxScaleX maxScaleY alphaProcessor setColorProcessor changeColorProcessor scaleProcessor
Global AllBinaryJ2SEImageRotationAnimation__sinit% = 0
Function AllBinaryJ2SEImageRotationAnimation__clinit%()
    If (AllBinaryJ2SEImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__sinit = 1
    ImageBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__initFields%(this%)
    AllBinaryJ2SEImageRotationAnimation__uset_imageRotationUtil(this, ImageRotationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_imageModifierUtil(this, ImageModifierUtil__s_getInstanceOrCreate_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_originalImageArray(this, jr_newArray(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_twoImages(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_lastScaleX(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_lastScaleY(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_scaleX(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_scaleY(this, 1065353216)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_alphaProcessor(this, ModifierBaseProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_setColorProcessor(this, ModifierBaseProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_changeColorProcessor(this, ModifierBaseProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_scaleProcessor(this, ScaleProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__init_5%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_originalImage%, l_image%, l_angleInfo%, l_totalAngle%, l_animationBehavior%
    l_originalImage = p_originalImage
    l_image = p_image
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    ImageBaseRotationAnimation__init_4(this, l_image, l_angleInfo, l_totalAngle, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__initFields(this)
    AllBinaryJ2SEImageRotationAnimation__uset_realOriginalImage(this, l_originalImage)
    jr_aset(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), 0, l_originalImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_imageToShow(this, l_image)
    jr_aset(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), 0, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), 1, jm_createImageForRotation_1__hO(ImageCopyUtil__s_getInstance_0(), l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__new_5%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    AllBinaryJ2SEImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryJ2SEImageRotationAnimation, jsize_AllBinaryJ2SEImageRotationAnimation)
    AllBinaryJ2SEImageRotationAnimation__init_5(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        AllBinaryJ2SEImageRotationAnimation__uset_setColorProcessor(this, SetColorProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getChangeBasicColor_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getChangeBasicColor_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_changeBasicColor_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        AllBinaryJ2SEImageRotationAnimation__uset_changeColorProcessor(this, ChangeColorProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (AllBinaryJ2SEImageRotationAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        AllBinaryJ2SEImageRotationAnimation__uset_alphaProcessor(this, AlphaProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_setScale_2__pDD%(this%, p_scaleX%, p_scaleY%)
    Local l_scaleX%, l_scaleY%, jt_0%
    l_scaleX = p_scaleX
    l_scaleY = p_scaleY
    AllBinaryJ2SEImageRotationAnimation__uset_scaleX(this, l_scaleX)
    AllBinaryJ2SEImageRotationAnimation__uset_scaleY(this, l_scaleY)
    jt_0 = (jf(AllBinaryJ2SEImageRotationAnimation__uget_scaleX(this)) <> jf(AllBinaryJ2SEImageRotationAnimation__uget_lastScaleX(this)))
    If Not jt_0 Then
        jt_0 = (jf(AllBinaryJ2SEImageRotationAnimation__uget_scaleY(this)) <> jf(AllBinaryJ2SEImageRotationAnimation__uget_lastScaleY(this)))
    EndIf
    If jt_0 Then
        jm_update_8__hOAAIDDDD(AllBinaryJ2SEImageRotationAnimation__uget_scaleProcessor(this), AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage(this), AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this), AllBinaryJ2SEImageRotationAnimation__uget_scaleX(this), AllBinaryJ2SEImageRotationAnimation__uget_scaleY(this), AllBinaryJ2SEImageRotationAnimation__uget_maxScaleX(this), AllBinaryJ2SEImageRotationAnimation__uget_maxScaleY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateImage_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    AllBinaryJ2SEImageRotationAnimation__uset_lastScaleX(this, AllBinaryJ2SEImageRotationAnimation__uget_scaleX(this))
    AllBinaryJ2SEImageRotationAnimation__uset_lastScaleY(this, AllBinaryJ2SEImageRotationAnimation__uget_scaleY(this))
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_setMaxScale_2__pDD%(this%, p_maxScaleX%, p_maxScaleY%)
    Local l_maxScaleX%, l_maxScaleY%
    l_maxScaleX = p_maxScaleX
    l_maxScaleY = p_maxScaleY
    AllBinaryJ2SEImageRotationAnimation__uset_maxScaleX(this, l_maxScaleX)
    AllBinaryJ2SEImageRotationAnimation__uset_maxScaleY(this, l_maxScaleY)
    jm_update_8__hOAAIDDDD(AllBinaryJ2SEImageRotationAnimation__uget_scaleProcessor(this), AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage(this), AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this), AllBinaryJ2SEImageRotationAnimation__uget_scaleX(this), AllBinaryJ2SEImageRotationAnimation__uget_scaleY(this), AllBinaryJ2SEImageRotationAnimation__uget_maxScaleX(this), AllBinaryJ2SEImageRotationAnimation__uget_maxScaleY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_nextRotation_0%(this%)
    ImageBaseRotationAnimation__m_nextRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_previousRotation_0%(this%)
    ImageBaseRotationAnimation__m_previousRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_updateImage_0%(this%)
    jm_rotateImage_3__hOOI(AllBinaryJ2SEImageRotationAnimation__uget_imageRotationUtil(this), jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), 0), jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this)), (jm_getAngle_0(AllBinaryJ2SEImageRotationAnimation__uget_angleInfo(this)) + 90))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateAlpha_5__hOUOIU(AllBinaryJ2SEImageRotationAnimation__uget_alphaProcessor(this), AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil(this), NullImage__sget_NULL_IMAGE(), jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this)), 0, AllBinaryJ2SEImageRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateColor_5__hOUOIU(AllBinaryJ2SEImageRotationAnimation__uget_setColorProcessor(this), AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil(this), NullImage__sget_NULL_IMAGE(), jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this)), 0, AllBinaryJ2SEImageRotationAnimation__uget_basicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateColor_5__hOUOIU(AllBinaryJ2SEImageRotationAnimation__uget_changeColorProcessor(this), AllBinaryJ2SEImageRotationAnimation__uget_imageModifierUtil(this), NullImage__sget_NULL_IMAGE(), jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this)), 0, AllBinaryJ2SEImageRotationAnimation__uget_changeBasicColorP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_swap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    ImageBaseRotationAnimation__m_setFrame_1__hI(this, l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_swap_0%(this%)
    AllBinaryJ2SEImageRotationAnimation__uset_imageToShow(this, jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryJ2SEImageRotationAnimation__uget_bufferedImageIndex(this) = 0) Then
        AllBinaryJ2SEImageRotationAnimation__uset_bufferedImageIndex(this, 1)
    Else
        AllBinaryJ2SEImageRotationAnimation__uset_bufferedImageIndex(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIIU(l_graphics, AllBinaryJ2SEImageRotationAnimation__uget_imageToShow(this), l_x, l_y, AllBinaryJ2SEImageRotationAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_close_0%(this%)
    Local l_disposalUtil%, l_size2%, l_index%, jfirst_N77868%, l_size%, jfirst_N78037%
    ImageBaseRotationAnimation__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_disposalUtil = DisposalUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this))
    l_index = 0
    jfirst_N77868 = 1
    Repeat
        If (Not jfirst_N77868) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77868 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this))
    l_index = 0
    jfirst_N78037 = 1
    Repeat
        If (Not jfirst_N78037) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78037 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, AllBinaryJ2SEImageRotationAnimation__uget_imageToShow(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryJ2SEImageRotationAnimation__m_finalize_0%(this%)
    Local l_disposalUtil%, l_size2%, l_index%, jfirst_N78386%, l_size%, jfirst_N78555%
    ImageBaseRotationAnimation__m_finalize_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_disposalUtil = DisposalUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jr_alen(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this))
    l_index = 0
    jfirst_N78386 = 1
    Repeat
        If (Not jfirst_N78386) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78386 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_twoImages(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this))
    l_index = 0
    jfirst_N78555 = 1
    Repeat
        If (Not jfirst_N78555) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78555 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_disposeImage_1__hO(l_disposalUtil, jr_aget(AllBinaryJ2SEImageRotationAnimation__uget_originalImageArray(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, AllBinaryJ2SEImageRotationAnimation__uget_realOriginalImage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_disposeImage_1__hO(l_disposalUtil, AllBinaryJ2SEImageRotationAnimation__uget_imageToShow(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

