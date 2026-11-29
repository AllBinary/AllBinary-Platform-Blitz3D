; jpackage org.allbinary.game.displayable.canvas
; jclass DemoLimitedCommandTextItemArrayFactory extends Object
; jfield DemoLimitedCommandTextItemArrayFactory commandTextItemArrayFactory
Global DemoLimitedCommandTextItemArrayFactory__sinit% = 0
Global DemoLimitedCommandTextItemArrayFactory__sv_instance% = 0
Function DemoLimitedCommandTextItemArrayFactory__sget_instance%()
    DemoLimitedCommandTextItemArrayFactory__clinit()
    Return DemoLimitedCommandTextItemArrayFactory__sv_instance
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__sset_instance%(v%)
    DemoLimitedCommandTextItemArrayFactory__clinit()
    DemoLimitedCommandTextItemArrayFactory__sv_instance = v
    Return v
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__clinit%()
    If (DemoLimitedCommandTextItemArrayFactory__sinit <> 0) Then
        Return 0
    EndIf
    DemoLimitedCommandTextItemArrayFactory__sinit = 1
    Object__clinit()
    DemoLimitedCommandTextItemArrayFactory__sv_instance = DemoLimitedCommandTextItemArrayFactory__new_0()
    Return 0
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__initFields%(this%)
    DemoLimitedCommandTextItemArrayFactory__uset_commandTextItemArrayFactory(this, CommandTextItemArrayFactory__new_1(LimitCommandsVisitor__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DemoLimitedCommandTextItemArrayFactory__initFields(this)
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__new_0%()
    Local this%
    DemoLimitedCommandTextItemArrayFactory__clinit()
    this = jnew(jcid_DemoLimitedCommandTextItemArrayFactory, jsize_DemoLimitedCommandTextItemArrayFactory)
    DemoLimitedCommandTextItemArrayFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__s_getInstance_0%()
    DemoLimitedCommandTextItemArrayFactory__clinit()
    Return DemoLimitedCommandTextItemArrayFactory__sget_instance()
    Return 0
    Return 0
End Function
Function DemoLimitedCommandTextItemArrayFactory__m_getCommandTextItemArrayFactory_0%(this%)
    Return DemoLimitedCommandTextItemArrayFactory__uget_commandTextItemArrayFactory(this)
    Return 0
    Return 0
End Function

