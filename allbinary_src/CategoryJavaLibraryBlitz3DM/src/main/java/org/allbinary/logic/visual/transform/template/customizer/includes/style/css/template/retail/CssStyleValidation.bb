; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.style.css.template.retail
; jclass CssStyleValidation extends Validation implements DomNodeInterface
; jfield CssStyleValidation logUtil cssStyleElementVector
Global CssStyleValidation__sinit% = 0
Function CssStyleValidation__clinit%()
    If (CssStyleValidation__sinit <> 0) Then
        Return 0
    EndIf
    CssStyleValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function CssStyleValidation__initFields%(this%)
    CssStyleValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssStyleValidation__init_0%(this%)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssStyleValidation__initFields(this)
    CssStyleValidation__uset_cssStyleElementVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssStyleValidation__new_0%()
    Local this%
    CssStyleValidation__clinit()
    this = jnew(jcid_CssStyleValidation, jsize_CssStyleValidation)
    CssStyleValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssStyleValidation__init_1%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssStyleValidation__initFields(this)
    CssStyleValidation__uset_cssStyleElementVector(this, jm_getInstance_1__hO(StylesValidationFactory__s_getInstance_0(), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssStyleValidation__new_1%(p_document%)
    Local this%
    CssStyleValidation__clinit()
    this = jnew(jcid_CssStyleValidation, jsize_CssStyleValidation)
    CssStyleValidation__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssStyleValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssStyleValidation__initFields(this)
    CssStyleValidation__uset_cssStyleElementVector(this, StylesValidationFactory__s_getInstance_1__hO(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CssStyleValidation__new_b_1%(p_hashMap%)
    Local this%
    CssStyleValidation__clinit()
    this = jnew(jcid_CssStyleValidation, jsize_CssStyleValidation)
    CssStyleValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssStyleValidation__m_isValid_0%(this%)
    Local l_isValid%, l_size%, l_i%, jfirst_N70899%, l_styleValidationInterface%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssStyleValidation__uget_logUtil(this), jgetf_START(CssStyleValidation__uget_commonStrings(this)), this, jgetf_IS_VALID(CssStyleValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_size = jm_size_0(CssStyleValidation__uget_cssStyleElementVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = 0
        jfirst_N70899 = 1
        Repeat
            If (Not jfirst_N70899) Then
                l_i = (l_i + 1)
            EndIf
            jfirst_N70899 = 0
            If (Not (l_i < l_size)) Then
                Exit
            EndIf
            l_styleValidationInterface = jm_get_1__hI(CssStyleValidation__uget_cssStyleElementVector(this), l_i)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_booleanValue_0(jm_isValid_0(l_styleValidationInterface)) = 0) Then
                l_isValid = 0
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(CssStyleValidation__uget_logUtil(this), jr_concat(jr_str(jls_aa3129515d500b83), jr_strOf(l_isValid)), this, jgetf_IS_VALID(CssStyleValidation__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(CssStyleValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(CssStyleValidation__uget_commonStrings(this)), l_e)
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
Function CssStyleValidation__m_validationInfo_0%(this%)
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
            jm_put_4__hSOSU(CssStyleValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function CssStyleValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function CssStyleValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function CssStyleValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_styleNode%, l_size%, l_i%, jfirst_N72013%, l_styleDomNodeInterface%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(StylesData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_styleNode = jm_createElement_1__hS(l_document, jgetf_NAME(StyleData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_node, l_styleNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(CssStyleValidation__uget_cssStyleElementVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N72013 = 1
    Repeat
        If (Not jfirst_N72013) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N72013 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_styleDomNodeInterface = jm_get_1__hI(CssStyleValidation__uget_cssStyleElementVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_styleNode, jm_toXmlNode_1__hO(l_styleDomNodeInterface, l_document))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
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

