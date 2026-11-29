; jpackage org.allbinary.animation.image
; jclass ImageArrayAnimationFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield ImageArrayAnimationFactory dx dy imageArray animationBehaviorFactory
Global ImageArrayAnimationFactory__sinit% = 0
Function ImageArrayAnimationFactory__clinit%()
    If (ImageArrayAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageArrayAnimationFactory__initFields%(this%)
    ImageArrayAnimationFactory__uset_dx(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimationFactory__uset_dy(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimationFactory__init_4%(this%, p_imageArray%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local l_imageArray%, l_dx%, l_dy%, l_animationBehaviorFactory%
    l_imageArray = p_imageArray
    l_dx = p_dx
    l_dy = p_dy
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageArrayAnimationFactory__initFields(this)
    ImageArrayAnimationFactory__uset_imageArray(this, l_imageArray)
    ImageArrayAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    ImageArrayAnimationFactory__uset_dx(this, l_dx)
    ImageArrayAnimationFactory__uset_dy(this, l_dy)
    Return 0
    Return 0
End Function
Function ImageArrayAnimationFactory__new_4%(p_imageArray%, p_dx%, p_dy%, p_animationBehaviorFactory%)
    Local this%
    ImageArrayAnimationFactory__clinit()
    this = jnew(jcid_ImageArrayAnimationFactory, jsize_ImageArrayAnimationFactory)
    ImageArrayAnimationFactory__init_4(this, p_imageArray, p_dx, p_dy, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageArrayAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, jt_0%
    l_instanceId = p_instanceId
    jt_0 = (ImageArrayAnimationFactory__uget_dx(this) <> 0)
    If Not jt_0 Then
        jt_0 = (ImageArrayAnimationFactory__uget_dy(this) <> 0)
    EndIf
    If jt_0 Then
        Return AdjustedImageArrayAnimation__new_4(ImageArrayAnimationFactory__uget_imageArray(this), ImageArrayAnimationFactory__uget_dx(this), ImageArrayAnimationFactory__uget_dy(this), jm_getOrCreateInstance_0(ImageArrayAnimationFactory__uget_animationBehaviorFactory(this)))
    Else
        Return ImageArrayAnimation__new_2(ImageArrayAnimationFactory__uget_imageArray(this), AnimationBehavior__s_getInstance_0())
    EndIf
    Return 0
    Return 0
End Function
Function ImageArrayAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

