; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.style.css
; jclass GenericCssStyleValidation extends Validation implements DomNodeInterface
; jfield GenericCssStyleValidation logUtil
Global GenericCssStyleValidation__sinit% = 0
Function GenericCssStyleValidation__clinit%()
    If (GenericCssStyleValidation__sinit <> 0) Then
        Return 0
    EndIf
    GenericCssStyleValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__initFields%(this%)
    GenericCssStyleValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__init_0%(this%)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericCssStyleValidation__initFields(this)
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__new_0%()
    Local this%
    GenericCssStyleValidation__clinit()
    this = jnew(jcid_GenericCssStyleValidation, jsize_GenericCssStyleValidation)
    GenericCssStyleValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericCssStyleValidation__init_1%(this%, p_document%)
    Local l_document%, l_nodeList%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericCssStyleValidation__initFields(this)
    l_nodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(StylesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__new_1%(p_document%)
    Local this%
    GenericCssStyleValidation__clinit()
    this = jnew(jcid_GenericCssStyleValidation, jsize_GenericCssStyleValidation)
    GenericCssStyleValidation__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericCssStyleValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericCssStyleValidation__initFields(this)
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__new_b_1%(p_hashMap%)
    Local this%
    GenericCssStyleValidation__clinit()
    this = jnew(jcid_GenericCssStyleValidation, jsize_GenericCssStyleValidation)
    GenericCssStyleValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericCssStyleValidation__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__m_isValid_0%(this%)
    Local l_isValid%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(GenericCssStyleValidation__uget_logUtil(this), jgetf_START(GenericCssStyleValidation__uget_commonStrings(this)), this, jgetf_IS_VALID(GenericCssStyleValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(GenericCssStyleValidation__uget_logUtil(this), jr_concat(jr_str(jls_aa3129515d500b83), jr_strOf(l_isValid)), this, jgetf_IS_VALID(GenericCssStyleValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(GenericCssStyleValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(GenericCssStyleValidation__uget_commonStrings(this)), l_e)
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
Function GenericCssStyleValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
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
            jm_put_4__hSOSU(GenericCssStyleValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function GenericCssStyleValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function GenericCssStyleValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(BodyData__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_aa3129515d500b83 "End: "
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

