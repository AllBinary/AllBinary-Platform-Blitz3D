; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass TransactionTypeFactory extends Object
; jfield TransactionTypeFactory SALE CREDIT AUTHORIZATION DELAYEDCAPTURE VOID INQUIRY
Global TransactionTypeFactory__sinit% = 0
Global TransactionTypeFactory__sv_instance% = 0
Function TransactionTypeFactory__sget_instance%()
    TransactionTypeFactory__clinit()
    Return TransactionTypeFactory__sv_instance
    Return 0
End Function
Function TransactionTypeFactory__sset_instance%(v%)
    TransactionTypeFactory__clinit()
    TransactionTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function TransactionTypeFactory__clinit%()
    If (TransactionTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__sinit = 1
    Object__clinit()
    TransactionTypeFactory__sv_instance = TransactionTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function TransactionTypeFactory__initFields%(this%)
    TransactionTypeFactory__uset_SALE(this, TransactionType__new_1(jr_str(jls_f2cd171bd4222028)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__uset_CREDIT(this, TransactionType__new_1(jr_str(jls_0a90b1bc4078f74b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__uset_AUTHORIZATION(this, TransactionType__new_1(jr_str(jls_9cd8a2455b1839ff)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__uset_DELAYEDCAPTURE(this, TransactionType__new_1(jr_str(jls_78b928e1624cbd3b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__uset_VOID(this, TransactionType__new_1(jr_str(jls_81ceb48a97844490)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionTypeFactory__uset_INQUIRY(this, TransactionType__new_1(jr_str(jls_41fff5bed96e5866)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TransactionTypeFactory__initFields(this)
    Return 0
End Function
Function TransactionTypeFactory__new_0%()
    Local this%
    TransactionTypeFactory__clinit()
    this = jnew(jcid_TransactionTypeFactory, jsize_TransactionTypeFactory)
    TransactionTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionTypeFactory__s_getInstance_0%()
    TransactionTypeFactory__clinit()
    Return TransactionTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0a90b1bc4078f74b "Credit"
; jstr jls_41fff5bed96e5866 "Inquiry"
; jstr jls_78b928e1624cbd3b "Delayed Capture"
; jstr jls_81ceb48a97844490 "Void"
; jstr jls_9cd8a2455b1839ff "Authorization"
; jstr jls_f2cd171bd4222028 "Sale"

