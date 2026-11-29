; jpackage org.allbinary.logic.communication.smtp.configuration.user.event
; jclass UserEmailEventConfigurationView extends Object implements DomNodeInterface
; jfield UserEmailEventConfigurationView userEmailEventConfigurationInterface
Global UserEmailEventConfigurationView__sinit% = 0
Function UserEmailEventConfigurationView__clinit%()
    If (UserEmailEventConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_hashMap%, l_name%, l_eventListenerClassPath%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationView__initFields(this)
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = DomNodeHelper__s_getTextNodeValue_2__hSO(UserEmailEventConfigurationData__sget_NAME(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserEmailEventConfigurationData__sget_NAME(), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_eventListenerClassPath = DomNodeHelper__s_getTextNodeValue_2__hSO(UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, UserEmailEventConfigurationData__sget_LISTENER_CLASSPATH(), l_eventListenerClassPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserEmailEventConfigurationInterface_1__hO(this, UserEmailEventConfiguration__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__new_1%(p_node%)
    Local this%
    UserEmailEventConfigurationView__clinit()
    this = jnew(jcid_UserEmailEventConfigurationView, jsize_UserEmailEventConfigurationView)
    UserEmailEventConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventConfigurationView__init_b_1%(this%, p_userEmailEventConfigurationInterface%)
    Local l_userEmailEventConfigurationInterface%
    l_userEmailEventConfigurationInterface = p_userEmailEventConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEmailEventConfigurationView__initFields(this)
    jm_setUserEmailEventConfigurationInterface_1__hO(this, l_userEmailEventConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__new_b_1%(p_userEmailEventConfigurationInterface%)
    Local this%
    UserEmailEventConfigurationView__clinit()
    this = jnew(jcid_UserEmailEventConfigurationView, jsize_UserEmailEventConfigurationView)
    UserEmailEventConfigurationView__init_b_1(this, p_userEmailEventConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEmailEventConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_userEmailEventConfigurationMapping%, l_hashMap%, l_node%
    l_document = p_document
    l_userEmailEventConfigurationMapping = UserEmailEventConfigurationMapping__new_1(jm_getUserEmailEventConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(l_userEmailEventConfigurationMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, UserEmailEventConfigurationData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__m_getUserEmailEventConfigurationInterface_0%(this%)
    Return UserEmailEventConfigurationView__uget_userEmailEventConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function UserEmailEventConfigurationView__m_setUserEmailEventConfigurationInterface_1__pO%(this%, p_userEmailEventConfigurationInterface%)
    Local l_userEmailEventConfigurationInterface%
    l_userEmailEventConfigurationInterface = p_userEmailEventConfigurationInterface
    UserEmailEventConfigurationView__uset_userEmailEventConfigurationInterface(this, l_userEmailEventConfigurationInterface)
    Return 0
    Return 0
End Function

