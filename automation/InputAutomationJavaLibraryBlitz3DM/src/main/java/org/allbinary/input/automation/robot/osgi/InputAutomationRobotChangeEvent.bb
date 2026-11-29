; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotChangeEvent extends Object
; jfield InputAutomationRobotChangeEvent inputAutomationRobotInterfaceWrapper
Global InputAutomationRobotChangeEvent__sinit% = 0
Function InputAutomationRobotChangeEvent__clinit%()
    If (InputAutomationRobotChangeEvent__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotChangeEvent__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotChangeEvent__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationRobotChangeEvent__init_1%(this%, p_inputAutomationRobotInterfaceWrapper%)
    Local l_inputAutomationRobotInterfaceWrapper%
    l_inputAutomationRobotInterfaceWrapper = p_inputAutomationRobotInterfaceWrapper
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotChangeEvent__initFields(this)
    jm_setInputAutomationRobotInterfaceWrapper_1__hO(this, l_inputAutomationRobotInterfaceWrapper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotChangeEvent__new_1%(p_inputAutomationRobotInterfaceWrapper%)
    Local this%
    InputAutomationRobotChangeEvent__clinit()
    this = jnew(jcid_InputAutomationRobotChangeEvent, jsize_InputAutomationRobotChangeEvent)
    InputAutomationRobotChangeEvent__init_1(this, p_inputAutomationRobotInterfaceWrapper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotChangeEvent__m_getInputAutomationRobotInterfaceWrapper_0%(this%)
    Return InputAutomationRobotChangeEvent__uget_inputAutomationRobotInterfaceWrapper(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotChangeEvent__m_setInputAutomationRobotInterfaceWrapper_1__pO%(this%, p_inputAutomationRobotInterfaceWrapper%)
    Local l_inputAutomationRobotInterfaceWrapper%
    l_inputAutomationRobotInterfaceWrapper = p_inputAutomationRobotInterfaceWrapper
    InputAutomationRobotChangeEvent__uset_inputAutomationRobotInterfaceWrapper(this, l_inputAutomationRobotInterfaceWrapper)
    Return 0
    Return 0
End Function

