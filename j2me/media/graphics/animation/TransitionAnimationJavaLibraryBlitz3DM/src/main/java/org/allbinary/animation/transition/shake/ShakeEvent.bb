; jpackage org.allbinary.animation.transition.shake
; jclass ShakeEvent extends Object
Global ShakeEvent__sinit% = 0
Function ShakeEvent__clinit%()
    If (ShakeEvent__sinit <> 0) Then
        Return 0
    EndIf
    ShakeEvent__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShakeEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShakeEvent__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShakeEvent__initFields(this)
    Return 0
    Return 0
End Function
Function ShakeEvent__new_0%()
    Local this%
    ShakeEvent__clinit()
    this = jnew(jcid_ShakeEvent, jsize_ShakeEvent)
    ShakeEvent__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

