; jpackage org.allbinary.animation
; jclass TimedVectorAnimationFactory extends Object implements VectorAnimationFactoryInterface
Global TimedVectorAnimationFactory__sinit% = 0
Function TimedVectorAnimationFactory__clinit%()
    If (TimedVectorAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    TimedVectorAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TimedVectorAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimedVectorAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TimedVectorAnimationFactory__initFields(this)
    Return 0
End Function
Function TimedVectorAnimationFactory__new_0%()
    Local this%
    TimedVectorAnimationFactory__clinit()
    this = jnew(jcid_TimedVectorAnimationFactory, jsize_TimedVectorAnimationFactory)
    TimedVectorAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimedVectorAnimationFactory__m_getInstance_2__pAO%(this%, p_points%, p_basicColor%)
    Local l_points%, l_basicColor%
    l_points = p_points
    l_basicColor = p_basicColor
    Return TimedVectorAnimation__new_3(l_points, l_basicColor, AnimationBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function

