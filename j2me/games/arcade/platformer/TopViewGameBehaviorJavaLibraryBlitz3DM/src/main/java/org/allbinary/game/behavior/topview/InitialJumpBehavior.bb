; jpackage org.allbinary.game.behavior.topview
; jclass InitialJumpBehavior extends Object
Global InitialJumpBehavior__sinit% = 0
Function InitialJumpBehavior__clinit%()
    If (InitialJumpBehavior__sinit <> 0) Then
        Return 0
    EndIf
    InitialJumpBehavior__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InitialJumpBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function InitialJumpBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InitialJumpBehavior__initFields(this)
    Return 0
End Function
Function InitialJumpBehavior__new_0%()
    Local this%
    InitialJumpBehavior__clinit()
    this = jnew(jcid_InitialJumpBehavior, jsize_InitialJumpBehavior)
    InitialJumpBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitialJumpBehavior__m_process_0%(this%)
    Return 0
    Return 0
End Function

