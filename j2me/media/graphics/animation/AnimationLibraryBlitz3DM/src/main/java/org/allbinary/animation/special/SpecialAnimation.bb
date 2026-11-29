; jpackage org.allbinary.animation.special
; jclass SpecialAnimation extends IndexedAnimation implements SpecialAnimationInterface
Global SpecialAnimation__sinit% = 0
Global SpecialAnimation__sv_NULL_SPECIAL_ANIMATION% = 0
Function SpecialAnimation__sget_NULL_SPECIAL_ANIMATION%()
    SpecialAnimation__clinit()
    Return SpecialAnimation__sv_NULL_SPECIAL_ANIMATION
    Return 0
End Function
Function SpecialAnimation__sset_NULL_SPECIAL_ANIMATION%(v%)
    SpecialAnimation__clinit()
    SpecialAnimation__sv_NULL_SPECIAL_ANIMATION = v
    Return v
    Return 0
End Function
Function SpecialAnimation__clinit%()
    If (SpecialAnimation__sinit <> 0) Then
        Return 0
    EndIf
    SpecialAnimation__sinit = 1
    IndexedAnimation__clinit()
    SpecialAnimation__sv_NULL_SPECIAL_ANIMATION = SpecialAnimation__new_1(IndexedAnimationBehavior__new_2(1, 250))
    Return 0
    Return 0
End Function
Function SpecialAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnimation__s_getInstance_0%()
    SpecialAnimation__clinit()
    Return SpecialAnimation__sget_NULL_SPECIAL_ANIMATION()
    Return 0
    Return 0
End Function
Function SpecialAnimation__init_1%(this%, p_animationBehavior%)
    Local l_animationBehavior%
    l_animationBehavior = p_animationBehavior
    IndexedAnimation__init_1(this, l_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialAnimation__new_1%(p_animationBehavior%)
    Local this%
    SpecialAnimation__clinit()
    this = jnew(jcid_SpecialAnimation, jsize_SpecialAnimation)
    SpecialAnimation__init_1(this, p_animationBehavior)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialAnimation__m_nextFrame_0%(this%)
    Local l_indexedAnimationBehavior%
    l_indexedAnimationBehavior = (SpecialAnimation__uget_animationBehaviorP(this))
    jsetf_loopIndex(l_indexedAnimationBehavior, (jgetf_loopIndex(l_indexedAnimationBehavior) + 1))
    Return 0
    Return 0
End Function
Function SpecialAnimation__m_setLastFrame_0%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnimation__m_isComplete_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SpecialAnimation__m_open_0%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnimation__m_close_0%(this%)
    Return 0
    Return 0
End Function
Function SpecialAnimation__m_process_0%(this%)
    Return 0
    Return 0
End Function

