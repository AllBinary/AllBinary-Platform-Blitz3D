; jpackage org.allbinary.input.automation
; jclass InputAutomationData extends Object
Global InputAutomationData__sinit% = 0
Global InputAutomationData__sv_NAME% = 0
Function InputAutomationData__sget_NAME%()
    InputAutomationData__clinit()
    Return InputAutomationData__sv_NAME
    Return 0
End Function
Function InputAutomationData__sset_NAME%(v%)
    InputAutomationData__clinit()
    InputAutomationData__sv_NAME = v
    Return v
    Return 0
End Function
Global InputAutomationData__sv_INSTALLATION% = 0
Function InputAutomationData__sget_INSTALLATION%()
    InputAutomationData__clinit()
    Return InputAutomationData__sv_INSTALLATION
    Return 0
End Function
Function InputAutomationData__sset_INSTALLATION%(v%)
    InputAutomationData__clinit()
    InputAutomationData__sv_INSTALLATION = v
    Return v
    Return 0
End Function
Function InputAutomationData__clinit%()
    If (InputAutomationData__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationData__sinit = 1
    Object__clinit()
    InputAutomationData__sv_NAME = jr_str(jls_b678c3ac70566c6b)
    InputAutomationData__sv_INSTALLATION = jr_str(jls_51ebf6f680e75da6)
    Return 0
    Return 0
End Function
Function InputAutomationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationData__initFields(this)
    Return 0
    Return 0
End Function
Function InputAutomationData__new_0%()
    Local this%
    InputAutomationData__clinit()
    this = jnew(jcid_InputAutomationData, jsize_InputAutomationData)
    InputAutomationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_51ebf6f680e75da6 "INPUT_AUTOMATION_INSTALLATION"
; jstr jls_b678c3ac70566c6b "INPUT_AUTOMATION"

