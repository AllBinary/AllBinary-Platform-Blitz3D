; jpackage org.allbinary.animation
; jclass SideScrollerAnimation extends Object
Global SideScrollerAnimation__sinit% = 0
Function SideScrollerAnimation__clinit%()
    If (SideScrollerAnimation__sinit <> 0) Then
        Return 0
    EndIf
    SideScrollerAnimation__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__initFields%(this%)
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SideScrollerAnimation__initFields(this)
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__new_0%()
    Local this%
    SideScrollerAnimation__clinit()
    this = jnew(jcid_SideScrollerAnimation, jsize_SideScrollerAnimation)
    SideScrollerAnimation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SideScrollerAnimation__m_jump_0%(this%)
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__m_walk_0%(this%)
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__m_run_0%(this%)
    Return 0
    Return 0
End Function
Function SideScrollerAnimation__m_crouch_0%(this%)
    Return 0
    Return 0
End Function

