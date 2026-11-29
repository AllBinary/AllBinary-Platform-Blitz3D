; jpackage org.allbinary.input.automation.module
; jclass NewInputAutomationModulesData extends Object
Global NewInputAutomationModulesData__sinit% = 0
Global NewInputAutomationModulesData__sv_NAME% = 0
Function NewInputAutomationModulesData__sget_NAME%()
    NewInputAutomationModulesData__clinit()
    Return NewInputAutomationModulesData__sv_NAME
    Return 0
End Function
Function NewInputAutomationModulesData__sset_NAME%(v%)
    NewInputAutomationModulesData__clinit()
    NewInputAutomationModulesData__sv_NAME = v
    Return v
    Return 0
End Function
Function NewInputAutomationModulesData__clinit%()
    If (NewInputAutomationModulesData__sinit <> 0) Then
        Return 0
    EndIf
    NewInputAutomationModulesData__sinit = 1
    Object__clinit()
    NewInputAutomationModulesData__sv_NAME = jr_str(jls_1e86127f57f87db4)
    Return 0
    Return 0
End Function
Function NewInputAutomationModulesData__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewInputAutomationModulesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewInputAutomationModulesData__initFields(this)
    Return 0
    Return 0
End Function
Function NewInputAutomationModulesData__new_0%()
    Local this%
    NewInputAutomationModulesData__clinit()
    this = jnew(jcid_NewInputAutomationModulesData, jsize_NewInputAutomationModulesData)
    NewInputAutomationModulesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1e86127f57f87db4 "NEW_INPUT_AUTOMATION_MODULES"

