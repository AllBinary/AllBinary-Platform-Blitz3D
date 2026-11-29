; jpackage org.allbinary.animation
; jclass AnimationInterfaceFactoryInterfaceComposite extends Object implements AnimationInterfaceFactoryInterface
; jfield AnimationInterfaceFactoryInterfaceComposite animationInterfaceFactoryInterfaceArray
Global AnimationInterfaceFactoryInterfaceComposite__sinit% = 0
Function AnimationInterfaceFactoryInterfaceComposite__clinit%()
    If (AnimationInterfaceFactoryInterfaceComposite__sinit <> 0) Then
        Return 0
    EndIf
    AnimationInterfaceFactoryInterfaceComposite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__init_1%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationInterfaceFactoryInterfaceComposite__initFields(this)
    AnimationInterfaceFactoryInterfaceComposite__uset_animationInterfaceFactoryInterfaceArray(this, l_basicAnimationInterfaceFactoryInterfaceArray)
    Return 0
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__new_1%(p_basicAnimationInterfaceFactoryInterfaceArray%)
    Local this%
    AnimationInterfaceFactoryInterfaceComposite__clinit()
    this = jnew(jcid_AnimationInterfaceFactoryInterfaceComposite, jsize_AnimationInterfaceFactoryInterfaceComposite)
    AnimationInterfaceFactoryInterfaceComposite__init_1(this, p_basicAnimationInterfaceFactoryInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    Return 0
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__m_getAnimationInterfaceFactoryInterfaceArray_0%(this%)
    Return AnimationInterfaceFactoryInterfaceComposite__uget_animationInterfaceFactoryInterfaceArray(this)
    Return 0
    Return 0
End Function
Function AnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

