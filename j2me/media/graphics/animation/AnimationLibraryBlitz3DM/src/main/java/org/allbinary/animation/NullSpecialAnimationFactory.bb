; jpackage org.allbinary.animation
; jclass NullSpecialAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
Global NullSpecialAnimationFactory__sinit% = 0
Global NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY% = 0
Function NullSpecialAnimationFactory__sget_NULL_SPECIAL_ANIMATION_FACTORY%()
    NullSpecialAnimationFactory__clinit()
    Return NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY
    Return 0
End Function
Function NullSpecialAnimationFactory__sset_NULL_SPECIAL_ANIMATION_FACTORY%(v%)
    NullSpecialAnimationFactory__clinit()
    NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY = v
    Return v
    Return 0
End Function
Function NullSpecialAnimationFactory__clinit%()
    If (NullSpecialAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullSpecialAnimationFactory__sinit = 1
    Object__clinit()
    NullSpecialAnimationFactory__sv_NULL_SPECIAL_ANIMATION_FACTORY = NullSpecialAnimationFactory__new_0()
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullSpecialAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__new_0%()
    Local this%
    NullSpecialAnimationFactory__clinit()
    this = jnew(jcid_NullSpecialAnimationFactory, jsize_NullSpecialAnimationFactory)
    NullSpecialAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullSpecialAnimationFactory__s_getFactoryInstance_0%()
    NullSpecialAnimationFactory__clinit()
    Return NullSpecialAnimationFactory__sget_NULL_SPECIAL_ANIMATION_FACTORY()
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return SpecialAnimation__s_getInstance_0()
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return SpecialAnimation__s_getInstance_0()
    Return 0
    Return 0
End Function
Function NullSpecialAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

