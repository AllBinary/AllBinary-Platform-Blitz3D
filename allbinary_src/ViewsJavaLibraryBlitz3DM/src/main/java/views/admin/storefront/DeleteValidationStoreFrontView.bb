; jpackage views.admin.storefront
; jclass DeleteValidationStoreFrontView extends StoreFrontComponent implements ValidationComponentInterface
; jfield DeleteValidationStoreFrontView logUtil
Global DeleteValidationStoreFrontView__sinit% = 0
Function DeleteValidationStoreFrontView__clinit%()
    If (DeleteValidationStoreFrontView__sinit <> 0) Then
        Return 0
    EndIf
    DeleteValidationStoreFrontView__sinit = 1
    StoreFrontComponent__clinit()
    Return 0
    Return 0
End Function
Function DeleteValidationStoreFrontView__initFields%(this%)
    DeleteValidationStoreFrontView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteValidationStoreFrontView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    StoreFrontComponent__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteValidationStoreFrontView__initFields(this)
    Return 0
    Return 0
End Function
Function DeleteValidationStoreFrontView__new_1%(p_transformInfoInterface%)
    Local this%
    DeleteValidationStoreFrontView__clinit()
    this = jnew(jcid_DeleteValidationStoreFrontView, jsize_DeleteValidationStoreFrontView)
    DeleteValidationStoreFrontView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DeleteValidationStoreFrontView__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        l_valid = 1
        If (jm_isNameValid_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this)) = 0) Then
            l_valid = 0
        EndIf
        If (StoreFrontFactory__s_getInstance_1__hS(jm_getName_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this))) = 0) Then
            l_valid = 0
        EndIf
        DeleteValidationStoreFrontView__uset_newStoreFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(jm_getName_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this))))
        If (jexc <> 0) Then
            Exit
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
            jm_put_4__hSOSU(DeleteValidationStoreFrontView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(DeleteValidationStoreFrontView__uget_commonStrings(this)), l_e)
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
Function DeleteValidationStoreFrontView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isNameValid_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jm_nameValidationInfo_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (StoreFrontFactory__s_getInstance_1__hS(jm_getName_0(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this))) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_strOf(DeleteValidationStoreFrontView__uget_newStoreFrontInterface(this)), jr_str(jls_3337219ec86bbdba)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jr_str(jls_d4c3d053261aa792)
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
            jm_put_4__hSOSU(DeleteValidationStoreFrontView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function DeleteValidationStoreFrontView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationStoreFrontView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationStoreFrontView__m_getTransformInfoInterface_0%(this%)
    Return StoreFrontComponent__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_3337219ec86bbdba " does not exist.<br>"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_d4c3d053261aa792 "Unkown Error"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

