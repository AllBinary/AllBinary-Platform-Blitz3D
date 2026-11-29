; jpackage bundle.input.automation.module
; jclass InputAutomationModuleService extends Object implements InputAutomationModuleServiceInterface
; jfield InputAutomationModuleService inputAutomationModuleInterfaceArray
Global InputAutomationModuleService__sinit% = 0
Function InputAutomationModuleService__clinit%()
    If (InputAutomationModuleService__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleService__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationModuleService__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationModuleService__init_1%(this%, p_inputAutomationModuleInterfaceArray%)
    Local l_inputAutomationModuleInterfaceArray%
    l_inputAutomationModuleInterfaceArray = p_inputAutomationModuleInterfaceArray
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleService__initFields(this)
    jm_setInputAutomationModuleInterfaceArray_1__hA(this, l_inputAutomationModuleInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationModuleService__new_1%(p_inputAutomationModuleInterfaceArray%)
    Local this%
    InputAutomationModuleService__clinit()
    this = jnew(jcid_InputAutomationModuleService, jsize_InputAutomationModuleService)
    InputAutomationModuleService__init_1(this, p_inputAutomationModuleInterfaceArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationModuleService__m_getInputAutomationModuleInterfaceArray_0%(this%)
    Return InputAutomationModuleService__uget_inputAutomationModuleInterfaceArray(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleService__m_setInputAutomationModuleInterfaceArray_1__pA%(this%, p_inputAutomationModuleInterfaceArray%)
    Local l_inputAutomationModuleInterfaceArray%
    l_inputAutomationModuleInterfaceArray = p_inputAutomationModuleInterfaceArray
    InputAutomationModuleService__uset_inputAutomationModuleInterfaceArray(this, l_inputAutomationModuleInterfaceArray)
    Return 0
    Return 0
End Function

