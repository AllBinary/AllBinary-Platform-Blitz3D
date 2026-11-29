; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileActionData extends Object
Global GenericProfileActionData__sinit% = 0
Global GenericProfileActionData__sv_NAME% = 0
Function GenericProfileActionData__sget_NAME%()
    GenericProfileActionData__clinit()
    Return GenericProfileActionData__sv_NAME
    Return 0
End Function
Function GenericProfileActionData__sset_NAME%(v%)
    GenericProfileActionData__clinit()
    GenericProfileActionData__sv_NAME = v
    Return v
    Return 0
End Function
Global GenericProfileActionData__sv_SCRIPT% = 0
Function GenericProfileActionData__sget_SCRIPT%()
    GenericProfileActionData__clinit()
    Return GenericProfileActionData__sv_SCRIPT
    Return 0
End Function
Function GenericProfileActionData__sset_SCRIPT%(v%)
    GenericProfileActionData__clinit()
    GenericProfileActionData__sv_SCRIPT = v
    Return v
    Return 0
End Function
Function GenericProfileActionData__clinit%()
    If (GenericProfileActionData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionData__sinit = 1
    Object__clinit()
    GenericProfileActionData__sv_NAME = jr_str(jls_e6a3771673652ef3)
    GenericProfileActionData__sv_SCRIPT = jr_str(jls_a405d2102f373bf0)
    Return 0
    Return 0
End Function
Function GenericProfileActionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionData__new_0%()
    Local this%
    GenericProfileActionData__clinit()
    this = jnew(jcid_GenericProfileActionData, jsize_GenericProfileActionData)
    GenericProfileActionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_a405d2102f373bf0 "GENERIC_CONFIGURATION_PROFILE_ACTION_SCRIPT"
; jstr jls_e6a3771673652ef3 "GENERIC_CONFIGURATION_PROFILE_ACTION_NAME"

