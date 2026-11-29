; jpackage views.admin.inventory.download
; jclass AddFileValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
; jfield AddFileValidationView logUtil basicItemData
Global AddFileValidationView__sinit% = 0
Global AddFileValidationView__sv_ADDPRODUCT% = 0
Function AddFileValidationView__sget_ADDPRODUCT%()
    AddFileValidationView__clinit()
    Return AddFileValidationView__sv_ADDPRODUCT
    Return 0
End Function
Function AddFileValidationView__sset_ADDPRODUCT%(v%)
    AddFileValidationView__clinit()
    AddFileValidationView__sv_ADDPRODUCT = v
    Return v
    Return 0
End Function
Global AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE% = 0
Function AddFileValidationView__sget_ADDANOTHERDOWNLOADABLE%()
    AddFileValidationView__clinit()
    Return AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE
    Return 0
End Function
Function AddFileValidationView__sset_ADDANOTHERDOWNLOADABLE%(v%)
    AddFileValidationView__clinit()
    AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE = v
    Return v
    Return 0
End Function
Function AddFileValidationView__clinit%()
    If (AddFileValidationView__sinit <> 0) Then
        Return 0
    EndIf
    AddFileValidationView__sinit = 1
    DownloadableInventoryItemView__clinit()
    AddFileValidationView__sv_ADDPRODUCT = jr_str(jls_a20ddccbb6f808ec)
    AddFileValidationView__sv_ADDANOTHERDOWNLOADABLE = jr_str(jls_beda345b2176d7ac)
    Return 0
    Return 0
End Function
Function AddFileValidationView__initFields%(this%)
    AddFileValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddFileValidationView__uset_basicItemData(this, BasicItemData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddFileValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    DownloadableInventoryItemView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddFileValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function AddFileValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    AddFileValidationView__clinit()
    this = jnew(jcid_AddFileValidationView, jsize_AddFileValidationView)
    AddFileValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AddFileValidationView__m_isValid_0%(this%)
    Local l_command%, jt_0%, jt_1%, l_inventoryEntity%, jt_2%, l_e%, l_storeFrontInterface%
    Local l_fullCategory%, l_categoryFile%, l_downloadableFileObject%, l_fileItem%, l_fileName%
    Local l_size%, l_licenseFileObject%, l_extraFilesObject%, l_hashMap%, l_licenseObject%, l_fileObject%
    Local l_downloadableItemValidation%, jt_3%
    Repeat
        l_command = jm_get_1__hS(jm_getRequestHashMap_0(this), GLOBALS2__sget_ADMINCOMMAND())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_command) <> 0)
        If Not jt_1 Then
            jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__sget_ADDPRODUCT()) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__uget_ADDANOTHERDOWNLOADABLE(this)) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_fcb3ccf59f998944), l_command), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        Repeat
            l_inventoryEntity = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            AddFileValidationView__uset_itemInterface(this, jm_getItem_1__hU(l_inventoryEntity, AddFileValidationView__uget_id(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            Exit
        Forever
        jt_2 = (jexc <> 0)
        If jt_2 Then
            jt_2 = (jr_catch(jcid_MoneyException))
        EndIf
        If jt_2 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AddFileValidationView__uget_logUtil(this), jr_str(jls_09c3067919d25a16), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AddFileValidationView__uget_itemInterface(this) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_str(jls_e75a8faf04e66b12), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (jm_isValid_0(BasicItemValidation__new_1(AddFileValidationView__uget_itemInterface(this))) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_str(jls_26fe774d6a302786), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fullCategory = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), URLGLOBALS__s_getWebappPath_0()), jm_getCurrentHostNamePath_0(l_storeFrontInterface)), jm_getCategory_0(AddFileValidationView__uget_itemInterface(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryFile = AbFile__s_createAbFile_1__hS(l_fullCategory)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_categoryFile) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_690f02b8b276ab59), l_fullCategory), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_downloadableFileObject = jm_get_1__hU(jm_getRequestHashMap_0(this), DownloadItemData__sget_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_downloadableFileObject) <> 0) Then
            l_fileItem = l_downloadableFileObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            HttpFileUploadUtil__s_log_1__hO(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_2__hSL(this, l_fileName, l_size) = 0) Then
                Return 0
            Else
                jm_processFile_1__hO(this, l_fileItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(jm_getRequestHashMap_0(this), DownloadItemData__sget_SIZE(), jr_strOfLong(l_size))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_remove_1__hU(jm_getRequestHashMap_0(this), DownloadItemData__sget_FILE())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_licenseFileObject = jm_get_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_LICENSE_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_licenseFileObject) <> 0) Then
            l_fileItem = l_licenseFileObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            HttpFileUploadUtil__s_log_1__hO(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_2__hSL(this, l_fileName, l_size) = 0) Then
            Else
                jm_processFile_1__hO(this, l_fileItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_remove_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_LICENSE_FILE())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_extraFilesObject = jm_get_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_EXTRA_FILES())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_extraFilesObject) <> 0) Then
            l_fileItem = l_extraFilesObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            HttpFileUploadUtil__s_log_1__hO(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_2__hSL(this, l_fileName, l_size) = 0) Then
            Else
                jm_processFile_1__hO(this, l_fileItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_unzip_1__hO(this, l_fileItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_remove_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_EXTRA_FILES())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_hashMap = jm_getRequestHashMap_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_hashMap, jgetf_ID(AddFileValidationView__uget_basicItemData(this)), jm_getId_0(AddFileValidationView__uget_itemInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_licenseObject = jm_get_1__hS(l_hashMap, DownloadItemData__sget_LICENSE_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_licenseObject <> 0) Then
            jm_put_2__hSS(l_hashMap, DownloadItemData__sget_LICENSE_FILE(), jm_getName_0((l_licenseObject)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_put_2__hSS(l_hashMap, DownloadItemData__sget_LICENSE_FILE(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_fileObject = jm_get_1__hU(l_hashMap, DownloadItemData__sget_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_fileObject <> 0) Then
            jm_put_2__hUS(l_hashMap, DownloadItemData__sget_FILE(), jm_getName_0((l_fileObject)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_put_2__hUS(l_hashMap, DownloadItemData__sget_FILE(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AddFileValidationView__uset_downloadableItem(this, DownloadableItem__new_1(l_hashMap))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_downloadableItemValidation = DownloadableItemValidation__new_1(AddFileValidationView__uget_downloadableItem(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(l_downloadableItemValidation) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_str(jls_511355cb0973799f), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        Return 1
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AddFileValidationView__uget_logUtil(this), jr_str(jls_2d61525bb9bf971e), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)), l_e)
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
Function AddFileValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, l_command%, jt_0%, jt_1%, l_ITEM_NOT_FOUND%, l_basicItemValidation%
    Local l_storeFrontInterface%, l_fullCategory%, l_categoryFile%, l_downloadableFileObject%
    Local l_fileItem%, l_fileName%, l_size%, l_licenseFileObject%, l_extraFilesObject%, l_downloadableItemValidation%
    Local l_log%, jt_2%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_command = jm_get_1__hS(jm_getRequestHashMap_0(this), GLOBALS2__sget_ADMINCOMMAND())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_command) <> 0)
        If Not jt_1 Then
            jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__sget_ADDPRODUCT()) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__uget_ADDANOTHERDOWNLOADABLE(this)) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        EndIf
        If (AddFileValidationView__uget_itemInterface(this) = 0) Then
            l_ITEM_NOT_FOUND = jr_str(jls_e75a8faf04e66b12)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), l_ITEM_NOT_FOUND, this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_ITEM_NOT_FOUND
        EndIf
        l_basicItemValidation = BasicItemValidation__new_1(AddFileValidationView__uget_itemInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(l_basicItemValidation) = 0) Then
            jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(l_basicItemValidation))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fullCategory = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), URLGLOBALS__s_getWebappPath_0()), jm_getCurrentHostNamePath_0(l_storeFrontInterface)), jm_getCategory_0(AddFileValidationView__uget_itemInterface(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_cd10ba27bfc09aca), l_fullCategory), this, jr_str(jls_214e90bdefb51a26))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_categoryFile = AbFile__s_createAbFile_1__hS(l_fullCategory)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_categoryFile) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2a4728808c2af1f7))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_getCategory_0(AddFileValidationView__uget_itemInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1becf7fb326def05))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_downloadableFileObject = jm_get_1__hU(jm_getRequestHashMap_0(this), DownloadItemData__sget_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_downloadableFileObject) <> 0) Then
            l_fileItem = l_downloadableFileObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_validationInfo_3__hOSL(this, l_stringBuffer, l_fileName, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_cc32a6916355b53a))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_licenseFileObject = jm_get_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_LICENSE_FILE())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_licenseFileObject) <> 0) Then
            l_fileItem = l_licenseFileObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_validationInfo_3__hOSL(this, l_stringBuffer, l_fileName, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
        l_extraFilesObject = jm_get_1__hS(jm_getRequestHashMap_0(this), DownloadItemData__sget_EXTRA_FILES())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_extraFilesObject) <> 0) Then
            l_fileItem = l_extraFilesObject
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_validationInfo_3__hOSL(this, l_stringBuffer, l_fileName, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
        EndIf
        If (AddFileValidationView__uget_downloadableItem(this) <> 0) Then
            l_downloadableItemValidation = DownloadableItemValidation__new_1(AddFileValidationView__uget_downloadableItem(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_0(l_downloadableItemValidation) = 0) Then
                l_log = jm_validationInfo_0(l_downloadableItemValidation)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), l_log, this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_append_1__hS(l_stringBuffer, l_log)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AddFileValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_159b8b9cf207cd12)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_isValid_2__pSL%(this%, p_fileName%, p_size%)
    Local l_fileName%, l_size%, l_fileData%, l_stringBuffer%
    l_fileName = p_fileName
    l_size = p_size
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > jgetf_MINDOWNLOADABLEFILESIZE(l_fileData)) Then
        If (l_size < jgetf_MAXDOWNLOADABLEFILESIZE(l_fileData)) Then
            If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_fileName, jgetf_MINLEN(l_fileData), jgetf_MAXLEN(l_fileData)) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_8b010b407fc94910))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_append_1__hS(l_stringBuffer, l_fileName)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
                Return 0
            Else
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_b8bea6f1a4cd7bb9))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendlong_1__hL(l_stringBuffer, l_size)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_cedf8da05466bb54))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MAXDOWNLOADABLEFILESIZE(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f5ab80a56d44dbf9))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, l_size)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_cedf8da05466bb54))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jgetf_MINDOWNLOADABLEFILESIZE(l_fileData))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_validationInfo_3__pOSL%(this%, p_stringBuffer%, p_fileName%, p_size%)
    Local l_stringBuffer%, l_fileName%, l_size%, l_fileData%
    l_stringBuffer = p_stringBuffer
    l_fileName = p_fileName
    l_size = p_size
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > jgetf_MINDOWNLOADABLEFILESIZE(l_fileData)) Then
        If (l_size < jgetf_MAXDOWNLOADABLEFILESIZE(l_fileData)) Then
            If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_fileName, jgetf_MINLEN(l_fileData), jgetf_MAXLEN(l_fileData)) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_7f572058b60f4dba))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MINLEN(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_1f6b5d8307bea2c7))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MAXLEN(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_3901b788aa41cc82))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, l_fileName)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f317a6949df1419a))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jgetf_MINDOWNLOADABLEFILESIZE(l_fileData))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_233497d9636cc7db))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendint_1__hI(l_stringBuffer, jgetf_MAXDOWNLOADABLEFILESIZE(l_fileData))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_getTransformInfoInterface_0%(this%)
    Return DownloadableInventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_09c3067919d25a16 "Existing Item With MoneyException"
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_1becf7fb326def05 " does not exist."
; jstr jls_1f6b5d8307bea2c7 " and less than "
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_233497d9636cc7db "< >"
; jstr jls_26fe774d6a302786 "BasicItem is not valid"
; jstr jls_2a4728808c2af1f7 "Category "
; jstr jls_2d61525bb9bf971e "Exception in validation"
; jstr jls_3901b788aa41cc82 " characters in length: "
; jstr jls_511355cb0973799f "DownloadableItem is not valid"
; jstr jls_690f02b8b276ab59 "Category Does Not Exist: "
; jstr jls_7f572058b60f4dba "File Name must be more than "
; jstr jls_8b010b407fc94910 "File name is not valid: "
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a20ddccbb6f808ec "Finish"
; jstr jls_b8bea6f1a4cd7bb9 "File Size To Large: "
; jstr jls_beda345b2176d7ac "Add Another"
; jstr jls_c5a0e9b5c299ec39 "<br/>"
; jstr jls_cc32a6916355b53a "Download File Missing"
; jstr jls_cd10ba27bfc09aca "Category: "
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_e75a8faf04e66b12 "Item Does Not Exist"
; jstr jls_f317a6949df1419a "File Is Not The Right Size. "
; jstr jls_f5ab80a56d44dbf9 "File Size To Small: "
; jstr jls_fcb3ccf59f998944 "Invalid AdminCommand="

