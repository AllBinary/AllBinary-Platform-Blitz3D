; jpackage org.allbinary.logic.communication.ftp.configuration
; jclass FtpConfigurationView extends Object implements DomNodeInterface
; jfield FtpConfigurationView ftpConfigurationInterface
Global FtpConfigurationView__sinit% = 0
Function FtpConfigurationView__clinit%()
    If (FtpConfigurationView__sinit <> 0) Then
        Return 0
    EndIf
    FtpConfigurationView__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FtpConfigurationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function FtpConfigurationView__init_1%(this%, p_node%)
    Local l_node%, l_chileNodeList%, l_server%, l_userName%, l_password%, l_path%
    l_node = p_node
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfigurationView__initFields(this)
    jm_setFtpConfigurationInterface_1__hO(this, FtpConfiguration__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_chileNodeList = jm_getChildNodes_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_server = DomNodeHelper__s_getTextNodeValue_2__hSO(FtpConfigurationData__sget_SERVER(), l_chileNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setServer_1__hS(jm_getFtpConfigurationInterface_0(this), l_server)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userName = DomNodeHelper__s_getTextNodeValue_2__hSO(FtpConfigurationData__sget_USERNAME(), l_chileNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(jm_getFtpConfigurationInterface_0(this), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_password = DomNodeHelper__s_getTextNodeValue_2__hSO(FtpConfigurationData__sget_PASSWORD(), l_chileNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPassword_1__hS(jm_getFtpConfigurationInterface_0(this), l_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_path = DomNodeHelper__s_getTextNodeValue_2__hSO(FtpConfigurationData__sget_PATH(), l_chileNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPath_1__hS(jm_getFtpConfigurationInterface_0(this), l_path)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FtpConfigurationView__new_1%(p_node%)
    Local this%
    FtpConfigurationView__clinit()
    this = jnew(jcid_FtpConfigurationView, jsize_FtpConfigurationView)
    FtpConfigurationView__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FtpConfigurationView__init_b_1%(this%, p_ftpConfigurationInterface%)
    Local l_ftpConfigurationInterface%
    l_ftpConfigurationInterface = p_ftpConfigurationInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FtpConfigurationView__initFields(this)
    jm_setFtpConfigurationInterface_1__hO(this, l_ftpConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FtpConfigurationView__new_b_1%(p_ftpConfigurationInterface%)
    Local this%
    FtpConfigurationView__clinit()
    this = jnew(jcid_FtpConfigurationView, jsize_FtpConfigurationView)
    FtpConfigurationView__init_b_1(this, p_ftpConfigurationInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FtpConfigurationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_ftpConfigurationMapping%, l_hashMap%, l_node%
    l_document = p_document
    l_ftpConfigurationMapping = FtpConfigurationMapping__new_1(jm_getFtpConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_toHashMap_0(l_ftpConfigurationMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, FtpConfigurationData__sget_NAME(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function FtpConfigurationView__m_getFtpConfigurationInterface_0%(this%)
    Return FtpConfigurationView__uget_ftpConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function FtpConfigurationView__m_setFtpConfigurationInterface_1__pO%(this%, p_ftpConfigurationInterface%)
    Local l_ftpConfigurationInterface%
    l_ftpConfigurationInterface = p_ftpConfigurationInterface
    FtpConfigurationView__uset_ftpConfigurationInterface(this, l_ftpConfigurationInterface)
    Return 0
    Return 0
End Function

