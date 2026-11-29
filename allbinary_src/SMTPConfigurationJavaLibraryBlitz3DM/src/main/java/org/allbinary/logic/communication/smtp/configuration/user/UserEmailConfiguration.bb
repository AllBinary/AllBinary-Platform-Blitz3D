; jpackage org.allbinary.logic.communication.smtp.configuration.user
; jclass UserEmailConfiguration extends Object implements UserEmailConfigurationInterface
; jfield UserEmailConfiguration logUtil commonStrings userEmailEventsConfigurationInterface
Global UserEmailConfiguration__sinit% = 0
Function UserEmailConfiguration__clinit%()
    If (UserEmailConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailConfiguration__initFields%(this%)
    UserEmailConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfiguration__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfiguration__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailConfiguration__uget_logUtil(this), jgetf_CONSTRUCTOR(UserEmailConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UserEmailConfiguration__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setUserEmailEventsConfigurationInterface_1__hO(this, UserEmailEventsConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailConfiguration__new_0%()
    Local this%
    UserEmailConfiguration__clinit()
    this = jnew(jcid_UserEmailConfiguration, jsize_UserEmailConfiguration)
    UserEmailConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfiguration__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailConfiguration__uget_logUtil(this), jgetf_CONSTRUCTOR(UserEmailConfiguration__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UserEmailConfiguration__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setUserEmailEventsConfigurationInterface_1__hO(this, UserEmailEventsConfiguration__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailConfiguration__new_1%(p_hashMap%)
    Local this%
    UserEmailConfiguration__clinit()
    this = jnew(jcid_UserEmailConfiguration, jsize_UserEmailConfiguration)
    UserEmailConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailConfiguration__m_getUserEmailEventsConfigurationInterface_0%(this%)
    Return UserEmailConfiguration__uget_userEmailEventsConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserEmailConfiguration__m_setUserEmailEventsConfigurationInterface_1__pO%(this%, p_userEmailEventsConfigurationInterface%)
    Local l_userEmailEventsConfigurationInterface%
    l_userEmailEventsConfigurationInterface = p_userEmailEventsConfigurationInterface
    UserEmailConfiguration__uset_userEmailEventsConfigurationInterface(this, l_userEmailEventsConfigurationInterface)
    Return 0
    Return 0
End Function

