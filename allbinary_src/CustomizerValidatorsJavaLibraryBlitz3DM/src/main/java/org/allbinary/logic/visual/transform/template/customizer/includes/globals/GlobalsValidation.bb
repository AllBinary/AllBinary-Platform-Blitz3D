; jpackage org.allbinary.logic.visual.transform.template.customizer.includes.globals
; jclass GlobalsValidation extends Validation implements DomNodeInterface
; jfield GlobalsValidation logUtil storeFrontInterface
Global GlobalsValidation__sinit% = 0
Function GlobalsValidation__clinit%()
    If (GlobalsValidation__sinit <> 0) Then
        Return 0
    EndIf
    GlobalsValidation__sinit = 1
    Validation__clinit()
    Return 0
    Return 0
End Function
Function GlobalsValidation__initFields%(this%)
    GlobalsValidation__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsValidation__init_1%(this%, p_storeName%)
    Local l_storeName%
    l_storeName = p_storeName
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GlobalsValidation__initFields(this)
    GlobalsValidation__uset_storeFrontInterface(this, StoreFrontFactory__s_getInstance_1__hS(l_storeName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsValidation__new_1%(p_storeName%)
    Local this%
    GlobalsValidation__clinit()
    this = jnew(jcid_GlobalsValidation, jsize_GlobalsValidation)
    GlobalsValidation__init_1(this, p_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GlobalsValidation__init_b_1%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Validation__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GlobalsValidation__initFields(this)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GlobalsValidation__new_b_1%(p_document%)
    Local this%
    GlobalsValidation__clinit()
    this = jnew(jcid_GlobalsValidation, jsize_GlobalsValidation)
    GlobalsValidation__init_b_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GlobalsValidation__m_isValid_0%(this%)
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
            jm_put_4__hSOSU(GlobalsValidation__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(GlobalsValidation__uget_commonStrings(this)), l_e)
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
Function GlobalsValidation__m_validationInfo_0%(this%)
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
            jm_put_4__hSOSU(GlobalsValidation__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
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
Function GlobalsValidation__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GlobalsValidation__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function GlobalsValidation__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = jm_createElement_1__hS(l_document, GlobalsData__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(StoreFrontView__new_1(GlobalsValidation__uget_storeFrontInterface(this)), l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

