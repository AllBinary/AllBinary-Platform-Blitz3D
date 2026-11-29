; jpackage org.allbinary.animation
; jclass NullIndexedAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
; jfield NullIndexedAnimationFactory NULL_ANIMATION
Global NullIndexedAnimationFactory__sinit% = 0
Global NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY% = 0
Function NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_ARRAY%()
    NullIndexedAnimationFactory__clinit()
    Return NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY
    Return 0
End Function
Function NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_ARRAY%(v%)
    NullIndexedAnimationFactory__clinit()
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY = v
    Return v
    Return 0
End Function
Global NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY% = 0
Function NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_FACTORY%()
    NullIndexedAnimationFactory__clinit()
    Return NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY
    Return 0
End Function
Function NullIndexedAnimationFactory__sset_NULL_INDEXED_ANIMATION_FACTORY%(v%)
    NullIndexedAnimationFactory__clinit()
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY = v
    Return v
    Return 0
End Function
Function NullIndexedAnimationFactory__clinit%()
    If (NullIndexedAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullIndexedAnimationFactory__sinit = 1
    Object__clinit()
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_ARRAY = jr_newArray(0)
    NullIndexedAnimationFactory__sv_NULL_INDEXED_ANIMATION_FACTORY = NullIndexedAnimationFactory__new_0()
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__initFields%(this%)
    NullIndexedAnimationFactory__uset_NULL_ANIMATION(this, NullIndexedAnimationInner__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullIndexedAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__new_0%()
    Local this%
    NullIndexedAnimationFactory__clinit()
    this = jnew(jcid_NullIndexedAnimationFactory, jsize_NullIndexedAnimationFactory)
    NullIndexedAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullIndexedAnimationFactory__s_getFactoryInstance_0%()
    NullIndexedAnimationFactory__clinit()
    Return NullIndexedAnimationFactory__sget_NULL_INDEXED_ANIMATION_FACTORY()
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return NullIndexedAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return NullIndexedAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullIndexedAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

