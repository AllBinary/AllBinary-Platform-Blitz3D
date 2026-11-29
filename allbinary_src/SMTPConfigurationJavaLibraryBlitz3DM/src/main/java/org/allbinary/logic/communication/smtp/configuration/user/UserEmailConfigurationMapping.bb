; jpackage org.allbinary.logic.communication.smtp.configuration.user
; jclass UserEmailConfigurationMapping extends Object implements TableMappingInterface
; jfield UserEmailConfigurationMapping userEmailConfigurationInterface
Global UserEmailConfigurationMapping__sinit% = 0
Function UserEmailConfigurationMapping__clinit%()
    If (UserEmailConfigurationMapping__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationMapping__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailConfigurationMapping__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationMapping__init_1%(this%, p_userEmailConfigurationInterface%)
    Local l_userEmailConfigurationInterface%
    l_userEmailConfigurationInterface = p_userEmailConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationMapping__initFields(this)
    UserEmailConfigurationMapping__uset_userEmailConfigurationInterface(this, l_userEmailConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationMapping__new_1%(p_userEmailConfigurationInterface%)
    Local this%
    UserEmailConfigurationMapping__clinit()
    this = jnew(jcid_UserEmailConfigurationMapping, jsize_UserEmailConfigurationMapping)
    UserEmailConfigurationMapping__init_1(this, p_userEmailConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailConfigurationMapping__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function UserEmailConfigurationMapping__m_getKey_0%(this%)
    Return UserEmailConfigurationData__sget_NAME()
    Return 0
    Return 0
End Function
Function UserEmailConfigurationMapping__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function

