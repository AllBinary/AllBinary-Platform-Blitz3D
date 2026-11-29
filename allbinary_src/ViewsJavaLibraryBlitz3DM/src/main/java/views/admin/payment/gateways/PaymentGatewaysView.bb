; jpackage views.admin.payment.gateways
; jclass PaymentGatewaysView extends HttpStoreComponentView implements DomNodeInterface
; jfield PaymentGatewaysView logUtil paymentGatewayVector
Global PaymentGatewaysView__sinit% = 0
Function PaymentGatewaysView__clinit%()
    If (PaymentGatewaysView__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewaysView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewaysView__initFields%(this%)
    PaymentGatewaysView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewaysView__init_2%(this%, p_transformInfoInterface%, p_gatewayVector%)
    Local l_transformInfoInterface%, l_gatewayVector%
    l_transformInfoInterface = p_transformInfoInterface
    l_gatewayVector = p_gatewayVector
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewaysView__initFields(this)
    PaymentGatewaysView__uset_paymentGatewayVector(this, l_gatewayVector)
    Return 0
    Return 0
End Function
Function PaymentGatewaysView__new_2%(p_transformInfoInterface%, p_gatewayVector%)
    Local this%
    PaymentGatewaysView__clinit()
    this = jnew(jcid_PaymentGatewaysView, jsize_PaymentGatewaysView)
    PaymentGatewaysView__init_2(this, p_transformInfoInterface, p_gatewayVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewaysView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_storeName%, l_paymentGatewaysNode%, l_size%, l_index%, jfirst_N71319%
    Local l_paymentType%, l_hashMap%, l_paymentGatewayNode%, jt_0%, l_e%
    l_document = p_document
    Repeat
        l_storeName = jm_getStoreName_0(jm_getTransformInfoInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentGatewaysNode = jm_createElement_1__hU(l_document, PaymentGatewaysData__sget_NAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(PaymentGatewaysView__uget_paymentGatewayVector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71319 = 1
        Repeat
            If (Not jfirst_N71319) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71319 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_paymentType = jm_get_1__hI(PaymentGatewaysView__uget_paymentGatewayVector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_hashMap = jm_toHashMap_0(l_paymentType)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(l_hashMap, jgetf_DEFAULT(EntryData__s_getInstance_0()), jm_getName_0(jm_getBasicPaymentType_0(jm_getDefault_1__hS(PaymentTypeUtil__s_getInstance_0(), l_storeName))))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGatewayNode = ModDomHelper__s_createNodeWithValueNodes_3__hOSO(l_document, jm_toString_0(PaymentGatewayData__sget_NAME()), l_hashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hO(l_paymentGatewaysNode, l_paymentGatewayNode)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_paymentGatewaysNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewaysView__uget_logUtil(this), jgetf_FAILURE(PaymentGatewaysView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewaysView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewaysView__m_view_0%(this%)
    Local jt_0%, l_e%, l_error%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_20ad1eb566e03c51)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentGatewaysView__uget_logUtil(this), jgetf_EXCEPTION(PaymentGatewaysView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_20ad1eb566e03c51 "Failed to view payment gateways"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

