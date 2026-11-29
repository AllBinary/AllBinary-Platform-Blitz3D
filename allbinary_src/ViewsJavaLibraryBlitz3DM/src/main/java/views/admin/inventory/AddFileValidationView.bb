; jpackage views.admin.inventory
; jclass AddFileValidationView extends InventoryItemView implements ValidationComponentInterface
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
Global AddFileValidationView__sv_NEXTSTEP% = 0
Function AddFileValidationView__sget_NEXTSTEP%()
    AddFileValidationView__clinit()
    Return AddFileValidationView__sv_NEXTSTEP
    Return 0
End Function
Function AddFileValidationView__sset_NEXTSTEP%(v%)
    AddFileValidationView__clinit()
    AddFileValidationView__sv_NEXTSTEP = v
    Return v
    Return 0
End Function
Function AddFileValidationView__clinit%()
    If (AddFileValidationView__sinit <> 0) Then
        Return 0
    EndIf
    AddFileValidationView__sinit = 1
    InventoryItemView__clinit()
    AddFileValidationView__sv_ADDPRODUCT = jr_str(jls_f06cdf0d376cf800)
    AddFileValidationView__sv_NEXTSTEP = jr_concat(jgetf_NEXT(CommonLabels__s_getInstance_0()), jr_str(jls_5a62ba624c47a880))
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
    InventoryItemView__init_1(this, l_transformInfoInterface)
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
    Local l_command%, jt_0%, jt_1%, l_stringBuffer%, l_basicItemValidation%, l_storeFrontInterface%
    Local l_fullCategory%, l_categoryFile%, l_imageFileItemObject%, l_fileItem%, l_fileName%
    Local l_size%, jt_2%, l_e%
    Repeat
        l_command = jm_get_1__hS(jm_getRequestHashMap_0(this), GLOBALS2__sget_ADMINCOMMAND())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_command) <> 0)
        If Not jt_1 Then
            jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__sget_ADDPRODUCT()) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__uget_NEXTSTEP(this)) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_db0f9ece84a6c6be))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_command)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_072e8d942ce06623))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, AddFileValidationView__sget_ADDPRODUCT())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_8e0c4e984dbb4b30))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, AddFileValidationView__sget_NEXTSTEP())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_basicItemValidation = BasicItemValidation__new_1(AddFileValidationView__uget_itemInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(l_basicItemValidation) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hUOS(AddFileValidationView__uget_logUtil(this), jm_validationInfo_0(l_basicItemValidation), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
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
        jm_setCategory_1__hS(AddFileValidationView__uget_itemInterface(this), jr_concat(jm_getCategoryPath_0(l_storeFrontInterface), jm_getCategory_0(AddFileValidationView__uget_itemInterface(this))))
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
        If (jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), jm_getId_0(AddFileValidationView__uget_itemInterface(this))) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_str(jls_20e79071f8f4dfbd), this, jgetf_IS_VALID(AddFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_imageFileItemObject = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(AddFileValidationView__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_imageFileItemObject) <> 0) Then
            l_fileItem = l_imageFileItemObject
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
            EndIf
        EndIf
        Return 1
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
    Local l_stringBuffer%, l_command%, jt_0%, jt_1%, l_basicItemValidation%, l_storeFrontInterface%
    Local l_fullCategory%, l_categoryFile%, jt_2%, l_e%, l_anyType%, l_fileItem%, l_fileName%
    Local l_fileItemFieldName%, l_size%, jt_3%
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
                jt_0 = (jm_compareTo_1__hS(l_command, AddFileValidationView__uget_NEXTSTEP(this)) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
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
            jm_append_1__hS(l_stringBuffer, jr_str(jls_7a58e30ed6bcdf1e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Repeat
            If (jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), jm_getId_0(AddFileValidationView__uget_itemInterface(this))) <> 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_386c45ab977b0a50))
                If (jexc <> 0) Then
                    Exit
                EndIf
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
                jm_putF_3__hSOS(AddFileValidationView__uget_logUtil(this), jr_str(jls_09c3067919d25a16), this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(AddFileValidationView__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_anyType) <> 0) Then
            l_fileItem = l_anyType
            l_fileName = jm_getName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_fileItemFieldName = jm_getFieldName_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_validationInfo_4__hOSSL(this, l_stringBuffer, l_fileName, l_fileItemFieldName, l_size)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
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
    Local l_fileName%, l_size%, l_fileData%, l_pathData%, l_extension%, l_uploadMedia%, jt_0%
    Local l_stringBuffer%
    l_fileName = p_fileName
    l_size = p_size
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > jgetf_MINIMAGEFILESIZE(l_fileData)) Then
        If (l_size < jgetf_MAXIMAGEFILESIZE(l_fileData)) Then
            If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_fileName, jgetf_MINLEN(l_fileData), jgetf_MAXLEN(l_fileData)) = 0) Then
                Return 0
            Else
                l_pathData = AbPathData__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_extension = jm_getExtension_1__hS(l_pathData, l_fileName)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                l_uploadMedia = UploadMediaSingleton__s_getInstance_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jt_0 = (jm_isWriterSupported_1__hS(l_uploadMedia, l_extension) = 0)
                If jt_0 Then
                    jt_0 = (jm_isReaderSupported_1__hS(l_uploadMedia, l_extension) = 0)
                EndIf
                If jt_0 Then
                    Return 0
                EndIf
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
                jm_appendint_1__hI(l_stringBuffer, jgetf_MAXIMAGEFILESIZE(l_fileData))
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
        jm_processImageFiles_0(this)
        If (jexc <> 0) Then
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
            jm_appendint_1__hI(l_stringBuffer, jgetf_MINIMAGEFILESIZE(l_fileData))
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
Function AddFileValidationView__m_validationInfo_4__pOSSL%(this%, p_stringBuffer%, p_fileName%, p_fileItemFieldName%, p_size%)
    Local l_stringBuffer%, l_fileName%, l_fileItemFieldName%, l_size%, l_fileData%, l_pathData%
    Local l_extension%, l_uploadMedia%, jt_0%
    l_stringBuffer = p_stringBuffer
    l_fileName = p_fileName
    l_fileItemFieldName = p_fileItemFieldName
    l_size = p_size
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > jgetf_MINIMAGEFILESIZE(l_fileData)) Then
        If (jm_compareTo_1__hS(l_fileItemFieldName, jgetf_IMAGE(AddFileValidationView__uget_basicItemData(this))) = 0) Then
            If (l_size < jgetf_MAXIMAGEFILESIZE(l_fileData)) Then
                If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_fileName, jgetf_MINLEN(l_fileData), jgetf_MAXLEN(l_fileData)) = 0) Then
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_97e72385cdcaa682))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_appendint_1__hI(l_stringBuffer, jgetf_MINLEN(l_fileData))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_8fa5545ab705702e))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_appendint_1__hI(l_stringBuffer, jgetf_MAXLEN(l_fileData))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                Else
                    l_pathData = AbPathData__s_getInstance_0()
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_extension = jm_getExtension_1__hS(l_pathData, l_fileName)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_uploadMedia = UploadMediaSingleton__s_getInstance_0()
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jt_0 = (jm_isWriterSupported_1__hS(l_uploadMedia, l_extension) = 0)
                    If jt_0 Then
                        jt_0 = (jm_isReaderSupported_1__hS(l_uploadMedia, l_extension) = 0)
                    EndIf
                    If jt_0 Then
                        jm_append_1__hS(l_stringBuffer, jr_str(jls_aeaa8e9a134f7e3c))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        jm_append_1__hS(l_stringBuffer, l_extension)
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                        jm_append_1__hS(l_stringBuffer, jr_str(jls_2490da9e6aa372a2))
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    EndIf
                EndIf
            Else
                jm_append_1__hS(l_stringBuffer, jr_str(jls_f26d8d4cdb9b4729))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MINIMAGEFILESIZE(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_e9f0aa27b413ec5a))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MAXIMAGEFILESIZE(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jr_str(jls_1065fe446e1cf8e6))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jgetf_MINIMAGEFILESIZE(l_fileData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_e9f0aa27b413ec5a))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jgetf_MAXIMAGEFILESIZE(l_fileData))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_c5a0e9b5c299ec39))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AddFileValidationView__m_getTransformInfoInterface_0%(this%)
    Return InventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_072e8d942ce06623 " must be: "
; jstr jls_09c3067919d25a16 "Existing Item With MoneyException"
; jstr jls_1065fe446e1cf8e6 "Image File Is To Small. "
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_20e79071f8f4dfbd "Item Already Exists"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_2490da9e6aa372a2 " not supported.<br />"
; jstr jls_2a4728808c2af1f7 "Category "
; jstr jls_2d61525bb9bf971e "Exception in validation"
; jstr jls_386c45ab977b0a50 "Id is already in use. Refresh the page for a valid id.<br/>"
; jstr jls_5a62ba624c47a880 " Step"
; jstr jls_690f02b8b276ab59 "Category Does Not Exist: "
; jstr jls_7a58e30ed6bcdf1e " does not exist.<br />"
; jstr jls_8e0c4e984dbb4b30 " or "
; jstr jls_8fa5545ab705702e " and <"
; jstr jls_97e72385cdcaa682 "FileName must be >"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_aeaa8e9a134f7e3c "Image type: "
; jstr jls_b8bea6f1a4cd7bb9 "File Size To Large: "
; jstr jls_c5a0e9b5c299ec39 "<br/>"
; jstr jls_cd10ba27bfc09aca "Category: "
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_db0f9ece84a6c6be "Invalid AdminCommand: "
; jstr jls_e9f0aa27b413ec5a " < > "
; jstr jls_f06cdf0d376cf800 "Add Product"
; jstr jls_f26d8d4cdb9b4729 "Image File Is To Large. "
; jstr jls_f5ab80a56d44dbf9 "File Size To Small: "

