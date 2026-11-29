; jpackage views.admin.inventory.listings
; jclass ProductListing extends Object implements ProductListingInterface
; jfield ProductListing logUtil directory basicItemData storeFronts staticPages inventory searchRequest INVENTORY
Global ProductListing__sinit% = 0
Function ProductListing__clinit%()
    If (ProductListing__sinit <> 0) Then
        Return 0
    EndIf
    ProductListing__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ProductListing__initFields%(this%)
    ProductListing__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__uset_directory(this, Directory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__uset_INVENTORY(this, jr_str(jls_3eeecd4b86fc175d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductListing__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%
    l_searchRequest = p_searchRequest
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__initFields(this)
    ProductListing__uset_searchRequest(this, l_searchRequest)
    ProductListing__uset_storeFronts(this, StoreFrontsEntity__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__uset_staticPages(this, StaticPagesEntity__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProductListing__uset_inventory(this, InventoryEntity__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductListing__new_1%(p_searchRequest%)
    Local this%
    ProductListing__clinit()
    this = jnew(jcid_ProductListing, jsize_ProductListing)
    ProductListing__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProductListing__m_getHashSet_1__pO%(this%, p_storeFront%)
    Local l_storeFront%, l_inventoryColumnUtil%, l_keywords%, l_subStoreVector%, l_size%, l_index%
    Local jfirst_N79390%, l_subStore%, l_substoreKeywords%, l_uniqueTokens%, l_keywordHashSet%
    l_storeFront = p_storeFront
    l_inventoryColumnUtil = InventoryColumnUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keywords = jm_getColumnWhereLike_3__hOSS(l_inventoryColumnUtil, ProductListing__uget_inventory(this), jm_getCategoryPath_0(l_storeFront), jgetf_KEYWORDS(ProductListing__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_subStoreVector = jm_getSubStores_0(l_storeFront)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_subStoreVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79390 = 1
    Repeat
        If (Not jfirst_N79390) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79390 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_subStore = jm_get_1__hI(l_subStoreVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_substoreKeywords = jm_getColumnWhereLike_3__hOSU(l_inventoryColumnUtil, ProductListing__uget_inventory(this), jr_concat(jgetf_SEPARATOR(AbPathData__s_getInstance_0()), l_subStore), jgetf_CATEGORY(ProductListing__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hO(l_keywords, l_substoreKeywords)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_uniqueTokens = UniqueTokens__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keywordHashSet = jm_getWhithoutDashesAndSkipNumberOnlyTokens_1__hO(l_uniqueTokens, l_keywords)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_keywordHashSet
    Return 0
    Return 0
End Function
Function ProductListing__m_savePage_2__pSS%(this%, p_file%, p_data%)
    Local l_file%, l_data%, l_newFile%, l_idOutData%
    l_file = p_file
    l_data = p_data
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STATICPAGEGENERATIONLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(ProductListing__uget_logUtil(this), jr_concat(jr_str(jls_1f4c99264327a844), l_file), this, jr_str(jls_dad992fe7ad40a6e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_newFile = AbFile__s_createAbFile_1__hS(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_newFile) <> 0) Then
        jm_delete_0(l_newFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_createNewFile_0(l_newFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_exists_0(l_newFile) <> 0) Then
        l_idOutData = jm_getInstanceForAbFile_1__hO(DataOutputStreamFactory__s_getInstance_0(), l_newFile)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_writeBytes_1__hS(l_idOutData, l_data)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_flush_0(l_idOutData)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_close_1__hO(StreamUtil__s_getInstance_0(), l_idOutData)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STATICPAGEGENERATIONLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ProductListing__uget_logUtil(this), jr_concat(jr_str(jls_a9486468fd18ccbc), jr_strOfLong(jm_length_0(l_newFile))), this, jr_str(jls_dad992fe7ad40a6e))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_c1e5517c200ba759), l_file)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ProductListing__m_create_4__pSOOO%(this%, p_keywordData%, p_keywordFilenameHashMap%, p_vector%, p_staticPath%)
    Local l_keywordData%, l_keywordFilenameHashMap%, l_vector%, l_staticPath%, l_stringBuffer%
    Local l_hashMap%, l_pageName%, l_searchParams%, l_abeClientInformation%, l_inventorySearchUtil%
    Local l_productListingPages%, l_index%, jfirst_N81118%, l_indexStr%, l_file%
    l_keywordData = p_keywordData
    l_keywordFilenameHashMap = p_keywordFilenameHashMap
    l_vector = p_vector
    l_staticPath = p_staticPath
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = SpecialCharacterUtil__s_getHashMap_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_SPACE(CommonSeps__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pageName = jm_all_1__hS(Replace__new_1(l_hashMap), l_keywordData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_searchParams = jm_getParams_0(ProductListing__uget_searchRequest(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hSS(l_searchParams, jgetf_KEYWORDS(ProductListing__uget_basicItemData(this)), l_keywordData)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStartPage_1__hS(l_searchParams, jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setParams_1__hO(ProductListing__uget_searchRequest(this), l_searchParams)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFileBaseName_1__hS(ProductListing__uget_searchRequest(this), l_pageName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abeClientInformation = ServiceClientInformationInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inventorySearchUtil = InventorySearchUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_productListingPages = jm_search_3__hOOO(l_inventorySearchUtil, l_abeClientInformation, ProductListing__uget_searchRequest(this), l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N81118 = 1
    Repeat
        If (Not jfirst_N81118) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N81118 = 0
        If (Not (l_index < jr_alen(l_productListingPages))) Then
            Exit
        EndIf
        If (jr_aget(l_productListingPages, l_index) = 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STATICPAGEGENERATIONLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ProductListing__uget_logUtil(this), jr_concat(jr_str(jls_2bdf233378f4c91a), jr_strOfLong(l_index)), this, jr_str(jls_dad992fe7ad40a6e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_indexStr = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index > 0) Then
            l_indexStr = jm_toString_0(Integer__new_1(l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_put_2__hSS(l_keywordFilenameHashMap, l_keywordData, jr_concat(l_pageName, l_indexStr))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_staticPath))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_pageName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, l_indexStr)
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
        l_file = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_create_1__hO(ProductListing__uget_directory(this), l_staticPath) = 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_b76fded0ce9d0431), jr_strOf(l_staticPath))))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_savePage_2__hSS(this, l_file, jr_aget(l_productListingPages, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductListing__m_addStaticPageInfoToDatabase_2__pOO%(this%, p_storeFront%, p_keywordFilenameHashMap%)
    Local l_storeFront%, l_keywordFilenameHashMap%, l_keywordHashSet%, l_keywordArray%, l_size%
    Local l_index%, jfirst_N82201%, l_insertVector%, l_keywordData%, l_fileName%
    l_storeFront = p_storeFront
    l_keywordFilenameHashMap = p_keywordFilenameHashMap
    l_keywordHashSet = jm_keySet_0(l_keywordFilenameHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keywordArray = jm_toArray_0(l_keywordHashSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keywordArray)
    l_index = 0
    jfirst_N82201 = 1
    Repeat
        If (Not jfirst_N82201) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82201 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_insertVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keywordData = jr_aget(l_keywordArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fileName = jm_get_1__hS(l_keywordFilenameHashMap, l_keywordData)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_insertVector, jm_getName_0(l_storeFront))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_insertVector, l_keywordData)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_insertVector, l_fileName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_insert_1__hO(ProductListing__uget_staticPages(this), l_insertVector)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProductListing__m_generateAll_0%(this%)
    Local l_storeFront%, l_stringBuffer%, l_staticPath%, l_keywordHashSet%, l_keywordArray%
    Local l_size%, l_keywordFilenameHashMap%, l_inventorySearchUtil%, l_vector%, l_index%, jfirst_N83626%
    Local l_keywordData%, jt_0%, l_e%
    Repeat
        l_storeFront = jm_getStoreFront_0(ProductListing__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_storeFront))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getStaticPath_0(l_storeFront))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_staticPath = AbPath__new_2(jm_toString_0(l_stringBuffer), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_STATICPAGEGENERATIONLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(ProductListing__uget_logUtil(this), jr_concat(jr_str(jls_328d64bd8b26f9b1), jr_strOf(l_staticPath)), this, jr_str(jls_dad992fe7ad40a6e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_keywordHashSet = jm_getHashSet_1__hO(this, l_storeFront)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keywordArray = jm_toArray_0(l_keywordHashSet)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_keywordArray)
        l_keywordFilenameHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_size = 0) Then
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_653942a83ae241c4))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getName_0(l_storeFront))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_867f83be74a3a41a))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_toString_0(l_stringBuffer)
        EndIf
        l_inventorySearchUtil = InventorySearchUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_vector = jm_getBasicItemIdColumn_1__hO(l_inventorySearchUtil, ProductListing__uget_searchRequest(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N83626 = 1
        Repeat
            If (Not jfirst_N83626) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N83626 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_keywordData = jr_aget(l_keywordArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_length_0(l_keywordData) > 1) Then
                jm_create_4__hSOOO(this, l_keywordData, l_keywordFilenameHashMap, l_vector, l_staticPath)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addStaticPageInfoToDatabase_2__hOO(this, l_storeFront, l_keywordFilenameHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c5c189117bd6a890))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_storeFront))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_21714f55e8b3a7cb))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getPackageLocation_0(l_storeFront))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, ProductListing__uget_INVENTORY(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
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
Function ProductListing__m_generateAll_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_stringBuffer%, l_storeFrontVector%, l_size%, l_index%, jfirst_N84425%
    Local jt_0%, l_e%
    l_storeName = p_storeName
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_storeName <> 0) Then
            If (jm_compareTo_1__hS(l_storeName, GLOBALS2__sget_GENERATEALLSTORES()) <> 0) Then
                jm_setStoreFront_1__hU(ProductListing__uget_searchRequest(this), jm_getStoreFrontInterface_1__hS(ProductListing__uget_storeFronts(this), l_storeName))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1(l_stringBuffer, jr_strOf(jm_generateAll_0(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                l_storeFrontVector = jm_getStoreFrontNames_0(ProductListing__uget_storeFronts(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_size = jm_size_0(l_storeFrontVector)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = 0
                jfirst_N84425 = 1
                Repeat
                    If (Not jfirst_N84425) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N84425 = 0
                    If (Not (l_index < l_size)) Then
                        Exit
                    EndIf
                    l_storeName = jm_get_1__hI(l_storeFrontVector, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setStoreFront_1__hU(ProductListing__uget_searchRequest(this), jm_getStoreFrontInterface_1__hS(ProductListing__uget_storeFronts(this), l_storeName))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1(l_stringBuffer, jr_strOf(jm_generateAll_0(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            Return jr_str(jls_9cbe2e7b61caa990)
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_459314b26e83f530))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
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
; jstr jls_1f4c99264327a844 "Creating File: "
; jstr jls_21714f55e8b3a7cb " it used packages "
; jstr jls_2bdf233378f4c91a "Saving Listing: "
; jstr jls_328d64bd8b26f9b1 "Store Static Pages Path: "
; jstr jls_3eeecd4b86fc175d ".InventoryView"
; jstr jls_459314b26e83f530 "All Static Pages Generated<br/>"
; jstr jls_653942a83ae241c4 "Products For "
; jstr jls_867f83be74a3a41a " Store Not Found"
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_9cbe2e7b61caa990 "Generation Failed No Store Specified<br/>"
; jstr jls_a9486468fd18ccbc "Wrote Total Bytes: "
; jstr jls_b76fded0ce9d0431 "Could Not Create Directory: "
; jstr jls_c1e5517c200ba759 "Could Not Create: "
; jstr jls_c5c189117bd6a890 "Static Files Generated Successfully For "
; jstr jls_dad992fe7ad40a6e "generateAll()"

