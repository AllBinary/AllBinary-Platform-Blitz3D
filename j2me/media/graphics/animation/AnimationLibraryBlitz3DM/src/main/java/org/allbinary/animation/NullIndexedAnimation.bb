; jpackage org.allbinary.animation
; jclass NullIndexedAnimation extends IndexedAnimation
Global NullIndexedAnimation__sinit% = 0
Function NullIndexedAnimation__clinit%()
    If (NullIndexedAnimation__sinit <> 0) Then
        Return 0
    EndIf
    NullIndexedAnimation__sinit = 1
    IndexedAnimation__clinit()
    Return 0
    Return 0
End Function
Function NullIndexedAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullIndexedAnimation__init_1%(this%, p_animationBehavior%)
    Local l_animationBehavior%
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullIndexedAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function NullIndexedAnimation__new_1%(p_animationBehavior%)
    Local this%
    NullIndexedAnimation__clinit()
    this = jnew(jcid_NullIndexedAnimation, jsize_NullIndexedAnimation)
    NullIndexedAnimation__init_1(this, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullIndexedAnimation__m_getAnimationSize_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

