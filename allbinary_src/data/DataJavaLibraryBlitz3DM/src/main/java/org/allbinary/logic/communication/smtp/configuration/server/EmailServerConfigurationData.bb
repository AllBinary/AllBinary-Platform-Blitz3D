; jpackage org.allbinary.logic.communication.smtp.configuration.server
; jclass EmailServerConfigurationData extends Object
Global EmailServerConfigurationData__sinit% = 0
Global EmailServerConfigurationData__sv_NAME% = 0
Function EmailServerConfigurationData__sget_NAME%()
    EmailServerConfigurationData__clinit()
    Return EmailServerConfigurationData__sv_NAME
    Return 0
End Function
Function EmailServerConfigurationData__sset_NAME%(v%)
    EmailServerConfigurationData__clinit()
    EmailServerConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Global EmailServerConfigurationData__sv_SERVER% = 0
Function EmailServerConfigurationData__sget_SERVER%()
    EmailServerConfigurationData__clinit()
    Return EmailServerConfigurationData__sv_SERVER
    Return 0
End Function
Function EmailServerConfigurationData__sset_SERVER%(v%)
    EmailServerConfigurationData__clinit()
    EmailServerConfigurationData__sv_SERVER = v
    Return v
    Return 0
End Function
Global EmailServerConfigurationData__sv_ACCOUNT% = 0
Function EmailServerConfigurationData__sget_ACCOUNT%()
    EmailServerConfigurationData__clinit()
    Return EmailServerConfigurationData__sv_ACCOUNT
    Return 0
End Function
Function EmailServerConfigurationData__sset_ACCOUNT%(v%)
    EmailServerConfigurationData__clinit()
    EmailServerConfigurationData__sv_ACCOUNT = v
    Return v
    Return 0
End Function
Global EmailServerConfigurationData__sv_PASSWORD% = 0
Function EmailServerConfigurationData__sget_PASSWORD%()
    EmailServerConfigurationData__clinit()
    Return EmailServerConfigurationData__sv_PASSWORD
    Return 0
End Function
Function EmailServerConfigurationData__sset_PASSWORD%(v%)
    EmailServerConfigurationData__clinit()
    EmailServerConfigurationData__sv_PASSWORD = v
    Return v
    Return 0
End Function
Function EmailServerConfigurationData__clinit%()
    If (EmailServerConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationData__sinit = 1
    Object__clinit()
    EmailServerConfigurationData__sv_NAME = jr_str(jls_0a21b4a26ca910d8)
    EmailServerConfigurationData__sv_SERVER = jr_str(jls_f273a61a9d2187f4)
    EmailServerConfigurationData__sv_ACCOUNT = jr_str(jls_d740d63f134bac40)
    EmailServerConfigurationData__sv_PASSWORD = jr_str(jls_bace14a1f4c11a62)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationData__new_0%()
    Local this%
    EmailServerConfigurationData__clinit()
    this = jnew(jcid_EmailServerConfigurationData, jsize_EmailServerConfigurationData)
    EmailServerConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0a21b4a26ca910d8 "EMAIL_SERVER_CONFIGURATION_NAME"
; jstr jls_bace14a1f4c11a62 "EMAIL_SERVER_CONFIGURATION_PASSWORD"
; jstr jls_d740d63f134bac40 "EMAIL_SERVER_CONFIGURATION_ACCOUNT"
; jstr jls_f273a61a9d2187f4 "EMAIL_SERVER_CONFIGURATION_SERVER"

