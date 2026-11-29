; jpackage org.allbinary.business.user.commerce.money.payment
; jclass PaymentException extends Exception
Global PaymentException__sinit% = 0
Function PaymentException__clinit%()
    If (PaymentException__sinit <> 0) Then
        Return 0
    EndIf
    PaymentException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function PaymentException__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentException__init_1%(this%, p_error%)
    Local l_error%
    l_error = p_error
    Exception__init_1(this, l_error)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentException__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentException__new_1%(p_error%)
    Local this%
    PaymentException__clinit()
    this = jnew(jcid_PaymentException, jsize_PaymentException)
    PaymentException__init_1(this, p_error)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

