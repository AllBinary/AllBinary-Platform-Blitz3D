; jpackage org.allbinary.animation
; jclass IndexedAnimationBehavior extends AnimationBehavior
; jfield IndexedAnimationBehavior frameDelayTime loopTotal elapsedTime loopIndex
Global IndexedAnimationBehavior__sinit% = 0
Function IndexedAnimationBehavior__clinit%()
    If (IndexedAnimationBehavior__sinit <> 0) Then
        Return 0
    EndIf
    IndexedAnimationBehavior__sinit = 1
    AnimationBehavior__clinit()
    Return 0
    Return 0
End Function
Function IndexedAnimationBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function IndexedAnimationBehavior__init_2%(this%, p_loopTotal%, p_frameDelayTime%)
    Local l_loopTotal%, l_frameDelayTime%
    l_loopTotal = p_loopTotal
    l_frameDelayTime = p_frameDelayTime
    AnimationBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedAnimationBehavior__initFields(this)
    IndexedAnimationBehavior__uset_loopTotal(this, l_loopTotal)
    IndexedAnimationBehavior__uset_frameDelayTime(this, l_frameDelayTime)
    Return 0
    Return 0
End Function
Function IndexedAnimationBehavior__new_2%(p_loopTotal%, p_frameDelayTime%)
    Local this%
    IndexedAnimationBehavior__clinit()
    this = jnew(jcid_IndexedAnimationBehavior, jsize_IndexedAnimationBehavior)
    IndexedAnimationBehavior__init_2(this, p_loopTotal, p_frameDelayTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndexedAnimationBehavior__m_reset_0%(this%)
    IndexedAnimationBehavior__uset_loopIndex(this, 0)
    Return 0
    Return 0
End Function

