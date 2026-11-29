; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass GenericProfileActionScriptInputData extends Object
Global GenericProfileActionScriptInputData__sinit% = 0
Global GenericProfileActionScriptInputData__sv_NAME% = 0
Function GenericProfileActionScriptInputData__sget_NAME%()
    GenericProfileActionScriptInputData__clinit()
    Return GenericProfileActionScriptInputData__sv_NAME
    Return 0
End Function
Function GenericProfileActionScriptInputData__sset_NAME%(v%)
    GenericProfileActionScriptInputData__clinit()
    GenericProfileActionScriptInputData__sv_NAME = v
    Return v
    Return 0
End Function
Global GenericProfileActionScriptInputData__sv_TYPE% = 0
Function GenericProfileActionScriptInputData__sget_TYPE%()
    GenericProfileActionScriptInputData__clinit()
    Return GenericProfileActionScriptInputData__sv_TYPE
    Return 0
End Function
Function GenericProfileActionScriptInputData__sset_TYPE%(v%)
    GenericProfileActionScriptInputData__clinit()
    GenericProfileActionScriptInputData__sv_TYPE = v
    Return v
    Return 0
End Function
Global GenericProfileActionScriptInputData__sv_DELAY% = 0
Function GenericProfileActionScriptInputData__sget_DELAY%()
    GenericProfileActionScriptInputData__clinit()
    Return GenericProfileActionScriptInputData__sv_DELAY
    Return 0
End Function
Function GenericProfileActionScriptInputData__sset_DELAY%(v%)
    GenericProfileActionScriptInputData__clinit()
    GenericProfileActionScriptInputData__sv_DELAY = v
    Return v
    Return 0
End Function
Function GenericProfileActionScriptInputData__clinit%()
    If (GenericProfileActionScriptInputData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptInputData__sinit = 1
    Object__clinit()
    GenericProfileActionScriptInputData__sv_NAME = jr_str(jls_3cafdd0bcd409c06)
    GenericProfileActionScriptInputData__sv_TYPE = jr_str(jls_f604a622b7fe0b31)
    GenericProfileActionScriptInputData__sv_DELAY = jr_str(jls_bdd3577917941a7f)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptInputData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptInputData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptInputData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptInputData__new_0%()
    Local this%
    GenericProfileActionScriptInputData__clinit()
    this = jnew(jcid_GenericProfileActionScriptInputData, jsize_GenericProfileActionScriptInputData)
    GenericProfileActionScriptInputData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3cafdd0bcd409c06 "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_NAME"
; jstr jls_bdd3577917941a7f "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_DELAY"
; jstr jls_f604a622b7fe0b31 "GENERIC_CONFIGURATION_PROFILE_ACTION_INPUT_TYPE"

