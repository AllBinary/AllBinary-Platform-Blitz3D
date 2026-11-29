; jpackage org.allbinary.animation.image
; jclass AllBinaryFlickerAndroidImageRotationAnimation extends ImageBaseRotationAnimation
; jfield AllBinaryFlickerAndroidImageRotationAnimation imageModifierUtil androidImageUtil matrix halfWidth halfHeight increment originalImage
Global AllBinaryFlickerAndroidImageRotationAnimation__sinit% = 0
Function AllBinaryFlickerAndroidImageRotationAnimation__clinit%()
    If (AllBinaryFlickerAndroidImageRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimation__sinit = 1
    ImageBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__initFields%(this%)
    AllBinaryFlickerAndroidImageRotationAnimation__uset_imageModifierUtil(this, ImageModifierUtil__s_getInstanceOrCreate_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimation__uset_androidImageUtil(this, AndroidImageUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimation__uset_matrix(this, Matrix__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__init_5%(this%, p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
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
    AllBinaryFlickerAndroidImageRotationAnimation__initFields(this)
    AllBinaryFlickerAndroidImageRotationAnimation__uset_originalImage(this, l_originalImage)
    AllBinaryFlickerAndroidImageRotationAnimation__uset_halfWidth(this, (jishr(jm_getWidth_0(l_image), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimation__uset_halfHeight(this, (jishr(jm_getHeight_0(l_image), 1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryFlickerAndroidImageRotationAnimation__uset_increment(this, (jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(AllBinaryFlickerAndroidImageRotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__new_5%(p_originalImage%, p_image%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    AllBinaryFlickerAndroidImageRotationAnimation__clinit()
    this = jnew(jcid_AllBinaryFlickerAndroidImageRotationAnimation, jsize_AllBinaryFlickerAndroidImageRotationAnimation)
    AllBinaryFlickerAndroidImageRotationAnimation__init_5(this, p_originalImage, p_image, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%, l_changed%, jt_0%
    l_basicColor = p_basicColor
    l_changed = 0
    jt_0 = (jm_getBasicColorP_0(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_intValue_0(jm_getBasicColorP_0(this)) <> jm_intValue_0(l_basicColor))
    EndIf
    If jt_0 Then
        jm_setColor_4__hOUIO(AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this), AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage(this), jm_getImage_0(this), 0, l_basicColor)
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
        jm_setRotate_3__hDDD(AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), 0, jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryFlickerAndroidImageRotationAnimation__m_changeBasicColor_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    jm_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__m_setAlpha_1__pI%(this%, p_alpha%)
    Local l_alpha%, l_changed%
    l_alpha = p_alpha
    l_changed = 0
    If (AllBinaryFlickerAndroidImageRotationAnimation__uget_alphaP(this) <> l_alpha) Then
        l_changed = 1
    EndIf
    ImageBaseRotationAnimation__m_setAlpha_1__hI(this, l_alpha)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAlpha_4__hOUIU(AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this), AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage(this), jm_getImage_0(this), 0, AllBinaryFlickerAndroidImageRotationAnimation__uget_alphaP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_changed <> 0) Then
        jm_setRotate_3__hDDD(AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), 0, jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryFlickerAndroidImageRotationAnimation__m_nextRotation_0%(this%)
    ImageBaseRotationAnimation__m_nextRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_increment(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryFlickerAndroidImageRotationAnimation__m_previousRotation_0%(this%)
    ImageBaseRotationAnimation__m_previousRotation_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), jl2d((0 - AllBinaryFlickerAndroidImageRotationAnimation__uget_increment(this))), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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
Function AllBinaryFlickerAndroidImageRotationAnimation__m_updateImage_0%(this%)
    jm_rotate_4__hUOOU(AllBinaryFlickerAndroidImageRotationAnimation__uget_androidImageUtil(this), jm_getImage_0(this), AllBinaryFlickerAndroidImageRotationAnimation__uget_originalImage(this), AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), jgetf_paint(AllBinaryFlickerAndroidImageRotationAnimation__uget_imageModifierUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryFlickerAndroidImageRotationAnimation__m_setFrame_1__pI%(this%, p_index%)
    Local l_index%, l_currentFrame%, l_newFrame%
    l_index = p_index
    l_currentFrame = jm_getIndex_0(AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIndex_1__hI(AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newFrame = jm_getIndex_0(AllBinaryFlickerAndroidImageRotationAnimation__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(AllBinaryFlickerAndroidImageRotationAnimation__uget_angleInfo(this), l_newFrame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRotate_3__hDDD(AllBinaryFlickerAndroidImageRotationAnimation__uget_matrix(this), jd((jf(jl2d(((l_newFrame - l_currentFrame)))) * jf(jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_increment(this))))), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfWidth(this)), jl2d(AllBinaryFlickerAndroidImageRotationAnimation__uget_halfHeight(this)))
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

