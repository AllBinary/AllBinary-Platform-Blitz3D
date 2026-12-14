; jpackage org.allbinary.animation
; jclass VectorExplosionAnimationFactory extends Object implements ProceduralAnimationInterfaceFactoryInterface
; jfield VectorExplosionAnimationFactory vectorExplosionGenerator basicColor animationBehaviorFactory
Global VectorExplosionAnimationFactory__sinit% = 0
Function VectorExplosionAnimationFactory__clinit%()
    If (VectorExplosionAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    VectorExplosionAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorExplosionAnimationFactory__initFields%(this%)
    VectorExplosionAnimationFactory__uset_vectorExplosionGenerator(this, VectorExplosionGenerator__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionAnimationFactory__uset_basicColor(this, jgetf_WHITE(BasicColorFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorExplosionAnimationFactory__init_2%(this%, p_basicColor%, p_animationBehaviorFactory%)
    Local l_basicColor%, l_animationBehaviorFactory%
    l_basicColor = p_basicColor
    l_animationBehaviorFactory = p_animationBehaviorFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VectorExplosionAnimationFactory__initFields(this)
    VectorExplosionAnimationFactory__uset_animationBehaviorFactory(this, l_animationBehaviorFactory)
    jm_setBasicColorP_1__hO__xBasicColor(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function VectorExplosionAnimationFactory__new_2%(p_basicColor%, p_animationBehaviorFactory%)
    Local this%
    VectorExplosionAnimationFactory__clinit()
    this = jnew(jcid_VectorExplosionAnimationFactory, jsize_VectorExplosionAnimationFactory)
    VectorExplosionAnimationFactory__init_2(this, p_basicColor, p_animationBehaviorFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorExplosionAnimationFactory__m_getInstanceAnimation_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%, l_vectorRotationAnimationInterface%, l_frame%, l_framePoints%
    Local l_points%
    l_animationInterface = p_animationInterface
    l_vectorRotationAnimationInterface = l_animationInterface
    l_frame = jm_getFrame_0(l_vectorRotationAnimationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_framePoints = jm_getPoints_1__hI(l_vectorRotationAnimationInterface, l_frame)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_points = jm_getInstance_3__hAIU(VectorExplosionAnimationFactory__uget_vectorExplosionGenerator(this), l_framePoints, 6, jgetf_ROTATION(VectorExplosionAnimationFactory__uget_vectorExplosionGenerator(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VectorRotationAnimation__new_3(l_points, jm_getBasicColorP_0(this), jm_getOrCreateInstance_0(VectorExplosionAnimationFactory__uget_animationBehaviorFactory(this)))
    Return 0
    Return 0
End Function
Function VectorExplosionAnimationFactory__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    VectorExplosionAnimationFactory__uset_basicColor(this, l_basicColor)
    Return 0
    Return 0
End Function
Function VectorExplosionAnimationFactory__m_getBasicColorP_0%(this%)
    Return VectorExplosionAnimationFactory__uget_basicColor(this)
    Return 0
    Return 0
End Function

