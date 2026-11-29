; jpackage org.allbinary.input.automation.module.generic.configuration.profile
; jclass GenericProfileData extends Object
Global GenericProfileData__sinit% = 0
Global GenericProfileData__sv_NAME% = 0
Function GenericProfileData__sget_NAME%()
    GenericProfileData__clinit()
    Return GenericProfileData__sv_NAME
    Return 0
End Function
Function GenericProfileData__sset_NAME%(v%)
    GenericProfileData__clinit()
    GenericProfileData__sv_NAME = v
    Return v
    Return 0
End Function
Function GenericProfileData__clinit%()
    If (GenericProfileData__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileData__sinit = 1
    Object__clinit()
    GenericProfileData__sv_NAME = jr_str(jls_e66aad39d0809e57)
    Return 0
    Return 0
End Function
Function GenericProfileData__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileData__initFields(this)
    Return 0
    Return 0
End Function
Function GenericProfileData__new_0%()
    Local this%
    GenericProfileData__clinit()
    this = jnew(jcid_GenericProfileData, jsize_GenericProfileData)
    GenericProfileData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_e66aad39d0809e57 "GENERIC_PROFILE_NAME"

