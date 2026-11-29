; jpackage org.allbinary.business.user.modules.configuration
; jclass UserConfigurationView extends Object implements DomNodeInterface
; jfield UserConfigurationView userConfigurationInterface
Global UserConfigurationView__sinit% = 0
Function UserConfigurationView__clinit%()
    If (UserConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    UserConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserConfigurationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_emailConfigurationNode%, l_userEmailConfigurationView%
    Local l_userEmailConfigurationInterface%, l_timeCreatedNode%, l_timeCreatedView%, l_timeLastModifiedNode%
    Local l_timeLastModifiedView%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfigurationView__initFields(this)
    UserConfigurationView__uset_userConfigurationInterface(this, UserConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_emailConfigurationNode = DomSearchHelper__s_getNode_2__hSO(UserEmailConfigurationData__sget_NAME(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailConfigurationView = UserEmailConfigurationView__new_1(l_emailConfigurationNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailConfigurationInterface = jm_getEmailConfigurationInterface_0(l_userEmailConfigurationView)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserEmailConfigurationInterface_1__hO(UserConfigurationView__uget_userConfigurationInterface(this), l_userEmailConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeCreatedNode = DomSearchHelper__s_getNode_2__hSO(jgetf_TIMECREATED(EntryData__s_getInstance_0()), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeCreatedView = TimeCreatedView__new_1(l_timeCreatedNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeCreated_1__hU(UserConfigurationView__uget_userConfigurationInterface(this), jm_getTimeCreated_0(l_timeCreatedView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeLastModifiedNode = DomSearchHelper__s_getNode_2__hSO(jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeLastModifiedView = TimeLastModifiedView__new_1(l_timeLastModifiedNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeLastModified_1__hU(UserConfigurationView__uget_userConfigurationInterface(this), jm_getTimeLastModified_0(l_timeLastModifiedView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserConfigurationView__new_1%(p_node%)
    Local this%
    UserConfigurationView__clinit()
    this = jnew(jcid_UserConfigurationView, jsize_UserConfigurationView)
    UserConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfigurationView__init_b_1%(this%, p_userConfigurationInterface%)
    Local l_userConfigurationInterface%
    l_userConfigurationInterface = p_userConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserConfigurationView__initFields(this)
    UserConfigurationView__uset_userConfigurationInterface(this, l_userConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserConfigurationView__new_b_1%(p_userConfigurationInterface%)
    Local this%
    UserConfigurationView__clinit()
    this = jnew(jcid_UserConfigurationView, jsize_UserConfigurationView)
    UserConfigurationView__init_b_1(this, p_userConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserConfigurationView__m_getUserConfigurationInterface_0%(this%)
    Return UserConfigurationView__uget_userConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_userEmailConfigurationView%, l_timeCreatedView%, l_timeLastModifiedView%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, UserConfigurationData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailConfigurationView = UserEmailConfigurationView__new_1(jm_getUserEmailConfigurationInterface_0(UserConfigurationView__uget_userConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_userEmailConfigurationView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeCreatedView = TimeCreatedView__new_1(jm_getTimeCreated_0(UserConfigurationView__uget_userConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_timeCreatedView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeLastModifiedView = TimeLastModifiedView__new_1(jm_getTimeLastModified_0(UserConfigurationView__uget_userConfigurationInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_timeLastModifiedView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

