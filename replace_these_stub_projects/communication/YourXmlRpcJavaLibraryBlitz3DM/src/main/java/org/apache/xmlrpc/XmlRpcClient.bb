; jpackage org.apache.xmlrpc
; jclass XmlRpcClient extends Object implements XmlRpcHandler
; jfield XmlRpcClient url
Global XmlRpcClient__sinit% = 0
Function XmlRpcClient__clinit%()
    If (XmlRpcClient__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcClient__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function XmlRpcClient__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlRpcClient__init_1%(this%, p_url%)
    Local l_url%
    l_url = p_url
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcClient__initFields(this)
    XmlRpcClient__uset_url(this, URL__new_1(l_url))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcClient__new_1%(p_url%)
    Local this%
    XmlRpcClient__clinit()
    this = jnew(jcid_XmlRpcClient, jsize_XmlRpcClient)
    XmlRpcClient__init_1(this, p_url)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlRpcClient__m_getURL_0%(this%)
    Return XmlRpcClient__uget_url(this)
    Return 0
    Return 0
End Function
Function XmlRpcClient__m_setBasicAuthentication_2__pSS%(this%, p_user%, p_password%)
    Local l_user%, l_password%
    l_user = p_user
    l_password = p_password
    Return 0
    Return 0
End Function
Function XmlRpcClient__m_execute_2__pSO%(this%, p_method%, p_params%)
    Local l_method%, l_params%
    l_method = p_method
    l_params = p_params
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function XmlRpcClient__m_executeWithCrypt_3__pSOO%(this%, p_method%, p_params%, p_cryptInterface%)
    Local l_method%, l_params%, l_cryptInterface%
    l_method = p_method
    l_params = p_params
    l_cryptInterface = p_cryptInterface
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

