; jpackage org.allbinary.input.automation.module
; jclass InputAutomationModulesData extends Object
Global InputAutomationModulesData__sinit% = 0
Global InputAutomationModulesData__sv_NAME% = 0
Function InputAutomationModulesData__sget_NAME%()
    InputAutomationModulesData__clinit()
    Return InputAutomationModulesData__sv_NAME
    Return 0
End Function
Function InputAutomationModulesData__sset_NAME%(v%)
    InputAutomationModulesData__clinit()
    InputAutomationModulesData__sv_NAME = v
    Return v
    Return 0
End Function
Function InputAutomationModulesData__clinit%()
    If (InputAutomationModulesData__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationModulesData__sinit = 1
    Object__clinit()
    InputAutomationModulesData__sv_NAME = jr_str(jls_729f841cb273db5d)
    Return 0
    Return 0
End Function
Function InputAutomationModulesData__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationModulesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationModulesData__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationModulesData__new_0%()
    Local this%
    InputAutomationModulesData__clinit()
    this = jnew(jcid_InputAutomationModulesData, jsize_InputAutomationModulesData)
    InputAutomationModulesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_729f841cb273db5d "INPUT_AUTOMATION_MODULES"

