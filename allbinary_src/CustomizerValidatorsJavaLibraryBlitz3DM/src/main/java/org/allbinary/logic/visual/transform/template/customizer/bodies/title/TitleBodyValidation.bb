; jpackage org.allbinary.logic.visual.transform.template.customizer.bodies.title
; jclass TitleBodyValidation extends Validation implements DomNodeInterface
; jfield TitleBodyValidation logUtil body titleValidation
Global TitleBodyValidation__sinit% = 0
Function TitleBodyValidation__clinit%()
    If (TitleBodyValidation__sinit <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function TitleBodyValidation__initFields%(this%)
    TitleBodyValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleBodyValidation__init_0%(this%)
    Local l_stringUtil%
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jgetf_START(TitleBodyValidation__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TitleBodyValidation__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__uset_body(this, jgetf_EMPTY_STRING(l_stringUtil))
    TitleBodyValidation__uset_titleValidation(this, TitleNotRequiredValidation__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleBodyValidation__new_0%()
    Local this%
    TitleBodyValidation__clinit()
    this = jnew(jcid_TitleBodyValidation, jsize_TitleBodyValidation)
    TitleBodyValidation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleBodyValidation__init_1%(this%, p_document%)
    Local l_document%, l_nodeList%, l_index%, jfirst_N70790%, l_aBodyNode%, l_aBodyValueNode%
    Local l_titleNode%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jgetf_CONSTRUCTOR(TitleBodyValidation__uget_commonStrings(this)), this, jr_str(jls_8cfc0301386a7d1e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_nodeList = jm_getElementsByTagName_1__hS(l_document, jgetf_NAME(BodyData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70790 = 1
    Repeat
        If (Not jfirst_N70790) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70790 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_aBodyNode = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_aBodyValueNode = DomSearchHelper__s_getNode_2__hSU(DomData__sget_VALUE(), jm_getChildNodes_0(l_aBodyNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        TitleBodyValidation__uset_body(this, DomNodeHelper__s_getTextNodeValue_1__hO(l_aBodyValueNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_titleNode = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(TitleData__s_getInstance_0()), jm_getChildNodes_0(l_aBodyNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        TitleBodyValidation__uset_titleValidation(this, TitleNotRequiredValidation__new_1(l_titleNode))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_index > 1) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jr_str(jls_0d2ab20986e451b6), this, jgetf_CONSTRUCTOR(TitleBodyValidation__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleBodyValidation__new_1%(p_document%)
    Local this%
    TitleBodyValidation__clinit()
    this = jnew(jcid_TitleBodyValidation, jsize_TitleBodyValidation)
    TitleBodyValidation__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleBodyValidation__init_b_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__initFields(this)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jgetf_START(TitleBodyValidation__uget_commonStrings(this)), this, jr_str(jls_21bd01b747f6b3be))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_getFormData_1__hO(this, l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleBodyValidation__new_b_1%(p_hashMap%)
    Local this%
    TitleBodyValidation__clinit()
    this = jnew(jcid_TitleBodyValidation, jsize_TitleBodyValidation)
    TitleBodyValidation__init_b_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TitleBodyValidation__m_getFormData_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    TitleBodyValidation__uset_body(this, jm_get_1__hS(l_hashMap, jgetf_NAME(BodyData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TitleBodyValidation__uset_titleValidation(this, TitleNotRequiredValidation__new_1(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TitleBodyValidation__m_isValid_0%(this%)
    Local l_isValid%, jt_0%, l_e%
    Repeat
        l_isValid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jr_str(jls_59fc27a74dc5514b), this, jgetf_IS_VALID(TitleBodyValidation__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidNotRequired_3__hSII(StringValidationUtil__s_getInstance_0(), TitleBodyValidation__uget_body(this), jgetf_MIN(BodyData__s_getInstance_0()), AbSqlData__sget_MAXBLOB()) = 0) Then
            l_isValid = 0
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(TitleBodyValidation__uget_titleValidation(this))) = 0) Then
            l_isValid = 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jr_concat(jr_str(jls_7681fb0effe19a39), jr_strOf(l_isValid)), this, jgetf_IS_VALID(TitleBodyValidation__uget_commonStrings(this)))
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
            jm_put_4__hSOSU(TitleBodyValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(TitleBodyValidation__uget_commonStrings(this)), l_e)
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
Function TitleBodyValidation__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_7f4a21638956877f))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jgetf_MIN(BodyData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_78bd243293fbdb31))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, AbSqlData__sget_MAXBLOB())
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
            jm_put_4__hSOSU(TitleBodyValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function TitleBodyValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TitleBodyValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function TitleBodyValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(TitleBodyValidation__uget_logUtil(this), jr_concat(jr_str(jls_4f7bb9b2edc3c039), TitleBodyValidation__uget_body(this)), this, jr_str(jls_6c85aec770558aea))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, jgetf_NAME(BodyData__s_getInstance_0()), TitleBodyValidation__uget_body(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(TitleBodyValidation__uget_titleValidation(this), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_0d2ab20986e451b6 "To Many Body Nodes"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_21bd01b747f6b3be "Constructor(hashmap)"
; jstr jls_4f7bb9b2edc3c039 "Title Body: "
; jstr jls_59fc27a74dc5514b "TitleBodyValidation"
; jstr jls_6c85aec770558aea "toXmlNode(document)"
; jstr jls_7681fb0effe19a39 "TitleBodyValidation: "
; jstr jls_78bd243293fbdb31 " or > "
; jstr jls_7f4a21638956877f "Error: Data submitted is < "
; jstr jls_8cfc0301386a7d1e "Constructor(document)"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

