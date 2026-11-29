; jpackage org.allbinary.animation
; jclass VectorAnimationFactory extends Object implements VectorAnimationFactoryInterface
Global VectorAnimationFactory__sinit% = 0
Function VectorAnimationFactory__clinit%()
    If (VectorAnimationFactory__sinit <> 0) Then
        Return 0
    EndIf
    VectorAnimationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorAnimationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorAnimationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VectorAnimationFactory__initFields(this)
    Return 0
End Function
Function VectorAnimationFactory__new_0%()
    Local this%
    VectorAnimationFactory__clinit()
    this = jnew(jcid_VectorAnimationFactory, jsize_VectorAnimationFactory)
    VectorAnimationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VectorAnimationFactory__m_getInstance_2__pAO%(this%, p_points%, p_basicColor%)
    Local l_points%, l_basicColor%
    l_points = p_points
    l_basicColor = p_basicColor
    Return VectorAnimation__new_3(l_points, l_basicColor, AnimationBehavior__s_getInstance_0())
    Return 0
    Return 0
End Function

