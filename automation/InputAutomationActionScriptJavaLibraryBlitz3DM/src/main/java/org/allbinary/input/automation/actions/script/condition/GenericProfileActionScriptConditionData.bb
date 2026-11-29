; jpackage org.allbinary.input.automation.actions.script.condition
; jclass GenericProfileActionScriptConditionData extends Object
Global GenericProfileActionScriptConditionData__sinit% = 0
Global GenericProfileActionScriptConditionData__sv_NAME% = 0
Function GenericProfileActionScriptConditionData__sget_NAME%()
    GenericProfileActionScriptConditionData__clinit()
    Return GenericProfileActionScriptConditionData__sv_NAME
    Return 0
End Function
Function GenericProfileActionScriptConditionData__sset_NAME%(v%)
    GenericProfileActionScriptConditionData__clinit()
    GenericProfileActionScriptConditionData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileActionScriptConditionData__clinit%()
    If (GenericProfileActionScriptConditionData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptConditionData__sinit = 1
    Object__clinit()
    GenericProfileActionScriptConditionData__sv_NAME = jr_str(jls_c2645d4d5472bdcd)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptConditionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptConditionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptConditionData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptConditionData__new_0%()
    Local this%
    GenericProfileActionScriptConditionData__clinit()
    this = jnew(jcid_GenericProfileActionScriptConditionData, jsize_GenericProfileActionScriptConditionData)
    GenericProfileActionScriptConditionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_c2645d4d5472bdcd "GENERIC_CONFIGURATION_PROFILE_ACTION_IF_NAME"

