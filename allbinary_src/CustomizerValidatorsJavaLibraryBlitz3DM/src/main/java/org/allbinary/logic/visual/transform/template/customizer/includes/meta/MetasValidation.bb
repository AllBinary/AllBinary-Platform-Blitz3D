; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.meta
; jclass MetasValidation extends Validation implements DomNodeInterface
; jfield MetasValidation logUtil storeFrontInterface metaValidationVector
Global MetasValidation__sinit% = 0
Function MetasValidation__clinit%()
    If (MetasValidation__sinit <> 0) Then
        Return 0
    EndIf
    MetasValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function MetasValidation__initFields%(this%)
    MetasValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MetasValidation__init_1%(this%, p_storeName%)
    Local l_storeName%, l_contentValue%, l_keywordsMetaValidation%, l_abstractMetaValidation%
    Local l_descriptionMetaValidation%
    l_storeName = p_storeName
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MetasValidation__initFields(this)
    MetasValidation__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MetasValidation__uset_metaValidationVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_contentValue = jr_concat(jm_getName_0(MetasValidation__uget_storeFrontInterface(this)), jr_str(jls_ddd996dc2c960868))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keywordsMetaValidation = MetaValidation__new_4(jgetf_NAME(HtmlMetaAttributeDataFactory__s_getInstance_0()), jr_str(jls_867343577fa1f33c), jgetf_KEYWORDS(HtmlMetaAttributeValuesData__s_getInstance_0()), l_contentValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_abstractMetaValidation = MetaValidation__new_4(jgetf_NAME(HtmlMetaAttributeDataFactory__s_getInstance_0()), jr_str(jls_e353dbe42c8654f3), jgetf_ABSTRACT(HtmlMetaAttributeValuesData__s_getInstance_0()), l_contentValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_descriptionMetaValidation = MetaValidation__new_4(jgetf_NAME(HtmlMetaAttributeDataFactory__s_getInstance_0()), jr_str(jls_b5a7adde1af5c87d), jgetf_DESCRIPTION(HtmlMetaAttributeValuesData__s_getInstance_0()), l_contentValue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MetasValidation__uget_metaValidationVector(this), l_keywordsMetaValidation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MetasValidation__uget_metaValidationVector(this), l_abstractMetaValidation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MetasValidation__uget_metaValidationVector(this), l_descriptionMetaValidation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MetasValidation__new_1%(p_storeName%)
    Local this%
    MetasValidation__clinit()
    this = jnew(jcid_MetasValidation, jsize_MetasValidation)
    MetasValidation__init_1(this, p_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MetasValidation__init_b_1%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MetasValidation__initFields(this)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MetasValidation__new_b_1%(p_document%)
    Local this%
    MetasValidation__clinit()
    this = jnew(jcid_MetasValidation, jsize_MetasValidation)
    MetasValidation__init_b_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MetasValidation__m_isValid_0%(this%)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(MetasValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(MetasValidation__uget_commonStrings(this)), l_e)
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
Function MetasValidation__m_validationInfo_0%(this%)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(MetasValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function MetasValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function MetasValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function MetasValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%, l_metaArray%, l_size%, l_i%, jfirst_N73285%, l_metaValidation%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, jgetf_NAME(HtmlMetasData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_metaArray = jm_toArrayType_1__hA(MetasValidation__uget_metaValidationVector(this), jr_newArray(jm_size_0(MetasValidation__uget_metaValidationVector(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_metaArray)
    l_i = 0
    jfirst_N73285 = 1
    Repeat
        If (Not jfirst_N73285) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N73285 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_metaValidation = jr_aget(l_metaArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_metaValidation, l_document))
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
; jstr jls_867343577fa1f33c "Keywords"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_b5a7adde1af5c87d "Description"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ddd996dc2c960868 " E-Commerce Site"
; jstr jls_e353dbe42c8654f3 "Abstract"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

