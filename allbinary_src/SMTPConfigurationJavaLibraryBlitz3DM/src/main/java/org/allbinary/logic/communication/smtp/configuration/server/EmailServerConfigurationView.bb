; jpackage org.allbinary.logic.communication.smtp.configuration.server
; jclass EmailServerConfigurationView extends Object implements DomNodeInterface
; jfield EmailServerConfigurationView emailServerConfigurationInterface
Global EmailServerConfigurationView__sinit% = 0
Function EmailServerConfigurationView__clinit%()
    If (EmailServerConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function EmailServerConfigurationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_childNodeList%, l_server%, l_accountName%, l_password%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationView__initFields(this)
    l_childNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_server = DomNodeHelper__s_getTextNodeValue_2__hSO(EmailServerConfigurationData__sget_SERVER(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_accountName = DomNodeHelper__s_getTextNodeValue_2__hSO(EmailServerConfigurationData__sget_ACCOUNT(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_password = DomNodeHelper__s_getTextNodeValue_2__hSO(EmailServerConfigurationData__sget_PASSWORD(), l_childNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationView__uset_emailServerConfigurationInterface(this, EmailServerConfiguration__new_3(l_accountName, l_password, l_server))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EmailServerConfigurationView__new_1%(p_node%)
    Local this%
    EmailServerConfigurationView__clinit()
    this = jnew(jcid_EmailServerConfigurationView, jsize_EmailServerConfigurationView)
    EmailServerConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfigurationView__init_b_1%(this%, p_emailServerConfigurationInterface%)
    Local l_emailServerConfigurationInterface%
    l_emailServerConfigurationInterface = p_emailServerConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EmailServerConfigurationView__initFields(this)
    EmailServerConfigurationView__uset_emailServerConfigurationInterface(this, l_emailServerConfigurationInterface)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationView__new_b_1%(p_emailServerConfigurationInterface%)
    Local this%
    EmailServerConfigurationView__clinit()
    this = jnew(jcid_EmailServerConfigurationView, jsize_EmailServerConfigurationView)
    EmailServerConfigurationView__init_b_1(this, p_emailServerConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EmailServerConfigurationView__m_getEmailConfigurationInterface_0%(this%)
    Return EmailServerConfigurationView__uget_emailServerConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function EmailServerConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_emailConfigurationMapping%, l_hashMap%, l_node%
    l_document = p_document
    l_emailConfigurationMapping = EmailServerConfigurationMapping__new_1(EmailServerConfigurationView__uget_emailServerConfigurationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(l_emailConfigurationMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, EmailServerConfigurationData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function

