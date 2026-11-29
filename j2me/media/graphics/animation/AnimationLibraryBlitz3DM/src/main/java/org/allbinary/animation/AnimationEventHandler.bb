; jpackage org.allbinary.animation
; jclass AnimationEventHandler extends BasicEventHandler
Global AnimationEventHandler__sinit% = 0
Global AnimationEventHandler__sv_eventHandler% = 0
Function AnimationEventHandler__sget_eventHandler%()
    AnimationEventHandler__clinit()
    Return AnimationEventHandler__sv_eventHandler
    Return 0
End Function
Function AnimationEventHandler__sset_eventHandler%(v%)
    AnimationEventHandler__clinit()
    AnimationEventHandler__sv_eventHandler = v
    Return v
    Return 0
End Function
Function AnimationEventHandler__clinit%()
    If (AnimationEventHandler__sinit <> 0) Then
        Return 0
    EndIf
    AnimationEventHandler__sinit = 1
    BasicEventHandler__clinit()
    AnimationEventHandler__sv_eventHandler = AnimationEventHandler__new_0()
    Return 0
    Return 0
End Function
Function AnimationEventHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function AnimationEventHandler__init_0%(this%)
    BasicEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnimationEventHandler__initFields(this)
    Return 0
    Return 0
End Function
Function AnimationEventHandler__new_0%()
    Local this%
    AnimationEventHandler__clinit()
    this = jnew(jcid_AnimationEventHandler, jsize_AnimationEventHandler)
    AnimationEventHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnimationEventHandler__s_getInstance_0%()
    AnimationEventHandler__clinit()
    Return AnimationEventHandler__sget_eventHandler()
    Return 0
    Return 0
End Function

