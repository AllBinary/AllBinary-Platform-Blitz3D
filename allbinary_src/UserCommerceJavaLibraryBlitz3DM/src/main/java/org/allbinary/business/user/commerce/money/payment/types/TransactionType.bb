; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass TransactionType extends Object
; jfield TransactionType name
Global TransactionType__sinit% = 0
Function TransactionType__clinit%()
    If (TransactionType__sinit <> 0) Then
        Return 0
    EndIf
    TransactionType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransactionType__initFields%(this%)
    Return 0
    Return 0
End Function
Function TransactionType__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionType__initFields(this)
    TransactionType__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function TransactionType__new_1%(p_name%)
    Local this%
    TransactionType__clinit()
    this = jnew(jcid_TransactionType, jsize_TransactionType)
    TransactionType__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionType__m_isEqual_1__pO%(this%, p_transactionType%)
    Local l_transactionType%
    l_transactionType = p_transactionType
    If (jm_compareTo_1__hS(jm_toString_0(this), jm_toString_0(l_transactionType)) = 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionType__m_toString_0%(this%)
    Return TransactionType__uget_name(this)
    Return 0
    Return 0
End Function

