; jpackage views.generic.inventory
; jclass InventorySearch extends Object implements InventoryViewSearchInterface
; jfield InventorySearch logUtil commonStrings basicItemData searchRequest
Global InventorySearch__sinit% = 0
Function InventorySearch__clinit%()
    If (InventorySearch__sinit <> 0) Then
        Return 0
    EndIf
    InventorySearch__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InventorySearch__initFields%(this%)
    InventorySearch__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearch__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearch__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearch__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%
    l_searchRequest = p_searchRequest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearch__initFields(this)
    InventorySearch__uset_searchRequest(this, l_searchRequest)
    Return 0
    Return 0
End Function
Function InventorySearch__new_1%(p_searchRequest%)
    Local this%
    InventorySearch__clinit()
    this = jnew(jcid_InventorySearch, jsize_InventorySearch)
    InventorySearch__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventorySearch__m_searchSingleStaticPage_0%(this%)
    Local l_storeFront%, l_searchParams%, l_columnValueHashMap%, l_file%, l_stringBuffer%, l_filePath%
    Local jt_0%, l_e%
    Repeat
        l_storeFront = jm_getStoreFront_0(InventorySearch__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_searchParams = jm_getParams_0(InventorySearch__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnValueHashMap = jm_get_0(l_searchParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = jm_getFile_2__hSS(StaticPagesEntity__new_0(), jm_getName_0(l_storeFront), jm_all_1__hO(Replace__new_2(jr_str(jls_336d5ebc5436534e), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_get_1__hS(l_columnValueHashMap, jgetf_KEYWORDS(InventorySearch__uget_basicItemData(this)))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_file) <> 0) Then
            Return 0
        Else
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getCurrentHostName_0(l_storeFront))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getCurrentHostNamePath_0(l_storeFront))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getStaticPath_0(l_storeFront))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getEndPage_0(jm_getParams_0(InventorySearch__uget_searchRequest(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_DEFAULT(InputOutputTypeData__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_filePath = jm_all_1__hS(Replace__new_2(jgetf_SPACE(CommonSeps__s_getInstance_0()), jr_str(jls_f82ad67405db06e9)), jm_toString_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_filePath
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventorySearch__uget_logUtil(this), jgetf_FAILURE(InventorySearch__uget_commonStrings(this)), this, jr_str(jls_0faec86eac3e0527), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(Exception__new_1(jr_str(jls_bb14fe346e0330f5)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearch__m_searchSingleDynamicPage_0%(this%)
    Local l_str%, jt_0%, l_e%
    Repeat
        l_str = jm_search_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jr_aget(l_str, jm_intValue_0(jm_getStartPageInt_0(jm_getParams_0(InventorySearch__uget_searchRequest(this)))))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventorySearch__uget_logUtil(this), jgetf_FAILURE(InventorySearch__uget_commonStrings(this)), this, jr_str(jls_c080a7ad5f378576), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(Exception__new_1(jr_str(jls_50c4e9093a008898)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearch__m_search_0%(this%)
    Local l_abeClientInformation%, l_inventorySearchUtil%, l_vector%
    l_abeClientInformation = ServiceClientInformationInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventorySearchUtil = InventorySearchUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getBasicItemIdColumn_1__hO(l_inventorySearchUtil, InventorySearch__uget_searchRequest(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_search_3__hOOO(l_inventorySearchUtil, l_abeClientInformation, InventorySearch__uget_searchRequest(this), l_vector)
    Return 0
    Return 0
End Function
Function InventorySearch__m_getProduct_1__pS%(this%, p_product%)
    Local l_product%, l_abeClientInformation%
    l_product = p_product
    l_abeClientInformation = ServiceClientInformationInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getProduct_3__hOOS(InventorySearchProductUtil__s_getInstance_0(), l_abeClientInformation, InventorySearch__uget_searchRequest(this), l_product)
    Return 0
    Return 0
End Function
; jstr jls_0faec86eac3e0527 "searchSingleStaticPage"
; jstr jls_336d5ebc5436534e "-"
; jstr jls_50c4e9093a008898 "Failed retrieve Single Product Page Dynamically"
; jstr jls_bb14fe346e0330f5 "Failed retrieve Single Product Page Static"
; jstr jls_c080a7ad5f378576 "searchSingleDynamicPage"
; jstr jls_f82ad67405db06e9 "%20"

