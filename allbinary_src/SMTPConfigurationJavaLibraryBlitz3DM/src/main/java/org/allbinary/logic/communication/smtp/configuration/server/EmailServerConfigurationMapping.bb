; jpackage org.allbinary.logic.communication.smtp.configuration.server
; jclass EmailServerConfigurationMapping extends Object implements TableMappingInterface
; jfield EmailServerConfigurationMapping emailServerConfigurationInterface
Global EmailServerConfigurationMapping__sinit% = 0
Function EmailServerConfigurationMapping__clinit%()
    If (EmailServerConfigurationMapping__sinit <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmailServerConfigurationMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationMapping__init_1%(this%, p_emailServerConfigurationInterface%)
    Local l_emailServerConfigurationInterface%
    l_emailServerConfigurationInterface = p_emailServerConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationMapping__initFields(this)
    EmailServerConfigurationMapping__uset_emailServerConfigurationInterface(this, l_emailServerConfigurationInterface)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationMapping__new_1%(p_emailServerConfigurationInterface%)
    Local this%
    EmailServerConfigurationMapping__clinit()
    this = jnew(jcid_EmailServerConfigurationMapping, jsize_EmailServerConfigurationMapping)
    EmailServerConfigurationMapping__init_1(this, p_emailServerConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfigurationMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, EmailServerConfigurationData__sget_SERVER(), jm_getSmtpServer_0(EmailServerConfigurationMapping__uget_emailServerConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, EmailServerConfigurationData__sget_ACCOUNT(), jm_getAccountName_0(EmailServerConfigurationMapping__uget_emailServerConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, EmailServerConfigurationData__sget_PASSWORD(), jm_getPassword_0(EmailServerConfigurationMapping__uget_emailServerConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function EmailServerConfigurationMapping__m_getKey_0%(this%)
    Return EmailServerConfigurationData__sget_NAME()
    Return 0
    Return 0
End Function
Function EmailServerConfigurationMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getSmtpServer_0(EmailServerConfigurationMapping__uget_emailServerConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

