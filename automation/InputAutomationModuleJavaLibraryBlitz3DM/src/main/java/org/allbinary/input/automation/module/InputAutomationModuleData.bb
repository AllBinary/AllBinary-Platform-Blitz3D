; jpackage org.allbinary.input.automation.module
; jclass InputAutomationModuleData extends Object
Global InputAutomationModuleData__sinit% = 0
Global InputAutomationModuleData__sv_NAME% = 0
Function InputAutomationModuleData__sget_NAME%()
    InputAutomationModuleData__clinit()
    Return InputAutomationModuleData__sv_NAME
    Return 0
End Function
Function InputAutomationModuleData__sset_NAME%(v%)
    InputAutomationModuleData__clinit()
    InputAutomationModuleData__sv_NAME = v
    Return v
    Return 0
End Function
Global InputAutomationModuleData__sv_MODULE_NAME_END% = 0
Function InputAutomationModuleData__sget_MODULE_NAME_END%()
    InputAutomationModuleData__clinit()
    Return InputAutomationModuleData__sv_MODULE_NAME_END
    Return 0
End Function
Function InputAutomationModuleData__sset_MODULE_NAME_END%(v%)
    InputAutomationModuleData__clinit()
    InputAutomationModuleData__sv_MODULE_NAME_END = v
    Return v
    Return 0
End Function
Function InputAutomationModuleData__clinit%()
    If (InputAutomationModuleData__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleData__sinit = 1
    Object__clinit()
    InputAutomationModuleData__sv_NAME = jr_str(jls_1244c4a6037a43d2)
    InputAutomationModuleData__sv_MODULE_NAME_END = jr_str(jls_dd5a3c082e46b9c5)
    Return 0
    Return 0
End Function
Function InputAutomationModuleData__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationModuleData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModuleData__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModuleData__new_0%()
    Local this%
    InputAutomationModuleData__clinit()
    this = jnew(jcid_InputAutomationModuleData, jsize_InputAutomationModuleData)
    InputAutomationModuleData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1244c4a6037a43d2 "INPUT_AUTOMATION_MODULE"
; jstr jls_dd5a3c082e46b9c5 " Module"

