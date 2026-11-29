; jpackage admin.taghelpers
; jclass ShippingAddressHelperFactory extends Object implements TagHelperFactoryInterface
Global ShippingAddressHelperFactory__sinit% = 0
Global ShippingAddressHelperFactory__sv_CLASSNAME% = 0
Function ShippingAddressHelperFactory__sget_CLASSNAME%()
    ShippingAddressHelperFactory__clinit()
    Return ShippingAddressHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function ShippingAddressHelperFactory__sset_CLASSNAME%(v%)
    ShippingAddressHelperFactory__clinit()
    ShippingAddressHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global ShippingAddressHelperFactory__sv_FACTORYNAME% = 0
Function ShippingAddressHelperFactory__sget_FACTORYNAME%()
    ShippingAddressHelperFactory__clinit()
    Return ShippingAddressHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function ShippingAddressHelperFactory__sset_FACTORYNAME%(v%)
    ShippingAddressHelperFactory__clinit()
    ShippingAddressHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function ShippingAddressHelperFactory__clinit%()
    If (ShippingAddressHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelperFactory__sinit = 1
    Object__clinit()
    ShippingAddressHelperFactory__sv_CLASSNAME = jr_str(jls_c84609071b847dee)
    ShippingAddressHelperFactory__sv_FACTORYNAME = jr_str(jls_35871a81cd68d7c0)
    Return 0
    Return 0
End Function
Function ShippingAddressHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingAddressHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingAddressHelperFactory__new_0%()
    Local this%
    ShippingAddressHelperFactory__clinit()
    this = jnew(jcid_ShippingAddressHelperFactory, jsize_ShippingAddressHelperFactory)
    ShippingAddressHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(ShippingAddressHelperFactory__uget_FACTORYNAME(this), ShippingAddressHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_35871a81cd68d7c0 "ShippingAddressHelperFactory"
; jstr jls_c84609071b847dee "admin.taghelpers.ShippingAddressHelper"

