; jpackage org.allbinary.graphics.displayable.screen
; jclass AboutCommandProcessor extends Object
Global AboutCommandProcessor__sinit% = 0
Global AboutCommandProcessor__sv_instance% = 0
Function AboutCommandProcessor__sget_instance%()
    AboutCommandProcessor__clinit()
    Return AboutCommandProcessor__sv_instance
    Return 0
End Function
Function AboutCommandProcessor__sset_instance%(v%)
    AboutCommandProcessor__clinit()
    AboutCommandProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function AboutCommandProcessor__clinit%()
    If (AboutCommandProcessor__sinit <> 0) Then
        Return 0
    EndIf
    AboutCommandProcessor__sinit = 1
    Object__clinit()
    AboutCommandProcessor__sv_instance = AboutCommandProcessor__new_0()
    Return 0
    Return 0
End Function
Function AboutCommandProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AboutCommandProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AboutCommandProcessor__initFields(this)
    Return 0
End Function
Function AboutCommandProcessor__new_0%()
    Local this%
    AboutCommandProcessor__clinit()
    this = jnew(jcid_AboutCommandProcessor, jsize_AboutCommandProcessor)
    AboutCommandProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AboutCommandProcessor__s_getInstance_0%()
    AboutCommandProcessor__clinit()
    Return AboutCommandProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function AboutCommandProcessor__m_process_3__pOOO%(this%, p_midletCommandListener%, p_command%, p_canvas%)
    Local l_midletCommandListener%, l_command%, l_canvas%
    l_midletCommandListener = p_midletCommandListener
    l_command = p_command
    l_canvas = p_canvas
    jm_commandAction_2__hOO__xCommand_Canvas(l_midletCommandListener, l_command, l_canvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

