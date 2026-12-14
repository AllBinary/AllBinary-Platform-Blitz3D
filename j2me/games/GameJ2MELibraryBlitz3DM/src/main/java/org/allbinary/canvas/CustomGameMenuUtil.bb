; jpackage org.allbinary.canvas
; jclass CustomGameMenuUtil extends Object
Global CustomGameMenuUtil__sinit% = 0
Function CustomGameMenuUtil__clinit%()
    If (CustomGameMenuUtil__sinit <> 0) Then
        Return 0
    EndIf
    CustomGameMenuUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CustomGameMenuUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomGameMenuUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CustomGameMenuUtil__initFields(this)
    Return 0
End Function
Function CustomGameMenuUtil__new_0%()
    Local this%
    CustomGameMenuUtil__clinit()
    this = jnew(jcid_CustomGameMenuUtil, jsize_CustomGameMenuUtil)
    CustomGameMenuUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomGameMenuUtil__s_add_1__pO%(p_canvas%)
    Local l_canvas%, l_gameCommandsFactory%
    CustomGameMenuUtil__clinit()
    l_canvas = p_canvas
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AppletUtil__s_isAppletLoader_1__hO__xMyCanvas(l_canvas) <> 0) Then
    ElseIf (J2MEUtil__s_isHTML_0() <> 0) Then
    Else
        jm_addCommand_1__hU(l_canvas, jgetf_EXIT_COMMAND(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

