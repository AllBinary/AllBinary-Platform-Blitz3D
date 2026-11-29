; jpackage taghelpers
; jclass InventoryHelper extends TagHelper
; jfield InventoryHelper logUtil basicItemData weblisketSession response request streetAddress id searchRequest
Global InventoryHelper__sinit% = 0
Function InventoryHelper__clinit%()
    If (InventoryHelper__sinit <> 0) Then
        Return 0
    EndIf
    InventoryHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function InventoryHelper__initFields%(this%)
    InventoryHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryHelper__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%, l_storeName%, l_xslFile%, l_storeFrontInterface%
    Local l_contentType%, l_searchParams%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryHelper__initFields(this)
    InventoryHelper__uset_response(this, jm_getResponse_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeName = jm_get_1__hS(l_propertiesHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xslFile = jm_get_1__hS(l_propertiesHashMap, jgetf_TEMPLATEFILENAME(TransformInfoData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeName <> 0) Then
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(l_storeName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_contentType = jm_get_1__hO(AcceptableResponseGenerator__s_getInstance_0(), InventoryHelper__uget_request(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_searchParams = SearchParams__new_1(InventoryHelper__uget_request(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        InventoryHelper__uset_searchRequest(this, SearchRequest__new_6(l_storeFrontInterface, l_searchParams, l_xslFile, l_contentType, l_propertiesHashMap, l_pageContext))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    InventoryHelper__clinit()
    this = jnew(jcid_InventoryHelper, jsize_InventoryHelper)
    InventoryHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryHelper__m_getFormData_0%(this%)
    InventoryHelper__uset_id(this, jm_getParameter_1__hS(InventoryHelper__uget_request(this), jgetf_ID(InventoryHelper__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryHelper__m_viewSummary_0%(this%)
    Local l_inventoryViewSearchInterface%, l_result%, jt_0%, l_e%, l_error%
    Repeat
        l_inventoryViewSearchInterface = InventoryViewFactory__s_getInstance_1__hO(InventoryHelper__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_getProduct_1__hS(l_inventoryViewSearchInterface, InventoryHelper__uget_id(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryHelper__uget_logUtil(this), jr_str(jls_9e2d67c577399447), this, jr_str(jls_4b3242688f9e024e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_e58d045df8684584)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryHelper__uget_logUtil(this), jgetf_EXCEPTION(InventoryHelper__uget_commonStrings(this)), this, jr_str(jls_4b3242688f9e024e), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(jr_concat(jr_concat(l_error, jr_str(jls_8b0f0ea73162b755)), jr_str(jls_0351423b6e08d795)), jr_strOf(l_e)), jr_str(jls_8b0f0ea73162b755))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryHelper__m_search_0%(this%)
    Local l_stringUtil%, l_keywords%, jt_0%, l_inventoryViewSearchInterface%, l_result%, jt_1%
    Local l_e%, l_error%
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keywords = jm_get_1__hS(jm_get_0(jm_getParams_0(InventoryHelper__uget_searchRequest(this))), jgetf_KEYWORDS(InventoryHelper__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_keywords = 0)
        If Not jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_keywords, jgetf_EMPTY_STRING(l_stringUtil)) = 0)
        EndIf
        If jt_0 Then
            Return jr_str(jls_cde5cbb7db5687f6)
        EndIf
        l_inventoryViewSearchInterface = InventoryViewFactory__s_getInstance_1__hO(InventoryHelper__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_searchSingleDynamicPage_0(l_inventoryViewSearchInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(InventoryHelper__uget_logUtil(this), jr_str(jls_914010a9541807d0), this, jr_str(jls_36a4e99b8a16fd88))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_result
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_7417dbe860bdcaa7)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryHelper__uget_logUtil(this), jgetf_EXCEPTION(InventoryHelper__uget_commonStrings(this)), this, jr_str(jls_36a4e99b8a16fd88), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_concat(jr_concat(jr_concat(jr_concat(l_error, jr_str(jls_8b0f0ea73162b755)), jr_str(jls_0351423b6e08d795)), jr_strOf(l_e)), jr_str(jls_8b0f0ea73162b755))
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0351423b6e08d795 "Exception: "
; jstr jls_36a4e99b8a16fd88 "searchSingleDynamicPage()"
; jstr jls_4b3242688f9e024e "viewSummary()"
; jstr jls_7417dbe860bdcaa7 "Failed to search Inventory by keyword"
; jstr jls_8b0f0ea73162b755 "<br>"
; jstr jls_914010a9541807d0 "Successful Inventory Dynamic Search"
; jstr jls_9e2d67c577399447 "Successfull Inventory View Summary"
; jstr jls_cde5cbb7db5687f6 "Please enter a keyword in the search field above the Search button."
; jstr jls_e58d045df8684584 "Failed to View Summary"

