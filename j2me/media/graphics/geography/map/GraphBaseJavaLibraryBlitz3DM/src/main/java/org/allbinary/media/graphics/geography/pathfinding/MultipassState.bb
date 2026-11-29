; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass MultipassState extends Object
; jfield MultipassState step iteration iteration2
Global MultipassState__sinit% = 0
Function MultipassState__clinit%()
    If (MultipassState__sinit <> 0) Then
        Return 0
    EndIf
    MultipassState__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MultipassState__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipassState__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MultipassState__initFields(this)
    Return 0
End Function
Function MultipassState__new_0%()
    Local this%
    MultipassState__clinit()
    this = jnew(jcid_MultipassState, jsize_MultipassState)
    MultipassState__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

