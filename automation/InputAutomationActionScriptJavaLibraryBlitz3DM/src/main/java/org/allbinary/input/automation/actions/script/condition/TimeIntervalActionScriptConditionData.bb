; jpackage org.allbinary.input.automation.actions.script.condition
; jclass TimeIntervalActionScriptConditionData extends Object
Global TimeIntervalActionScriptConditionData__sinit% = 0
Global TimeIntervalActionScriptConditionData__sv_NAME% = 0
Function TimeIntervalActionScriptConditionData__sget_NAME%()
    TimeIntervalActionScriptConditionData__clinit()
    Return TimeIntervalActionScriptConditionData__sv_NAME
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__sset_NAME%(v%)
    TimeIntervalActionScriptConditionData__clinit()
    TimeIntervalActionScriptConditionData__sv_NAME = v
    Return v
    Return 0
End Function
Global TimeIntervalActionScriptConditionData__sv_TIME% = 0
Function TimeIntervalActionScriptConditionData__sget_TIME%()
    TimeIntervalActionScriptConditionData__clinit()
    Return TimeIntervalActionScriptConditionData__sv_TIME
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__sset_TIME%(v%)
    TimeIntervalActionScriptConditionData__clinit()
    TimeIntervalActionScriptConditionData__sv_TIME = v
    Return v
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__clinit%()
    If (TimeIntervalActionScriptConditionData__sinit <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionData__sinit = 1
    Object__clinit()
    TimeIntervalActionScriptConditionData__sv_NAME = jr_str(jls_975072969e63b4c0)
    TimeIntervalActionScriptConditionData__sv_TIME = jr_str(jls_508f82cb6cb20a79)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionData__initFields(this)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionData__new_0%()
    Local this%
    TimeIntervalActionScriptConditionData__clinit()
    this = jnew(jcid_TimeIntervalActionScriptConditionData, jsize_TimeIntervalActionScriptConditionData)
    TimeIntervalActionScriptConditionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_508f82cb6cb20a79 "TIME_INTERVAL_ACTION_CONDITION_TIME"
; jstr jls_975072969e63b4c0 "TIME_INTERVAL_ACTION_CONDITION_NAME"

