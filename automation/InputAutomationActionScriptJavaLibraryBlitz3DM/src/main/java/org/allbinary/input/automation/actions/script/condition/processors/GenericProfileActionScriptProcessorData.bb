; jpackage org.allbinary.input.automation.actions.script.condition.processors
; jclass GenericProfileActionScriptProcessorData extends Object
Global GenericProfileActionScriptProcessorData__sinit% = 0
Global GenericProfileActionScriptProcessorData__sv_NAME% = 0
Function GenericProfileActionScriptProcessorData__sget_NAME%()
    GenericProfileActionScriptProcessorData__clinit()
    Return GenericProfileActionScriptProcessorData__sv_NAME
    Return 0
End Function
Function GenericProfileActionScriptProcessorData__sset_NAME%(v%)
    GenericProfileActionScriptProcessorData__clinit()
    GenericProfileActionScriptProcessorData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileActionScriptProcessorData__clinit%()
    If (GenericProfileActionScriptProcessorData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptProcessorData__sinit = 1
    Object__clinit()
    GenericProfileActionScriptProcessorData__sv_NAME = jr_str(jls_61f70d47ab44c174)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptProcessorData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptProcessorData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptProcessorData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptProcessorData__new_0%()
    Local this%
    GenericProfileActionScriptProcessorData__clinit()
    this = jnew(jcid_GenericProfileActionScriptProcessorData, jsize_GenericProfileActionScriptProcessorData)
    GenericProfileActionScriptProcessorData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_61f70d47ab44c174 "GENERIC_CONFIGURATION_PROFILE_ACTION_PROCESSOR_NAME"

