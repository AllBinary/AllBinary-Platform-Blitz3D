; jpackage admin.taghelpers
; jclass BillingAddressHelperFactory extends Object implements TagHelperFactoryInterface
Global BillingAddressHelperFactory__sinit% = 0
Global BillingAddressHelperFactory__sv_CLASSNAME% = 0
Function BillingAddressHelperFactory__sget_CLASSNAME%()
    BillingAddressHelperFactory__clinit()
    Return BillingAddressHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BillingAddressHelperFactory__sset_CLASSNAME%(v%)
    BillingAddressHelperFactory__clinit()
    BillingAddressHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BillingAddressHelperFactory__sv_FACTORYNAME% = 0
Function BillingAddressHelperFactory__sget_FACTORYNAME%()
    BillingAddressHelperFactory__clinit()
    Return BillingAddressHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BillingAddressHelperFactory__sset_FACTORYNAME%(v%)
    BillingAddressHelperFactory__clinit()
    BillingAddressHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BillingAddressHelperFactory__clinit%()
    If (BillingAddressHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressHelperFactory__sinit = 1
    Object__clinit()
    BillingAddressHelperFactory__sv_CLASSNAME = jr_str(jls_debc85f022f28275)
    BillingAddressHelperFactory__sv_FACTORYNAME = jr_str(jls_f9fd679d2677b341)
    Return 0
    Return 0
End Function
Function BillingAddressHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BillingAddressHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BillingAddressHelperFactory__new_0%()
    Local this%
    BillingAddressHelperFactory__clinit()
    this = jnew(jcid_BillingAddressHelperFactory, jsize_BillingAddressHelperFactory)
    BillingAddressHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BillingAddressHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BillingAddressHelperFactory__uget_FACTORYNAME(this), BillingAddressHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_debc85f022f28275 "admin.taghelpers.BillingAddressHelper"
; jstr jls_f9fd679d2677b341 "BillingAddressHelperFactory"

