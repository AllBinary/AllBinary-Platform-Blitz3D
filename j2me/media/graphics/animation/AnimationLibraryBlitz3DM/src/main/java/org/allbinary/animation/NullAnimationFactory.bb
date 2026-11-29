; jpackage org.allbinary.animation
; jclass NullAnimationFactory extends Object implements AnimationInterfaceFactoryInterface ProceduralAnimationInterfaceFactoryInterface
; jfield NullAnimationFactory NULL_ANIMATION EMPTY_ARRAY
Global NullAnimationFactory__sinit% = 0
Global NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY% = 0
Function NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY%()
    NullAnimationFactory__clinit()
    Return NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY
    Return 0
End Function
Function NullAnimationFactory__sset_NULL_NOT_FOR_USE_ANIMATION_FACTORY%(v%)
    NullAnimationFactory__clinit()
    NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY = v
    Return v
    Return 0
End Function
Global NullAnimationFactory__sv_NULL_ANIMATION_FACTORY% = 0
Function NullAnimationFactory__sget_NULL_ANIMATION_FACTORY%()
    NullAnimationFactory__clinit()
    Return NullAnimationFactory__sv_NULL_ANIMATION_FACTORY
    Return 0
End Function
Function NullAnimationFactory__sset_NULL_ANIMATION_FACTORY%(v%)
    NullAnimationFactory__clinit()
    NullAnimationFactory__sv_NULL_ANIMATION_FACTORY = v
    Return v
    Return 0
End Function
Function NullAnimationFactory__clinit%()
    If (NullAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    NullAnimationFactory__sinit = 1
    Object__clinit()
    NullAnimationFactory__sv_NULL_NOT_FOR_USE_ANIMATION_FACTORY = NullAnimationFactory__new_0()
    NullAnimationFactory__sv_NULL_ANIMATION_FACTORY = NullAnimationFactory__new_0()
    Return 0
    Return 0
End Function
Function NullAnimationFactory__initFields%(this%)
    NullAnimationFactory__uset_NULL_ANIMATION(this, NullAnimationFactory_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullAnimationFactory__uset_EMPTY_ARRAY(this, jr_newArray(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullAnimationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function NullAnimationFactory__new_0%()
    Local this%
    NullAnimationFactory__clinit()
    this = jnew(jcid_NullAnimationFactory, jsize_NullAnimationFactory)
    NullAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullAnimationFactory__s_getFactoryInstance_0%()
    NullAnimationFactory__clinit()
    Return NullAnimationFactory__sget_NULL_ANIMATION_FACTORY()
    Return 0
    Return 0
End Function
Function NullAnimationFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return NullAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    Return NullAnimationFactory__uget_NULL_ANIMATION(this)
    Return 0
    Return 0
End Function
Function NullAnimationFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function
; jclass NullAnimationFactory_1 extends Animation
; jfield NullAnimationFactory_1 jouter
; jouter NullAnimationFactory_1 NullAnimationFactory
Function NullAnimationFactory_1__clinit%()
    Return 0
    Return 0
End Function
Function NullAnimationFactory_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullAnimationFactory_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_NullAnimationFactory_1, jsize_NullAnimationFactory_1)
    NullAnimationFactory_1__uset_jouter(this, p_jouter)
    Animation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullAnimationFactory_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullAnimationFactory_1__m_paintXY_3__pOII%(this%, p_graphics%, p_x%, p_y%)
    Local l_graphics%, l_x%, l_y%
    l_graphics = p_graphics
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

