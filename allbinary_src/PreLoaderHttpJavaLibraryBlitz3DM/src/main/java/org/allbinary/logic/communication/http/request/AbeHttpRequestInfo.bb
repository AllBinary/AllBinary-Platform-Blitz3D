; jpackage org.allbinary.logic.communication.http.request
; jclass AbeHttpRequestInfo extends Object
; jfield AbeHttpRequestInfo NAME abeHttpRequestInfoData commonSeps httpUserAgent remoteAddress remoteHost remoteHostByAddr remotePort requestedFilePath
Global AbeHttpRequestInfo__sinit% = 0
Function AbeHttpRequestInfo__clinit%()
    If (AbeHttpRequestInfo__sinit <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__initFields%(this%)
    AbeHttpRequestInfo__uset_NAME(this, jr_str(jls_8036246220c28d7c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_abeHttpRequestInfoData(this, AbeHttpRequestInfoData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__init_1%(this%, p_hashMap%)
    Local l_hashMap%, l_stringUtil%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_httpUserAgent(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_HTTP_USER_AGENT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remoteAddress(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_REMOTE_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remoteHost(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_REMOTE_HOST(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remoteHostByAddr(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_REMOTE_HOST_BY_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remotePort(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_REMOTE_PORT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_requestedFilePath(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_hashMap, jgetf_REQUEST_FILE_PATH(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__new_1%(p_hashMap%)
    Local this%
    AbeHttpRequestInfo__clinit()
    this = jnew(jcid_AbeHttpRequestInfo, jsize_AbeHttpRequestInfo)
    AbeHttpRequestInfo__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeHttpRequestInfo__init_b_1%(this%, p_httpServletRequest%)
    Local l_httpServletRequest%, l_stringUtil%, l_enumuration%, l_key%, l_value%
    l_httpServletRequest = p_httpServletRequest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_httpUserAgent(this, jgetf_EMPTY_STRING(l_stringUtil))
    l_enumuration = jm_getHeaderNames_0(l_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (jm_hasMoreElements_0(l_enumuration) <> 0)
        l_key = jm_nextElement_0(l_enumuration)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_getHeader_1__hS(l_httpServletRequest, l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_indexOf_1__hS(l_key, jr_str(jls_ee11cbb19052e40b)) >= 0) Then
            AbeHttpRequestInfo__uset_httpUserAgent(this, jr_concat(jr_concat(jr_concat(jr_str(jls_62bea52926e4d7ce), l_key), jr_str(jls_d3e3b6b885a88cb6)), l_value))
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remoteHostByAddr(this, jgetf_EMPTY_STRING(l_stringUtil))
    AbeHttpRequestInfo__uset_remoteAddress(this, jm_getRemoteAddr_0(l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remoteHost(this, jm_getRemoteHost_0(l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_requestedFilePath(this, jm_getServletPath_0(l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeHttpRequestInfo__uset_remotePort(this, jr_strOfLong(jm_getRemotePort_0(l_httpServletRequest)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__new_b_1%(p_httpServletRequest%)
    Local this%
    AbeHttpRequestInfo__clinit()
    this = jnew(jcid_AbeHttpRequestInfo, jsize_AbeHttpRequestInfo)
    AbeHttpRequestInfo__init_b_1(this, p_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbeHttpRequestInfo__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_HTTP_USER_AGENT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_httpUserAgent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_REMOTE_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_remoteAddress(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_REMOTE_HOST(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_remoteHost(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_REMOTE_HOST_BY_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_remoteHostByAddr(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_REMOTE_PORT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_remotePort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_REQUEST_FILE_PATH(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this)), AbeHttpRequestInfo__uget_requestedFilePath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_httpUserAgent(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_remoteAddress(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_remoteHost(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_remoteHostByAddr(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_remotePort(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, AbeHttpRequestInfo__uget_requestedFilePath(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function AbeHttpRequestInfo__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), AbeHttpRequestInfo__uget_NAME(this)), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_HTTP_USER_AGENT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_httpUserAgent(this)), jgetf_SPACE(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_REMOTE_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_remoteAddress(this)), jgetf_SPACE(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_REMOTE_HOST(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_remoteHost(this)), jgetf_SPACE(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_REMOTE_HOST_BY_ADDRESS(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_remoteHostByAddr(this)), jgetf_SPACE(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_REMOTE_PORT(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_remotePort(this)), jgetf_SPACE(AbeHttpRequestInfo__uget_commonSeps(this))), jgetf_REQUEST_FILE_PATH(AbeHttpRequestInfo__uget_abeHttpRequestInfoData(this))), jgetf_COLON_SEP(AbeHttpRequestInfo__uget_commonSeps(this))), AbeHttpRequestInfo__uget_requestedFilePath(this)))
    Return 0
    Return 0
End Function
; jstr jls_62bea52926e4d7ce "key: "
; jstr jls_8036246220c28d7c "AbeHttpRequestInfo"
; jstr jls_d3e3b6b885a88cb6 " value: "
; jstr jls_ee11cbb19052e40b "user"

