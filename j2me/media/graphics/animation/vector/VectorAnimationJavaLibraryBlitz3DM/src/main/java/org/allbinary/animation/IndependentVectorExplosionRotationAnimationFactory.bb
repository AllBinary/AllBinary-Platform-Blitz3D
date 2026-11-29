; jpackage org.allbinary.animation
; jclass IndependentVectorExplosionRotationAnimationFactory extends Object implements ProceduralAnimationInterfaceFactoryInterface
; jfield IndependentVectorExplosionRotationAnimationFactory framePoints vectorInfo basicColor vectorAnimationFactoryInterface vectorExplosionGenerator
Global IndependentVectorExplosionRotationAnimationFactory__sinit% = 0
Function IndependentVectorExplosionRotationAnimationFactory__clinit%()
    If (IndependentVectorExplosionRotationAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    IndependentVectorExplosionRotationAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function IndependentVectorExplosionRotationAnimationFactory__initFields%(this%)
    IndependentVectorExplosionRotationAnimationFactory__uset_framePoints(this, jgetf_NULL_INT_ARRAY_ARRAY_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndependentVectorExplosionRotationAnimationFactory__uset_vectorExplosionGenerator(this, VectorExplosionGenerator__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndependentVectorExplosionRotationAnimationFactory__init_3%(this%, p_vectorInfo%, p_basicColor%, p_vectorAnimationFactoryInterface%)
    Local l_vectorInfo%, l_basicColor%, l_vectorAnimationFactoryInterface%
    l_vectorInfo = p_vectorInfo
    l_basicColor = p_basicColor
    l_vectorAnimationFactoryInterface = p_vectorAnimationFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndependentVectorExplosionRotationAnimationFactory__initFields(this)
    IndependentVectorExplosionRotationAnimationFactory__uset_vectorInfo(this, l_vectorInfo)
    IndependentVectorExplosionRotationAnimationFactory__uset_basicColor(this, l_basicColor)
    IndependentVectorExplosionRotationAnimationFactory__uset_vectorAnimationFactoryInterface(this, l_vectorAnimationFactoryInterface)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndependentVectorExplosionRotationAnimationFactory__new_3%(p_vectorInfo%, p_basicColor%, p_vectorAnimationFactoryInterface%)
    Local this%
    IndependentVectorExplosionRotationAnimationFactory__clinit()
    this = jnew(jcid_IndependentVectorExplosionRotationAnimationFactory, jsize_IndependentVectorExplosionRotationAnimationFactory)
    IndependentVectorExplosionRotationAnimationFactory__init_3(this, p_vectorInfo, p_basicColor, p_vectorAnimationFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndependentVectorExplosionRotationAnimationFactory__m_init_0%(this%)
    IndependentVectorExplosionRotationAnimationFactory__uset_framePoints(this, jm_getInstance_1__hO(VectorRotationGenerator__s_getInstance_0(), IndependentVectorExplosionRotationAnimationFactory__uget_vectorInfo(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function IndependentVectorExplosionRotationAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%, l_frame%, l_rotationAnimationInterface%, l_points%
    l_animationInterface = p_animationInterface
    l_frame = 0
    If (l_animationInterface <> 0) Then
        l_rotationAnimationInterface = l_animationInterface
        l_frame = jm_getFrame_0(l_rotationAnimationInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_points = jm_getInstance_3__hAIU(IndependentVectorExplosionRotationAnimationFactory__uget_vectorExplosionGenerator(this), jr_aget(IndependentVectorExplosionRotationAnimationFactory__uget_framePoints(this), l_frame), 6, jgetf_ROTATION(IndependentVectorExplosionRotationAnimationFactory__uget_vectorExplosionGenerator(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getInstance_2__hAO(IndependentVectorExplosionRotationAnimationFactory__uget_vectorAnimationFactoryInterface(this), l_points, IndependentVectorExplosionRotationAnimationFactory__uget_basicColor(this))
    Return 0
    Return 0
End Function

