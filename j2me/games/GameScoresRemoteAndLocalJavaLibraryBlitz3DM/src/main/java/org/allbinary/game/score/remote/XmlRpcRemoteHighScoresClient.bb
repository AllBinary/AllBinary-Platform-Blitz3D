; jpackage org.allbinary.game.score.remote
; jclass XmlRpcRemoteHighScoresClient extends XmlRpcAbeClient
; jfield XmlRpcRemoteHighScoresClient logUtil page
Global XmlRpcRemoteHighScoresClient__sinit% = 0
Function XmlRpcRemoteHighScoresClient__clinit%()
    If (XmlRpcRemoteHighScoresClient__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteHighScoresClient__sinit = 1
    XmlRpcAbeClient__clinit()
    Return 0
    Return 0
End Function
Function XmlRpcRemoteHighScoresClient__initFields%(this%)
    XmlRpcRemoteHighScoresClient__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcRemoteHighScoresClient__init_3%(this%, p_clientInfo%, p_page%, p_remoteMethod%)
    Local l_clientInfo%, l_page%, l_remoteMethod%
    l_clientInfo = p_clientInfo
    l_page = p_page
    l_remoteMethod = p_remoteMethod
    XmlRpcAbeClient__init_2(this, l_clientInfo, l_remoteMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcRemoteHighScoresClient__initFields(this)
    XmlRpcRemoteHighScoresClient__uset_page(this, l_page)
    jm_setServer_1__hI(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcRemoteHighScoresClient__new_3%(p_clientInfo%, p_page%, p_remoteMethod%)
    Local this%
    XmlRpcRemoteHighScoresClient__clinit()
    this = jnew(jcid_XmlRpcRemoteHighScoresClient, jsize_XmlRpcRemoteHighScoresClient)
    XmlRpcRemoteHighScoresClient__init_3(this, p_clientInfo, p_page, p_remoteMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlRpcRemoteHighScoresClient__m_get_2__pOO%(this%, p_anyType%, p_cryptInterface%)
    Local l_anyType%, l_cryptInterface%, l_param%, l_serverUrl%, l_index%, l_stringBuffer%, l_xmlRpcClient%
    Local l_hashtable%, l_result%, jt_0%, l_e%, jt_1%, jt_2%
    l_anyType = p_anyType
    l_cryptInterface = p_cryptInterface
    Repeat
        l_param = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jm_getLicenseServer_1__hI(XmlRpcRemoteHighScoresClient__u_getClientInfo_0(this), jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = String__m_lastIndexOfChar_1(l_serverUrl, 47)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_serverUrl = jr_concat(jm_substring_2__hII(l_serverUrl, 0, (l_index + 1)), XmlRpcRemoteHighScoresClient__uget_page(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, XmlRpcRemoteHighScoresClient__uget_TRYING(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_getServer_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, XmlRpcRemoteHighScoresClient__uget_SEP(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_serverUrl)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(XmlRpcRemoteHighScoresClient__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)))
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
        jm_putF_3__hSOS(XmlRpcRemoteHighScoresClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteHighScoresClient__uget_CLIENT_INFO(this)), jm_toString_0(l_hashtable)), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)))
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
        jm_putF_3__hSOS(XmlRpcRemoteHighScoresClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteHighScoresClient__uget_RESULT(this)), jm_toString_0(l_result)), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        XmlRpcRemoteHighScoresClient__uset_isOnline(this, 1)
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
        jm_put_4__hSOSU(XmlRpcRemoteHighScoresClient__uget_logUtil(this), jr_concat(jr_strOf(XmlRpcRemoteHighScoresClient__uget_TRYING_OTHER_SERVERS(this)), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e)), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_startsWith_1__hU(jm_getMessage_0(l_e), XmlRpcRemoteHighScoresClient__uget_HOST_NOT_RESOLVED(this)) = 0) Then
            Return jm_tryAnother_1__hO(this, l_anyType)
        Else
            jthrow(Exception__new_1(XmlRpcRemoteHighScoresClient__uget_HOST_NOT_RESOLVED_MSG(this)))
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
            jm_put_4__hUOSU(XmlRpcRemoteHighScoresClient__uget_logUtil(this), XmlRpcRemoteHighScoresClient__uget_SERVER_REPORTED_ERROR(this), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)), l_e)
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
                jm_put_4__hUOSU(XmlRpcRemoteHighScoresClient__uget_logUtil(this), XmlRpcRemoteHighScoresClient__uget_UNKNOWN_ERROR(this), this, jgetf_GET(XmlRpcRemoteHighScoresClient__uget_commonStrings(this)), l_e)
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

