; jpackage org.allbinary.animation.compound
; jclass CompoundAnimationInterfaceFactory extends Object implements AnimationInterfaceFactoryInterface
; jfield CompoundAnimationInterfaceFactory basicAnimationInterfaceFactoryInterfaceArrayP animationBehaviorFactory
Global CompoundAnimationInterfaceFactory__sinit% = 0
Function CompoundAnimationInterfaceFactory__clinit%()
    If (CompoundAnimationInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    CompoundAnimationInterfaceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__init_2%(this%, p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local l_basicAnimationInterfaceFactoryInterfaceArray%, l_animationBehaviorFactory%
    l_basicAnimationInterfaceFactoryInterfaceArray = p_basicAnimationInterfaceFactoryInterfaceArray
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CompoundAnimationInterfaceFactory__initFields(this)
    CompoundAnimationInterfaceFactory__uset_basicAnimationInterfaceFactoryInterfaceArrayP(this, l_basicAnimationInterfaceFactoryInterfaceArray)
    CompoundAnimationInterfaceFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__new_2%(p_basicAnimationInterfaceFactoryInterfaceArray%, p_animationBehaviorFactory%)
    Local this%
    CompoundAnimationInterfaceFactory__clinit()
    this = jnew(jcid_CompoundAnimationInterfaceFactory, jsize_CompoundAnimationInterfaceFactory)
    CompoundAnimationInterfaceFactory__init_2(this, p_basicAnimationInterfaceFactoryInterfaceArray, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__m_getInstance_1__pI%(this%, p_instanceId%)
    Local l_instanceId%, l_size%, l_animationInterfaceArray%, l_index%, jfirst_N67160%
    l_instanceId = p_instanceId
    l_size = jr_alen(CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP(this))
    l_animationInterfaceArray = jm_createArray_1__hI(this, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67160 = 1
    Repeat
        If (Not jfirst_N67160) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67160 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(l_animationInterfaceArray, l_index, jm_getInstance_1__hI(jr_aget(CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP(this), l_index), l_instanceId))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_createAnimation_1__hA(this, l_animationInterfaceArray)
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__m_createArray_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    Return jgetf_EMPTY_ARRAY(NullAnimationFactory__s_getFactoryInstance_0())
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__m_createAnimation_1__pA%(this%, p_animationInterfaceArray%)
    Local l_animationInterfaceArray%
    l_animationInterfaceArray = p_animationInterfaceArray
    Return jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0)
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__m_getBasicAnimationInterfaceFactoryInterfaceArray_0%(this%)
    Return CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP(this)
    Return 0
    Return 0
End Function
Function CompoundAnimationInterfaceFactory__m_setInitialScale_1__pO%(this%, p_scaleProperties%)
    Local l_scaleProperties%, l_size%, l_index%, jfirst_N67688%
    l_scaleProperties = p_scaleProperties
    l_size = jr_alen(CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP(this))
    l_index = 0
    jfirst_N67688 = 1
    Repeat
        If (Not jfirst_N67688) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67688 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_setInitialScale_1__hO__xScaleProperties(jr_aget(CompoundAnimationInterfaceFactory__uget_basicAnimationInterfaceFactoryInterfaceArrayP(this), l_index), l_scaleProperties)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

