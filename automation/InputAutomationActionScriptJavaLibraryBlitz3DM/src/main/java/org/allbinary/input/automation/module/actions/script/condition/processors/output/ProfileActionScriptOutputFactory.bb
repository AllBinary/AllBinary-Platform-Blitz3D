; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ProfileActionScriptOutputFactory extends Object
Global ProfileActionScriptOutputFactory__sinit% = 0
Function ProfileActionScriptOutputFactory__clinit%()
    If (ProfileActionScriptOutputFactory__sinit <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptOutputFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProfileActionScriptOutputFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ProfileActionScriptOutputFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptOutputFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ProfileActionScriptOutputFactory__new_0%()
    Local this%
    ProfileActionScriptOutputFactory__clinit()
    this = jnew(jcid_ProfileActionScriptOutputFactory, jsize_ProfileActionScriptOutputFactory)
    ProfileActionScriptOutputFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfileActionScriptOutputFactory__s_getInstance_1__pO%(p_node%)
    Local l_node%, l_profileActionScriptOutputInterface%
    ProfileActionScriptOutputFactory__clinit()
    l_node = p_node
    l_profileActionScriptOutputInterface = 0
    If (DomSearchHelper__s_getNodeNoThrow_2__hSU(ImageActionScriptOutputData__sget_NAME(), jm_getChildNodes_0(l_node)) <> 0) Then
        l_profileActionScriptOutputInterface = ImageActionScriptOutput__new_1(l_node)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_c8874eb81646c531)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_profileActionScriptOutputInterface
    Return 0
    Return 0
End Function
; jstr jls_c8874eb81646c531 "No Such ActionScript Output"

