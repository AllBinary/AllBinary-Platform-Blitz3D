; jpackage org.allbinary.animation.image
; jclass AllBinaryNoFlickerAndroidImageRotationAnimation extends ImageBaseRotationAnimation
; jfield AllBinaryNoFlickerAndroidImageRotationAnimation imageModifierUtil androidImageUtil matrix halfWidth halfHeight increment originalImage twoImages imageToShow bufferedImageIndex
Global AllBinaryNoFlickerAndroidImageRotationAnimation__sinit% = 0
Function AllBinaryNoFlickerAndroidImageRotationAnimation__clinit%()
    If (AllBinaryNoFlickerAndroidImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__sinit = 1
    ImageBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__initFields%(this%)
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageModifierUtil(this, ImageModifierUtil__s_getInstanceOrCreate_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_androidImageUtil(this, AndroidImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_matrix(this, Matrix__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_twoImages(this, jr_newArray(2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__init_5%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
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
    AllBinaryNoFlickerAndroidImageRotationAnimation__initFields(this)
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_originalImage(this, l_originalImage)
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_halfWidth(this, (jishr(jm_getWidth_0(l_image), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_halfHeight(this, (jishr(jm_getHeight_0(l_image), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_increment(this, (jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageToShow(this, l_image)
    jr_aset(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages(this), 0, l_image)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages(this), 1, jm_createImage_1__hO(ImageCopyUtil__s_getInstance_0(), l_image))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__new_5%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    AllBinaryNoFlickerAndroidImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryNoFlickerAndroidImageRotationAnimation, jsize_AllBinaryNoFlickerAndroidImageRotationAnimation)
    AllBinaryNoFlickerAndroidImageRotationAnimation__init_5(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        jm_setColor_4__hOOIO(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow(this), 0, l_basicColor)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_setRotate_3__hDDD(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), 0, jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOOIU(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow(this), 0, AllBinaryNoFlickerAndroidImageRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_setRotate_3__hDDD(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), 0, jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_nextRotation_0%(this%)
    ImageBaseRotationAnimation__m_nextRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_previousRotation_0%(this%)
    ImageBaseRotationAnimation__m_previousRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), jl2d((0 - AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment(this))), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_updateImage_0%(this%)
    jm_rotate_4__hOOOU(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_androidImageUtil(this), jr_aget(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex(this)), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_originalImage(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), jgetf_paint(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%, l_currentFrame%, l_newFrame%
    l_index = p_index
    l_currentFrame = jm_getIndex_0(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIndex_1__hI(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newFrame = jm_getIndex_0(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_angleInfo(this), l_newFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_matrix(this), jd((jf(jl2d(((l_newFrame - l_currentFrame)))) * jf(jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_increment(this))))), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_swap_0%(this%)
    AllBinaryNoFlickerAndroidImageRotationAnimation__uset_imageToShow(this, jr_aget(AllBinaryNoFlickerAndroidImageRotationAnimation__uget_twoImages(this), AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryNoFlickerAndroidImageRotationAnimation__uget_bufferedImageIndex(this) = 0) Then
        AllBinaryNoFlickerAndroidImageRotationAnimation__uset_bufferedImageIndex(this, 1)
    Else
        AllBinaryNoFlickerAndroidImageRotationAnimation__uset_bufferedImageIndex(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryNoFlickerAndroidImageRotationAnimation__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    jm_drawImage_4__hOIIU(l_graphics, AllBinaryNoFlickerAndroidImageRotationAnimation__uget_imageToShow(this), l_x, l_y, AllBinaryNoFlickerAndroidImageRotationAnimation__uget_anchor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

