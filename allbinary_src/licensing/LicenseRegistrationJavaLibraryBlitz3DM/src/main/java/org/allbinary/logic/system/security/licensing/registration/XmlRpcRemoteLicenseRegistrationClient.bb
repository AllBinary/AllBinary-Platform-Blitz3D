; jpackage org.allbinary.logic.system.security.licensing.registration
; jclass XmlRpcRemoteLicenseRegistrationClient extends XmlRpcAbeClient
; jfield XmlRpcRemoteLicenseRegistrationClient logUtil PAGE
Global XmlRpcRemoteLicenseRegistrationClient__sinit% = 0
Function XmlRpcRemoteLicenseRegistrationClient__clinit%()
    If (XmlRpcRemoteLicenseRegistrationClient__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteLicenseRegistrationClient__sinit = 1
    XmlRpcAbeClient__clinit()
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLicenseRegistrationClient__initFields%(this%)
    XmlRpcRemoteLicenseRegistrationClient__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteLicenseRegistrationClient__uset_PAGE(this, jr_str(jls_b733abe02b194333))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLicenseRegistrationClient__init_1%(this%, p_clientInfo%)
    Local l_clientInfo%
    l_clientInfo = p_clientInfo
    XmlRpcAbeClient__init_2(this, l_clientInfo, jr_str(jls_4441bd922e3943bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteLicenseRegistrationClient__initFields(this)
    jm_setServer_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcRemoteLicenseRegistrationClient__new_1%(p_clientInfo%)
    Local this%
    XmlRpcRemoteLicenseRegistrationClient__clinit()
    this = jnew(jcid_XmlRpcRemoteLicenseRegistrationClient, jsize_XmlRpcRemoteLicenseRegistrationClient)
    XmlRpcRemoteLicenseRegistrationClient__init_1(this, p_clientInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlRpcRemoteLicenseRegistrationClient__m_get_2__pOO%(this%, p_anyType%, p_cryptInterface%)
    Local l_anyType%, l_cryptInterface%, l_server%, l_stringBuffer%, l_param%, l_serverUrl%
    Local l_index%, l_xmlRpcClient%, l_hashtable%, l_result%, jt_0%, l_e%, jt_1%, jt_2%
    l_anyType = p_anyType
    l_cryptInterface = p_cryptInterface
    Repeat
        l_server = jm_getLicenseServer_1__hI(XmlRpcRemoteLicenseRegistrationClient__u_getClientInfo_0(this), jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, XmlRpcRemoteLicenseRegistrationClient__uget_TRYING(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, XmlRpcRemoteLicenseRegistrationClient__uget_SEP(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_server)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), jr_concat(jgetf_START_LABEL(CommonLabels__s_getInstance_0()), jm_toString_0(l_stringBuffer)), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_param = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jm_getLicenseServer_1__hI(XmlRpcRemoteLicenseRegistrationClient__u_getClientInfo_0(this), jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = jm_lastIndexOf_1__hS(l_serverUrl, jr_str(jls_6666cd76f9695646))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jr_concat(jm_substring_2__hII(l_serverUrl, 0, (l_index + 1)), XmlRpcRemoteLicenseRegistrationClient__uget_PAGE(this))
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
        jm_putF_3__hSOS(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteLicenseRegistrationClient__uget_CLIENT_INFO(this)), jm_toString_0(l_hashtable)), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_param, l_hashtable)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_executeWithCrypt_3__hUOO(l_xmlRpcClient, jm_getRemoteMethod_0(this), l_param, l_cryptInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteLicenseRegistrationClient__uget_RESULT(this)), jm_toString_0(l_result)), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        XmlRpcRemoteLicenseRegistrationClient__uset_isOnline(this, 1)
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
        jm_putF_3__hSOS(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteLicenseRegistrationClient__uget_TRYING_OTHER_SERVERS(this)), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e)), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_startsWith_1__hU(jm_getMessage_0(l_e), XmlRpcRemoteLicenseRegistrationClient__uget_HOST_NOT_RESOLVED(this)) = 0) Then
            Return jm_tryAnother_1__hO(this, l_anyType)
        Else
            jthrow(Exception__new_1(XmlRpcRemoteLicenseRegistrationClient__uget_HOST_NOT_RESOLVED_MSG(this)))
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
            jm_put_4__hUOSU(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), XmlRpcRemoteLicenseRegistrationClient__uget_SERVER_REPORTED_ERROR(this), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return jm_tryAnother_1__hO(this, l_anyType)
        Else
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                jm_put_4__hUOSU(XmlRpcRemoteLicenseRegistrationClient__uget_logUtil(this), XmlRpcRemoteLicenseRegistrationClient__uget_UNKNOWN_ERROR(this), this, jgetf_GET(XmlRpcRemoteLicenseRegistrationClient__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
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
; jstr jls_4441bd922e3943bd "LicenseRegistrationServer.process"
; jstr jls_6666cd76f9695646 "/"
; jstr jls_b733abe02b194333 "licenseregistrationserverssl.php"

