; jpackage views.generic.payment
; jclass PaymentView extends HttpStoreComponentView implements DomNodeInterface
; jfield PaymentView logUtil
Global PaymentView__sinit% = 0
Function PaymentView__clinit%()
    If (PaymentView__sinit <> 0) Then
        Return 0
    EndIf
    PaymentView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function PaymentView__initFields%(this%)
    PaymentView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentView__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentView__new_1%(p_transformInfoInterface%)
    Local this%
    PaymentView__clinit()
    this = jnew(jcid_PaymentView, jsize_PaymentView)
    PaymentView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_paymentNode%, l_paymentVector%, l_size%, l_index%, jfirst_N71807%, l_payment%
    Local jt_0%, l_e%
    l_document = p_document
    Repeat
        l_paymentNode = jm_createElement_1__hU(l_document, PaymentData__sget_PAYMENT())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hO(l_document, l_paymentNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentVector = jm_get_1__hS(jm_getPaymentEntityInstance_0(PaymentEntityFactory__s_getInstance_0()), jm_getUserName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_paymentVector)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71807 = 1
        Repeat
            If (Not jfirst_N71807) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71807 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_payment = jm_get_1__hI(l_paymentVector, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendChild_1__hU(l_paymentNode, jm_toXmlNode_1__hO(l_payment, l_document))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_paymentNode
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentView__uget_logUtil(this), jgetf_FAILURE(PaymentView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function PaymentView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentView__m_view_0%(this%)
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
        l_error = jr_str(jls_5c5cdcfd9aa357ea)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentView__uget_logUtil(this), jgetf_EXCEPTION(PaymentView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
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
; jstr jls_5c5cdcfd9aa357ea "Failed to view Payment"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_e7d89f033c027be4 "view()"

