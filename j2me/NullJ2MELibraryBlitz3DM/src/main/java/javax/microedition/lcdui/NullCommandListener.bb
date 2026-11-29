; jpackage javax.microedition.lcdui
; jclass NullCommandListener extends Object implements CommandListener
Global NullCommandListener__sinit% = 0
Global NullCommandListener__sv_NULL_COMMAND_LISTENER% = 0
Function NullCommandListener__sget_NULL_COMMAND_LISTENER%()
    NullCommandListener__clinit()
    Return NullCommandListener__sv_NULL_COMMAND_LISTENER
    Return 0
End Function
Function NullCommandListener__sset_NULL_COMMAND_LISTENER%(v%)
    NullCommandListener__clinit()
    NullCommandListener__sv_NULL_COMMAND_LISTENER = v
    Return v
    Return 0
End Function
Function NullCommandListener__clinit%()
    If (NullCommandListener__sinit <> 0) Then
        Return 0
    EndIf
    NullCommandListener__sinit = 1
    Object__clinit()
    NullCommandListener__sv_NULL_COMMAND_LISTENER = NullCommandListener__new_0()
    Return 0
    Return 0
End Function
Function NullCommandListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullCommandListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullCommandListener__initFields(this)
    Return 0
End Function
Function NullCommandListener__new_0%()
    Local this%
    NullCommandListener__clinit()
    this = jnew(jcid_NullCommandListener, jsize_NullCommandListener)
    NullCommandListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullCommandListener__m_commandAction_2__pOO%(this%, p_c%, p_d%)
    Local l_c%, l_d%
    l_c = p_c
    l_d = p_d
    Return 0
    Return 0
End Function

