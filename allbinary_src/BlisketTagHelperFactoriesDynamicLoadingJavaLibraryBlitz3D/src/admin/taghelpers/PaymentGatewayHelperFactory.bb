; jpackage admin.taghelpers
; jclass PaymentGatewayHelperFactory extends Object implements TagHelperFactoryInterface
Global PaymentGatewayHelperFactory__sinit% = 0
Global PaymentGatewayHelperFactory__sv_CLASSNAME% = 0
Function PaymentGatewayHelperFactory__sget_CLASSNAME%()
    PaymentGatewayHelperFactory__clinit()
    Return PaymentGatewayHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PaymentGatewayHelperFactory__sset_CLASSNAME%(v%)
    PaymentGatewayHelperFactory__clinit()
    PaymentGatewayHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PaymentGatewayHelperFactory__sv_FACTORYNAME% = 0
Function PaymentGatewayHelperFactory__sget_FACTORYNAME%()
    PaymentGatewayHelperFactory__clinit()
    Return PaymentGatewayHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PaymentGatewayHelperFactory__sset_FACTORYNAME%(v%)
    PaymentGatewayHelperFactory__clinit()
    PaymentGatewayHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PaymentGatewayHelperFactory__clinit%()
    If (PaymentGatewayHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayHelperFactory__sinit = 1
    Object__clinit()
    PaymentGatewayHelperFactory__sv_CLASSNAME = jr_str(jls_4a8d77dcbf24a538)
    PaymentGatewayHelperFactory__sv_FACTORYNAME = jr_str(jls_e0549c331c449781)
    Return 0
    Return 0
End Function
Function PaymentGatewayHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayHelperFactory__new_0%()
    Local this%
    PaymentGatewayHelperFactory__clinit()
    this = jnew(jcid_PaymentGatewayHelperFactory, jsize_PaymentGatewayHelperFactory)
    PaymentGatewayHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PaymentGatewayHelperFactory__uget_FACTORYNAME(this), PaymentGatewayHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_4a8d77dcbf24a538 "admin.taghelpers.PaymentGatewayHelper"
; jstr jls_e0549c331c449781 "PaymentGatewayFactory"

