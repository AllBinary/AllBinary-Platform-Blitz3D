; jpackage views.generic.inventory
; jclass InventorySearchUtil extends Object
; jfield InventorySearchUtil logUtil commonStrings commonPhoneStrings basicItemData
Global InventorySearchUtil__sinit% = 0
Global InventorySearchUtil__sv_instance% = 0
Function InventorySearchUtil__sget_instance%()
    InventorySearchUtil__clinit()
    Return InventorySearchUtil__sv_instance
    Return 0
End Function
Function InventorySearchUtil__sset_instance%(v%)
    InventorySearchUtil__clinit()
    InventorySearchUtil__sv_instance = v
    Return v
    Return 0
End Function
Function InventorySearchUtil__clinit%()
    If (InventorySearchUtil__sinit <> 0) Then
        Return 0
    EndIf
    InventorySearchUtil__sinit = 1
    Object__clinit()
    InventorySearchUtil__sv_instance = InventorySearchUtil__new_0()
    Return 0
    Return 0
End Function
Function InventorySearchUtil__initFields%(this%)
    InventorySearchUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchUtil__uset_commonPhoneStrings(this, CommonPhoneStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchUtil__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearchUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventorySearchUtil__initFields(this)
    Return 0
End Function
Function InventorySearchUtil__new_0%()
    Local this%
    InventorySearchUtil__clinit()
    this = jnew(jcid_InventorySearchUtil, jsize_InventorySearchUtil)
    InventorySearchUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventorySearchUtil__s_getInstance_0%()
    InventorySearchUtil__clinit()
    Return InventorySearchUtil__sget_instance()
    Return 0
    Return 0
End Function
Function InventorySearchUtil__m_getBasicItemIdColumn_1__pO%(this%, p_searchRequest%)
    Local l_searchRequest%, l_inventoryEntityInterface%, l_storeFrontInterface%, l_inventorySearchUtil%
    Local l_column%, l_subStoreVector%, l_size%, l_index%, jfirst_N78050%, l_subStore%, l_substoreIdColumn%
    l_searchRequest = p_searchRequest
    l_inventoryEntityInterface = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontInterface = jm_getStoreFront_0(l_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventorySearchUtil = InventoryColumnUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_column = jm_getColumnWhereLike_3__hOSS(l_inventorySearchUtil, l_inventoryEntityInterface, jm_getCategoryPath_0(l_storeFrontInterface), jgetf_ID(InventorySearchUtil__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventorySearchUtil__uget_logUtil(this), jr_concat(jr_str(jls_d4ee35bc3260ef25), jr_strOfLong(jm_size_0(l_column))), this, jr_str(jls_06a943c59f33a34b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_subStoreVector = jm_getSubStores_0(l_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_subStoreVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N78050 = 1
    Repeat
        If (Not jfirst_N78050) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78050 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_subStore = jm_get_1__hI(l_subStoreVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_substoreIdColumn = jm_getColumnWhereLike_3__hOSS(l_inventorySearchUtil, l_inventoryEntityInterface, l_subStore, jgetf_ID(InventorySearchUtil__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hO(l_column, l_substoreIdColumn)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventorySearchUtil__uget_logUtil(this), jr_concat(jr_str(jls_0c3811d952c486cb), jr_strOfLong(jm_size_0(l_column))), this, jr_str(jls_06a943c59f33a34b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_column
    Return 0
    Return 0
End Function
Function InventorySearchUtil__m_getNoResults_2__pOO%(this%, p_viewDocumentInterface%, p_inventoryNode%)
    Local l_viewDocumentInterface%, l_inventoryNode%, l_success%
    l_viewDocumentInterface = p_viewDocumentInterface
    l_inventoryNode = p_inventoryNode
    jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_TOTAL_NUMBER_PAGES(), jgetf_ZERO(InventorySearchUtil__uget_commonPhoneStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_TOTAL_NUMBER_ITEMS(), jgetf_ZERO(InventorySearchUtil__uget_commonPhoneStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_success = XmlDocumentHelper__s_toString_1__hU(jm_getDoc_0(l_viewDocumentInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(InventorySearchUtil__uget_logUtil(this), jr_concat(jr_str(jls_a85ac1c1076b563f), l_success), this, jr_str(jls_06a943c59f33a34b))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_success
    Return 0
    Return 0
End Function
Function InventorySearchUtil__m_search_3__pOOO%(this%, p_abeClientInformation%, p_searchRequest%, p_column%)
    Local l_abeClientInformation%, l_searchRequest%, l_column%, l_inventoryEntityInterface%
    Local l_searchParams%, l_startPage%, l_endPage%, l_pageLength%, l_savedPagesInRange%, l_columnValueHashMap%
    Local l_keyword%, l_stringBuffer%, l_MAXPAGES%, l_productListingPages%, l_documents%, l_inventoryNodes%
    Local l_lastPage%, l_numberOfResultsOnCurrentPage%, l_numberOfResults%, l_viewDocumentInterface%
    Local l_inventoryNode%, l_currentPage%, l_size%, l_index%, jfirst_N80381%, l_product%, l_itemInterface%
    Local l_keywords%, l_itemNode%, jfirst_N82343%, l_tempDocument%, l_pageIndex%, jfirst_N82658%
    Local l_success%, l_result%, jt_0%, l_e%
    l_abeClientInformation = p_abeClientInformation
    l_searchRequest = p_searchRequest
    l_column = p_column
    Repeat
        l_inventoryEntityInterface = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_searchParams = jm_getParams_0(l_searchRequest)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_startPage = jm_intValue_0(jm_getStartPageInt_0(l_searchParams))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_endPage = jm_intValue_0(jm_getEndPageInt_0(l_searchParams))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pageLength = jm_intValue_0(jm_getLengthInt_0(l_searchParams))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_savedPagesInRange = 0
        l_columnValueHashMap = jm_get_0(l_searchParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyword = jm_all_1__hO(Replace__new_2(jr_str(jls_336d5ebc5436534e), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_get_1__hS(l_columnValueHashMap, jgetf_KEYWORDS(InventorySearchUtil__uget_basicItemData(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_keyword) <> 0) Then
            Return 0
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_startPage >= 0) Then
            If (l_pageLength = 0) Then
                l_pageLength = SearchData__sget_DEFAULT_PAGE_LENGTH()
            EndIf
            l_MAXPAGES = 100
            l_productListingPages = jr_newArray(l_MAXPAGES)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_documents = jr_newArray(l_MAXPAGES)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_inventoryNodes = jr_newArray(l_MAXPAGES)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_keyword = jm_toUpperCase_0(l_keyword)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_lastPage = ($FFFFFFFF)
            l_numberOfResultsOnCurrentPage = 0
            l_numberOfResults = 0
            l_viewDocumentInterface = TransformStoreDocumentFactory__s_getInstance_1__hO(l_searchRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_inventoryNode = jm_createElement_1__hS(jm_getDoc_0(l_viewDocumentInterface), InventoryData__sget_INVENTORY())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(jm_getBaseNode_0(l_viewDocumentInterface), l_inventoryNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_PAGE(), jm_toString_0(Integer__new_1(l_startPage))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getFileBaseName_0(l_searchRequest) <> 0) Then
                jm_appendChild_1__hU(l_inventoryNode, jm_getFileBaseNameNode_1__hU(l_searchRequest, jm_getDoc_0(l_viewDocumentInterface)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_currentPage = ($FFFFFFFF)
            l_size = jm_size_0(l_column)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N80381 = 1
            Repeat
                If (Not jfirst_N80381) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N80381 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_product = jr_newString1(jm_get_1__hI(l_column, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_itemInterface = jm_getItem_1__hS(l_inventoryEntityInterface, l_product)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_keywords = jm_getKeywords_0(l_itemInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_keywords = jm_toUpperCase_0(l_keywords)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_indexOf_1__hS(l_keywords, l_keyword) <> ($FFFFFFFF)) Then
                    If (((l_currentPage + 1) >= l_startPage) And ((l_currentPage + 1) <= l_endPage)) Then
                        l_itemNode = jm_toXmlNode_1__hU(BasicItemView__new_2(l_itemInterface, BasicArrayListD__new_0()), jm_getDoc_0(l_viewDocumentInterface))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_appendChild_1__hU(l_itemNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), BasketData__sget_ITEMTOTALINBASKET(), jgetf_ONE(InventorySearchUtil__uget_commonPhoneStrings(this))))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_appendChild_1__hU(l_inventoryNode, jm_cloneNode_1__hZ(l_itemNode, 1))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    l_currentPage = ((jidiv(((l_numberOfResults + 1)), l_pageLength)) - 1)
                    l_numberOfResultsOnCurrentPage = (l_numberOfResultsOnCurrentPage + 1)
                    If (l_lastPage < l_currentPage) Then
                        If ((l_currentPage >= l_startPage) And (l_currentPage <= l_endPage)) Then
                            jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE(), jm_toString_0(Integer__new_1(l_numberOfResultsOnCurrentPage))))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jr_aset(l_documents, l_currentPage, jm_getDoc_0(l_viewDocumentInterface))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jr_aset(l_inventoryNodes, l_currentPage, l_inventoryNode)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            l_savedPagesInRange = (l_savedPagesInRange + 1)
                            l_viewDocumentInterface = TransformStoreDocumentFactory__s_getInstance_1__hO(l_searchRequest)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            l_inventoryNode = jm_createElement_1__hS(jm_getDoc_0(l_viewDocumentInterface), InventoryData__sget_INVENTORY())
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendChild_1__hO(jm_getBaseNode_0(l_viewDocumentInterface), l_inventoryNode)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_PAGE(), jm_toString_0(Integer__new_1((l_currentPage + 1)))))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            If (jm_getFileBaseName_0(l_searchRequest) <> 0) Then
                                jm_appendChild_1__hU(l_inventoryNode, jm_getFileBaseNameNode_1__hU(l_searchRequest, jm_getDoc_0(l_viewDocumentInterface)))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                        EndIf
                        l_lastPage = l_currentPage
                        l_numberOfResultsOnCurrentPage = 0
                    EndIf
                    l_numberOfResults = (l_numberOfResults + 1)
                    If (l_lastPage >= (l_MAXPAGES - 1)) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If ((l_numberOfResultsOnCurrentPage > 0) And ((((l_currentPage + 1) >= l_startPage) And ((l_currentPage + 1) <= l_endPage)))) Then
                jm_appendChild_1__hU(l_inventoryNode, ModDomHelper__s_createNameValueNodes_3__hUSS(jm_getDoc_0(l_viewDocumentInterface), SearchData__sget_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE(), jm_toString_0(Integer__new_1((l_numberOfResultsOnCurrentPage - 1)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_documents, (l_lastPage + 1), jm_getDoc_0(l_viewDocumentInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_inventoryNodes, (l_lastPage + 1), l_inventoryNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_savedPagesInRange = (l_savedPagesInRange + 1)
            EndIf
            If (l_numberOfResultsOnCurrentPage > 0) Then
                l_lastPage = (l_lastPage + 1)
            EndIf
            If (l_endPage > (l_MAXPAGES - 1)) Then
                l_endPage = (l_MAXPAGES - 1)
            EndIf
            l_index = l_startPage
            jfirst_N82343 = 1
            Repeat
                If (Not jfirst_N82343) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N82343 = 0
                If (Not (l_index <= l_endPage)) Then
                    Exit
                EndIf
                If (l_index <= l_lastPage) Then
                    l_tempDocument = jr_aget(l_documents, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendChild_1__hU(jr_aget(l_inventoryNodes, l_index), ModDomHelper__s_createNameValueNodes_3__hOSS(l_tempDocument, SearchData__sget_TOTAL_NUMBER_PAGES(), jm_toString_0(Integer__new_1((l_lastPage + 1)))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendChild_1__hU(jr_aget(l_inventoryNodes, l_index), ModDomHelper__s_createNameValueNodes_3__hOSS(l_tempDocument, SearchData__sget_TOTAL_NUMBER_ITEMS(), jm_toString_0(Integer__new_1(l_numberOfResults))))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_pageIndex = 0
                    jfirst_N82658 = 1
                    Repeat
                        If (Not jfirst_N82658) Then
                            l_pageIndex = (l_pageIndex + 1)
                        EndIf
                        jfirst_N82658 = 0
                        If (Not (l_pageIndex <= l_lastPage)) Then
                            Exit
                        EndIf
                        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_stringBuffer, jm_getFileBaseName_0(l_searchRequest))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_length_0(l_stringBuffer) > 0) Then
                            If (l_pageIndex <> 0) Then
                                jm_append_1__hS(l_stringBuffer, jr_strOfLong(l_pageIndex))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                            EndIf
                            jm_appendChild_1__hU(jr_aget(l_inventoryNodes, l_index), ModDomHelper__s_createNameValueNodes_4__hOSSS(l_tempDocument, SearchData__sget_PAGE_INFO(), jr_strOfLong(l_pageIndex), jm_toString_0(l_stringBuffer)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        Else
                            jm_appendChild_1__hU(jr_aget(l_inventoryNodes, l_index), ModDomHelper__s_createNameValueNodes_4__hOSSS(l_tempDocument, SearchData__sget_PAGE_INFO(), jr_strOfLong(l_pageIndex), SearchData__sget_SEARCH()))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_success = XmlDocumentHelper__s_toString_1__hO(l_tempDocument)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jr_aset(l_productListingPages, l_index, jm_translate_1__hS(StoreTransformer__new_2(l_abeClientInformation, TransformInfoHttpSearch__new_1(l_searchRequest)), l_success))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_savedPagesInRange = 0) Then
                l_result = jm_getNoResults_2__hOO(this, l_viewDocumentInterface, l_inventoryNode)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jr_aset(l_productListingPages, 0, jm_translate_1__hS(StoreTransformer__new_2(l_abeClientInformation, TransformInfoHttpSearch__new_1(l_searchRequest)), l_result))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_productListingPages
        Else
            Return 0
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PRODUCTSEARCHLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventorySearchUtil__uget_logUtil(this), jgetf_FAILURE(InventorySearchUtil__uget_commonStrings(this)), this, jr_str(jls_06a943c59f33a34b), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_06a943c59f33a34b "search"
; jstr jls_0c3811d952c486cb "Number Of Items Found Including SubStores: "
; jstr jls_336d5ebc5436534e "-"
; jstr jls_a85ac1c1076b563f "No Results Xml: "
; jstr jls_d4ee35bc3260ef25 "Number Of Items Found: "

