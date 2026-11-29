; jpackage org.allbinary.logic.communication.xmlrpc
; jclass XmlRpcAbeClient extends Object
; jfield XmlRpcAbeClient logUtil commonStrings remoteMethod clientInfo client server start maxServers isDone START_SERVER TRYING SEP CLIENT_INFO RESULT INVALID EXCEPTION_IN_CLIENT SERVER_REPORTED_ERROR UNKNOWN_ERROR TRYING_OTHER_SERVERS HOST_NOT_RESOLVED_MSG HOST_NOT_RESOLVED myRandomFactory
Global XmlRpcAbeClient__sinit% = 0
Global XmlRpcAbeClient__sv_isOnline% = 0
Function XmlRpcAbeClient__sget_isOnline%()
    XmlRpcAbeClient__clinit()
    Return XmlRpcAbeClient__sv_isOnline
    Return 0
End Function
Function XmlRpcAbeClient__sset_isOnline%(v%)
    XmlRpcAbeClient__clinit()
    XmlRpcAbeClient__sv_isOnline = v
    Return v
    Return 0
End Function
Function XmlRpcAbeClient__clinit%()
    If (XmlRpcAbeClient__sinit <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__sinit = 1
    Object__clinit()
    XmlRpcAbeClient__sv_isOnline = 1
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__initFields%(this%)
    XmlRpcAbeClient__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_client(this, NullXmlRpcHandler__sget_NULL_XML_RPC_HANDLER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_START_SERVER(this, jr_str(jls_d8925fd8575c0138))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_TRYING(this, jr_str(jls_260ce53010fec1a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_SEP(this, jgetf_COLON_SEP(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_CLIENT_INFO(this, jr_str(jls_e42f24801ce33562))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_RESULT(this, jr_concat(jgetf_RESULT_(CommonLabels__s_getInstance_0()), jgetf_NEW_LINE(CommonSeps__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_INVALID(this, jr_str(jls_e2dba6dcbe56e97e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_EXCEPTION_IN_CLIENT(this, jr_str(jls_cbf864dcdf4b3950))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_SERVER_REPORTED_ERROR(this, jr_str(jls_83221223dc2723e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_UNKNOWN_ERROR(this, jr_str(jls_50063f73ba9a405f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_TRYING_OTHER_SERVERS(this, jr_str(jls_0fbd4b523feb0f79))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_HOST_NOT_RESOLVED_MSG(this, jr_str(jls_dc0dd3f0f783244e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_HOST_NOT_RESOLVED(this, jr_str(jls_7fa8ef500029175a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__init_2%(this%, p_clientInfo%, p_remoteMethod%)
    Local l_clientInfo%, l_remoteMethod%, l_stringBuffer%
    l_clientInfo = p_clientInfo
    l_remoteMethod = p_remoteMethod
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XmlRpcAbeClient__initFields(this)
    XmlRpcAbeClient__uset_remoteMethod(this, l_remoteMethod)
    XmlRpcAbeClient__uset_clientInfo(this, l_clientInfo)
    If (jm_getNumberOfLicenseServers_0(l_clientInfo) > 1) Then
        XmlRpcAbeClient__uset_maxServers(this, (jm_getNumberOfLicenseServers_0(l_clientInfo) - 2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        XmlRpcAbeClient__uset_start(this, (jm_getAbsoluteNextInt_1__hI(XmlRpcAbeClient__uget_myRandomFactory(this), XmlRpcAbeClient__uget_maxServers(this)) + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_getNumberOfLicenseServers_0(l_clientInfo) = 1) Then
        XmlRpcAbeClient__uset_maxServers(this, 0)
        XmlRpcAbeClient__uset_start(this, 0)
    EndIf
    XmlRpcAbeClient__uset_isDone(this, 0)
    XmlRpcAbeClient__uset_server(this, XmlRpcAbeClient__uget_start(this))
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, XmlRpcAbeClient__uget_START_SERVER(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_getServer_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, XmlRpcAbeClient__uget_SEP(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getLicenseServer_1__hI(l_clientInfo, jm_getServer_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(XmlRpcAbeClient__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_CONSTRUCTOR(XmlRpcAbeClient__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__new_2%(p_clientInfo%, p_remoteMethod%)
    Local this%
    XmlRpcAbeClient__clinit()
    this = jnew(jcid_XmlRpcAbeClient, jsize_XmlRpcAbeClient)
    XmlRpcAbeClient__init_2(this, p_clientInfo, p_remoteMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function XmlRpcAbeClient__m_get_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(XmlRpcAbeClient__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_tryAnother_1__pO%(this%, p_anyType%)
    Local l_anyType%, jt_0%
    l_anyType = p_anyType
    If (XmlRpcAbeClient__u_getServer_0(this) < XmlRpcAbeClient__u_getMaxServers_0(this)) Then
        jm_setServer_1__hI(this, (XmlRpcAbeClient__u_getServer_0(this) + 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setServer_1__hI(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (XmlRpcAbeClient__u_getServer_0(this) <> XmlRpcAbeClient__u_getStart_0(this))
    If jt_0 Then
        jt_0 = (XmlRpcAbeClient__u_isIsDone_0(this) = 0)
    EndIf
    If jt_0 Then
        Return jm_get_1__hO(this, l_anyType)
    Else
        jm_setIsDone_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jthrow(Exception__new_1(jr_str(jls_7755d7dffc8def33)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getClientInfo_0%(this%)
    Return XmlRpcAbeClient__uget_clientInfo(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getClient_0%(this%)
    Return XmlRpcAbeClient__uget_client(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_setClient_1__pO%(this%, p_client%)
    Local l_client%
    l_client = p_client
    XmlRpcAbeClient__uset_client(this, l_client)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getServer_0%(this%)
    Return XmlRpcAbeClient__uget_server(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_setServer_1__pI%(this%, p_server%)
    Local l_server%
    l_server = p_server
    XmlRpcAbeClient__uset_server(this, l_server)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getStart_0%(this%)
    Return XmlRpcAbeClient__uget_start(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_setStart_1__pI%(this%, p_start%)
    Local l_start%
    l_start = p_start
    XmlRpcAbeClient__uset_start(this, l_start)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getMaxServers_0%(this%)
    Return XmlRpcAbeClient__uget_maxServers(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_setMaxServers_1__pI%(this%, p_maxServers%)
    Local l_maxServers%
    l_maxServers = p_maxServers
    XmlRpcAbeClient__uset_maxServers(this, l_maxServers)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_isIsDone_0%(this%)
    Return XmlRpcAbeClient__uget_isDone(this)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_setIsDone_1__pZ%(this%, p_isDone%)
    Local l_isDone%
    l_isDone = p_isDone
    XmlRpcAbeClient__uset_isDone(this, l_isDone)
    Return 0
    Return 0
End Function
Function XmlRpcAbeClient__m_getRemoteMethod_0%(this%)
    Return XmlRpcAbeClient__uget_remoteMethod(this)
    Return 0
    Return 0
End Function
; jstr jls_0fbd4b523feb0f79 "IOException Trying Other Servers"
; jstr jls_260ce53010fec1a6 "Trying Server #"
; jstr jls_50063f73ba9a405f "Unknown License Retrieval Failure"
; jstr jls_7755d7dffc8def33 "Tried All Servers But Still Failed"
; jstr jls_7fa8ef500029175a "Host is unresolved"
; jstr jls_83221223dc2723e3 "Server reported error"
; jstr jls_cbf864dcdf4b3950 "Exception in client"
; jstr jls_d8925fd8575c0138 "Start With Server #"
; jstr jls_dc0dd3f0f783244e "Not Trying Again Since Host Unresolved"
; jstr jls_e2dba6dcbe56e97e "License data is Invalid Trying Other Servers"
; jstr jls_e42f24801ce33562 "Client Info: ~000A"

