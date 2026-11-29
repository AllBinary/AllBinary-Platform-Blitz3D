; jpackage views.admin.workflow
; jclass DeleteValidationView extends WorkFlowView implements ValidationComponentInterface
; jfield DeleteValidationView logUtil workFlowName
Global DeleteValidationView__sinit% = 0
Function DeleteValidationView__clinit%()
    If (DeleteValidationView__sinit <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__sinit = 1
    WorkFlowView__clinit()
    Return 0
    Return 0
End Function
Function DeleteValidationView__initFields%(this%)
    DeleteValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    WorkFlowView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__initFields(this)
    DeleteValidationView__uset_workFlowName(this, jm_getParameter_1__hS(jm_getRequest_0(jm_getPageContext_0(this)), jgetf_NAME(WorkFlowData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(DeleteValidationView__uget_logUtil(this), jr_concat(jr_str(jls_ade219425cdcce27), DeleteValidationView__uget_workFlowName(this)), this, jgetf_CONSTRUCTOR(DeleteValidationView__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DeleteValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    DeleteValidationView__clinit()
    this = jnew(jcid_DeleteValidationView, jsize_DeleteValidationView)
    DeleteValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DeleteValidationView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (DeleteValidationView__uget_workFlowName(this) = 0) Then
            Return 0
        EndIf
        If (jm_get_2__hSS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), DeleteValidationView__uget_workFlowName(this), jm_getStoreName_0(jm_getWeblisketSession_0(this))) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DeleteValidationView__uget_logUtil(this), jr_str(jls_96acb8aea1674829), this, jgetf_IS_VALID(DeleteValidationView__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        Return 1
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
            jm_put_4__hSOSU(DeleteValidationView__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(DeleteValidationView__uget_commonStrings(this)), l_e)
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
Function DeleteValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (DeleteValidationView__uget_workFlowName(this) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_53a3a380e885dca1))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_get_2__hSS(jm_create2_0(WorkFlowEntityFactory__s_getInstance_0()), DeleteValidationView__uget_workFlowName(this), jm_getStoreName_0(jm_getWeblisketSession_0(this))) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DeleteValidationView__uget_logUtil(this), jr_str(jls_96acb8aea1674829), this, jr_str(jls_214e90bdefb51a26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0e684cca914cb6c7))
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
            jm_put_4__hSOSU(DeleteValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function DeleteValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_getTransformInfoInterface_0%(this%)
    Return WorkFlowView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0e684cca914cb6c7 "WorkFlow does not exist<br />"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_53a3a380e885dca1 "WorkFlow name is invalid<br />"
; jstr jls_96acb8aea1674829 "WorkFlow does not exist."
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_ade219425cdcce27 "Name: "
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

