; jpackage org.allbinary.animation.compound
; jclass SimultaneousCompoundIndexAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield SimultaneousCompoundIndexAnimationInterfaceFactory basicAnimationInterfaceFactoryInterfaceArray animationBehaviorFactory
Global SimultaneousCompoundIndexAnimationInterfaceFactory__sinit% = 0
Function SimultaneousCompoundIndexAnimationInterfaceFactory__clinit%()
    If (SimultaneousCompoundIndexAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimultaneousCompoundIndexAnimationInterfaceFactory__initFields(this)
    SimultaneousCompoundIndexAnimationInterfaceFactory__uset_basicAnimationInterfaceFactoryInterfaceArray(this, l_basicAnimationInterfaceFactoryInterfaceArray)
    SimultaneousCompoundIndexAnimationInterfaceFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    SimultaneousCompoundIndexAnimationInterfaceFactory__clinit()
    this = jnew(jcid_SimultaneousCompoundIndexAnimationInterfaceFactory, jsize_SimultaneousCompoundIndexAnimationInterfaceFactory)
    SimultaneousCompoundIndexAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_size%, l_animationInterfaceArray%, l_index%, jfirst_N67747%
    l_instanceId = p_instanceId
    l_size = jr_alen(SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray(this))
    l_animationInterfaceArray = jr_newArray(l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67747 = 1
    Repeat
        If (Not jfirst_N67747) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67747 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_animationInterfaceArray, l_index, jm_getInstance_1__hI(jr_aget(SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray(this), l_index), l_instanceId))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getOrCreate_1__hA(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__m_getOrCreate_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    Return SimultaneousCompoundIndexAnimation__new_2(l_animationInterfaceArray, jm_getOrCreateInstance_0(SimultaneousCompoundIndexAnimationInterfaceFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0%(this%)
    Return SimultaneousCompoundIndexAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArray(this)
    Return 0
    Return 0
End Function
Function SimultaneousCompoundIndexAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%
    l_scaleProperties = p_scaleProperties
    Return 0
    Return 0
End Function

