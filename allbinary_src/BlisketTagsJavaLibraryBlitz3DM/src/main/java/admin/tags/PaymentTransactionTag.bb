; jpackage admin.tags
; jclass PaymentTransactionTag extends TableTag
Global PaymentTransactionTag__sinit% = 0
Function PaymentTransactionTag__clinit%()
    If (PaymentTransactionTag__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionTag__sinit = 1
    TableTag__clinit()
    Return 0
    Return 0
End Function
Function PaymentTransactionTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTransactionTag__init_0%(this%)
    TableTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionTag__initFields(this)
    jm_setTagHelperFactory_1__hO(this, PaymentTransactionHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTagRequestHelperFactory_1__hO(this, PaymentTransactionHelperFactory__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentTransactionTag__new_0%()
    Local this%
    PaymentTransactionTag__clinit()
    this = jnew(jcid_PaymentTransactionTag, jsize_PaymentTransactionTag)
    PaymentTransactionTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

