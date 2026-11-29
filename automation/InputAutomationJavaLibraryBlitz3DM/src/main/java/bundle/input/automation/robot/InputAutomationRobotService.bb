; jpackage bundle.input.automation.robot
; jclass InputAutomationRobotService extends Object implements InputAutomationRobotServiceInterface
; jfield InputAutomationRobotService inputRobotInterfaceArray
Global InputAutomationRobotService__sinit% = 0
Function InputAutomationRobotService__clinit%()
    If (InputAutomationRobotService__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotService__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationRobotService__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationRobotService__init_1%(this%, p_inputRobotInterfaceArray%)
    Local l_inputRobotInterfaceArray%
    l_inputRobotInterfaceArray = p_inputRobotInterfaceArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationRobotService__initFields(this)
    jm_setInputRobotInterfaceArray_1__hA(this, l_inputRobotInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationRobotService__new_1%(p_inputRobotInterfaceArray%)
    Local this%
    InputAutomationRobotService__clinit()
    this = jnew(jcid_InputAutomationRobotService, jsize_InputAutomationRobotService)
    InputAutomationRobotService__init_1(this, p_inputRobotInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationRobotService__m_getInputRobotInterfaceArray_0%(this%)
    Return InputAutomationRobotService__uget_inputRobotInterfaceArray(this)
    Return 0
    Return 0
End Function
Function InputAutomationRobotService__m_setInputRobotInterfaceArray_1__pA%(this%, p_inputRobotInterfaceArray%)
    Local l_inputRobotInterfaceArray%
    l_inputRobotInterfaceArray = p_inputRobotInterfaceArray
    InputAutomationRobotService__uset_inputRobotInterfaceArray(this, l_inputRobotInterfaceArray)
    Return 0
    Return 0
End Function

