; jpackage views.admin.storefront.statistics
; jclass ValidationStoreFrontStatisticsView extends StoreFrontStatisticsComponent implements ValidationComponentInterface
; jfield ValidationStoreFrontStatisticsView logUtil newStoreFrontInterface
Global ValidationStoreFrontStatisticsView__sinit% = 0
Function ValidationStoreFrontStatisticsView__clinit%()
    If (ValidationStoreFrontStatisticsView__sinit <> 0) Then
        Return 0
    EndIf
    ValidationStoreFrontStatisticsView__sinit = 1
    StoreFrontStatisticsComponent__clinit()
    Return 0
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__initFields%(this%)
    ValidationStoreFrontStatisticsView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    StoreFrontStatisticsComponent__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationStoreFrontStatisticsView__initFields(this)
    Return 0
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__new_1%(p_transformInfoInterface%)
    Local this%
    ValidationStoreFrontStatisticsView__clinit()
    this = jnew(jcid_ValidationStoreFrontStatisticsView, jsize_ValidationStoreFrontStatisticsView)
    ValidationStoreFrontStatisticsView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__m_isValid_0%(this%)
    Local l_valid%, jt_0%, l_e%
    Repeat
        l_valid = 1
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
            jm_put_4__hSOSU(ValidationStoreFrontStatisticsView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(ValidationStoreFrontStatisticsView__uget_commonStrings(this)), l_e)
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
Function ValidationStoreFrontStatisticsView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_6e7b34fa59e1bd22))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ValidationStoreFrontStatisticsView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function ValidationStoreFrontStatisticsView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ValidationStoreFrontStatisticsView__m_getTransformInfoInterface_0%(this%)
    Return StoreFrontStatisticsComponent__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_6e7b34fa59e1bd22 "Never"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

