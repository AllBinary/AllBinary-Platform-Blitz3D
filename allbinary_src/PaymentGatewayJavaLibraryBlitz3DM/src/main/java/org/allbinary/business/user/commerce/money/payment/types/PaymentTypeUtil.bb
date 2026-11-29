; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass PaymentTypeUtil extends Object
; jfield PaymentTypeUtil logUtil commonStrings PAYMENTGATEWAYFILEPATHSTRING SHIPPINGMETHODSFILENAME defaultName paymentTypeVector
Global PaymentTypeUtil__sinit% = 0
Global PaymentTypeUtil__sv_instance% = 0
Function PaymentTypeUtil__sget_instance%()
    PaymentTypeUtil__clinit()
    Return PaymentTypeUtil__sv_instance
    Return 0
End Function
Function PaymentTypeUtil__sset_instance%(v%)
    PaymentTypeUtil__clinit()
    PaymentTypeUtil__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentTypeUtil__clinit%()
    If (PaymentTypeUtil__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__sinit = 1
    Object__clinit()
    PaymentTypeUtil__sv_instance = PaymentTypeUtil__new_0()
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__initFields%(this%)
    PaymentTypeUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__uset_SHIPPINGMETHODSFILENAME(this, jr_str(jls_e5abf6086302b389))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__uset_defaultName(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__uset_paymentTypeVector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__s_getInstance_0%()
    PaymentTypeUtil__clinit()
    Return PaymentTypeUtil__sget_instance()
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__init_0%(this%)
    Local l_stringBuffer%, l_sep%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__initFields(this)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sep = jgetf_SEPARATOR(AbPathData__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3d517f8924ac7fd0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ee11cbb19052e40b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6aaa79f7e3e6513a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9726255eec083aa5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f83c2a85d972a892))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3e21ab62fb174003))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_sep)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTypeUtil__uset_PAYMENTGATEWAYFILEPATHSTRING(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__new_0%()
    Local this%
    PaymentTypeUtil__clinit()
    this = jnew(jcid_PaymentTypeUtil, jsize_PaymentTypeUtil)
    PaymentTypeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTypeUtil__m_add_1__pO%(this%, p_paymentType%)
    Local l_paymentType%
    l_paymentType = p_paymentType
    jm_add_1__hO(PaymentTypeUtil__uget_paymentTypeVector(this), l_paymentType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__m_get_1__pS%(this%, p_paymentTypeString%)
    Local l_paymentTypeString%, l_size%, l_i%, jfirst_N72947%, l_paymentType%
    l_paymentTypeString = p_paymentTypeString
    l_size = jm_size_0(PaymentTypeUtil__uget_paymentTypeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N72947 = 1
    Repeat
        If (Not jfirst_N72947) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N72947 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_paymentType = jm_get_1__hI(PaymentTypeUtil__uget_paymentTypeVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(jm_getBasicPaymentType_0(l_paymentType)), l_paymentTypeString) = 0) Then
            Return l_paymentType
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_concat(jr_str(jls_fd79aeae757566bb), l_paymentTypeString)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__m_initDefault_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_stringBuffer%, l_abPath%, l_data%, l_document%, l_nodeList%, l_index%
    Local jfirst_N73966%, l_node%, l_defaultPaymentGatewayNode%, l_defaultPaymentGatewayNodeValue%
    l_storeName = p_storeName
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PaymentTypeUtil__uget_logUtil(this), jr_concat(jr_str(jls_56860b88c666ab7a), PaymentTypeUtil__uget_defaultName(this)), this, jr_str(jls_55daa5719eb28b64))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), PaymentTypeUtil__uget_defaultName(this)) <> 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, URLGLOBALS__s_getMainPath_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_XSLPATH(FREEBLISKET_PATH_GLOBALS__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_storeName)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SEPARATOR(AbPathData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, PaymentTypeUtil__uget_PAYMENTGATEWAYFILEPATHSTRING(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_abPath = AbPath__new_2(jm_toString_0(l_stringBuffer), PaymentTypeUtil__uget_SHIPPINGMETHODSFILENAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_data = jm_get_1__hO(CryptFileReader__new_2(jgetf_UNCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0()), jgetf_ENCRYPTED_EXTENSION(TransformInfoObjectConfigData__s_getInstance_0())), l_abPath)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_document = DomDocumentHelper__s_create_1__hS(l_data)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_nodeList = jm_getElementsByTagName_1__hS(l_document, PaymentGatewaysData__sget_NAME())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N73966 = 1
        Repeat
            If (Not jfirst_N73966) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73966 = 0
            If (Not (l_index < jm_getLength_0(l_nodeList))) Then
                Exit
            EndIf
            l_node = jm_item_1__hI(l_nodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_defaultPaymentGatewayNode = DomSearchHelper__s_getNode_2__hSU(jgetf_DEFAULT(EntryData__s_getInstance_0()), jm_getChildNodes_0(l_node))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_defaultPaymentGatewayNodeValue = DomNodeHelper__s_getTextNodeValue_1__hO(l_defaultPaymentGatewayNode)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(PaymentTypeUtil__uget_logUtil(this), jr_concat(jr_str(jls_9d61da70202b9635), l_defaultPaymentGatewayNodeValue), this, jr_str(jls_55daa5719eb28b64))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_defaultPaymentGatewayNodeValue) = 0) Then
                PaymentTypeUtil__uset_defaultName(this, l_defaultPaymentGatewayNodeValue)
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__m_getDefault_1__pS%(this%, p_storeName%)
    Local l_storeName%
    l_storeName = p_storeName
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PaymentTypeUtil__uget_logUtil(this), jgetf_START(PaymentTypeUtil__uget_commonStrings(this)), this, jr_str(jls_a330146eb288a355))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initDefault_1__hS(this, l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), PaymentTypeUtil__uget_defaultName(this)) = 0) Then
        Return jm_get_1__hS(this, PaymentTypeUtil__uget_defaultName(this))
    EndIf
    jthrow(Exception__new_1(jr_concat(jr_str(jls_7d3ef63525864023), PaymentTypeUtil__uget_defaultName(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__m_isContain_1__pO%(this%, p_paymentType%)
    Local l_paymentType%
    l_paymentType = p_paymentType
    Return jm_contains_1__hO(PaymentTypeUtil__uget_paymentTypeVector(this), l_paymentType)
    Return 0
    Return 0
End Function
Function PaymentTypeUtil__m_difference_1__pO%(this%, p_a_PaymentTypeVector%)
    Local l_a_PaymentTypeVector%, l_diff%, l_size%, l_i%, jfirst_N74984%, l_paymentType%
    l_a_PaymentTypeVector = p_a_PaymentTypeVector
    l_diff = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(PaymentTypeUtil__uget_paymentTypeVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N74984 = 1
    Repeat
        If (Not jfirst_N74984) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N74984 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_paymentType = jm_get_1__hI(PaymentTypeUtil__uget_paymentTypeVector(this), l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hO(l_a_PaymentTypeVector, l_paymentType) = 0) Then
            jm_add_1__hO(l_diff, l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_diff
    Return 0
    Return 0
End Function
; jstr jls_3d517f8924ac7fd0 "generic"
; jstr jls_3e21ab62fb174003 "gateway"
; jstr jls_55daa5719eb28b64 "initDefault"
; jstr jls_56860b88c666ab7a "initDefault Payment: "
; jstr jls_6aaa79f7e3e6513a "commerce"
; jstr jls_7d3ef63525864023 "No Default: "
; jstr jls_9726255eec083aa5 "money"
; jstr jls_9d61da70202b9635 "DefaultPaymentGatewayNodeValue: "
; jstr jls_a330146eb288a355 "getDefault"
; jstr jls_e5abf6086302b389 "paymentGatewayTypes.xml"
; jstr jls_ee11cbb19052e40b "user"
; jstr jls_f83c2a85d972a892 "payment"
; jstr jls_fd79aeae757566bb "Unknown PaymentType: "

