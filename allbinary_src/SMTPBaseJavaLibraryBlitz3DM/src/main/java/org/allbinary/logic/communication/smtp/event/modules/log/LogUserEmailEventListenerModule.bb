; jpackage org.allbinary.logic.communication.smtp.event.modules.log
; jclass LogUserEmailEventListenerModule extends Object implements UserEmailEventListenerInterface
; jfield LogUserEmailEventListenerModule logUtil
Global LogUserEmailEventListenerModule__sinit% = 0
Function LogUserEmailEventListenerModule__clinit%()
    If (LogUserEmailEventListenerModule__sinit <> 0) Then
        Return 0
    EndIf
    LogUserEmailEventListenerModule__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LogUserEmailEventListenerModule__initFields%(this%)
    LogUserEmailEventListenerModule__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogUserEmailEventListenerModule__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogUserEmailEventListenerModule__initFields(this)
    Return 0
    Return 0
End Function
Function LogUserEmailEventListenerModule__new_0%()
    Local this%
    LogUserEmailEventListenerModule__clinit()
    this = jnew(jcid_LogUserEmailEventListenerModule, jsize_LogUserEmailEventListenerModule)
    LogUserEmailEventListenerModule__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogUserEmailEventListenerModule__m_onEmailSendRequest_1__pO%(this%, p_userEmailInfoEvent%)
    Local l_userEmailInfoEvent%, l_message%
    l_userEmailInfoEvent = p_userEmailInfoEvent
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_message = jr_concat(jr_str(jls_a24774e7b14f12f4), jm_toString_0(l_userEmailInfoEvent))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LogUserEmailEventListenerModule__uget_logUtil(this), l_message, this, jr_str(jls_0758892765651cdb))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0758892765651cdb "onEmailSendRequest"
; jstr jls_a24774e7b14f12f4 "Logging EmailEvent - Temporary Listener for debugging.~000A~000A"

