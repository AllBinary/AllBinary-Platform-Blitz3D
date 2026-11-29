; jpackage org.allbinary.animation.image
; jclass ImageArraySingletonAnimationInterfaceFactory extends SingletonAnimationInterfaceFactory
Global ImageArraySingletonAnimationInterfaceFactory__sinit% = 0
Function ImageArraySingletonAnimationInterfaceFactory__clinit%()
    If (ImageArraySingletonAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageArraySingletonAnimationInterfaceFactory__sinit = 1
    SingletonAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function ImageArraySingletonAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageArraySingletonAnimationInterfaceFactory__init_1%(this%, p_imageArray%)
    Local l_imageArray%
    l_imageArray = p_imageArray
    SingletonAnimationInterfaceFactory__init_1(this, ImageArrayAnimation__new_2(l_imageArray, AnimationBehavior__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArraySingletonAnimationInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ImageArraySingletonAnimationInterfaceFactory__new_1%(p_imageArray%)
    Local this%
    ImageArraySingletonAnimationInterfaceFactory__clinit()
    this = jnew(jcid_ImageArraySingletonAnimationInterfaceFactory, jsize_ImageArraySingletonAnimationInterfaceFactory)
    ImageArraySingletonAnimationInterfaceFactory__init_1(this, p_imageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

