; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventConfigurationData extends Object
Global UserEmailEventConfigurationData__sinit% = 0
Global UserEmailEventConfigurationData__sv_NAME% = 0
Function UserEmailEventConfigurationData__sget_NAME%()
    UserEmailEventConfigurationData__clinit()
    Return UserEmailEventConfigurationData__sv_NAME
    Return 0
End Function
Function UserEmailEventConfigurationData__sset_NAME%(v%)
    UserEmailEventConfigurationData__clinit()
    UserEmailEventConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Global UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH% = 0
Function UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH%()
    UserEmailEventConfigurationData__clinit()
    Return UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH
    Return 0
End Function
Function UserEmailEventConfigurationData__sset_LISTENER_CLASSPATH%(v%)
    UserEmailEventConfigurationData__clinit()
    UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH = v
    Return v
    Return 0
End Function
Function UserEmailEventConfigurationData__clinit%()
    If (UserEmailEventConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationData__sinit = 1
    Object__clinit()
    UserEmailEventConfigurationData__sv_NAME = jr_str(jls_6815d5abf213c7f5)
    UserEmailEventConfigurationData__sv_LISTENER_CLASSPATH = jr_str(jls_51a489e1408911b0)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationData__new_0%()
    Local this%
    UserEmailEventConfigurationData__clinit()
    this = jnew(jcid_UserEmailEventConfigurationData, jsize_UserEmailEventConfigurationData)
    UserEmailEventConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_51a489e1408911b0 "EMAIL_EVENT_CONFIGURATION_LISTENER_CLASSPATH"
; jstr jls_6815d5abf213c7f5 "EMAIL_EVENT_CONFIGURATION_NAME"

