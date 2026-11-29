; jpackage org.allbinary.business.user.modules.configuration
; jclass UserConfiguration extends Object implements UserConfigurationInterface
; jfield UserConfiguration userEmailConfigurationInterface timeCreated timeLastModified
Global UserConfiguration__sinit% = 0
Function UserConfiguration__clinit%()
    If (UserConfiguration__sinit <> 0) Then
        Return 0
    EndIf
    UserConfiguration__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserConfiguration__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserConfiguration__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__initFields(this)
    UserConfiguration__uset_userEmailConfigurationInterface(this, UserEmailConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__uset_timeCreated(this, TimeCreated__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__uset_timeLastModified(this, TimeLastModified__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserConfiguration__new_0%()
    Local this%
    UserConfiguration__clinit()
    this = jnew(jcid_UserConfiguration, jsize_UserConfiguration)
    UserConfiguration__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfiguration__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__initFields(this)
    UserConfiguration__uset_userEmailConfigurationInterface(this, UserEmailConfiguration__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__uset_timeCreated(this, TimeCreated__new_1(jm_get_1__hS(l_hashMap, jgetf_TIMECREATED(EntryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfiguration__uset_timeLastModified(this, TimeLastModified__new_1(jm_get_1__hS(l_hashMap, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserConfiguration__new_1%(p_hashMap%)
    Local this%
    UserConfiguration__clinit()
    this = jnew(jcid_UserConfiguration, jsize_UserConfiguration)
    UserConfiguration__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfiguration__m_getUserEmailConfigurationInterface_0%(this%)
    Return UserConfiguration__uget_userEmailConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserConfiguration__m_setUserEmailConfigurationInterface_1__pO%(this%, p_userEmailConfigurationInterface%)
    Local l_userEmailConfigurationInterface%
    l_userEmailConfigurationInterface = p_userEmailConfigurationInterface
    UserConfiguration__uset_userEmailConfigurationInterface(this, l_userEmailConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserConfiguration__m_getTimeCreated_0%(this%)
    Return UserConfiguration__uget_timeCreated(this)
    Return 0
    Return 0
End Function
Function UserConfiguration__m_getTimeLastModified_0%(this%)
    Return UserConfiguration__uget_timeLastModified(this)
    Return 0
    Return 0
End Function
Function UserConfiguration__m_setTimeCreated_1__pO%(this%, p_timeCreated%)
    Local l_timeCreated%
    l_timeCreated = p_timeCreated
    UserConfiguration__uset_timeCreated(this, l_timeCreated)
    Return 0
    Return 0
End Function
Function UserConfiguration__m_setTimeLastModified_1__pO%(this%, p_timeLastModified%)
    Local l_timeLastModified%
    l_timeLastModified = p_timeLastModified
    UserConfiguration__uset_timeLastModified(this, l_timeLastModified)
    Return 0
    Return 0
End Function

