; jpackage views.business.context.modules.storefront.customizer.includes.style.css.template.retail
; jclass EditCssValidationView extends CssCustomizerView implements ValidationComponentInterface
; jfield EditCssValidationView logUtil
Global EditCssValidationView__sinit% = 0
Function EditCssValidationView__clinit%()
    If (EditCssValidationView__sinit <> 0) Then
        Return 0
    EndIf
    EditCssValidationView__sinit = 1
    CssCustomizerView__clinit()
    Return 0
    Return 0
End Function
Function EditCssValidationView__initFields%(this%)
    EditCssValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditCssValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    CssCustomizerView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditCssValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function EditCssValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    EditCssValidationView__clinit()
    this = jnew(jcid_EditCssValidationView, jsize_EditCssValidationView)
    EditCssValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditCssValidationView__m_isValid_0%(this%)
    Local l_document%, l_isValid%, jt_0%, l_e%
    Repeat
        l_document = jm_getViewDataForComponentsInObjectConfig_1__hO(CustomizerUtil__s_getInstance_0(), jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        EditCssValidationView__uset_styleValidationInterface(this, EditCssStyleValidation__new_1(l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isValid = jm_isValid_0(EditCssValidationView__uget_styleValidationInterface(this))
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
            jm_put_4__hSOSU(EditCssValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(EditCssValidationView__uget_commonStrings(this)), l_e)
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
Function EditCssValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hU(l_stringBuffer, jm_validationInfo_0(EditCssValidationView__uget_styleValidationInterface(this)))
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
            jm_put_4__hSOSU(EditCssValidationView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function EditCssValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditCssValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditCssValidationView__m_getTransformInfoInterface_0%(this%)
    Return CssCustomizerView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

