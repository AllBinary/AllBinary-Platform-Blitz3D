; jpackage org.allbinary.logic.communication.smtp.configuration.user
; jclass UserEmailConfigurationData extends Object
Global UserEmailConfigurationData__sinit% = 0
Global UserEmailConfigurationData__sv_NAME% = 0
Function UserEmailConfigurationData__sget_NAME%()
    UserEmailConfigurationData__clinit()
    Return UserEmailConfigurationData__sv_NAME
    Return 0
End Function
Function UserEmailConfigurationData__sset_NAME%(v%)
    UserEmailConfigurationData__clinit()
    UserEmailConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Function UserEmailConfigurationData__clinit%()
    If (UserEmailConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationData__sinit = 1
    Object__clinit()
    UserEmailConfigurationData__sv_NAME = jr_str(jls_72bcfa26baa8cfe7)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationData__new_0%()
    Local this%
    UserEmailConfigurationData__clinit()
    this = jnew(jcid_UserEmailConfigurationData, jsize_UserEmailConfigurationData)
    UserEmailConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_72bcfa26baa8cfe7 "USER_EMAIL_CONFIGURATION_NAME"

