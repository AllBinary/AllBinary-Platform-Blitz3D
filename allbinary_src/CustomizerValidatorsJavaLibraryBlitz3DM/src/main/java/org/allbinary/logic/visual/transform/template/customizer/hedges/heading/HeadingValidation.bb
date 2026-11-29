; jpackage org.allbinary.logic.visual.transform.template.customizer.hedges.heading
; jclass HeadingValidation extends Validation implements DomNodeInterface
; jfield HeadingValidation logUtil title logo
Global HeadingValidation__sinit% = 0
Function HeadingValidation__clinit%()
    If (HeadingValidation__sinit <> 0) Then
        Return 0
    EndIf
    HeadingValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function HeadingValidation__initFields%(this%)
    HeadingValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HeadingValidation__init_0%(this%)
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__initFields(this)
    HeadingValidation__uset_title(this, TitleValidation__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__uset_logo(this, LogoValidation__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HeadingValidation__new_0%()
    Local this%
    HeadingValidation__clinit()
    this = jnew(jcid_HeadingValidation, jsize_HeadingValidation)
    HeadingValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HeadingValidation__init_1%(this%, p_document%)
    Local l_document%, l_headingNodeList%, l_titleNode%, l_logoNode%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__initFields(this)
    l_headingNodeList = jm_getElementsByTagName_1__hS(l_document, HeadingData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_titleNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(TitleData__s_getInstance_0()), jm_getChildNodes_0(jm_item_1__hI(l_headingNodeList, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_logoNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(LogoData__s_getInstance_0()), jm_getChildNodes_0(jm_item_1__hI(l_headingNodeList, 0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__uset_title(this, TitleValidation__new_1(l_titleNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__uset_logo(this, LogoValidation__new_1(l_logoNode))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HeadingValidation__new_1%(p_document%)
    Local this%
    HeadingValidation__clinit()
    this = jnew(jcid_HeadingValidation, jsize_HeadingValidation)
    HeadingValidation__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HeadingValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__initFields(this)
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HeadingValidation__new_b_1%(p_hashMap%)
    Local this%
    HeadingValidation__clinit()
    this = jnew(jcid_HeadingValidation, jsize_HeadingValidation)
    HeadingValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HeadingValidation__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    HeadingValidation__uset_title(this, TitleValidation__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HeadingValidation__uset_logo(this, LogoValidation__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HeadingValidation__m_isValid_0%(this%)
    Local l_valid%, l_titleValid%, l_logoValid%, jt_0%, jt_1%, l_e%
    Repeat
        l_valid = 1
        l_titleValid = 1
        l_logoValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(HeadingValidation__uget_logUtil(this), jgetf_START(HeadingValidation__uget_commonStrings(this)), this, jgetf_IS_VALID(HeadingValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(HeadingValidation__uget_title(this))) = 0) Then
            l_titleValid = 0
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(HeadingValidation__uget_logo(this))) = 0) Then
            l_logoValid = 0
        Else
            jm_processLogoFile_0(HeadingValidation__uget_logo(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (jm_booleanValue_0(l_titleValid) = 0)
        If jt_0 Then
            jt_0 = (jm_booleanValue_0(l_logoValid) = 0)
        EndIf
        If jt_0 Then
            l_valid = 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(HeadingValidation__uget_logUtil(this), jr_concat(jr_str(jls_2b99d5aa58454feb), jr_strOf(l_valid)), this, jgetf_IS_VALID(HeadingValidation__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(HeadingValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(HeadingValidation__uget_commonStrings(this)), l_e)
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
Function HeadingValidation__m_validationInfo_0%(this%)
    Local l_valid%, l_titleValid%, l_logoValid%, l_stringBuffer%, jt_0%, jt_1%, l_e%
    Repeat
        l_valid = 1
        l_titleValid = 1
        l_logoValid = 1
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(HeadingValidation__uget_title(this))) = 0) Then
            l_titleValid = 0
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(HeadingValidation__uget_logo(this))) = 0) Then
            l_logoValid = 0
        EndIf
        jt_0 = (jm_booleanValue_0(l_titleValid) = 0)
        If jt_0 Then
            jt_0 = (jm_booleanValue_0(l_logoValid) = 0)
        EndIf
        If jt_0 Then
            l_valid = 0
        EndIf
        If (jm_booleanValue_0(l_valid) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_7157a7ab1115fd5c))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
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
            jm_put_4__hSOSU(HeadingValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function HeadingValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function HeadingValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function HeadingValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, HeadingData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(HeadingValidation__uget_logo(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(HeadingValidation__uget_title(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_2b99d5aa58454feb "HeadingValidation: "
; jstr jls_7157a7ab1115fd5c "Include a title and/or logo for the header."
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

