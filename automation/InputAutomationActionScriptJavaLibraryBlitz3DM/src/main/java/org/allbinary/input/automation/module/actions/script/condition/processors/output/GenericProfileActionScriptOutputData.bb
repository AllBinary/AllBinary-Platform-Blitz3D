; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass GenericProfileActionScriptOutputData extends Object
Global GenericProfileActionScriptOutputData__sinit% = 0
Global GenericProfileActionScriptOutputData__sv_NAME% = 0
Function GenericProfileActionScriptOutputData__sget_NAME%()
    GenericProfileActionScriptOutputData__clinit()
    Return GenericProfileActionScriptOutputData__sv_NAME
    Return 0
End Function
Function GenericProfileActionScriptOutputData__sset_NAME%(v%)
    GenericProfileActionScriptOutputData__clinit()
    GenericProfileActionScriptOutputData__sv_NAME = v
    Return v
    Return 0
End Function
Global GenericProfileActionScriptOutputData__sv_TYPE% = 0
Function GenericProfileActionScriptOutputData__sget_TYPE%()
    GenericProfileActionScriptOutputData__clinit()
    Return GenericProfileActionScriptOutputData__sv_TYPE
    Return 0
End Function
Function GenericProfileActionScriptOutputData__sset_TYPE%(v%)
    GenericProfileActionScriptOutputData__clinit()
    GenericProfileActionScriptOutputData__sv_TYPE = v
    Return v
    Return 0
End Function
Function GenericProfileActionScriptOutputData__clinit%()
    If (GenericProfileActionScriptOutputData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptOutputData__sinit = 1
    Object__clinit()
    GenericProfileActionScriptOutputData__sv_NAME = jr_str(jls_3441203a980f684d)
    GenericProfileActionScriptOutputData__sv_TYPE = jr_str(jls_9fea889ac9f82c81)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptOutputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptOutputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptOutputData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptOutputData__new_0%()
    Local this%
    GenericProfileActionScriptOutputData__clinit()
    this = jnew(jcid_GenericProfileActionScriptOutputData, jsize_GenericProfileActionScriptOutputData)
    GenericProfileActionScriptOutputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3441203a980f684d "GENERIC_CONFIGURATION_PROFILE_ACTION_OUTPUT_NAME"
; jstr jls_9fea889ac9f82c81 "GENERIC_CONFIGURATION_PROFILE_ACTION_OUTPUT_TYPE"

