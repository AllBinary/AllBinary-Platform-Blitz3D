; jpackage org.allbinary.input.automation.actions.script.condition
; jclass ProfileActionScriptConditionFactory extends Object
Global ProfileActionScriptConditionFactory__sinit% = 0
Function ProfileActionScriptConditionFactory__clinit%()
    If (ProfileActionScriptConditionFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptConditionFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProfileActionScriptConditionFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProfileActionScriptConditionFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptConditionFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProfileActionScriptConditionFactory__new_0%()
    Local this%
    ProfileActionScriptConditionFactory__clinit()
    this = jnew(jcid_ProfileActionScriptConditionFactory, jsize_ProfileActionScriptConditionFactory)
    ProfileActionScriptConditionFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfileActionScriptConditionFactory__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_profileActionScriptConditionInterface%
    ProfileActionScriptConditionFactory__clinit()
    l_node = p_node
    l_profileActionScriptConditionInterface = 0
    If (DomSearchHelper__s_getNodeNoThrow_2__hSU(ColorAtActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptConditionInterface = ColorAtActionScriptCondition__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (DomSearchHelper__s_getNodeNoThrow_2__hSU(TimeIntervalActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptConditionInterface = TimeIntervalActionScriptCondition__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (DomSearchHelper__s_getNodeNoThrow_2__hSU(AlwaysActionScriptConditionData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptConditionInterface = AlwaysActionScriptCondition__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_profileActionScriptConditionInterface
    Return 0
    Return 0
End Function

