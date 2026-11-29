; jpackage admin.taghelpers
; jclass PaymentTransactionResultHelperFactory extends Object implements TagHelperFactoryInterface
Global PaymentTransactionResultHelperFactory__sinit% = 0
Global PaymentTransactionResultHelperFactory__sv_CLASSNAME% = 0
Function PaymentTransactionResultHelperFactory__sget_CLASSNAME%()
    PaymentTransactionResultHelperFactory__clinit()
    Return PaymentTransactionResultHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__sset_CLASSNAME%(v%)
    PaymentTransactionResultHelperFactory__clinit()
    PaymentTransactionResultHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PaymentTransactionResultHelperFactory__sv_FACTORYNAME% = 0
Function PaymentTransactionResultHelperFactory__sget_FACTORYNAME%()
    PaymentTransactionResultHelperFactory__clinit()
    Return PaymentTransactionResultHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__sset_FACTORYNAME%(v%)
    PaymentTransactionResultHelperFactory__clinit()
    PaymentTransactionResultHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__clinit%()
    If (PaymentTransactionResultHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentTransactionResultHelperFactory__sinit = 1
    Object__clinit()
    PaymentTransactionResultHelperFactory__sv_CLASSNAME = jr_str(jls_8366faf76f95d1b0)
    PaymentTransactionResultHelperFactory__sv_FACTORYNAME = jr_str(jls_969a0c4d2c8e3a5e)
    Return 0
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentTransactionResultHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__new_0%()
    Local this%
    PaymentTransactionResultHelperFactory__clinit()
    this = jnew(jcid_PaymentTransactionResultHelperFactory, jsize_PaymentTransactionResultHelperFactory)
    PaymentTransactionResultHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentTransactionResultHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PaymentTransactionResultHelperFactory__uget_FACTORYNAME(this), PaymentTransactionResultHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_8366faf76f95d1b0 "admin.taghelpers.PaymentTransactionResultHelper"
; jstr jls_969a0c4d2c8e3a5e "PaymentTransactionResultFactory"

