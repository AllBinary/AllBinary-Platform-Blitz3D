; jpackage org.allbinary.logic.communication.smtp.configuration.user
; jclass UserEmailConfigurationView extends Object implements DomNodeInterface
; jfield UserEmailConfigurationView logUtil commonStrings userEmailConfigurationInterface
Global UserEmailConfigurationView__sinit% = 0
Function UserEmailConfigurationView__clinit%()
    If (UserEmailConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailConfigurationView__initFields%(this%)
    UserEmailConfigurationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationView__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_userEmailEventsConfigurationNode%, l_userEmailEventsConfigurationView%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationView__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UserEmailConfigurationView__uget_logUtil(this), jgetf_CONSTRUCTOR(UserEmailConfigurationView__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(UserEmailConfigurationView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    UserEmailConfigurationView__uset_userEmailConfigurationInterface(this, UserEmailConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventsConfigurationNode = DomSearchHelper__s_getNodeNoThrow_2__hSO(UserEmailEventsConfigurationData__sget_NAME(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventsConfigurationView = UserEmailEventsConfigurationView__new_1(l_userEmailEventsConfigurationNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserEmailEventsConfigurationInterface_1__hU(UserEmailConfigurationView__uget_userEmailConfigurationInterface(this), jm_getUserEmailEventsConfigurationInterface_0(l_userEmailEventsConfigurationView))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailConfigurationView__new_1%(p_node%)
    Local this%
    UserEmailConfigurationView__clinit()
    this = jnew(jcid_UserEmailConfigurationView, jsize_UserEmailConfigurationView)
    UserEmailConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailConfigurationView__init_b_1%(this%, p_userEmailConfigurationInterface%)
    Local l_userEmailConfigurationInterface%
    l_userEmailConfigurationInterface = p_userEmailConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailConfigurationView__initFields(this)
    UserEmailConfigurationView__uset_userEmailConfigurationInterface(this, l_userEmailConfigurationInterface)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationView__new_b_1%(p_userEmailConfigurationInterface%)
    Local this%
    UserEmailConfigurationView__clinit()
    this = jnew(jcid_UserEmailConfigurationView, jsize_UserEmailConfigurationView)
    UserEmailConfigurationView__init_b_1(this, p_userEmailConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailConfigurationView__m_getEmailConfigurationInterface_0%(this%)
    Return UserEmailConfigurationView__uget_userEmailConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserEmailConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_emailConfigurationMapping%, l_hashMap%, l_node%, l_userEmailConfigurationInterface%
    Local l_userEmailEventsConfigurationInterface%, l_userEmailEventsConfigurationView%
    l_document = p_document
    l_emailConfigurationMapping = UserEmailConfigurationMapping__new_1(UserEmailConfigurationView__uget_userEmailConfigurationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(l_emailConfigurationMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, UserEmailConfigurationData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailConfigurationInterface = jm_getEmailConfigurationInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventsConfigurationInterface = jm_getUserEmailEventsConfigurationInterface_0(l_userEmailConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userEmailEventsConfigurationView = UserEmailEventsConfigurationView__new_1(l_userEmailEventsConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_userEmailEventsConfigurationView, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

