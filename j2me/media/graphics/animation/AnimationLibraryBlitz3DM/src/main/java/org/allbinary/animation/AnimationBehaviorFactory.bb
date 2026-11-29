; jpackage org.allbinary.animation
; jclass AnimationBehaviorFactory extends Object
Global AnimationBehaviorFactory__sinit% = 0
Global AnimationBehaviorFactory__sv_instance% = 0
Function AnimationBehaviorFactory__sget_instance%()
    AnimationBehaviorFactory__clinit()
    Return AnimationBehaviorFactory__sv_instance
    Return 0
End Function
Function AnimationBehaviorFactory__sset_instance%(v%)
    AnimationBehaviorFactory__clinit()
    AnimationBehaviorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AnimationBehaviorFactory__clinit%()
    If (AnimationBehaviorFactory__sinit <> 0) Then
        Return 0
    EndIf
    AnimationBehaviorFactory__sinit = 1
    Object__clinit()
    AnimationBehaviorFactory__sv_instance = AnimationBehaviorFactory__new_0()
    Return 0
    Return 0
End Function
Function AnimationBehaviorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationBehaviorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationBehaviorFactory__initFields(this)
    Return 0
End Function
Function AnimationBehaviorFactory__new_0%()
    Local this%
    AnimationBehaviorFactory__clinit()
    this = jnew(jcid_AnimationBehaviorFactory, jsize_AnimationBehaviorFactory)
    AnimationBehaviorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationBehaviorFactory__s_getInstance_0%()
    AnimationBehaviorFactory__clinit()
    Return AnimationBehaviorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AnimationBehaviorFactory__m_getOrCreateInstance_0%(this%)
    Return AnimationBehavior__s_getInstance_0()
    Return 0
    Return 0
End Function

