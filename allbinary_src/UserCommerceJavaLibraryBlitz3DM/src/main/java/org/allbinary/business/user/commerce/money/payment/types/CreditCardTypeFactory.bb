; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass CreditCardTypeFactory extends Object
; jfield CreditCardTypeFactory VISA MASTERCARD DISCOVER AMERICANEXPRESS
Global CreditCardTypeFactory__sinit% = 0
Global CreditCardTypeFactory__sv_instance% = 0
Function CreditCardTypeFactory__sget_instance%()
    CreditCardTypeFactory__clinit()
    Return CreditCardTypeFactory__sv_instance
    Return 0
End Function
Function CreditCardTypeFactory__sset_instance%(v%)
    CreditCardTypeFactory__clinit()
    CreditCardTypeFactory__sv_instance = v
    Return v
    Return 0
End Function
Function CreditCardTypeFactory__clinit%()
    If (CreditCardTypeFactory__sinit <> 0) Then
        Return 0
    EndIf
    CreditCardTypeFactory__sinit = 1
    Object__clinit()
    CreditCardTypeFactory__sv_instance = CreditCardTypeFactory__new_0()
    Return 0
    Return 0
End Function
Function CreditCardTypeFactory__initFields%(this%)
    CreditCardTypeFactory__uset_VISA(this, CreditCardType__new_1(jr_str(jls_89fc0d6fe12b0e0c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreditCardTypeFactory__uset_MASTERCARD(this, CreditCardType__new_1(jr_str(jls_2fe3351421d198ea)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreditCardTypeFactory__uset_DISCOVER(this, CreditCardType__new_1(jr_str(jls_abfc3a65538a6ec8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreditCardTypeFactory__uset_AMERICANEXPRESS(this, CreditCardType__new_1(jr_str(jls_49dedd4eb492ed17)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CreditCardTypeFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return CreditCardTypeFactory__initFields(this)
    Return 0
End Function
Function CreditCardTypeFactory__new_0%()
    Local this%
    CreditCardTypeFactory__clinit()
    this = jnew(jcid_CreditCardTypeFactory, jsize_CreditCardTypeFactory)
    CreditCardTypeFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreditCardTypeFactory__s_getInstance_0%()
    CreditCardTypeFactory__clinit()
    Return CreditCardTypeFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_2fe3351421d198ea "MasterCard"
; jstr jls_49dedd4eb492ed17 "AMX"
; jstr jls_89fc0d6fe12b0e0c "Visa"
; jstr jls_abfc3a65538a6ec8 "Discover"

