; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jclass PaymentTransactionInterfaceRequestFactory extends Object
; jfield PaymentTransactionInterfaceRequestFactory logUtil commonStrings
Global PaymentTransactionInterfaceRequestFactory__sinit% = 0
Global PaymentTransactionInterfaceRequestFactory__sv_instance% = 0
Function PaymentTransactionInterfaceRequestFactory__sget_instance%()
    PaymentTransactionInterfaceRequestFactory__clinit()
    Return PaymentTransactionInterfaceRequestFactory__sv_instance
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__sset_instance%(v%)
    PaymentTransactionInterfaceRequestFactory__clinit()
    PaymentTransactionInterfaceRequestFactory__sv_instance = v
    Return v
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__clinit%()
    If (PaymentTransactionInterfaceRequestFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceRequestFactory__sinit = 1
    Object__clinit()
    PaymentTransactionInterfaceRequestFactory__sv_instance = PaymentTransactionInterfaceRequestFactory__new_0()
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__initFields%(this%)
    PaymentTransactionInterfaceRequestFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceRequestFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__s_getInstance_0%()
    PaymentTransactionInterfaceRequestFactory__clinit()
    Return PaymentTransactionInterfaceRequestFactory__sget_instance()
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionInterfaceRequestFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__new_0%()
    Local this%
    PaymentTransactionInterfaceRequestFactory__clinit()
    this = jnew(jcid_PaymentTransactionInterfaceRequestFactory, jsize_PaymentTransactionInterfaceRequestFactory)
    PaymentTransactionInterfaceRequestFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTransactionInterfaceRequestFactory__m_getInstance_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%, l_pageContext%, l_httpServletRequest%
    Local l_command%, jt_0%, l_propertiesHashMap%, l_weblisketSession%, l_storeFrontInterface%
    Local l_order%, l_orderId%, l_orderHistoryEntityInterface%, l_orderReview%, l_orderPaymentInfo%
    Local l_paymentTransactionInterface%, jt_1%, l_e%
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        l_httpTransformInfoInterface = l_transformInfoInterface
        l_pageContext = jm_getPageContext_0(l_httpTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_httpServletRequest = jm_getRequest_0(l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_command = jm_getParameter_1__hS(l_httpServletRequest, GLOBALS2__sget_ADMINCOMMAND())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_command <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_command, GLOBALS2__sget_AUTHORIZEFORMEVALBODYONERROR()) = 0)
        EndIf
        If jt_0 Then
            Return jm_generateFromTestData_1__hO(this, l_transformInfoInterface)
        Else
            l_propertiesHashMap = jm_getPropertiesHashMap_0(l_httpTransformInfoInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_weblisketSession = WeblisketSession__new_2(l_propertiesHashMap, l_pageContext)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_weblisketSession))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_order = jm_getOrder_0(l_weblisketSession)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderId = jm_getId_0(l_order)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderHistoryEntityInterface = OrderHistoryEntityFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderReview = jm_getOrder_1__hS(l_orderHistoryEntityInterface, l_orderId)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_orderPaymentInfo = jm_getPaymentInfo_0(l_orderReview)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setTransactionType_1__hS(l_orderPaymentInfo, jm_toString_0(jgetf_SALE(TransactionTypeFactory__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setTenderType_1__hS(l_orderPaymentInfo, jm_toString_0(jgetf_CREDITCARD(TenderTypeFactory__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPaymentInfo_1__hO(l_orderReview, l_orderPaymentInfo)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENT(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(PaymentTransactionInterfaceRequestFactory__uget_logUtil(this), jm_getId_0(l_orderReview), this, jr_str(jls_7b1ac8c12b700fc2))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_paymentTransactionInterface = jm_getInstance_1__hO(PaymentTransactionInterfaceFactory__s_getInstance_0(), l_orderReview)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return l_paymentTransactionInterface
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENTERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentTransactionInterfaceRequestFactory__uget_logUtil(this), jgetf_EXCEPTION(PaymentTransactionInterfaceRequestFactory__uget_commonStrings(this)), this, jr_str(jls_7b1ac8c12b700fc2), l_e)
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
Function PaymentTransactionInterfaceRequestFactory__m_generateFromTestData_1__pO%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%, l_propertiesHashMap%, l_pageContext%
    Local l_weblisketSession%, l_storeFrontInterface%, l_httpServletRequest%, l_gatewayName%
    Local l_transactionType%, l_tenderType%, l_payment%, l_orderReview%, l_orderId%, jt_0%, l_account%
    Local l_expirationDate%, l_checkNumber%, l_driversLicense%, l_magneticInkCheckReader%, l_aba%
    Local l_accountType%, l_name%, l_street%, l_city%, l_state%, l_zip%, l_streetAddress%, l_email%
    Local l_amount%, l_paymentTransactionInterface%, jt_1%, l_e%
    l_transformInfoInterface = p_transformInfoInterface
    Repeat
        l_httpTransformInfoInterface = l_transformInfoInterface
        l_propertiesHashMap = jm_getPropertiesHashMap_0(l_httpTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pageContext = jm_getPageContext_0(l_httpTransformInfoInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_weblisketSession = WeblisketSession__new_2(l_propertiesHashMap, l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(l_weblisketSession))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_httpServletRequest = jm_getRequest_0(l_pageContext)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gatewayName = jm_getPaymentMethod_0(l_weblisketSession)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_gatewayName) <> 0) Then
            l_gatewayName = jm_getParameter_1__hS(l_httpServletRequest, jm_toString_0(PaymentGatewayData__sget_NAME()))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_transactionType = jm_getParameter_1__hS(l_httpServletRequest, PaymentData__sget_TRANSACTIONTYPE())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tenderType = jm_getParameter_1__hS(l_httpServletRequest, PaymentData__sget_TENDERTYPE())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_payment = Payment__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setTransactionType_1__hS(l_payment, l_transactionType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setTenderType_1__hS(l_payment, l_tenderType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderReview = OrderHistory__new_1(Basket__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setStoreName_1__hS(l_orderReview, jm_getName_0(l_storeFrontInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPaymentMethod_1__hS(l_orderReview, l_gatewayName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setUserName_1__hS(l_orderReview, jr_str(jls_ae2b1fca515949e5))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_orderId = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_d77322ac0c7d90b3))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_orderId = 0)
        If Not jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_orderId, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) = 0)
        EndIf
        If jt_0 Then
            l_orderId = jm_getNext_0(OrderIdGenerator__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setId_1__hS(l_orderReview, l_orderId)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_account = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_e268443e43d93dab))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_expirationDate = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_357727f0b1d2acc3))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_checkNumber = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_931aab20a600e849))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_driversLicense = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_a0a5d996060ee41b))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_magneticInkCheckReader = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_7ef2d9830d3dcc21))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_aba = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_79af87723dc295f9))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_accountType = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_642dd1f2cdf04937))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_name = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_b068931cc450442b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setName_1__hS(l_payment, l_name)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setNumber_1__hS(l_payment, l_account)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setExpiration_1__hS(l_payment, l_expirationDate)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setCheckNumber_1__hS(l_payment, l_checkNumber)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setDriversLicense_1__hS(l_payment, l_driversLicense)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setMagneticInkCheckReader_1__hS(l_payment, l_magneticInkCheckReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setAba_1__hS(l_payment, l_aba)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setAccountType_1__hS(l_payment, l_accountType)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_street = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_1f4a9685e37e4f94))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_city = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_4ed5d2eaed1a1fad))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_state = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_9ed39e2ea931586b))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_zip = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_adcdbd79a8d84175))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_streetAddress = StreetAddress__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setName_1__hS(l_streetAddress, l_name)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setStreet_1__hS(l_streetAddress, l_street)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setCity_1__hS(l_streetAddress, l_city)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setState_1__hS(l_streetAddress, l_state)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setCode_1__hS(l_streetAddress, l_zip)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_email = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_0c83f57c786a0b4a))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_amount = jm_getParameter_1__hS(l_httpServletRequest, jr_str(jls_e9f40e1f1d165868))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setTotal_1__hO(l_orderReview, Money__new_1(l_amount))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setBillingAddress_1__hO(l_orderReview, l_streetAddress)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_setId_1__hS(l_orderReview, l_orderId)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setPaymentInfo_1__hO(l_orderReview, l_payment)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentTransactionInterface = jm_getInstance_1__hO(PaymentTransactionInterfaceFactory__s_getInstance_0(), l_orderReview)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_paymentTransactionInterface
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_PAYMENTERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(PaymentTransactionInterfaceRequestFactory__uget_logUtil(this), jgetf_EXCEPTION(PaymentTransactionInterfaceRequestFactory__uget_commonStrings(this)), this, jr_str(jls_08b340d5abf4f71d), l_e)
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
; jstr jls_08b340d5abf4f71d "generatePaymentTransactionInterfaceFromTestData()"
; jstr jls_0c83f57c786a0b4a "email"
; jstr jls_1f4a9685e37e4f94 "street"
; jstr jls_357727f0b1d2acc3 "expirationDate"
; jstr jls_4ed5d2eaed1a1fad "city"
; jstr jls_642dd1f2cdf04937 "accountType"
; jstr jls_79af87723dc295f9 "aba"
; jstr jls_7b1ac8c12b700fc2 "getPaymentTransactionInterface()"
; jstr jls_7ef2d9830d3dcc21 "magneticInkCheckReader"
; jstr jls_931aab20a600e849 "checkNumber"
; jstr jls_9ed39e2ea931586b "state"
; jstr jls_a0a5d996060ee41b "driversLicense"
; jstr jls_adcdbd79a8d84175 "zip"
; jstr jls_ae2b1fca515949e5 "testing"
; jstr jls_b068931cc450442b "name"
; jstr jls_d77322ac0c7d90b3 "orderNumber"
; jstr jls_e268443e43d93dab "account"
; jstr jls_e9f40e1f1d165868 "amount"

