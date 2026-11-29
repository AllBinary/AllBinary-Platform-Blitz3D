; jpackage javax.microedition.lcdui
; jclass NullCanvas extends Canvas
Global NullCanvas__sinit% = 0
Global NullCanvas__sv_NULL_CANVAS% = 0
Function NullCanvas__sget_NULL_CANVAS%()
    NullCanvas__clinit()
    Return NullCanvas__sv_NULL_CANVAS
    Return 0
End Function
Function NullCanvas__sset_NULL_CANVAS%(v%)
    NullCanvas__clinit()
    NullCanvas__sv_NULL_CANVAS = v
    Return v
    Return 0
End Function
Function NullCanvas__clinit%()
    If (NullCanvas__sinit <> 0) Then
        Return 0
    EndIf
    NullCanvas__sinit = 1
    Canvas__clinit()
    NullCanvas__sv_NULL_CANVAS = NullCanvas__new_0()
    Return 0
    Return 0
End Function
Function NullCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__init_0%(this%)
    Canvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullCanvas__initFields(this)
    Return 0
    Return 0
End Function
Function NullCanvas__new_0%()
    Local this%
    NullCanvas__clinit()
    this = jnew(jcid_NullCanvas, jsize_NullCanvas)
    NullCanvas__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullCanvas__m_setFullScreenMode_1__pZ%(this%, p_mode%)
    Local l_mode%
    l_mode = p_mode
    Return 0
    Return 0
End Function
Function NullCanvas__m_sizeChanged_2__pII%(this%, p_w%, p_h%)
    Local l_w%, l_h%
    l_w = p_w
    l_h = p_h
    Return 0
    Return 0
End Function
Function NullCanvas__m_getCommandStack_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCanvas__m_isCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCanvas__m_addCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    Return 0
    Return 0
End Function
Function NullCanvas__m_removeCommand_1__pO%(this%, p_command%)
    Local l_command%
    l_command = p_command
    Return 0
    Return 0
End Function
Function NullCanvas__m_removeAllCommands_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_setCommandListener_1__pO%(this%, p_l%)
    Local l_l%
    l_l = p_l
    Return 0
    Return 0
End Function
Function NullCanvas__m_getCustomCommandListener_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCanvas__m_isPaused_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCanvas__m_removePauseCommand_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_pause_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_unPause_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_process_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function NullCanvas__m_destroy_0%(this%)
    Return 0
    Return 0
End Function
Function NullCanvas__m_setPaused_1__pZ%(this%, p_isPaused%)
    Local l_isPaused%
    l_isPaused = p_isPaused
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullCanvas__m_pointerDragged_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function NullCanvas__m_pointerPressed_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function NullCanvas__m_pointerReleased_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function

