; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileActionsData extends Object
Global GenericProfileActionsData__sinit% = 0
Global GenericProfileActionsData__sv_NAME% = 0
Function GenericProfileActionsData__sget_NAME%()
    GenericProfileActionsData__clinit()
    Return GenericProfileActionsData__sv_NAME
    Return 0
End Function
Function GenericProfileActionsData__sset_NAME%(v%)
    GenericProfileActionsData__clinit()
    GenericProfileActionsData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileActionsData__clinit%()
    If (GenericProfileActionsData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsData__sinit = 1
    Object__clinit()
    GenericProfileActionsData__sv_NAME = jr_str(jls_6035286a11a0bd0a)
    Return 0
    Return 0
End Function
Function GenericProfileActionsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionsData__new_0%()
    Local this%
    GenericProfileActionsData__clinit()
    this = jnew(jcid_GenericProfileActionsData, jsize_GenericProfileActionsData)
    GenericProfileActionsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_6035286a11a0bd0a "GENERIC_CONFIGURATION_PROFILE_ACTIONS_NAME"

