; jpackage org.allbinary.graphics.displayable.screen
; jclass ScreenRepaintProcessor extends Processor
; jfield ScreenRepaintProcessor displayable
Global ScreenRepaintProcessor__sinit% = 0
Function ScreenRepaintProcessor__clinit%()
    If (ScreenRepaintProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ScreenRepaintProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessor__init_1%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenRepaintProcessor__initFields(this)
    ScreenRepaintProcessor__uset_displayable(this, l_displayable)
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessor__new_1%(p_displayable%)
    Local this%
    ScreenRepaintProcessor__clinit()
    this = jnew(jcid_ScreenRepaintProcessor, jsize_ScreenRepaintProcessor)
    ScreenRepaintProcessor__init_1(this, p_displayable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenRepaintProcessor__m_process_0%(this%)
    ScreenRepaintUtil__s_repaint_1__hO(ScreenRepaintProcessor__uget_displayable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

