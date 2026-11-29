; jpackage org.apache.xmlrpc
; jclass NullXmlRpcHandler extends Object implements XmlRpcHandler
Global NullXmlRpcHandler__sinit% = 0
Global NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER% = 0
Function NullXmlRpcHandler__sget_NULL_XML_RPC_HANDLER%()
    NullXmlRpcHandler__clinit()
    Return NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER
    Return 0
End Function
Function NullXmlRpcHandler__sset_NULL_XML_RPC_HANDLER%(v%)
    NullXmlRpcHandler__clinit()
    NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER = v
    Return v
    Return 0
End Function
Function NullXmlRpcHandler__clinit%()
    If (NullXmlRpcHandler__sinit <> 0) Then
        Return 0
    EndIf
    NullXmlRpcHandler__sinit = 1
    Object__clinit()
    NullXmlRpcHandler__sv_NULL_XML_RPC_HANDLER = NullXmlRpcHandler__new_0()
    Return 0
    Return 0
End Function
Function NullXmlRpcHandler__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullXmlRpcHandler__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullXmlRpcHandler__initFields(this)
    Return 0
End Function
Function NullXmlRpcHandler__new_0%()
    Local this%
    NullXmlRpcHandler__clinit()
    this = jnew(jcid_NullXmlRpcHandler, jsize_NullXmlRpcHandler)
    NullXmlRpcHandler__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullXmlRpcHandler__m_execute_2__pSO%(this%, p_method%, p_params%)
    Local l_method%, l_params%
    l_method = p_method
    l_params = p_params
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function

