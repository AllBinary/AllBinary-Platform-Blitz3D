; jpackage org.allbinary.animation.image
; jclass ImageAnimationSingletonInterfaceFactory extends SingletonAnimationInterfaceFactory
Global ImageAnimationSingletonInterfaceFactory__sinit% = 0
Function ImageAnimationSingletonInterfaceFactory__clinit%()
    If (ImageAnimationSingletonInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnimationSingletonInterfaceFactory__sinit = 1
    SingletonAnimationInterfaceFactory__clinit()
    Return 0
    Return 0
End Function
Function ImageAnimationSingletonInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageAnimationSingletonInterfaceFactory__init_3%(this%, p_animationInterface%, p_width%, p_height%)
    Local l_animationInterface%, l_width%, l_height%
    l_animationInterface = p_animationInterface
    l_width = p_width
    l_height = p_height
    SingletonAnimationInterfaceFactory__init_1(this, ImageAnimation__new_2(jm_getInstanceWH_3__hIIO__xint_int_Animation(AnimationFrameToImageUtil__s_getInstance_0(), l_width, l_height, l_animationInterface), AnimationBehavior__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnimationSingletonInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ImageAnimationSingletonInterfaceFactory__new_3%(p_animationInterface%, p_width%, p_height%)
    Local this%
    ImageAnimationSingletonInterfaceFactory__clinit()
    this = jnew(jcid_ImageAnimationSingletonInterfaceFactory, jsize_ImageAnimationSingletonInterfaceFactory)
    ImageAnimationSingletonInterfaceFactory__init_3(this, p_animationInterface, p_width, p_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

