; jpackage views.business.context.modules.storefront.customizer.bodies.generic.title
; jclass EditTitleBodyValidationView extends TitleBodyCustomizerView implements ValidationComponentInterface
; jfield EditTitleBodyValidationView logUtil
Global EditTitleBodyValidationView__sinit% = 0
Function EditTitleBodyValidationView__clinit%()
    If (EditTitleBodyValidationView__sinit <> 0) Then
        Return 0
    EndIf
    EditTitleBodyValidationView__sinit = 1
    TitleBodyCustomizerView__clinit()
    Return 0
    Return 0
End Function
Function EditTitleBodyValidationView__initFields%(this%)
    EditTitleBodyValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditTitleBodyValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    TitleBodyCustomizerView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditTitleBodyValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function EditTitleBodyValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    EditTitleBodyValidationView__clinit()
    this = jnew(jcid_EditTitleBodyValidationView, jsize_EditTitleBodyValidationView)
    EditTitleBodyValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditTitleBodyValidationView__m_isValid_0%(this%)
    Local l_document%, l_isValid%, jt_0%, l_e%
    Repeat
        l_document = jm_getViewDataForComponentsInObjectConfig_1__hO(CustomizerUtil__s_getInstance_0(), jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        EditTitleBodyValidationView__uset_titleBody(this, TitleBodyValidation__new_1(l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isValid = jm_isValid_0(EditTitleBodyValidationView__uget_titleBody(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_isValid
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
            jm_put_4__hSOSU(EditTitleBodyValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(EditTitleBodyValidationView__uget_commonStrings(this)), l_e)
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
Function EditTitleBodyValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(EditTitleBodyValidationView__uget_titleBody(this)))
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
            jm_put_4__hSOSU(EditTitleBodyValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function EditTitleBodyValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditTitleBodyValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditTitleBodyValidationView__m_getTransformInfoInterface_0%(this%)
    Return TitleBodyCustomizerView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

