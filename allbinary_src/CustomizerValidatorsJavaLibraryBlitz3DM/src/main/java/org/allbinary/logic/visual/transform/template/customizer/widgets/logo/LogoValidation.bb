; jpackage org.allbinary.logic.visual.transform.template.customizer.widgets.logo
; jclass LogoValidation extends Validation implements DomNodeInterface
; jfield LogoValidation logUtil logoFileItem logoAbPath logoFile isFile
Global LogoValidation__sinit% = 0
Function LogoValidation__clinit%()
    If (LogoValidation__sinit <> 0) Then
        Return 0
    EndIf
    LogoValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function LogoValidation__initFields%(this%)
    LogoValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoValidation__init_0%(this%)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoValidation__initFields(this)
    LogoValidation__uset_isFile(this, 0)
    LogoValidation__uset_logoAbPath(this, 0)
    LogoValidation__uset_logoFile(this, 0)
    Return 0
    Return 0
End Function
Function LogoValidation__new_0%()
    Local this%
    LogoValidation__clinit()
    this = jnew(jcid_LogoValidation, jsize_LogoValidation)
    LogoValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogoValidation__init_1%(this%, p_node%)
    Local l_node%
    l_node = p_node
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoValidation__initFields(this)
    LogoValidation__uset_isFile(this, 0)
    LogoValidation__uset_logoAbPath(this, AbPath__new_2(jm_getNodeValue_0(DomSearchHelper__s_getNode_2__hSU(jgetf_IMAGEPATH(LogoData__s_getInstance_0()), jm_getChildNodes_0(l_node))), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoValidation__uset_logoFile(this, jm_getNodeValue_0(DomSearchHelper__s_getNode_2__hSU(jgetf_IMAGEFILENAME(LogoData__s_getInstance_0()), jm_getChildNodes_0(l_node))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoValidation__new_1%(p_node%)
    Local this%
    LogoValidation__clinit()
    this = jnew(jcid_LogoValidation, jsize_LogoValidation)
    LogoValidation__init_1(this, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogoValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoValidation__initFields(this)
    LogoValidation__uset_isFile(this, 1)
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoValidation__new_b_1%(p_hashMap%)
    Local this%
    LogoValidation__clinit()
    this = jnew(jcid_LogoValidation, jsize_LogoValidation)
    LogoValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LogoValidation__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_stringBuffer%
    l_hashMap = p_hashMap
    LogoValidation__uset_logoFileItem(this, jm_get_1__hS(l_hashMap, jgetf_IMAGE(LogoData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LogoValidation__uset_logoAbPath(this, AbPath__new_2(jm_get_1__hS(l_hashMap, jgetf_IMAGEPATH(LogoData__s_getInstance_0())), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (LogoValidation__uget_logoFileItem(this) <> 0) Then
        LogoValidation__uset_logoFile(this, jm_generateFileName_1__hS(HttpRequestUtil__s_getInstance_0(), jm_getName_0(LogoValidation__uget_logoFileItem(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7c65aed59cbd4d22))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(l_hashMap))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_60d09e660236fc3b))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, LogoValidation__uget_logoFile(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_f6057c061fcaea74))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LogoValidation__m_isValid_0%(this%)
    Local l_valid%, l_fileData%, jt_0%, jt_1%, l_e%
    Repeat
        l_valid = 1
        l_fileData = FileData__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jr_str(jls_a06568226d11e0aa), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), jm_toString_0(LogoValidation__uget_logoAbPath(this)), 0, 512) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jr_concat(jr_str(jls_b02c56f2590d3a18), jm_toString_0(LogoValidation__uget_logoAbPath(this))), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), LogoValidation__uget_logoFile(this), jgetf_MINLEN(l_fileData), jgetf_MAXLEN(l_fileData)) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jr_concat(jr_str(jls_800088ee33485b19), LogoValidation__uget_logoFile(this)), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (LogoValidation__uget_isFile(this) <> 0) Then
            If (LogoValidation__uget_logoFileItem(this) = 0) Then
                Return 0
            EndIf
            jt_0 = (jm_getSize_0(LogoValidation__uget_logoFileItem(this)) > jgetf_MAXIMAGEFILESIZE(l_fileData))
            If Not jt_0 Then
                jt_0 = (jm_getSize_0(LogoValidation__uget_logoFileItem(this)) < jgetf_MINIMAGEFILESIZE(l_fileData))
            EndIf
            If jt_0 Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_de02702c47cedbf2), jr_strOfLong(jgetf_MINIMAGEFILESIZE(l_fileData))), jr_str(jls_f1bd3fc29806ee6d)), jr_strOfLong(jgetf_MAXIMAGEFILESIZE(l_fileData))), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jr_concat(jr_str(jls_e299f98f737022ba), jr_strOf(l_valid)), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_valid
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(LogoValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(LogoValidation__uget_commonStrings(this)), l_e)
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
Function LogoValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7c4a1bd7155c4891))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(LogoValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LogoValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function LogoValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function LogoValidation__m_toHashMap_0%(this%)
    Local l_stringUtil%, l_hashMap%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_IMAGE(LogoData__s_getInstance_0()), jgetf_EMPTY_STRING(l_stringUtil))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (LogoValidation__uget_logoFile(this) <> 0) Then
        jm_put_2__hSS(l_hashMap, jgetf_IMAGEPATH(LogoData__s_getInstance_0()), jm_toString_0(LogoValidation__uget_logoAbPath(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_hashMap, jgetf_IMAGEFILENAME(LogoData__s_getInstance_0()), LogoValidation__uget_logoFile(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_put_2__hSN(l_hashMap, jgetf_IMAGEPATH(LogoData__s_getInstance_0()), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSS(l_hashMap, jgetf_IMAGEFILENAME(LogoData__s_getInstance_0()), LogoValidation__uget_logoFile(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function LogoValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, jgetf_NAME(LogoData__s_getInstance_0()), l_hashMap)
    Return 0
    Return 0
End Function
Function LogoValidation__m_processLogoFile_0%(this%)
    Local l_stringBuffer%
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_fc6e906317df7646))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_toString_0(LogoValidation__uget_logoAbPath(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, LogoValidation__uget_logoFile(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LogoValidation__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_7243a79d6ea8bc5a))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_saveFiles_1__hO(LogoImageFileUtil__new_2(LogoValidation__uget_logoAbPath(this), LogoValidation__uget_logoFile(this)), LogoValidation__uget_logoFileItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_60d09e660236fc3b "~000ALogoFileName: "
; jstr jls_7243a79d6ea8bc5a "processLogoFile()"
; jstr jls_7c4a1bd7155c4891 "Logo is not valid."
; jstr jls_7c65aed59cbd4d22 "HashMap: "
; jstr jls_800088ee33485b19 "logoFile is invalid: "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a06568226d11e0aa "LogoValidation"
; jstr jls_b02c56f2590d3a18 "logoPath is invalid: "
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_de02702c47cedbf2 "Image File Is Not The Right Size. "
; jstr jls_e299f98f737022ba "Logo Validation: "
; jstr jls_ecb5124b1671ae89 "Error Validating Form"
; jstr jls_f1bd3fc29806ee6d "< > "
; jstr jls_f6057c061fcaea74 "getFormData()"
; jstr jls_fc6e906317df7646 "Processing logoFile: "

