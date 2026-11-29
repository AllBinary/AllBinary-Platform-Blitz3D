; jpackage org.allbinary.animation
; jclass AnimationBehavior extends Object
Global AnimationBehavior__sinit% = 0
Global AnimationBehavior__sv_instance% = 0
Function AnimationBehavior__sget_instance%()
    AnimationBehavior__clinit()
    Return AnimationBehavior__sv_instance
    Return 0
End Function
Function AnimationBehavior__sset_instance%(v%)
    AnimationBehavior__clinit()
    AnimationBehavior__sv_instance = v
    Return v
    Return 0
End Function
Function AnimationBehavior__clinit%()
    If (AnimationBehavior__sinit <> 0) Then
        Return 0
    EndIf
    AnimationBehavior__sinit = 1
    Object__clinit()
    AnimationBehavior__sv_instance = AnimationBehavior__new_0()
    Return 0
    Return 0
End Function
Function AnimationBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnimationBehavior__initFields(this)
    Return 0
End Function
Function AnimationBehavior__new_0%()
    Local this%
    AnimationBehavior__clinit()
    this = jnew(jcid_AnimationBehavior, jsize_AnimationBehavior)
    AnimationBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationBehavior__s_getInstance_0%()
    AnimationBehavior__clinit()
    Return AnimationBehavior__sget_instance()
    Return 0
    Return 0
End Function
Function AnimationBehavior__m_reset_0%(this%)
    Return 0
    Return 0
End Function

