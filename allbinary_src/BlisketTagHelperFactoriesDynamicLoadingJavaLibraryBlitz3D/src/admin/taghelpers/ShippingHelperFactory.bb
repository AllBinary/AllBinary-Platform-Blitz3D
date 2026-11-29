; jpackage admin.taghelpers
; jclass ShippingHelperFactory extends Object implements TagHelperFactoryInterface
Global ShippingHelperFactory__sinit% = 0
Global ShippingHelperFactory__sv_CLASSNAME% = 0
Function ShippingHelperFactory__sget_CLASSNAME%()
    ShippingHelperFactory__clinit()
    Return ShippingHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function ShippingHelperFactory__sset_CLASSNAME%(v%)
    ShippingHelperFactory__clinit()
    ShippingHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global ShippingHelperFactory__sv_FACTORYNAME% = 0
Function ShippingHelperFactory__sget_FACTORYNAME%()
    ShippingHelperFactory__clinit()
    Return ShippingHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function ShippingHelperFactory__sset_FACTORYNAME%(v%)
    ShippingHelperFactory__clinit()
    ShippingHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function ShippingHelperFactory__clinit%()
    If (ShippingHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShippingHelperFactory__sinit = 1
    Object__clinit()
    ShippingHelperFactory__sv_CLASSNAME = jr_str(jls_2a2de4918a3026ca)
    ShippingHelperFactory__sv_FACTORYNAME = jr_str(jls_377b6c4f8e46f790)
    Return 0
    Return 0
End Function
Function ShippingHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingHelperFactory__new_0%()
    Local this%
    ShippingHelperFactory__clinit()
    this = jnew(jcid_ShippingHelperFactory, jsize_ShippingHelperFactory)
    ShippingHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(ShippingHelperFactory__uget_FACTORYNAME(this), ShippingHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_2a2de4918a3026ca "admin.taghelpers.ShippingHelper"
; jstr jls_377b6c4f8e46f790 "ShippingHelperFactory"

