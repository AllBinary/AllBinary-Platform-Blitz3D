; jpackage org.allbinary.animation.image
; jclass ImageArrayRotationAnimation extends ImageArrayBaseRotationAnimation
; jfield ImageArrayRotationAnimation expectedTotalFrames
Global ImageArrayRotationAnimation__sinit% = 0
Function ImageArrayRotationAnimation__clinit%()
    If (ImageArrayRotationAnimation__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimation__sinit = 1
    ImageArrayBaseRotationAnimation__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimation__s_createAnimation_2__pOO%(p_anyType%, p_animationBehavior%)
    Local l_anyType%, l_animationBehavior%, l_imageRotationAnimationInfo%
    ImageArrayRotationAnimation__clinit()
    l_anyType = p_anyType
    l_animationBehavior = p_animationBehavior
    l_imageRotationAnimationInfo = l_anyType
    Return ImageArrayRotationAnimation__new_4(jm_getImageArray_0(l_imageRotationAnimationInfo), jm_getAngleInfoP_0(l_imageRotationAnimationInfo), jm_getTotalAngle_0(l_imageRotationAnimationInfo), l_animationBehavior)
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimation__init_4%(this%, p_imageArray%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local l_imageArray%, l_angleInfo%, l_totalAngle%, l_animationBehavior%
    l_imageArray = p_imageArray
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    l_animationBehavior = p_animationBehavior
    ImageArrayBaseRotationAnimation__init_3(this, l_imageArray, l_angleInfo, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayRotationAnimation__initFields(this)
    jm_initImageArray_3__hAOI(this, l_imageArray, l_angleInfo, l_totalAngle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimation__new_4%(p_imageArray%, p_angleInfo%, p_totalAngle%, p_animationBehavior%)
    Local this%
    ImageArrayRotationAnimation__clinit()
    this = jnew(jcid_ImageArrayRotationAnimation, jsize_ImageArrayRotationAnimation)
    ImageArrayRotationAnimation__init_4(this, p_imageArray, p_angleInfo, p_totalAngle, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayRotationAnimation__m_initImageArray_3__pAOI%(this%, p_imageArray%, p_angleInfo%, p_totalAngle%)
    Local l_imageArray%, l_angleInfo%, l_totalAngle%
    l_imageArray = p_imageArray
    l_angleInfo = p_angleInfo
    l_totalAngle = p_totalAngle
    ImageArrayRotationAnimation__uset_expectedTotalFrames(this, jidiv(l_totalAngle, jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(ImageArrayRotationAnimation__uget_angleInfo(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(ImageArrayRotationAnimation__uget_angleInfo(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ImageArrayRotationAnimation__uget_expectedTotalFrames(this) <> jm_getSize_0(this)) Then
        jthrow(Exception__new_1(jr_str(jls_7944ba2615d6c8db)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayRotationAnimation__m_setImageArray_1__pA%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    ImageArrayBaseRotationAnimation__m_setImageArray_1__hA(this, l_imageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_adjustAngle_1__hI(ImageArrayRotationAnimation__uget_angleInfo(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7944ba2615d6c8db "Wrong Number of Frames"

