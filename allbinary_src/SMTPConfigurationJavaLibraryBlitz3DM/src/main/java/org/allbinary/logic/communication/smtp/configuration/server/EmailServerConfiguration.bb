; jpackage org.allbinary.logic.communication.smtp.configuration.server
; jclass EmailServerConfiguration extends Object implements EmailServerConfigurationInterface
; jfield EmailServerConfiguration logUtil accountName password smtpServer
Global EmailServerConfiguration__sinit% = 0
Function EmailServerConfiguration__clinit%()
    If (EmailServerConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    EmailServerConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__initFields%(this%)
    EmailServerConfiguration__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__init_0%(this%)
    Local l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfiguration__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailServerConfiguration__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setSmtpServer_1__hS(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__new_0%()
    Local this%
    EmailServerConfiguration__clinit()
    this = jnew(jcid_EmailServerConfiguration, jsize_EmailServerConfiguration)
    EmailServerConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%, l_commonStrings%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfiguration__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailServerConfiguration__uget_logUtil(this), jgetf_START(l_commonStrings), this, jr_str(jls_88ada5a77b0bf6cf))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setAccountName_1__hO(this, jm_get_1__hS(l_hashMap, EmailServerConfigurationData__sget_ACCOUNT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hO(this, jm_get_1__hS(l_hashMap, EmailServerConfigurationData__sget_PASSWORD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSmtpServer_1__hO(this, jm_get_1__hS(l_hashMap, EmailServerConfigurationData__sget_SERVER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__new_1%(p_hashMap%)
    Local this%
    EmailServerConfiguration__clinit()
    this = jnew(jcid_EmailServerConfiguration, jsize_EmailServerConfiguration)
    EmailServerConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfiguration__init_3%(this%, p_account%, p_password%, p_server%)
    Local l_account%, l_password%, l_server%, l_commonStrings%
    l_account = p_account
    l_password = p_password
    l_server = p_server
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfiguration__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(EmailServerConfiguration__uget_logUtil(this), jgetf_START(l_commonStrings), this, jr_str(jls_88ada5a77b0bf6cf))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setAccountName_1__hS(this, l_account)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(this, l_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSmtpServer_1__hS(this, l_server)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__new_3%(p_account%, p_password%, p_server%)
    Local this%
    EmailServerConfiguration__clinit()
    this = jnew(jcid_EmailServerConfiguration, jsize_EmailServerConfiguration)
    EmailServerConfiguration__init_3(this, p_account, p_password, p_server)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfiguration__m_setSmtpServer_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    EmailServerConfiguration__uset_smtpServer(this, l_value)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_getSmtpServer_0%(this%)
    Return EmailServerConfiguration__uget_smtpServer(this)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_getAccountName_0%(this%)
    Return EmailServerConfiguration__uget_accountName(this)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_setAccountName_1__pS%(this%, p_accountName%)
    Local l_accountName%
    l_accountName = p_accountName
    EmailServerConfiguration__uset_accountName(this, l_accountName)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_getPassword_0%(this%)
    Return EmailServerConfiguration__uget_password(this)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_setPassword_1__pS%(this%, p_password%)
    Local l_password%
    l_password = p_password
    EmailServerConfiguration__uset_password(this, l_password)
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_log_0%(this%)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(EmailServerConfiguration__uget_logUtil(this), jm_toString_0(this), this, jr_str(jls_9343867220e6a551))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfiguration__m_toString_0%(this%)
    Return jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_1ef5665d9e604df6), jr_str(jls_9b1d1795912873e9)), jr_strOf(jm_getSmtpServer_0(this))), jr_str(jls_dd5313afc564b447)), jr_strOf(jm_getAccountName_0(this))), jr_str(jls_7d857503ade3541a)), jr_strOf(jm_getPassword_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_1ef5665d9e604df6 "Email Server Configuration:~000A"
; jstr jls_7d857503ade3541a "~000APassword: "
; jstr jls_88ada5a77b0bf6cf "EmailServerConfiguration(HashMap)"
; jstr jls_9343867220e6a551 "EmailServerConfiguration"
; jstr jls_9b1d1795912873e9 "Smtp Server: ~000A"
; jstr jls_dd5313afc564b447 "~000AAccount Name: "

