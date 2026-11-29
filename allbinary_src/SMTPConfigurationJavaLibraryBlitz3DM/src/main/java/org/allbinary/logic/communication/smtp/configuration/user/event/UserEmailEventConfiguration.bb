; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventConfiguration extends Object implements UserEmailEventConfigurationInterface
; jfield UserEmailEventConfiguration logUtil name eventListenerClassPath
Global UserEmailEventConfiguration__sinit% = 0
Function UserEmailEventConfiguration__clinit%()
    If (UserEmailEventConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__initFields%(this%)
    UserEmailEventConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfiguration__initFields(this)
    jm_setName_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEventListenerClassPath_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventConfiguration__uget_logUtil(this), jr_str(jls_03c2e7e41ffc181a), this, jr_str(jls_369d5c0505f7fdb8))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__new_0%()
    Local this%
    UserEmailEventConfiguration__clinit()
    this = jnew(jcid_UserEmailEventConfiguration, jsize_UserEmailEventConfiguration)
    UserEmailEventConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfiguration__initFields(this)
    jm_setName_1__hO(this, jm_get_1__hS(l_hashMap, UserEmailEventConfigurationData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEventListenerClassPath_1__hO(this, jm_get_1__hS(l_hashMap, UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_1821adb923564352), jr_strOf(jm_log_0(this))), this, jr_str(jls_369d5c0505f7fdb8))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__new_1%(p_hashMap%)
    Local this%
    UserEmailEventConfiguration__clinit()
    this = jnew(jcid_UserEmailEventConfiguration, jsize_UserEmailEventConfiguration)
    UserEmailEventConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventConfiguration__m_getName_0%(this%)
    Return UserEmailEventConfiguration__uget_name(this)
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    UserEmailEventConfiguration__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__m_getEventListenerClassPath_0%(this%)
    Return UserEmailEventConfiguration__uget_eventListenerClassPath(this)
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__m_setEventListenerClassPath_1__pS%(this%, p_eventListenerClassPath%)
    Local l_eventListenerClassPath%
    l_eventListenerClassPath = p_eventListenerClassPath
    UserEmailEventConfiguration__uset_eventListenerClassPath(this, l_eventListenerClassPath)
    Return 0
    Return 0
End Function
Function UserEmailEventConfiguration__m_log_0%(this%)
    Return jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_229253ec34d21eb5), jr_str(jls_fa23f40ef57737cd)), jm_getName_0(this)), jr_str(jls_aff581732af48893)), jr_strOf(jm_getEventListenerClassPath_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_03c2e7e41ffc181a "New"
; jstr jls_1821adb923564352 "Log: "
; jstr jls_229253ec34d21eb5 "~000AUser Email Event Log Info:"
; jstr jls_369d5c0505f7fdb8 " Constructor"
; jstr jls_aff581732af48893 "~000AEventListenerClassPath: "
; jstr jls_fa23f40ef57737cd "~000AName: "

