; jpackage org.allbinary.graphics.displayable.screen
; jclass ScreenRepaintProcessorFactory extends Object
Global ScreenRepaintProcessorFactory__sinit% = 0
Global ScreenRepaintProcessorFactory__sv_instance% = 0
Function ScreenRepaintProcessorFactory__sget_instance%()
    ScreenRepaintProcessorFactory__clinit()
    Return ScreenRepaintProcessorFactory__sv_instance
    Return 0
End Function
Function ScreenRepaintProcessorFactory__sset_instance%(v%)
    ScreenRepaintProcessorFactory__clinit()
    ScreenRepaintProcessorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ScreenRepaintProcessorFactory__clinit%()
    If (ScreenRepaintProcessorFactory__sinit <> 0) Then
        Return 0
    EndIf
    ScreenRepaintProcessorFactory__sinit = 1
    Object__clinit()
    ScreenRepaintProcessorFactory__sv_instance = ScreenRepaintProcessorFactory__new_0()
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessorFactory__s_getInstance_0%()
    ScreenRepaintProcessorFactory__clinit()
    Return ScreenRepaintProcessorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScreenRepaintProcessorFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ScreenRepaintProcessorFactory__new_0%()
    Local this%
    ScreenRepaintProcessorFactory__clinit()
    this = jnew(jcid_ScreenRepaintProcessorFactory, jsize_ScreenRepaintProcessorFactory)
    ScreenRepaintProcessorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScreenRepaintProcessorFactory__m_create_1__pO%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    If (J2MEUtil__s_isJ2ME_0() = 0) Then
        Return ScreenRepaintProcessor__new_1(l_displayable)
    Else
        Return Processor__s_getInstance_0()
    EndIf
    Return 0
    Return 0
End Function

