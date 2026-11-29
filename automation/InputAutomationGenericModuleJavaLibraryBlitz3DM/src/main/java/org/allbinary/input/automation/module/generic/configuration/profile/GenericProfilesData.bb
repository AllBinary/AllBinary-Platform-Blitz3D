; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfilesData extends Object
Global GenericProfilesData__sinit% = 0
Global GenericProfilesData__sv_NAME% = 0
Function GenericProfilesData__sget_NAME%()
    GenericProfilesData__clinit()
    Return GenericProfilesData__sv_NAME
    Return 0
End Function
Function GenericProfilesData__sset_NAME%(v%)
    GenericProfilesData__clinit()
    GenericProfilesData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfilesData__clinit%()
    If (GenericProfilesData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfilesData__sinit = 1
    Object__clinit()
    GenericProfilesData__sv_NAME = jr_str(jls_3f71b8d684b183f6)
    Return 0
    Return 0
End Function
Function GenericProfilesData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfilesData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfilesData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfilesData__new_0%()
    Local this%
    GenericProfilesData__clinit()
    this = jnew(jcid_GenericProfilesData, jsize_GenericProfilesData)
    GenericProfilesData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3f71b8d684b183f6 "GENERIC_PROFILES_NAME"

