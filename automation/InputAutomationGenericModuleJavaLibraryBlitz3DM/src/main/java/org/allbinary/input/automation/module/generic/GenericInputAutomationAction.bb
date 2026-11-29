; jpackage org.allbinary.input.automation.module.generic
; jclass GenericInputAutomationAction extends Object implements InputAutomationActionInterface
Global GenericInputAutomationAction__sinit% = 0
Function GenericInputAutomationAction__clinit%()
    If (GenericInputAutomationAction__sinit <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationAction__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GenericInputAutomationAction__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericInputAutomationAction__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericInputAutomationAction__initFields(this)
    Return 0
    Return 0
End Function
Function GenericInputAutomationAction__new_0%()
    Local this%
    GenericInputAutomationAction__clinit()
    this = jnew(jcid_GenericInputAutomationAction, jsize_GenericInputAutomationAction)
    GenericInputAutomationAction__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericInputAutomationAction__m_test_0%(this%)
    Return 0
    Return 0
End Function
Function GenericInputAutomationAction__m_getInputRobotInterfaceArray_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

