; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventConfigurationMapping extends Object implements TableMappingInterface
; jfield UserEmailEventConfigurationMapping userEmailEventConfigurationInterface
Global UserEmailEventConfigurationMapping__sinit% = 0
Function UserEmailEventConfigurationMapping__clinit%()
    If (UserEmailEventConfigurationMapping__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationMapping__init_1%(this%, p_userEmailEventConfigurationInterface%)
    Local l_userEmailEventConfigurationInterface%
    l_userEmailEventConfigurationInterface = p_userEmailEventConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationMapping__initFields(this)
    UserEmailEventConfigurationMapping__uset_userEmailEventConfigurationInterface(this, l_userEmailEventConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationMapping__new_1%(p_userEmailEventConfigurationInterface%)
    Local this%
    UserEmailEventConfigurationMapping__clinit()
    this = jnew(jcid_UserEmailEventConfigurationMapping, jsize_UserEmailEventConfigurationMapping)
    UserEmailEventConfigurationMapping__init_1(this, p_userEmailEventConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventConfigurationMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserEmailEventConfigurationData__sget_NAME(), jm_getName_0(UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH(), jm_getEventListenerClassPath_0(UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationMapping__m_getKey_0%(this%)
    Return UserEmailEventConfigurationData__sget_NAME()
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getName_0(UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_getEventListenerClassPath_0(UserEmailEventConfigurationMapping__uget_userEmailEventConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

