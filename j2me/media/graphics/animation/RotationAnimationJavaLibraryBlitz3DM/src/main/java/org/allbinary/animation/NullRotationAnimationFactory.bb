; jpackage org.allbinary.animation
; jclass NullRotationAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
; jfield NullRotationAnimationFactory NULL_ROTATION_ANIMATION_ARRAY NULL_ANIMATION
Global NullRotationAnimationFactory__sinit% = 0
Global NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY% = 0
Function NullRotationAnimationFactory__sget_NULL_ROTATION_ANIMATION_FACTORY%()
    NullRotationAnimationFactory__clinit()
    Return NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY
    Return 0
End Function
Function NullRotationAnimationFactory__sset_NULL_ROTATION_ANIMATION_FACTORY%(v%)
    NullRotationAnimationFactory__clinit()
    NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY = v
    Return v
    Return 0
End Function
Function NullRotationAnimationFactory__clinit%()
    If (NullRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullRotationAnimationFactory__sinit = 1
    Object__clinit()
    NullRotationAnimationFactory__sv_NULL_ROTATION_ANIMATION_FACTORY = NullRotationAnimationFactory__new_0()
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__initFields%(this%)
    NullRotationAnimationFactory__uset_NULL_ROTATION_ANIMATION_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRotationAnimationFactory__uset_NULL_ANIMATION(this, NullRotationAnimation2__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullRotationAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__new_0%()
    Local this%
    NullRotationAnimationFactory__clinit()
    this = jnew(jcid_NullRotationAnimationFactory, jsize_NullRotationAnimationFactory)
    NullRotationAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullRotationAnimationFactory__s_getFactoryInstance_0%()
    NullRotationAnimationFactory__clinit()
    Return NullRotationAnimationFactory__sget_NULL_ROTATION_ANIMATION_FACTORY()
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return NullRotationAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return NullRotationAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullRotationAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

