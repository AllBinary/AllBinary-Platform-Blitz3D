; jpackage org.allbinary.business.user.commerce.money.payment.transaction
; jclass PaymentTransactionData extends Object
Global PaymentTransactionData__sinit% = 0
Global PaymentTransactionData__sv_NAME% = 0
Function PaymentTransactionData__sget_NAME%()
    PaymentTransactionData__clinit()
    Return PaymentTransactionData__sv_NAME
    Return 0
End Function
Function PaymentTransactionData__sset_NAME%(v%)
    PaymentTransactionData__clinit()
    PaymentTransactionData__sv_NAME = v
    Return v
    Return 0
End Function
Function PaymentTransactionData__clinit%()
    If (PaymentTransactionData__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionData__sinit = 1
    Object__clinit()
    PaymentTransactionData__sv_NAME = jr_str(jls_080b04e1ea46ab56)
    Return 0
    Return 0
End Function
Function PaymentTransactionData__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTransactionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionData__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentTransactionData__new_0%()
    Local this%
    PaymentTransactionData__clinit()
    this = jnew(jcid_PaymentTransactionData, jsize_PaymentTransactionData)
    PaymentTransactionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_080b04e1ea46ab56 "PAYMENTTRANSACTION_NAME"

