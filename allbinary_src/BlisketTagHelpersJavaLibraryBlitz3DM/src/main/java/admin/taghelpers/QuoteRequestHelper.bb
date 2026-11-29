; jpackage admin.taghelpers
; jclass QuoteRequestHelper extends ModifyTable
; jfield QuoteRequestHelper logUtil weblisketSession storeFrontInterface quoteRequest
Global QuoteRequestHelper__sinit% = 0
Function QuoteRequestHelper__clinit%()
    If (QuoteRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelper__sinit = 1
    ModifyTable__clinit()
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__initFields%(this%)
    QuoteRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, l_request%, l_storeName%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelper__initFields(this)
    l_request = jm_getRequest_0(l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequestHelper__uset_quoteRequest(this, QuoteRequest__new_2(jm_getUserName_0(QuoteRequestHelper__uget_weblisketSession(this)), l_request))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        QuoteRequestHelper__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    QuoteRequestHelper__clinit()
    this = jnew(jcid_QuoteRequestHelper, jsize_QuoteRequestHelper)
    QuoteRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteRequestHelper__m_isValid_0%(this%)
    Return jm_isValid_0(QuoteRequestHelper__uget_quoteRequest(this))
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__m_validationInfo_0%(this%)
    Return jm_validationInfo_0(QuoteRequestHelper__uget_quoteRequest(this))
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__m_insert_0%(this%)
    Local l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_values = jm_toVector_0(QuoteRequestHelper__uget_quoteRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_94713fd0c4d784ab)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8e5a2257d61db965))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_b0965bced298f339)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8e5a2257d61db965), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__m_update_0%(this%)
    Local l_values%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_values = jm_toHashMap_0(QuoteRequestHelper__uget_quoteRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_2__hSO(jm_getQuoteRequestEntityInstance_0(QuoteRequestEntityFactory__s_getInstance_0()), jm_getUserName_0(QuoteRequestHelper__uget_quoteRequest(this)), l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_7343852537927cb3)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(QuoteRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_f795a14800faadb8)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(QuoteRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequestHelper__m_delete_0%(this%)
    Return jgetf_NOT_IMPLEMENTED(QuoteRequestHelper__uget_commonStrings(this))
    Return 0
    Return 0
End Function
; jstr jls_7343852537927cb3 "New QuoteRequest Successfully updated"
; jstr jls_8e5a2257d61db965 "add()"
; jstr jls_94713fd0c4d784ab "New QuoteRequest Successfully added to the QuoteRequest Table"
; jstr jls_b0965bced298f339 "Failed to add QuoteRequest"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_f795a14800faadb8 "Failed to update QuoteRequest"

