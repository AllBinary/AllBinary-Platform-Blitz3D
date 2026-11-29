; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventsConfigurationMapping extends Object implements TableMappingInterface
; jfield UserEmailEventsConfigurationMapping userEmailEventsConfigurationInterface
Global UserEmailEventsConfigurationMapping__sinit% = 0
Function UserEmailEventsConfigurationMapping__clinit%()
    If (UserEmailEventsConfigurationMapping__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__init_1%(this%, p_userEmailEventsConfigurationInterface%)
    Local l_userEmailEventsConfigurationInterface%
    l_userEmailEventsConfigurationInterface = p_userEmailEventsConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventsConfigurationMapping__initFields(this)
    UserEmailEventsConfigurationMapping__uset_userEmailEventsConfigurationInterface(this, l_userEmailEventsConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__new_1%(p_userEmailEventsConfigurationInterface%)
    Local this%
    UserEmailEventsConfigurationMapping__clinit()
    this = jnew(jcid_UserEmailEventsConfigurationMapping, jsize_UserEmailEventsConfigurationMapping)
    UserEmailEventsConfigurationMapping__init_1(this, p_userEmailEventsConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__m_getKey_0%(this%)
    Return UserEmailEventsConfigurationData__sget_NAME()
    Return 0
    Return 0
End Function
Function UserEmailEventsConfigurationMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

