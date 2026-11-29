; jpackage views.admin.inventory
; jclass InventoryItemView extends HttpStoreComponentView implements RequestMapInterface
; jfield InventoryItemView logUtil basicItemData request imageFileName mediaData itemInterface downloadableItemVector requestHashMap
Global InventoryItemView__sinit% = 0
Global InventoryItemView__sv_TYPE_ID% = 0
Function InventoryItemView__sget_TYPE_ID%()
    InventoryItemView__clinit()
    Return InventoryItemView__sv_TYPE_ID
    Return 0
End Function
Function InventoryItemView__sset_TYPE_ID%(v%)
    InventoryItemView__clinit()
    InventoryItemView__sv_TYPE_ID = v
    Return v
    Return 0
End Function
Function InventoryItemView__clinit%()
    If (InventoryItemView__sinit <> 0) Then
        Return 0
    EndIf
    InventoryItemView__sinit = 1
    HttpStoreComponentView__clinit()
    InventoryItemView__sv_TYPE_ID = 10
    Return 0
    Return 0
End Function
Function InventoryItemView__initFields%(this%)
    InventoryItemView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryItemView__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryItemView__initFields(this)
    InventoryItemView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__new_1%(p_transformInfoInterface%)
    Local this%
    InventoryItemView__clinit()
    this = jnew(jcid_InventoryItemView, jsize_InventoryItemView)
    InventoryItemView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryItemView__init_2%(this%, p_transformInfoInterface%, p_empty%)
    Local l_transformInfoInterface%, l_empty%
    l_transformInfoInterface = p_transformInfoInterface
    l_empty = p_empty
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryItemView__initFields(this)
    InventoryItemView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__new_2%(p_transformInfoInterface%, p_empty%)
    Local this%
    InventoryItemView__clinit()
    this = jnew(jcid_InventoryItemView, jsize_InventoryItemView)
    InventoryItemView__init_2(this, p_transformInfoInterface, p_empty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryItemView__m_getTypeId_0%(this%)
    Return InventoryItemView__sget_TYPE_ID()
    Return 0
    Return 0
End Function
Function InventoryItemView__m_getFormData_0%(this%)
    Local l_imageFileItemObject%, l_fileItem%, jt_0%, l_pathData%, l_pathUtil%, l_stringBuffer%
    jm_setRequestHashMap_1__hU(this, jm_toHashMap_0(MultipartRequestParams__new_1(InventoryItemView__uget_request(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageFileItemObject = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(InventoryItemView__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_imageFileItemObject) <> 0) Then
        l_fileItem = l_imageFileItemObject
        jt_0 = (l_fileItem <> 0)
        If jt_0 Then
            jt_0 = (jm_getSize_0(l_fileItem) > 1)
        EndIf
        If jt_0 Then
            InventoryItemView__uset_imageFileName(this, jm_generateFileName_1__hS(HttpRequestUtil__s_getInstance_0(), jm_getName_0(l_fileItem)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_pathData = AbPathData__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_pathUtil = PathUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            InventoryItemView__uset_mediaData(this, MediaData__s_get_1__hS(jm_getExtension_1__hS(l_pathData, InventoryItemView__uget_imageFileName(this))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            InventoryItemView__uset_imageFileName(this, jm_getWithoutExtension_1__hS(l_pathUtil, InventoryItemView__uget_imageFileName(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_5826e5ad9f4bba3e))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, InventoryItemView__uget_imageFileName(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_78c05e2fe999ad1a))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jm_getName_0(InventoryItemView__uget_mediaData(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(InventoryItemView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f6057c061fcaea74))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    InventoryItemView__uset_itemInterface(this, BasicItem__new_1(jm_getRequestHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__m_addDomNodeInterfaces_0%(this%)
    Local l_vector%, l_downloadableItem%, l_size%, l_index%, jfirst_N76517%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_downloadableItem = 0
    l_size = jm_size_0(InventoryItemView__uget_downloadableItemVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N76517 = 1
    Repeat
        If (Not jfirst_N76517) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76517 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_downloadableItem = jm_get_1__hI(InventoryItemView__uget_downloadableItemVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_vector, DownloadableItemView__new_1(l_downloadableItem))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addDomNodeInterface_1__hO(this, BasicItemView__new_2(InventoryItemView__uget_itemInterface(this), l_vector))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__m_getItemInterface_0%(this%)
    Return InventoryItemView__uget_itemInterface(this)
    Return 0
    Return 0
End Function
Function InventoryItemView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(InventoryItemView__uget_logUtil(this), jgetf_EXCEPTION(InventoryItemView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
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
Function InventoryItemView__m_processImageFiles_0%(this%)
    Local l_set%, l_fieldNameArray%, l_size%, l_index%, jfirst_N77216%, l_fieldName%, l_storeFrontInterface%
    Local l_inventoryUploadMediaUtil%, l_fileItem%
    l_set = jm_keySet_0(jm_getRequestHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fieldNameArray = jm_toArray_0(l_set)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_fieldNameArray)
    l_index = 0
    jfirst_N77216 = 1
    Repeat
        If (Not jfirst_N77216) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77216 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_fieldName = jr_aget(l_fieldNameArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_fieldName, jgetf_IMAGE(InventoryItemView__uget_basicItemData(this))) = 0) Then
            l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getWeblisketSession_0(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_inventoryUploadMediaUtil = InventoryUploadMediaUtil__new_2(l_storeFrontInterface, InventoryItemView__uget_itemInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_fileItem = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(InventoryItemView__uget_basicItemData(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            InventoryItemView__uset_itemInterface(this, jm_saveFiles_3__hUSO(l_inventoryUploadMediaUtil, jm_get_0(l_fileItem), InventoryItemView__uget_imageFileName(this), InventoryItemView__uget_mediaData(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemView__m_setRequestHashMap_1__pO%(this%, p_requestHashMap%)
    Local l_requestHashMap%
    l_requestHashMap = p_requestHashMap
    InventoryItemView__uset_requestHashMap(this, l_requestHashMap)
    Return 0
    Return 0
End Function
Function InventoryItemView__m_getRequestHashMap_0%(this%)
    Return InventoryItemView__uget_requestHashMap(this)
    Return 0
    Return 0
End Function
; jstr jls_5826e5ad9f4bba3e "Uploaded File Data: "
; jstr jls_78c05e2fe999ad1a " Extension: "
; jstr jls_e7d89f033c027be4 "view()"
; jstr jls_f6057c061fcaea74 "getFormData()"

