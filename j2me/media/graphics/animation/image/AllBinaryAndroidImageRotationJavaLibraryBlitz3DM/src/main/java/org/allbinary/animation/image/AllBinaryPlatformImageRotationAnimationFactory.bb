; jpackage org.allbinary.animation.image
; jclass AllBinaryPlatformImageRotationAnimationFactory extends AllBinaryAndroidImageRotationAnimationFactory
Global AllBinaryPlatformImageRotationAnimationFactory__sinit% = 0
Function AllBinaryPlatformImageRotationAnimationFactory__clinit%()
    If (AllBinaryPlatformImageRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryPlatformImageRotationAnimationFactory__sinit = 1
    AllBinaryAndroidImageRotationAnimationFactory__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryPlatformImageRotationAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryPlatformImageRotationAnimationFactory__init_6%(this%, p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local l_image%, l_width%, l_height%, l_angleIncrement%, l_animationBehaviorFactory%, l_resizeCanvasForRotation%
    l_image = p_image
    l_width = p_width
    l_height = p_height
    l_angleIncrement = p_angleIncrement
    l_animationBehaviorFactory = p_animationBehaviorFactory
    l_resizeCanvasForRotation = p_resizeCanvasForRotation
    AllBinaryAndroidImageRotationAnimationFactory__init_6(this, l_image, l_width, l_height, l_angleIncrement, l_animationBehaviorFactory, l_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryPlatformImageRotationAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryPlatformImageRotationAnimationFactory__new_6%(p_image%, p_width%, p_height%, p_angleIncrement%, p_animationBehaviorFactory%, p_resizeCanvasForRotation%)
    Local this%
    AllBinaryPlatformImageRotationAnimationFactory__clinit()
    this = jnew(jcid_AllBinaryPlatformImageRotationAnimationFactory, jsize_AllBinaryPlatformImageRotationAnimationFactory)
    AllBinaryPlatformImageRotationAnimationFactory__init_6(this, p_image, p_width, p_height, p_angleIncrement, p_animationBehaviorFactory, p_resizeCanvasForRotation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

