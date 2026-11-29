; jpackage org.allbinary.logic.communication.smtp.event.modules.event.user
; jclass UserEmailEventListenerModule extends Object implements UserEmailEventListenerInterface
; jfield UserEmailEventListenerModule logUtil userInterface
Global UserEmailEventListenerModule__sinit% = 0
Function UserEmailEventListenerModule__clinit%()
    If (UserEmailEventListenerModule__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventListenerModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventListenerModule__initFields%(this%)
    UserEmailEventListenerModule__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventListenerModule__init_1%(this%, p_userInterface%)
    Local l_userInterface%
    l_userInterface = p_userInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventListenerModule__initFields(this)
    UserEmailEventListenerModule__uset_userInterface(this, l_userInterface)
    Return 0
    Return 0
End Function
Function UserEmailEventListenerModule__new_1%(p_userInterface%)
    Local this%
    UserEmailEventListenerModule__clinit()
    this = jnew(jcid_UserEmailEventListenerModule, jsize_UserEmailEventListenerModule)
    UserEmailEventListenerModule__init_1(this, p_userInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventListenerModule__m_onEmailSendFailure_1__pO%(this%, p_emailEvent%)
    Local l_emailEvent%, l_to%, l_email%
    l_emailEvent = p_emailEvent
    l_to = jm_getSecondaryEmail_0(UserEmailEventListenerModule__uget_userInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_email = BasicEmail__new_2(jm_getEmailInfo_0(l_emailEvent), l_to)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_offer_1__hO(EmailQueueFactory__s_getInstance_0(), jm_getEmail_0(l_email))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventListenerModule__m_onEmailSendRequest_1__pO%(this%, p_emailEvent%)
    Local l_emailEvent%, l_to%, l_email%
    l_emailEvent = p_emailEvent
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventListenerModule__uget_logUtil(this), jr_concat(jr_str(jls_86e013fd6eb43bcf), jm_toString_0(l_emailEvent)), this, jr_str(jls_0758892765651cdb))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_to = jm_getMainEmail_0(UserEmailEventListenerModule__uget_userInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_email = BasicEmail__new_2(jm_getEmailInfo_0(l_emailEvent), l_to)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_offer_1__hO(EmailQueueFactory__s_getInstance_0(), jm_getEmail_0(l_email))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0758892765651cdb "onEmailSendRequest"
; jstr jls_86e013fd6eb43bcf "Add Email To Que For Sending: "

