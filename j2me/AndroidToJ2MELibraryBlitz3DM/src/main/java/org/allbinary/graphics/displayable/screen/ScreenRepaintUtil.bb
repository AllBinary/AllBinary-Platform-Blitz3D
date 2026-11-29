; jpackage org.allbinary.graphics.displayable.screen
; jclass ScreenRepaintUtil extends Object
Global ScreenRepaintUtil__sinit% = 0
Function ScreenRepaintUtil__clinit%()
    If (ScreenRepaintUtil__sinit <> 0) Then
        Return 0
    EndIf
    ScreenRepaintUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ScreenRepaintUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenRepaintUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScreenRepaintUtil__initFields(this)
    Return 0
End Function
Function ScreenRepaintUtil__new_0%()
    Local this%
    ScreenRepaintUtil__clinit()
    this = jnew(jcid_ScreenRepaintUtil, jsize_ScreenRepaintUtil)
    ScreenRepaintUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenRepaintUtil__s_repaint_1__pO%(p_displayable%)
    Local l_displayable%, l_canvas%
    ScreenRepaintUtil__clinit()
    l_displayable = p_displayable
    l_canvas = l_displayable
    jm_repaint_0(l_canvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

