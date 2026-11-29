; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventsConfigurationData extends Object
Global UserEmailEventsConfigurationData__sinit% = 0
Global UserEmailEventsConfigurationData__sv_NAME% = 0
Function UserEmailEventsConfigurationData__sget_NAME%()
    UserEmailEventsConfigurationData__clinit()
    Return UserEmailEventsConfigurationData__sv_NAME
    Return 0
End Function
Function UserEmailEventsConfigurationData__sset_NAME%(v%)
    UserEmailEventsConfigurationData__clinit()
    UserEmailEventsConfigurationData__sv_NAME = v
    Return v
    Return 0
End Function
Function UserEmailEventsConfigurationData__clinit%()
    If (UserEmailEventsConfigurationData__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationData__sinit = 1
    Object__clinit()
    UserEmailEventsConfigurationData__sv_NAME = jr_str(jls_46af18409e699333)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationData__initFields(this)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationData__new_0%()
    Local this%
    UserEmailEventsConfigurationData__clinit()
    this = jnew(jcid_UserEmailEventsConfigurationData, jsize_UserEmailEventsConfigurationData)
    UserEmailEventsConfigurationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_46af18409e699333 "EMAIL_EVENTS_CONFIGURATION_NAME"

