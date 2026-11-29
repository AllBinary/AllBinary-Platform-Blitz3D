; jpackage org.allbinary.logic.control.search
; jclass SearchParams extends Object
; jfield SearchParams columnsAndSearchValues order sortBy listLength startPage endPage
Global SearchParams__sinit% = 0
Function SearchParams__clinit%()
    If (SearchParams__sinit <> 0) Then
        Return 0
    EndIf
    SearchParams__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SearchParams__initFields%(this%)
    Return 0
    Return 0
End Function
Function SearchParams__init_1%(this%, p_request%)
    Local l_request%, l_page%, l_index%, l_columnName%, l_columnValue%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SearchParams__initFields(this)
    SearchParams__uset_columnsAndSearchValues(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLength_1__hU(this, jm_getParameter_1__hS(l_request, SearchData__sget_LENGTH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setOrder_1__hU(this, jm_getParameter_1__hS(l_request, SearchData__sget_ORDER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_page = jm_getParameter_1__hS(l_request, SearchData__sget_PAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStartPage_1__hS(this, l_page)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEndPage_1__hS(this, l_page)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSortBy_1__hU(this, jm_getParameter_1__hS(l_request, SearchData__sget_SORTBY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    l_columnName = jm_getParameter_1__hS(l_request, jr_concat(SearchData__sget_COLUMNNAME(), jr_str(jls_8d5162ca104fa7e7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columnValue = jm_getParameter_1__hS(l_request, jr_concat(SearchData__sget_COLUMNVALUE(), jr_str(jls_8d5162ca104fa7e7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    While (l_columnName <> 0)
        jm_add_2__hSS(this, l_columnName, l_columnValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (l_index + 1)
        l_columnName = jm_getParameter_1__hS(l_request, jr_concat(jr_concat(jr_concat(SearchData__sget_COLUMNNAME(), jr_str(jls_815417267f76f6f4)), jr_strOfLong(l_index)), jr_str(jls_0fbd1776e1ad22c5)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_columnValue = jm_getParameter_1__hS(l_request, jr_concat(jr_concat(jr_concat(SearchData__sget_COLUMNVALUE(), jr_str(jls_815417267f76f6f4)), jr_strOfLong(l_index)), jr_str(jls_0fbd1776e1ad22c5)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SearchParams__new_1%(p_request%)
    Local this%
    SearchParams__clinit()
    this = jnew(jcid_SearchParams, jsize_SearchParams)
    SearchParams__init_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SearchParams__m_add_2__pSS%(this%, p_column%, p_value%)
    Local l_column%, l_value%
    l_column = p_column
    l_value = p_value
    jm_put_2__hSS(SearchParams__uget_columnsAndSearchValues(this), l_column, l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SearchParams__m_setOrder_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchParams__uset_order(this, l_value)
    Return 0
    Return 0
End Function
Function SearchParams__m_setSortBy_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchParams__uset_sortBy(this, l_value)
    Return 0
    Return 0
End Function
Function SearchParams__m_setLength_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchParams__uset_listLength(this, l_value)
    Return 0
    Return 0
End Function
Function SearchParams__m_setStartPage_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchParams__uset_startPage(this, l_value)
    Return 0
    Return 0
End Function
Function SearchParams__m_setEndPage_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    SearchParams__uset_endPage(this, l_value)
    Return 0
    Return 0
End Function
Function SearchParams__m_get_0%(this%)
    Return SearchParams__uget_columnsAndSearchValues(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getOrder_0%(this%)
    Return SearchParams__uget_order(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getSortBy_0%(this%)
    Return SearchParams__uget_sortBy(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getLength_0%(this%)
    Return SearchParams__uget_listLength(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getLengthInt_0%(this%)
    If (SearchParams__uget_listLength(this) <> 0) Then
        Return Integer__new_1(SearchParams__uget_listLength(this))
    Else
        Return Integer__new_1(0)
    EndIf
    Return 0
    Return 0
End Function
Function SearchParams__m_getStartPage_0%(this%)
    Return SearchParams__uget_startPage(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getEndPage_0%(this%)
    Return SearchParams__uget_endPage(this)
    Return 0
    Return 0
End Function
Function SearchParams__m_getStartPageInt_0%(this%)
    If (SearchParams__uget_startPage(this) <> 0) Then
        Return Integer__new_1(SearchParams__uget_startPage(this))
    Else
        Return Integer__new_1(0)
    EndIf
    Return 0
    Return 0
End Function
Function SearchParams__m_getEndPageInt_0%(this%)
    If (SearchParams__uget_endPage(this) <> 0) Then
        Return Integer__new_1(SearchParams__uget_endPage(this))
    Else
        Return Integer__new_1(0)
    EndIf
    Return 0
    Return 0
End Function
Function SearchParams__m_getParamsNode_1__pO%(this%, p_document%)
    Local l_document%, l_paramsNode%
    l_document = p_document
    l_paramsNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_PARAMS(), SearchData__sget_PARAMS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_paramsNode, jm_getFieldsNode_1__hO(this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_paramsNode, jm_getOrderNode_1__hO(this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_paramsNode, jm_getSortByNode_1__hO(this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_paramsNode, jm_getLengthNode_1__hO(this, l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_paramsNode
    Return 0
    Return 0
End Function
Function SearchParams__m_getFieldsNode_1__pO%(this%, p_document%)
    Local l_document%, l_fieldsNode%, l_set%, l_searchValueArray%, l_size%, l_index%, jfirst_N70871%
    Local l_key%, l_searchValue%
    l_document = p_document
    l_fieldsNode = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_FIELDS(), jm_toString_0(Integer__new_1(jm_size_0(SearchParams__uget_columnsAndSearchValues(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_set = jm_keySet_0(SearchParams__uget_columnsAndSearchValues(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_searchValueArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_searchValueArray)
    l_index = 0
    jfirst_N70871 = 1
    Repeat
        If (Not jfirst_N70871) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70871 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(l_searchValueArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_searchValue = jm_get_1__hS(SearchParams__uget_columnsAndSearchValues(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_fieldsNode, ModDomHelper__s_createNameValueNodes_4__hOSSS(l_document, SearchData__sget_FIELD(), l_key, ToDomHelper__s_convertNull_1__hS(l_searchValue)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_fieldsNode
    Return 0
    Return 0
End Function
Function SearchParams__m_getOrderNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_ORDER(), ToDomHelper__s_convertNull_1__hO(jm_getOrder_0(this)))
    Return 0
    Return 0
End Function
Function SearchParams__m_getSortByNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_SORTBY(), ToDomHelper__s_convertNull_1__hO(jm_getSortBy_0(this)))
    Return 0
    Return 0
End Function
Function SearchParams__m_getLengthNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, SearchData__sget_LENGTH(), ToDomHelper__s_convertNull_1__hO(jm_getLength_0(this)))
    Return 0
    Return 0
End Function
; jstr jls_0fbd1776e1ad22c5 "]"
; jstr jls_815417267f76f6f4 "["
; jstr jls_8d5162ca104fa7e7 "[0]"

