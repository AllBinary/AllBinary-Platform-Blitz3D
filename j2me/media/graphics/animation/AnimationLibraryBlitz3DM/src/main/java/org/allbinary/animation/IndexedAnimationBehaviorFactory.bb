; jpackage org.allbinary.animation
; jclass IndexedAnimationBehaviorFactory extends AnimationBehaviorFactory
; jfield IndexedAnimationBehaviorFactory frameDelayTime loopTotal
Global IndexedAnimationBehaviorFactory__sinit% = 0
Function IndexedAnimationBehaviorFactory__clinit%()
    If (IndexedAnimationBehaviorFactory__sinit <> 0) Then
        Return 0
    EndIf
    IndexedAnimationBehaviorFactory__sinit = 1
    AnimationBehaviorFactory__clinit()
    Return 0
    Return 0
End Function
Function IndexedAnimationBehaviorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function IndexedAnimationBehaviorFactory__init_2%(this%, p_loopTotal%, p_frameDelayTime%)
    Local l_loopTotal%, l_frameDelayTime%
    l_loopTotal = p_loopTotal
    l_frameDelayTime = p_frameDelayTime
    AnimationBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    IndexedAnimationBehaviorFactory__initFields(this)
    IndexedAnimationBehaviorFactory__uset_loopTotal(this, l_loopTotal)
    IndexedAnimationBehaviorFactory__uset_frameDelayTime(this, l_frameDelayTime)
    Return 0
    Return 0
End Function
Function IndexedAnimationBehaviorFactory__new_2%(p_loopTotal%, p_frameDelayTime%)
    Local this%
    IndexedAnimationBehaviorFactory__clinit()
    this = jnew(jcid_IndexedAnimationBehaviorFactory, jsize_IndexedAnimationBehaviorFactory)
    IndexedAnimationBehaviorFactory__init_2(this, p_loopTotal, p_frameDelayTime)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function IndexedAnimationBehaviorFactory__m_getOrCreateInstance_0%(this%)
    Return IndexedAnimationBehavior__new_2(IndexedAnimationBehaviorFactory__uget_loopTotal(this), IndexedAnimationBehaviorFactory__uget_frameDelayTime(this))
    Return 0
    Return 0
End Function

