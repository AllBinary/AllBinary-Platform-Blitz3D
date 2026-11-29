; jpackage views.admin.inventory
; jclass UpdateFileValidationView extends InventoryItemView implements ValidationComponentInterface
; jfield UpdateFileValidationView logUtil
Global UpdateFileValidationView__sinit% = 0
Global UpdateFileValidationView__sv_UPDATEPRODUCT% = 0
Function UpdateFileValidationView__sget_UPDATEPRODUCT%()
    UpdateFileValidationView__clinit()
    Return UpdateFileValidationView__sv_UPDATEPRODUCT
    Return 0
End Function
Function UpdateFileValidationView__sset_UPDATEPRODUCT%(v%)
    UpdateFileValidationView__clinit()
    UpdateFileValidationView__sv_UPDATEPRODUCT = v
    Return v
    Return 0
End Function
Function UpdateFileValidationView__clinit%()
    If (UpdateFileValidationView__sinit <> 0) Then
        Return 0
    EndIf
    UpdateFileValidationView__sinit = 1
    InventoryItemView__clinit()
    UpdateFileValidationView__sv_UPDATEPRODUCT = jgetf_UPDATE(CommonStrings__s_getInstance_0())
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__initFields%(this%)
    UpdateFileValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    InventoryItemView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateFileValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    UpdateFileValidationView__clinit()
    this = jnew(jcid_UpdateFileValidationView, jsize_UpdateFileValidationView)
    UpdateFileValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateFileValidationView__m_isValid_0%(this%)
    Local l_command%, jt_0%, l_storeFrontInterface%, l_stringBuffer%, l_fullCategory%, l_categoryFile%
    Local l_inventoryEntity%, l_anyType%, l_fileItem%, l_size%, l_fileName%, jt_1%, l_e%
    Repeat
        l_command = jm_get_1__hS(jm_getRequestHashMap_0(this), GLOBALS2__sget_ADMINCOMMAND())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_command = 0)
        If Not jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_command, UpdateFileValidationView__sget_UPDATEPRODUCT()) <> 0)
        EndIf
        If jt_0 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_fcb3ccf59f998944), l_command), this, jgetf_IS_VALID(UpdateFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (jm_isValid_0(BasicItemValidation__new_1(UpdateFileValidationView__uget_itemInterface(this))) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jr_str(jls_26fe774d6a302786), this, jgetf_IS_VALID(UpdateFileValidationView__uget_commonStrings(this)))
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
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getWebappPath_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getCurrentHostNamePath_0(l_storeFrontInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getCategory_0(UpdateFileValidationView__uget_itemInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fullCategory = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_categoryFile = AbFile__s_createAbFile_1__hS(l_fullCategory)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDirectory_0(l_categoryFile) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_690f02b8b276ab59), l_fullCategory), this, jgetf_IS_VALID(UpdateFileValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_inventoryEntity = jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getItem_1__hS(l_inventoryEntity, jm_getId_0(UpdateFileValidationView__uget_itemInterface(this))) = 0) Then
            Return 0
        EndIf
        l_anyType = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(UpdateFileValidationView__uget_basicItemData(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_anyType) <> 0) Then
            l_fileItem = l_anyType
            l_size = jm_getSize_0(l_fileItem)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_fileName = jm_getName_0(l_fileItem)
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
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UpdateFileValidationView__uget_logUtil(this), jr_str(jls_2d61525bb9bf971e), this, jgetf_IS_VALID(UpdateFileValidationView__uget_commonStrings(this)), l_e)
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
Function UpdateFileValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, l_command%, jt_0%, l_storeFrontInterface%, l_fullCategory%, jt_1%
    Local l_e%, l_anyType%, l_fileItem%, l_size%, l_fileName%, l_fileItemFieldName%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_command = jm_get_1__hS(jm_getRequestHashMap_0(this), GLOBALS2__sget_ADMINCOMMAND())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_command = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(l_command, UpdateFileValidationView__sget_UPDATEPRODUCT()) <> 0)
    EndIf
    If jt_0 Then
        Return jgetf_SPACE(CommonSeps__s_getInstance_0())
    EndIf
    jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(BasicItemValidation__new_1(UpdateFileValidationView__uget_itemInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullCategory = jr_concat(jr_concat(jr_strOf(URLGLOBALS__s_getWebappPath_0()), jm_getCurrentHostNamePath_0(l_storeFrontInterface)), jm_getCategory_0(UpdateFileValidationView__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jr_concat(jr_str(jls_cd10ba27bfc09aca), l_fullCategory), this, jr_str(jls_214e90bdefb51a26))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Repeat
        If (jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), jm_getId_0(UpdateFileValidationView__uget_itemInterface(this))) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_001d0ae1c1b81d49))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_MoneyException))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jr_str(jls_09c3067919d25a16), this, jr_str(jls_214e90bdefb51a26))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_anyType = jm_get_1__hS(jm_getRequestHashMap_0(this), jgetf_IMAGE(UpdateFileValidationView__uget_basicItemData(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValid_1__hO(HttpFileUploadUtil__s_getInstance_0(), l_anyType) <> 0) Then
        l_fileItem = l_anyType
        l_size = jm_getSize_0(l_fileItem)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_fileName = jm_getName_0(l_fileItem)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_fileItemFieldName = jm_getFieldName_0(l_fileItem)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_validationInfo_4__hOSSL(this, l_stringBuffer, l_fileName, l_fileItemFieldName, l_size)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__m_isValid_2__pSL%(this%, p_fileName%, p_size%)
    Local l_fileName%, l_size%, l_fileData%, l_stringBuffer%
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
                jm_putF_3__hSOS(UpdateFileValidationView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(UpdateFileValidationView__uget_commonStrings(this)))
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
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__m_validationInfo_4__pOSSL%(this%, p_stringBuffer%, p_fileName%, p_fileItemFieldName%, p_size%)
    Local l_stringBuffer%, l_fileName%, l_fileItemFieldName%, l_size%, l_fileData%
    l_stringBuffer = p_stringBuffer
    l_fileName = p_fileName
    l_fileItemFieldName = p_fileItemFieldName
    l_size = p_size
    l_fileData = FileData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > jgetf_MINIMAGEFILESIZE(l_fileData)) Then
        If (jm_compareTo_1__hS(l_fileItemFieldName, jgetf_IMAGE(UpdateFileValidationView__uget_basicItemData(this))) = 0) Then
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
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_70d6232398eea7c4))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_appendint_1__hI(l_stringBuffer, jgetf_MAXLEN(l_fileData))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            Else
                jm_append_1__hS(l_stringBuffer, jr_str(jls_de02702c47cedbf2))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MINIMAGEFILESIZE(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_f1bd3fc29806ee6d))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jgetf_MAXIMAGEFILESIZE(l_fileData))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_9039450fb67fb805))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function UpdateFileValidationView__m_getTransformInfoInterface_0%(this%)
    Return InventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_001d0ae1c1b81d49 "Item does not exist.<br>"
; jstr jls_09c3067919d25a16 "Existing Item With MoneyException"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_26fe774d6a302786 "BasicItem is not valid"
; jstr jls_2d61525bb9bf971e "Exception in validation"
; jstr jls_690f02b8b276ab59 "Category Does Not Exist: "
; jstr jls_70d6232398eea7c4 "and <"
; jstr jls_9039450fb67fb805 "<br />"
; jstr jls_97e72385cdcaa682 "FileName must be >"
; jstr jls_b8bea6f1a4cd7bb9 "File Size To Large: "
; jstr jls_cd10ba27bfc09aca "Category: "
; jstr jls_cedf8da05466bb54 ">"
; jstr jls_de02702c47cedbf2 "Image File Is Not The Right Size. "
; jstr jls_f1bd3fc29806ee6d "< > "
; jstr jls_fcb3ccf59f998944 "Invalid AdminCommand="

