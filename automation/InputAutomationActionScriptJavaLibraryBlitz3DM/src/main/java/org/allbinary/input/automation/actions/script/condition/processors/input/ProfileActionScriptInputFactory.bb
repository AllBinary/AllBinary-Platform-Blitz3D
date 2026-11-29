; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass ProfileActionScriptInputFactory extends Object
Global ProfileActionScriptInputFactory__sinit% = 0
Function ProfileActionScriptInputFactory__clinit%()
    If (ProfileActionScriptInputFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptInputFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProfileActionScriptInputFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProfileActionScriptInputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptInputFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProfileActionScriptInputFactory__new_0%()
    Local this%
    ProfileActionScriptInputFactory__clinit()
    this = jnew(jcid_ProfileActionScriptInputFactory, jsize_ProfileActionScriptInputFactory)
    ProfileActionScriptInputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfileActionScriptInputFactory__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_profileActionScriptInputInterface%
    ProfileActionScriptInputFactory__clinit()
    l_node = p_node
    l_profileActionScriptInputInterface = 0
    If (DomSearchHelper__s_getNodeNoThrow_2__hSU(KeyboardActionScriptInputData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptInputInterface = KeyboardActionScriptInput__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (DomSearchHelper__s_getNodeNoThrow_2__hSU(MouseActionScriptInputData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptInputInterface = MouseActionScriptInput__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_b0efac974c1e5c93)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_profileActionScriptInputInterface
    Return 0
    Return 0
End Function
; jstr jls_b0efac974c1e5c93 "No Such ActionScript Input"

