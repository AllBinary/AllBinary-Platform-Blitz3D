; jpackage views.admin.inventory.download
; jclass DownloadableInventoryItemView extends HttpStoreComponentView implements RequestMapInterface
; jfield DownloadableInventoryItemView logUtil basicItemData request id itemInterface downloadableItem requestHashMap
Global DownloadableInventoryItemView__sinit% = 0
Global DownloadableInventoryItemView__sv_TYPE_ID% = 0
Function DownloadableInventoryItemView__sget_TYPE_ID%()
    DownloadableInventoryItemView__clinit()
    Return DownloadableInventoryItemView__sv_TYPE_ID
    Return 0
End Function
Function DownloadableInventoryItemView__sset_TYPE_ID%(v%)
    DownloadableInventoryItemView__clinit()
    DownloadableInventoryItemView__sv_TYPE_ID = v
    Return v
    Return 0
End Function
Function DownloadableInventoryItemView__clinit%()
    If (DownloadableInventoryItemView__sinit <> 0) Then
        Return 0
    EndIf
    DownloadableInventoryItemView__sinit = 1
    HttpStoreComponentView__clinit()
    DownloadableInventoryItemView__sv_TYPE_ID = 11
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__initFields%(this%)
    DownloadableInventoryItemView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableInventoryItemView__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableInventoryItemView__initFields(this)
    DownloadableInventoryItemView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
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
Function DownloadableInventoryItemView__new_1%(p_transformInfoInterface%)
    Local this%
    DownloadableInventoryItemView__clinit()
    this = jnew(jcid_DownloadableInventoryItemView, jsize_DownloadableInventoryItemView)
    DownloadableInventoryItemView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableInventoryItemView__init_2%(this%, p_transformInfoInterface%, p_empty%)
    Local l_transformInfoInterface%, l_empty%
    l_transformInfoInterface = p_transformInfoInterface
    l_empty = p_empty
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableInventoryItemView__initFields(this)
    DownloadableInventoryItemView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__new_2%(p_transformInfoInterface%, p_empty%)
    Local this%
    DownloadableInventoryItemView__clinit()
    this = jnew(jcid_DownloadableInventoryItemView, jsize_DownloadableInventoryItemView)
    DownloadableInventoryItemView__init_2(this, p_transformInfoInterface, p_empty)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadableInventoryItemView__m_getTypeId_0%(this%)
    Return DownloadableInventoryItemView__sget_TYPE_ID()
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_getFormData_0%(this%)
    jm_setRequestHashMap_1__hU(this, jm_toHashMap_0(MultipartRequestParams__new_1(DownloadableInventoryItemView__uget_request(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadableInventoryItemView__uset_id(this, jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_ID(DownloadableInventoryItemView__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_addDomNodeInterfaces_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DownloadableInventoryItemView__uget_downloadableItem(this) <> 0) Then
        jm_add_1__hO(l_vector, DownloadableItemView__new_1(DownloadableInventoryItemView__uget_downloadableItem(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_addDomNodeInterface_1__hO(this, BasicItemView__new_2(DownloadableInventoryItemView__uget_itemInterface(this), l_vector))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_view_0%(this%)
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
            jm_put_4__hSOSU(DownloadableInventoryItemView__uget_logUtil(this), jgetf_EXCEPTION(DownloadableInventoryItemView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
Function DownloadableInventoryItemView__m_processFile_1__pO%(this%, p_fileItem%)
    Local l_fileItem%, l_fileName%, l_fullPath%, l_itemResourceFile%, l_stringBuffer%, l_file%
    Local l_byteArray%
    l_fileItem = p_fileItem
    l_fileName = jm_getName_0(l_fileItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullPath = jm_getItemFilePath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_itemResourceFile = AbFile__s_createAbFile_1__hS(l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_mkdir_0(l_itemResourceFile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DownloadableInventoryItemView__uget_logUtil(this), jr_concat(jr_str(jls_c58ae5ae3e426ac6), l_fileName), this, jr_str(jls_133f669ed107b573))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DownloadableInventoryItemView__uget_logUtil(this), jm_getPath_0(l_file), this, jr_str(jls_e0ccaa081f8641b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createNewFile_0(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_byteArray = jm_get_0(l_fileItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_write_2__hOO(FileUtil__s_getInstance_0(), ByteArrayInputStream__new_1(l_byteArray), l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_unzip_1__pO%(this%, p_fileItem%)
    Local l_fileItem%, l_fileName%, l_fullPath%, l_stringBuffer%, l_file%
    l_fileItem = p_fileItem
    l_fileName = jm_getName_0(l_fileItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullPath = jm_getItemFilePath_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DownloadableInventoryItemView__uget_logUtil(this), jr_concat(jr_str(jls_c58ae5ae3e426ac6), l_fileName), this, jr_str(jls_1ba20c8e46c1526f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = AbFile__s_createAbFile_1__hS(jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DownloadableInventoryItemView__uget_logUtil(this), jm_getPath_0(l_file), this, jr_str(jls_1ba20c8e46c1526f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_unzip_3__hSOS(ZipFileUtil__s_getInstance_0(), l_fullPath, l_file, l_fileName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_getItemFilePath_0%(this%)
    Local l_storeFrontInterface%, l_filePathData%, l_stringBuffer%
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_filePathData = FilePathData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCurrentHostNamePath_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCategory_0(DownloadableInventoryItemView__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendchar_1__hC(l_stringBuffer, jgetf_SEPARATORCHAR(l_filePathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getId_0(DownloadableInventoryItemView__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendchar_1__hC(l_stringBuffer, jgetf_SEPARATORCHAR(l_filePathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getId_0(DownloadableInventoryItemView__uget_downloadableItem(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendchar_1__hC(l_stringBuffer, jgetf_SEPARATORCHAR(l_filePathData))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_setRequestHashMap_1__pO%(this%, p_requestHashMap%)
    Local l_requestHashMap%
    l_requestHashMap = p_requestHashMap
    DownloadableInventoryItemView__uset_requestHashMap(this, l_requestHashMap)
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_getRequestHashMap_0%(this%)
    Return DownloadableInventoryItemView__uget_requestHashMap(this)
    Return 0
    Return 0
End Function
Function DownloadableInventoryItemView__m_getDownloadableItem_0%(this%)
    Return DownloadableInventoryItemView__uget_downloadableItem(this)
    Return 0
    Return 0
End Function
; jstr jls_133f669ed107b573 "processFile()"
; jstr jls_1ba20c8e46c1526f "unzip()"
; jstr jls_c58ae5ae3e426ac6 "FileName: "
; jstr jls_e0ccaa081f8641b2 "processFiles()"
; jstr jls_e7d89f033c027be4 "view()"

