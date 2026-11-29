; jpackage org.allbinary.view
; jclass NullEmulatorView extends Object implements EmulatorViewInterface
Global NullEmulatorView__sinit% = 0
Global NullEmulatorView__sv_NULL_EMULATOR_VIEW% = 0
Function NullEmulatorView__sget_NULL_EMULATOR_VIEW%()
    NullEmulatorView__clinit()
    Return NullEmulatorView__sv_NULL_EMULATOR_VIEW
    Return 0
End Function
Function NullEmulatorView__sset_NULL_EMULATOR_VIEW%(v%)
    NullEmulatorView__clinit()
    NullEmulatorView__sv_NULL_EMULATOR_VIEW = v
    Return v
    Return 0
End Function
Function NullEmulatorView__clinit%()
    If (NullEmulatorView__sinit <> 0) Then
        Return 0
    EndIf
    NullEmulatorView__sinit = 1
    Object__clinit()
    NullEmulatorView__sv_NULL_EMULATOR_VIEW = NullEmulatorView__new_0()
    Return 0
    Return 0
End Function
Function NullEmulatorView__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullEmulatorView__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullEmulatorView__initFields(this)
    Return 0
End Function
Function NullEmulatorView__new_0%()
    Local this%
    NullEmulatorView__clinit()
    this = jnew(jcid_NullEmulatorView, jsize_NullEmulatorView)
    NullEmulatorView__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullEmulatorView__m_setMidlet_1__pO%(this%, p_midlet%)
    Local l_midlet%
    l_midlet = p_midlet
    Return 0
    Return 0
End Function
Function NullEmulatorView__m_onEmulatorInitComplete_1__pO%(this%, p_midletActivity%)
    Local l_midletActivity%
    l_midletActivity = p_midletActivity
    Return 0
    Return 0
End Function
Function NullEmulatorView__m_onSetDisplayable_1__pO%(this%, p_displayable%)
    Local l_displayable%
    l_displayable = p_displayable
    Return 0
    Return 0
End Function

