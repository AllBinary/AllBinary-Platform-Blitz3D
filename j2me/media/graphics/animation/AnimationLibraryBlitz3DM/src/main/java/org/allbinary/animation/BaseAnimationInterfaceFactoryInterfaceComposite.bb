; jpackage org.allbinary.animation
; jclass BaseAnimationInterfaceFactoryInterfaceComposite extends Object implements AnimationInterfaceFactoryInterface
; jfield BaseAnimationInterfaceFactoryInterfaceComposite basicAnimationInterfaceFactoryInterfaceArray
Global BaseAnimationInterfaceFactoryInterfaceComposite__sinit% = 0
Function BaseAnimationInterfaceFactoryInterfaceComposite__clinit%()
    If (BaseAnimationInterfaceFactoryInterfaceComposite__sinit <> 0) Then
        Return 0
    EndIf
    BaseAnimationInterfaceFactoryInterfaceComposite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__init_1%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseAnimationInterfaceFactoryInterfaceComposite__initFields(this)
    BaseAnimationInterfaceFactoryInterfaceComposite__uset_basicAnimationInterfaceFactoryInterfaceArray(this, l_basicAnimationInterfaceFactoryInterfaceArray)
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__new_1%(p_basicAnimationInterfaceFactoryInterfaceArray%)
    Local this%
    BaseAnimationInterfaceFactoryInterfaceComposite__clinit()
    this = jnew(jcid_BaseAnimationInterfaceFactoryInterfaceComposite, jsize_BaseAnimationInterfaceFactoryInterfaceComposite)
    BaseAnimationInterfaceFactoryInterfaceComposite__init_1(this, p_basicAnimationInterfaceFactoryInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%
    l_instanceId = p_instanceId
    Return jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__m_getBasicAnimationInterfaceFactoryInterfaceArray_0%(this%)
    Return BaseAnimationInterfaceFactoryInterfaceComposite__uget_basicAnimationInterfaceFactoryInterfaceArray(this)
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__m_setBasicAnimationInterfaceFactoryInterfaceArray_1__pA%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    BaseAnimationInterfaceFactoryInterfaceComposite__uset_basicAnimationInterfaceFactoryInterfaceArray(this, l_basicAnimationInterfaceFactoryInterfaceArray)
    Return 0
    Return 0
End Function
Function BaseAnimationInterfaceFactoryInterfaceComposite__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

