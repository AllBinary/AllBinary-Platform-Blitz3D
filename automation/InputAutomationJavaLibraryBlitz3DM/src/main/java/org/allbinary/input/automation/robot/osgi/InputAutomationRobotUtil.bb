; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotUtil extends Object
Global InputAutomationRobotUtil__sinit% = 0
Function InputAutomationRobotUtil__clinit%()
    If (InputAutomationRobotUtil__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationRobotUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotUtil__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotUtil__new_0%()
    Local this%
    InputAutomationRobotUtil__clinit()
    this = jnew(jcid_InputAutomationRobotUtil, jsize_InputAutomationRobotUtil)
    InputAutomationRobotUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotUtil__s_getChangeEvent_1__pO%(p_inputRobotInterface%)
    Local l_inputRobotInterface%, l_inputAutomationRobotInterfaceWrapper%, l_inputAutomationRobotChangeEvent%
    InputAutomationRobotUtil__clinit()
    l_inputRobotInterface = p_inputRobotInterface
    l_inputAutomationRobotInterfaceWrapper = InputAutomationRobotInterfaceWrapper__new_1(l_inputRobotInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationRobotChangeEvent = InputAutomationRobotChangeEvent__new_1(l_inputAutomationRobotInterfaceWrapper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_inputAutomationRobotChangeEvent
    Return 0
    Return 0
End Function

