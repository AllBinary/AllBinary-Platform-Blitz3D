; jpackage admin.taghelpers
; jclass PaymentHelperFactory extends Object implements TagHelperFactoryInterface
Global PaymentHelperFactory__sinit% = 0
Global PaymentHelperFactory__sv_CLASSNAME% = 0
Function PaymentHelperFactory__sget_CLASSNAME%()
    PaymentHelperFactory__clinit()
    Return PaymentHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PaymentHelperFactory__sset_CLASSNAME%(v%)
    PaymentHelperFactory__clinit()
    PaymentHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PaymentHelperFactory__sv_FACTORYNAME% = 0
Function PaymentHelperFactory__sget_FACTORYNAME%()
    PaymentHelperFactory__clinit()
    Return PaymentHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PaymentHelperFactory__sset_FACTORYNAME%(v%)
    PaymentHelperFactory__clinit()
    PaymentHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PaymentHelperFactory__clinit%()
    If (PaymentHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentHelperFactory__sinit = 1
    Object__clinit()
    PaymentHelperFactory__sv_CLASSNAME = jr_str(jls_e9f5c8356fb9f1ca)
    PaymentHelperFactory__sv_FACTORYNAME = jr_str(jls_c393c0ed218d5a53)
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentHelperFactory__new_0%()
    Local this%
    PaymentHelperFactory__clinit()
    this = jnew(jcid_PaymentHelperFactory, jsize_PaymentHelperFactory)
    PaymentHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PaymentHelperFactory__uget_FACTORYNAME(this), PaymentHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_c393c0ed218d5a53 "PaymentHelperFactory"
; jstr jls_e9f5c8356fb9f1ca "admin.taghelpers.PaymentHelper"

