; jpackage admin.taghelpers
; jclass PaymentProcessHelperFactory extends Object implements TagHelperFactoryInterface
Global PaymentProcessHelperFactory__sinit% = 0
Global PaymentProcessHelperFactory__sv_CLASSNAME% = 0
Function PaymentProcessHelperFactory__sget_CLASSNAME%()
    PaymentProcessHelperFactory__clinit()
    Return PaymentProcessHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PaymentProcessHelperFactory__sset_CLASSNAME%(v%)
    PaymentProcessHelperFactory__clinit()
    PaymentProcessHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PaymentProcessHelperFactory__sv_FACTORYNAME% = 0
Function PaymentProcessHelperFactory__sget_FACTORYNAME%()
    PaymentProcessHelperFactory__clinit()
    Return PaymentProcessHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PaymentProcessHelperFactory__sset_FACTORYNAME%(v%)
    PaymentProcessHelperFactory__clinit()
    PaymentProcessHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PaymentProcessHelperFactory__clinit%()
    If (PaymentProcessHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentProcessHelperFactory__sinit = 1
    Object__clinit()
    PaymentProcessHelperFactory__sv_CLASSNAME = jr_str(jls_d2c563f9786e58d9)
    PaymentProcessHelperFactory__sv_FACTORYNAME = jr_str(jls_9ff3257037a07941)
    Return 0
    Return 0
End Function
Function PaymentProcessHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentProcessHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentProcessHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentProcessHelperFactory__new_0%()
    Local this%
    PaymentProcessHelperFactory__clinit()
    this = jnew(jcid_PaymentProcessHelperFactory, jsize_PaymentProcessHelperFactory)
    PaymentProcessHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentProcessHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PaymentProcessHelperFactory__uget_FACTORYNAME(this), PaymentProcessHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_9ff3257037a07941 "PaymentProcessFactory"
; jstr jls_d2c563f9786e58d9 "admin.taghelpers.PaymentProcessHelper"

