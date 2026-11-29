; jpackage views.admin.storefront
; jclass AddValidationStoreFrontView extends HttpContextView implements ValidationComponentInterface
; jfield AddValidationStoreFrontView logUtil newStoreFrontInterface
Global AddValidationStoreFrontView__sinit% = 0
Function AddValidationStoreFrontView__clinit%()
    If (AddValidationStoreFrontView__sinit <> 0) Then
        Return 0
    EndIf
    AddValidationStoreFrontView__sinit = 1
    HttpContextView__clinit()
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__initFields%(this%)
    AddValidationStoreFrontView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpContextView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddValidationStoreFrontView__initFields(this)
    AddValidationStoreFrontView__uset_newStoreFrontInterface(this, StoreFront__new_1(jm_getRequest_0(jm_getPageContext_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getName_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this)) = 0) Then
        jm_setName_1__hS(AddValidationStoreFrontView__uget_newStoreFrontInterface(this), jm_getStoreName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__new_1%(p_transformInfoInterface%)
    Local this%
    AddValidationStoreFrontView__clinit()
    this = jnew(jcid_AddValidationStoreFrontView, jsize_AddValidationStoreFrontView)
    AddValidationStoreFrontView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AddValidationStoreFrontView__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        l_valid = 1
        If (jm_isValid_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this)) = 0) Then
            l_valid = 0
        EndIf
        If (StoreFrontFactory__s_getInstance_1__hS(jm_getName_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this))) <> 0) Then
            l_valid = 0
        EndIf
        If (jm_isFile_0(AbFile__s_createAbFileFromAbPath_1__hO(AbPath__new_2(jm_getStoreViewsPath_0(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))) <> 0) Then
            l_valid = 0
        EndIf
        Return l_valid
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
            jm_put_4__hSOSU(AddValidationStoreFrontView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(AddValidationStoreFrontView__uget_commonStrings(this)), l_e)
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
Function AddValidationStoreFrontView__m_getStoreViewsPath_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this)) = 0) Then
            jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (StoreFrontFactory__s_getInstance_1__hS(jm_getName_0(AddValidationStoreFrontView__uget_newStoreFrontInterface(this))) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1f940818862c9e6f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isFile_0(AbFile__s_createAbFileFromAbPath_1__hO(AbPath__new_2(jm_getStoreViewsPath_0(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_e55d2154b72830fb))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AddValidationStoreFrontView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function AddValidationStoreFrontView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__m_view_0%(this%)
    Return jm_view_1__hO(ValidationOnlyTempUtil__s_getInstance_0(), this)
    Return 0
    Return 0
End Function
Function AddValidationStoreFrontView__m_getTransformInfoInterface_0%(this%)
    Return HttpContextView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_1f940818862c9e6f "Store name already used<br/>"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_e55d2154b72830fb "Store name clashes with template name<br/>"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

