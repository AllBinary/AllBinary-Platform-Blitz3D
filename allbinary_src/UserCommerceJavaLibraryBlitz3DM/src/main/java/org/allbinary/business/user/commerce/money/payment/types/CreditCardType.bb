; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass CreditCardType extends Object
; jfield CreditCardType name
Global CreditCardType__sinit% = 0
Global CreditCardType__sv_MAXLEN% = 0
Function CreditCardType__sget_MAXLEN%()
    CreditCardType__clinit()
    Return CreditCardType__sv_MAXLEN
    Return 0
End Function
Function CreditCardType__sset_MAXLEN%(v%)
    CreditCardType__clinit()
    CreditCardType__sv_MAXLEN = v
    Return v
    Return 0
End Function
Function CreditCardType__clinit%()
    If (CreditCardType__sinit <> 0) Then
        Return 0
    EndIf
    CreditCardType__sinit = 1
    Object__clinit()
    CreditCardType__sv_MAXLEN = 19
    Return 0
    Return 0
End Function
Function CreditCardType__initFields%(this%)
    Return 0
    Return 0
End Function
Function CreditCardType__init_1%(this%, p_cardType%)
    Local l_cardType%
    l_cardType = p_cardType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CreditCardType__initFields(this)
    CreditCardType__uset_name(this, l_cardType)
    Return 0
    Return 0
End Function
Function CreditCardType__new_1%(p_cardType%)
    Local this%
    CreditCardType__clinit()
    this = jnew(jcid_CreditCardType, jsize_CreditCardType)
    CreditCardType__init_1(this, p_cardType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CreditCardType__m_toString_0%(this%)
    Return CreditCardType__uget_name(this)
    Return 0
    Return 0
End Function

