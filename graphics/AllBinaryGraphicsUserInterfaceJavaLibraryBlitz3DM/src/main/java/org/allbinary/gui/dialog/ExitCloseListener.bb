; jpackage org.allbinary.gui.dialog
; jclass ExitCloseListener extends Object implements CloseJDialogListenerInterface
Global ExitCloseListener__sinit% = 0
Function ExitCloseListener__clinit%()
    If (ExitCloseListener__sinit <> 0) Then
        Return 0
    EndIf
    ExitCloseListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ExitCloseListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function ExitCloseListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExitCloseListener__initFields(this)
    Return 0
    Return 0
End Function
Function ExitCloseListener__new_0%()
    Local this%
    ExitCloseListener__clinit()
    this = jnew(jcid_ExitCloseListener, jsize_ExitCloseListener)
    ExitCloseListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExitCloseListener__m_onClose_0%(this%)
    System__s_exit_1__hI(($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

