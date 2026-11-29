; jpackage admin.tags
; jclass PaymentTransactionResultTag extends TableTag
Global PaymentTransactionResultTag__sinit% = 0
Function PaymentTransactionResultTag__clinit%()
    If (PaymentTransactionResultTag__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionResultTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function PaymentTransactionResultTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTransactionResultTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionResultTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, PaymentTransactionResultHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, PaymentTransactionResultHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTransactionResultTag__new_0%()
    Local this%
    PaymentTransactionResultTag__clinit()
    this = jnew(jcid_PaymentTransactionResultTag, jsize_PaymentTransactionResultTag)
    PaymentTransactionResultTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

