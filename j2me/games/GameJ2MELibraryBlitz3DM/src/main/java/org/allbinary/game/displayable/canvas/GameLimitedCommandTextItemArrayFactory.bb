; jpackage org.allbinary.game.displayable.canvas
; jclass GameLimitedCommandTextItemArrayFactory extends Object
; jfield GameLimitedCommandTextItemArrayFactory commandTextItemArrayFactory
Global GameLimitedCommandTextItemArrayFactory__sinit% = 0
Global GameLimitedCommandTextItemArrayFactory__sv_instance% = 0
Function GameLimitedCommandTextItemArrayFactory__sget_instance%()
    GameLimitedCommandTextItemArrayFactory__clinit()
    Return GameLimitedCommandTextItemArrayFactory__sv_instance
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__sset_instance%(v%)
    GameLimitedCommandTextItemArrayFactory__clinit()
    GameLimitedCommandTextItemArrayFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__clinit%()
    If (GameLimitedCommandTextItemArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameLimitedCommandTextItemArrayFactory__sinit = 1
    Object__clinit()
    GameLimitedCommandTextItemArrayFactory__sv_instance = GameLimitedCommandTextItemArrayFactory__new_0()
    Return 0
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__initFields%(this%)
    GameLimitedCommandTextItemArrayFactory__uset_commandTextItemArrayFactory(this, CommandTextItemArrayFactory__new_1(LimitCommandsVisitor__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameLimitedCommandTextItemArrayFactory__initFields(this)
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__new_0%()
    Local this%
    GameLimitedCommandTextItemArrayFactory__clinit()
    this = jnew(jcid_GameLimitedCommandTextItemArrayFactory, jsize_GameLimitedCommandTextItemArrayFactory)
    GameLimitedCommandTextItemArrayFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__s_getInstance_0%()
    GameLimitedCommandTextItemArrayFactory__clinit()
    Return GameLimitedCommandTextItemArrayFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0%(this%)
    Return GameLimitedCommandTextItemArrayFactory__uget_commandTextItemArrayFactory(this)
    Return 0
    Return 0
End Function

