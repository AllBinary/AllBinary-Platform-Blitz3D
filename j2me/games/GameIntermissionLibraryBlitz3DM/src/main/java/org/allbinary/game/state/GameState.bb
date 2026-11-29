; jpackage org.allbinary.game.state
; jclass GameState extends Object
; jfield GameState name
Global GameState__sinit% = 0
Function GameState__clinit%()
    If (GameState__sinit <> 0) Then
        Return 0
    EndIf
    GameState__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameState__initFields%(this%)
    Return 0
    Return 0
End Function
Function GameState__init_2%(this%, p_name%, p_state%)
    Local l_name%, l_state%
    l_name = p_name
    l_state = p_state
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameState__initFields(this)
    GameState__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function GameState__new_2%(p_name%, p_state%)
    Local this%
    GameState__clinit()
    this = jnew(jcid_GameState, jsize_GameState)
    GameState__init_2(this, p_name, p_state)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameState__m_toString_0%(this%)
    Return GameState__uget_name(this)
    Return 0
    Return 0
End Function

