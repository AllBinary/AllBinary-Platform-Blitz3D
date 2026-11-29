; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayPageData extends Object
; jfield PaymentGatewayPageData MAKEPAYMENT CHECKOUT SHIPPING SHIPPINGADDRESS SHIPPINGADDRESSACTION BILLINGADDRESS PAYMENT AUTHORIZE FINISH
Global PaymentGatewayPageData__sinit% = 0
Global PaymentGatewayPageData__sv_EXTENSION% = 0
Function PaymentGatewayPageData__sget_EXTENSION%()
    PaymentGatewayPageData__clinit()
    Return PaymentGatewayPageData__sv_EXTENSION
    Return 0
End Function
Function PaymentGatewayPageData__sset_EXTENSION%(v%)
    PaymentGatewayPageData__clinit()
    PaymentGatewayPageData__sv_EXTENSION = v
    Return v
    Return 0
End Function
Global PaymentGatewayPageData__sv_NAME% = 0
Function PaymentGatewayPageData__sget_NAME%()
    PaymentGatewayPageData__clinit()
    Return PaymentGatewayPageData__sv_NAME
    Return 0
End Function
Function PaymentGatewayPageData__sset_NAME%(v%)
    PaymentGatewayPageData__clinit()
    PaymentGatewayPageData__sv_NAME = v
    Return v
    Return 0
End Function
Global PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT% = 0
Function PaymentGatewayPageData__sget_FORWARDMAKEPAYMENT%()
    PaymentGatewayPageData__clinit()
    Return PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT
    Return 0
End Function
Function PaymentGatewayPageData__sset_FORWARDMAKEPAYMENT%(v%)
    PaymentGatewayPageData__clinit()
    PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT = v
    Return v
    Return 0
End Function
Global PaymentGatewayPageData__sv_PAYMENTOPTIONS% = 0
Function PaymentGatewayPageData__sget_PAYMENTOPTIONS%()
    PaymentGatewayPageData__clinit()
    Return PaymentGatewayPageData__sv_PAYMENTOPTIONS
    Return 0
End Function
Function PaymentGatewayPageData__sset_PAYMENTOPTIONS%(v%)
    PaymentGatewayPageData__clinit()
    PaymentGatewayPageData__sv_PAYMENTOPTIONS = v
    Return v
    Return 0
End Function
Global PaymentGatewayPageData__sv_STARTCHECKOUT% = 0
Function PaymentGatewayPageData__sget_STARTCHECKOUT%()
    PaymentGatewayPageData__clinit()
    Return PaymentGatewayPageData__sv_STARTCHECKOUT
    Return 0
End Function
Function PaymentGatewayPageData__sset_STARTCHECKOUT%(v%)
    PaymentGatewayPageData__clinit()
    PaymentGatewayPageData__sv_STARTCHECKOUT = v
    Return v
    Return 0
End Function
Function PaymentGatewayPageData__clinit%()
    If (PaymentGatewayPageData__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__sinit = 1
    Object__clinit()
    PaymentGatewayPageData__sv_EXTENSION = jr_str(jls_c8d2e5e91fa05f2f)
    PaymentGatewayPageData__sv_NAME = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    PaymentGatewayPageData__sv_FORWARDMAKEPAYMENT = jr_str(jls_4ed47a74c403a9f0)
    PaymentGatewayPageData__sv_PAYMENTOPTIONS = jr_concat(jr_str(jls_73b8683608e0390e), PaymentGatewayPageData__sget_EXTENSION())
    PaymentGatewayPageData__sv_STARTCHECKOUT = jr_concat(jr_str(jls_0d53cb984e5a96e2), PaymentGatewayPageData__sget_EXTENSION())
    Return 0
    Return 0
End Function
Function PaymentGatewayPageData__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayPageData__init_2%(this%, p_location%, p_paymentMethod%)
    Local l_location%, l_paymentMethod%, l_paymentMethodString%, l_stringBuffer%
    l_location = p_location
    l_paymentMethod = p_paymentMethod
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__initFields(this)
    l_paymentMethodString = jr_concat(PaymentGatewayPageData__sget_NAME(), l_paymentMethod)
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_location)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6d22da8957721d5c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_MAKEPAYMENT(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6ff063fbc860a797))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_CHECKOUT(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_ea9cf7e47ff33b2b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_SHIPPING(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_47e10f3f35c5ac1e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_SHIPPINGADDRESS(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_484ecb88e8dae0f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_SHIPPINGADDRESSACTION(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7fa63fd0a5388002))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_BILLINGADDRESS(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c453a4b8e8d98e82))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_PAYMENT(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7f83df9cd29577d5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_AUTHORIZE(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_paymentMethodString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bf9c0e5c3b4c3883))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayPageData__sget_EXTENSION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPageData__uset_FINISH(this, jm_toString_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayPageData__new_2%(p_location%, p_paymentMethod%)
    Local this%
    PaymentGatewayPageData__clinit()
    this = jnew(jcid_PaymentGatewayPageData, jsize_PaymentGatewayPageData)
    PaymentGatewayPageData__init_2(this, p_location, p_paymentMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0d53cb984e5a96e2 "StartCheckout"
; jstr jls_47e10f3f35c5ac1e "ShippingAddress"
; jstr jls_484ecb88e8dae0f7 "ShippingAddressAction"
; jstr jls_4ed47a74c403a9f0 "MakePayment.jsp"
; jstr jls_6d22da8957721d5c "MakePayment"
; jstr jls_6ff063fbc860a797 "Checkout"
; jstr jls_73b8683608e0390e "PaymentOptions"
; jstr jls_7f83df9cd29577d5 "Authorize"
; jstr jls_7fa63fd0a5388002 "BillingAddress"
; jstr jls_bf9c0e5c3b4c3883 "PaymentFinish"
; jstr jls_c453a4b8e8d98e82 "Payment"
; jstr jls_c8d2e5e91fa05f2f ".jsp"
; jstr jls_ea9cf7e47ff33b2b "Shipping"

