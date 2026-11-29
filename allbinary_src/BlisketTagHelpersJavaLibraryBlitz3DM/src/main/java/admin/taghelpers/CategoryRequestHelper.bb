; jpackage admin.taghelpers
; jclass CategoryRequestHelper extends ModifyTable
; jfield CategoryRequestHelper logUtil pageContext hashMap request categoryLoaderInterface categoryInterface childCategoryInterface transformInfoInterface
Global CategoryRequestHelper__sinit% = 0
Global CategoryRequestHelper__sv_categoryRequest% = 0
Function CategoryRequestHelper__sget_categoryRequest%()
    CategoryRequestHelper__clinit()
    Return CategoryRequestHelper__sv_categoryRequest
    Return 0
End Function
Function CategoryRequestHelper__sset_categoryRequest%(v%)
    CategoryRequestHelper__clinit()
    CategoryRequestHelper__sv_categoryRequest = v
    Return v
    Return 0
End Function
Function CategoryRequestHelper__clinit%()
    If (CategoryRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    CategoryRequestHelper__sinit = 1
    ModifyTable__clinit()
    CategoryRequestHelper__sv_categoryRequest = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_524a507821789980)), jgetf_REQUEST(CategoryData__s_getInstance_0())), jr_str(jls_cedf8da05466bb54)))
    Return 0
    Return 0
End Function
Function CategoryRequestHelper__initFields%(this%)
    CategoryRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%, jt_0%, l_e%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    ModifyTable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryRequestHelper__initFields(this)
    Repeat
        CategoryRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
        If (jexc <> 0) Then
            Exit
        EndIf
        CategoryRequestHelper__uset_pageContext(this, l_pageContext)
        CategoryRequestHelper__uset_hashMap(this, l_hashMap)
        jm_getXmlData_0(this)
        If (jexc <> 0) Then
            Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_2e7aaafdf06d08a9), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    CategoryRequestHelper__clinit()
    this = jnew(jcid_CategoryRequestHelper, jsize_CategoryRequestHelper)
    CategoryRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryRequestHelper__m_getXmlData_0%(this%)
    Local l_map%, l_categoryData%, l_keys%, l_keyArray%, l_size%, l_xmlRequest%, l_index%, jt_0%
    Local l_document%, l_requestNode%, l_parentCategoryNode%, l_categoryNode%, l_childCategoryNode%
    Local jt_1%, l_e%
    Repeat
        l_map = jm_getParameterMap_0(CategoryRequestHelper__uget_request(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryData = CategoryData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keys = jm_keySet_0(l_map)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyArray = jm_toArray_0(l_keys)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keyArray)
        If (l_size > 0) Then
            l_xmlRequest = jr_aget(l_keyArray, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 1
            Repeat
                jt_0 = (l_index < l_size)
                If jt_0 Then
                    jt_0 = (jm_startsWith_1__hS(l_xmlRequest, CategoryRequestHelper__sget_categoryRequest()) = 0)
                EndIf
                If Not jt_0 Then Exit
                l_xmlRequest = jr_aget(l_keyArray, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_startsWith_1__hS(l_xmlRequest, CategoryRequestHelper__sget_categoryRequest()) <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_xmlRequest, this, jr_str(jls_6a25fe0f72f30206))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_document = DomDocumentHelper__s_create_1__hS(l_xmlRequest)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_requestNode = DomSearchHelper__s_getNode_2__hSU(jgetf_REQUEST(l_categoryData), jm_getChildNodes_0(l_document))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), XmlDocumentHelper__s_toString_1__hO(l_document), this, jr_str(jls_6a25fe0f72f30206))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_setCategoryLoader_1__hO(this, l_requestNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_parentCategoryNode = DomSearchHelper__s_getNode_2__hSU(jgetf_PARENT(l_categoryData), jm_getChildNodes_0(l_requestNode))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_categoryNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(l_categoryData), jm_getChildNodes_0(l_parentCategoryNode))
            If (jexc <> 0) Then
                Exit
            EndIf
            CategoryRequestHelper__uset_categoryInterface(this, jm_getRootInstanceFromNode_1__hO(StoreCategoryFactory__new_1(CategoryRequestHelper__uget_transformInfoInterface(this)), l_categoryNode))
            If (jexc <> 0) Then
                Exit
            EndIf
            CategoryRequestHelper__uset_categoryInterface(this, jm_get_1__hO(CategoryRequestHelper__uget_categoryLoaderInterface(this), CategoryRequestHelper__uget_categoryInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_log_0(CategoryRequestHelper__uget_categoryInterface(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), jr_str(jls_a3690250ea52dacb), this, jr_str(jls_6a25fe0f72f30206))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_childCategoryNode = DomSearchHelper__s_getNodeNoThrow_2__hSU(jgetf_NAME(l_categoryData), jm_getChildNodes_0(l_requestNode))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_childCategoryNode <> 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), jr_str(jls_eb0be3d98a79b286), this, jr_str(jls_6a25fe0f72f30206))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                CategoryRequestHelper__uset_childCategoryInterface(this, jm_getInstance_1__hO(StoreCategoryFactory__new_1(CategoryRequestHelper__uget_transformInfoInterface(this)), l_childCategoryNode))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_log_0(CategoryRequestHelper__uget_childCategoryInterface(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), jr_str(jls_6adc825a8fa12c8f), this, jr_str(jls_6a25fe0f72f30206))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                CategoryRequestHelper__uset_childCategoryInterface(this, CategoryRequestHelper__uget_categoryInterface(this))
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_6a25fe0f72f30206), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryRequestHelper__m_setCategoryLoader_1__pO%(this%, p_requestNode%)
    Local l_requestNode%, l_storeNameNode%, l_storeName%, l_storeFrontInterface%, l_storeCategoryFactory%
    l_requestNode = p_requestNode
    l_storeNameNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(StoreFrontData__s_getInstance_0()), jm_getChildNodes_0(l_requestNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_storeNameNode <> 0) Then
        l_storeName = DomNodeHelper__s_getTextNodeValue_1__hO(l_storeNameNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_storeName <> 0) Then
            l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(l_storeName)
            If (jexc <> 0) Then
                Return 0
            EndIf
            CategoryRequestHelper__uset_transformInfoInterface(this, TransformInfoBasic__new_3(l_storeFrontInterface, CategoryRequestHelper__uget_hashMap(this), CategoryRequestHelper__uget_pageContext(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (CategoryRequestHelper__uget_transformInfoInterface(this) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_3bbd3c211b065a34)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            l_storeCategoryFactory = StoreCategoryFactory__new_1(CategoryRequestHelper__uget_transformInfoInterface(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            CategoryRequestHelper__uset_categoryLoaderInterface(this, CategoryLoaderFactory__s_getInstance_1__hO(l_storeCategoryFactory))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jthrow(Exception__new_1(jr_concat(jr_str(jls_ce05a35ea33dd021), l_storeName)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CategoryRequestHelper__m_insert_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_c807282f9c3878ac)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), jr_str(jls_fcceb62dedfd3ece), this, jr_str(jls_ea737e664d79da12))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_insert_2__hOO(CategoryRequestHelper__uget_categoryLoaderInterface(this), CategoryRequestHelper__uget_categoryInterface(this), CategoryRequestHelper__uget_childCategoryInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_ea737e664d79da12))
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
        l_error = jr_str(jls_71fcc082275808bc)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_ea737e664d79da12), l_e)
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
Function CategoryRequestHelper__m_delete_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%, jt_1%, l_e2%
    Repeat
        l_success = jr_concat(jr_concat(jr_concat(jr_str(jls_396ebe0d7e0b95f1), jgetf_NAME(CategoryData__s_getInstance_0())), jr_str(jls_43ec3e5dee6e706a)), jr_strOf(jm_getPath_0(CategoryRequestHelper__uget_childCategoryInterface(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), jr_str(jls_ffbb410a55bb31f8), this, jr_str(jls_8afcdafdfdcc2862))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_delete_2__hOO(CategoryRequestHelper__uget_categoryLoaderInterface(this), CategoryRequestHelper__uget_categoryInterface(this), CategoryRequestHelper__uget_childCategoryInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_8afcdafdfdcc2862))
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
        Repeat
            l_error = jr_concat(jr_str(jls_d48fd792fd5de214), jr_strOf(jm_getPath_0(CategoryRequestHelper__uget_childCategoryInterface(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_error
            Exit
        Forever
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e2 = jexc
            jexc = 0
            l_error = jr_str(jls_246a93afabda5b73)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_8afcdafdfdcc2862), l_e2)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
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
Function CategoryRequestHelper__m_viewCategory_0%(this%)
    Local l_document%, l_xmlString%, jt_0%, l_e%, l_error%
    Repeat
        l_document = jm_toXmlDoc_0(CategoryComponent__new_1(CategoryRequestHelper__uget_childCategoryInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_xmlString = XmlDocumentHelper__s_toString_1__hO(l_document)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_xmlString, this, jr_str(jls_be66521c62c444ad))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_xmlString
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_365a34f7b7c14887)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_be66521c62c444ad), l_e)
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
Function CategoryRequestHelper__m_viewCategories_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_b2dd77528585723a))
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
        l_error = jr_str(jls_5c0b3cc084e3f25c)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_b2dd77528585723a), l_e)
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
Function CategoryRequestHelper__m_update_0%(this%)
    Local l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_success = jr_str(jls_2cf7a869394e6903)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CategoryRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_f469e410ff8a1f94))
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
        l_error = jr_str(jls_a83131017ce0eea3)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(CategoryRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(CategoryRequestHelper__uget_commonStrings(this)), this, jr_str(jls_f469e410ff8a1f94), l_e)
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
; jstr jls_246a93afabda5b73 "Failed to remove category and show the path of the failed category"
; jstr jls_2cf7a869394e6903 "New Item Successfully added"
; jstr jls_2e7aaafdf06d08a9 "CategoryRequestHelper()"
; jstr jls_365a34f7b7c14887 "Failed to get Category"
; jstr jls_396ebe0d7e0b95f1 "Successfully Removed "
; jstr jls_3bbd3c211b065a34 "TransformInfo null"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_524a507821789980 "<"
; jstr jls_5c0b3cc084e3f25c "Failed to view Categories table"
; jstr jls_6a25fe0f72f30206 "getXmlData()"
; jstr jls_6adc825a8fa12c8f "Loaded Child Category"
; jstr jls_71fcc082275808bc "Failed to add item to Category"
; jstr jls_8afcdafdfdcc2862 "delete()"
; jstr jls_a3690250ea52dacb "Loaded Parent Category"
; jstr jls_a83131017ce0eea3 "Failed to add Item"
; jstr jls_b2dd77528585723a "viewCategories()"
; jstr jls_be66521c62c444ad "viewCategory()"
; jstr jls_c807282f9c3878ac "Successfully Added the following to the Category table"
; jstr jls_ce05a35ea33dd021 "Store Name Error: "
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_d48fd792fd5de214 "Failed to remove category: "
; jstr jls_ea737e664d79da12 "insert()"
; jstr jls_eb0be3d98a79b286 "Loading Child Category"
; jstr jls_f469e410ff8a1f94 "update()"
; jstr jls_fcceb62dedfd3ece "inserting"
; jstr jls_ffbb410a55bb31f8 "Deleting"

