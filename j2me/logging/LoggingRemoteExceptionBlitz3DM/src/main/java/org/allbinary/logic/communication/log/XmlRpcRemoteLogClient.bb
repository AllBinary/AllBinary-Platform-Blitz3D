; jpackage org.allbinary.logic.communication.log
; jclass XmlRpcRemoteLogClient extends XmlRpcAbeClient
; jfield XmlRpcRemoteLogClient noCrypt
Global XmlRpcRemoteLogClient__sinit% = 0
Function XmlRpcRemoteLogClient__clinit%()
    If (XmlRpcRemoteLogClient__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteLogClient__sinit = 1
    XmlRpcAbeClient__clinit()
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLogClient__initFields%(this%)
    XmlRpcRemoteLogClient__uset_noCrypt(this, NoCrypt__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLogClient__init_1%(this%, p_clientInfo%)
    Local l_clientInfo%
    l_clientInfo = p_clientInfo
    XmlRpcAbeClient__init_2(this, l_clientInfo, jr_str(jls_e0acebefeb893175))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteLogClient__initFields(this)
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLogClient__new_1%(p_clientInfo%)
    Local this%
    XmlRpcRemoteLogClient__clinit()
    this = jnew(jcid_XmlRpcRemoteLogClient, jsize_XmlRpcRemoteLogClient)
    XmlRpcRemoteLogClient__init_1(this, p_clientInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlRpcRemoteLogClient__m_get_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_param%, l_serverUrl%, l_index%, l_xmlRpcClient%, l_hashtable%, l_result%
    Local jt_0%, l_e%, jt_1%, jt_2%
    l_anyType = p_anyType
    Repeat
        l_param = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jm_getLicenseServer_1__hI(XmlRpcRemoteLogClient__u_getClientInfo_0(this), jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = jm_lastIndexOf_1__hS(l_serverUrl, jr_str(jls_6666cd76f9695646))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jr_concat(jm_substring_2__hII(l_serverUrl, 0, (l_index + 1)), jr_str(jls_3bce0a13f0d69a25))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_xmlRpcClient = XmlRpcClient__new_1(l_serverUrl)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setClient_1__hO(this, l_xmlRpcClient)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setBasicAuthentication_2__hSS(l_xmlRpcClient, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashtable = l_anyType
        jm_add_1__hO(l_param, l_hashtable)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_executeWithCrypt_3__hUOO(l_xmlRpcClient, jm_getRemoteMethod_0(this), l_param, XmlRpcRemoteLogClient__uget_noCrypt(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_concat(jr_concat(jgetf_RESULT_(CommonLabels__s_getInstance_0()), jgetf_NEW_LINE(CommonSeps__s_getInstance_0())), jm_toString_0(l_result)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_IOException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jr_println(jr_str(jls_0fbd4b523feb0f79))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_startsWith_1__hU(jm_getMessage_0(l_e), XmlRpcRemoteLogClient__uget_HOST_NOT_RESOLVED(this)) = 0) Then
            Return jm_tryAnother_1__hO(this, l_anyType)
        Else
            jthrow(Exception__new_1(XmlRpcRemoteLogClient__uget_HOST_NOT_RESOLVED_MSG(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_XmlRpcException))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            Return jm_tryAnother_1__hO(this, l_anyType)
        Else
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                Return jm_tryAnother_1__hO(this, l_anyType)
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0fbd4b523feb0f79 "IOException Trying Other Servers"
; jstr jls_3bce0a13f0d69a25 "logservssl.php"
; jstr jls_6666cd76f9695646 "/"
; jstr jls_e0acebefeb893175 "SSLLogServ.logUtil"

