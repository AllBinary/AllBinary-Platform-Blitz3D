; jpackage org.allbinary.input.automation.actions.script.condition
; jclass AlwaysActionScriptConditionData extends Object
Global AlwaysActionScriptConditionData__sinit% = 0
Global AlwaysActionScriptConditionData__sv_NAME% = 0
Function AlwaysActionScriptConditionData__sget_NAME%()
    AlwaysActionScriptConditionData__clinit()
    Return AlwaysActionScriptConditionData__sv_NAME
    Return 0
End Function
Function AlwaysActionScriptConditionData__sset_NAME%(v%)
    AlwaysActionScriptConditionData__clinit()
    AlwaysActionScriptConditionData__sv_NAME = v
    Return v
    Return 0
End Function
Global AlwaysActionScriptConditionData__sv_IS_ON% = 0
Function AlwaysActionScriptConditionData__sget_IS_ON%()
    AlwaysActionScriptConditionData__clinit()
    Return AlwaysActionScriptConditionData__sv_IS_ON
    Return 0
End Function
Function AlwaysActionScriptConditionData__sset_IS_ON%(v%)
    AlwaysActionScriptConditionData__clinit()
    AlwaysActionScriptConditionData__sv_IS_ON = v
    Return v
    Return 0
End Function
Function AlwaysActionScriptConditionData__clinit%()
    If (AlwaysActionScriptConditionData__sinit <> 0) Then
        Return 0
    EndIf
    AlwaysActionScriptConditionData__sinit = 1
    Object__clinit()
    AlwaysActionScriptConditionData__sv_NAME = jr_str(jls_d3cfe34036c3f727)
    AlwaysActionScriptConditionData__sv_IS_ON = jr_str(jls_84f014d248ff2224)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptConditionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptConditionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AlwaysActionScriptConditionData__initFields(this)
    Return 0
    Return 0
End Function
Function AlwaysActionScriptConditionData__new_0%()
    Local this%
    AlwaysActionScriptConditionData__clinit()
    this = jnew(jcid_AlwaysActionScriptConditionData, jsize_AlwaysActionScriptConditionData)
    AlwaysActionScriptConditionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_84f014d248ff2224 "ALWAYS_ACTION_CONDITION_IS_ON"
; jstr jls_d3cfe34036c3f727 "ALWAYS_ACTION_CONDITION_NAME"

