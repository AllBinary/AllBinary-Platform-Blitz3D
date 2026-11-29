; jpackage org.allbinary.input.automation.robot.osgi
; jclass InputAutomationRobotInterfaceWrapper extends Object
; jfield InputAutomationRobotInterfaceWrapper inputRobotInterface
Global InputAutomationRobotInterfaceWrapper__sinit% = 0
Function InputAutomationRobotInterfaceWrapper__clinit%()
    If (InputAutomationRobotInterfaceWrapper__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotInterfaceWrapper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotInterfaceWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationRobotInterfaceWrapper__init_1%(this%, p_inputRobotInterface%)
    Local l_inputRobotInterface%
    l_inputRobotInterface = p_inputRobotInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotInterfaceWrapper__initFields(this)
    jm_setInputRobotInterface_1__hO(this, l_inputRobotInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotInterfaceWrapper__new_1%(p_inputRobotInterface%)
    Local this%
    InputAutomationRobotInterfaceWrapper__clinit()
    this = jnew(jcid_InputAutomationRobotInterfaceWrapper, jsize_InputAutomationRobotInterfaceWrapper)
    InputAutomationRobotInterfaceWrapper__init_1(this, p_inputRobotInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotInterfaceWrapper__m_getInputRobotInterface_0%(this%)
    Return InputAutomationRobotInterfaceWrapper__uget_inputRobotInterface(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotInterfaceWrapper__m_setInputRobotInterface_1__pO%(this%, p_inputRobotInterface%)
    Local l_inputRobotInterface%
    l_inputRobotInterface = p_inputRobotInterface
    InputAutomationRobotInterfaceWrapper__uset_inputRobotInterface(this, l_inputRobotInterface)
    Return 0
    Return 0
End Function

