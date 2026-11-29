; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventsConfiguration extends Object implements UserEmailEventsConfigurationInterface
; jfield UserEmailEventsConfiguration logUtil commonStrings emailEventHashMap
Global UserEmailEventsConfiguration__sinit% = 0
Function UserEmailEventsConfiguration__clinit%()
    If (UserEmailEventsConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__initFields%(this%)
    UserEmailEventsConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfiguration__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__new_0%()
    Local this%
    UserEmailEventsConfiguration__clinit()
    this = jnew(jcid_UserEmailEventsConfiguration, jsize_UserEmailEventsConfiguration)
    UserEmailEventsConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventsConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfiguration__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__new_1%(p_hashMap%)
    Local this%
    UserEmailEventsConfiguration__clinit()
    this = jnew(jcid_UserEmailEventsConfiguration, jsize_UserEmailEventsConfiguration)
    UserEmailEventsConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventsConfiguration__m_init_0%(this%)
    UserEmailEventsConfiguration__uset_emailEventHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventsConfiguration__uget_logUtil(this), jgetf_CONSTRUCTOR(UserEmailEventsConfiguration__uget_commonStrings(this)), this, jr_str(jls_369d5c0505f7fdb8))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__m_getEventConfigurationHashMap_0%(this%)
    Return UserEmailEventsConfiguration__uget_emailEventHashMap(this)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__m_addUserEmailEventConfiguration_1__pO%(this%, p_userEmailEventConfigurationInterface%)
    Local l_userEmailEventConfigurationInterface%
    l_userEmailEventConfigurationInterface = p_userEmailEventConfigurationInterface
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailEventsConfiguration__uget_logUtil(this), jr_concat(jr_str(jls_a9792fd5820b12f0), jm_log_0(l_userEmailEventConfigurationInterface)), this, jr_str(jls_dd3bce3209594e0f))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_put_2__hSO(UserEmailEventsConfiguration__uget_emailEventHashMap(this), jm_getName_0(l_userEmailEventConfigurationInterface), l_userEmailEventConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventsConfiguration__m_getEventListener_3__pOOO%(this%, p_abeClientInformation%, p_userEmailEventNameData%, p_userInterface%)
    Local l_abeClientInformation%, l_userEmailEventNameData%, l_userInterface%, l_userEmailEventConfigurationInterface%
    l_abeClientInformation = p_abeClientInformation
    l_userEmailEventNameData = p_userEmailEventNameData
    l_userInterface = p_userInterface
    l_userEmailEventConfigurationInterface = jm_get_1__hS(UserEmailEventsConfiguration__uget_emailEventHashMap(this), jm_toString_0(l_userEmailEventNameData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UserEmailEventListenerFactory__s_getInstance_3__hOOO(l_abeClientInformation, l_userEmailEventConfigurationInterface, l_userInterface)
    Return 0
    Return 0
End Function
; jstr jls_369d5c0505f7fdb8 " Constructor"
; jstr jls_a9792fd5820b12f0 "Adding: "
; jstr jls_dd3bce3209594e0f "addUserEmailEventConfiguration"

