; jpackage admin.taghelpers
; jclass OrderItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global OrderItemsHelperFactory__sinit% = 0
Global OrderItemsHelperFactory__sv_CLASSNAME% = 0
Function OrderItemsHelperFactory__sget_CLASSNAME%()
    OrderItemsHelperFactory__clinit()
    Return OrderItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function OrderItemsHelperFactory__sset_CLASSNAME%(v%)
    OrderItemsHelperFactory__clinit()
    OrderItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global OrderItemsHelperFactory__sv_FACTORYNAME% = 0
Function OrderItemsHelperFactory__sget_FACTORYNAME%()
    OrderItemsHelperFactory__clinit()
    Return OrderItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function OrderItemsHelperFactory__sset_FACTORYNAME%(v%)
    OrderItemsHelperFactory__clinit()
    OrderItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function OrderItemsHelperFactory__clinit%()
    If (OrderItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsHelperFactory__sinit = 1
    Object__clinit()
    OrderItemsHelperFactory__sv_CLASSNAME = jr_str(jls_38167361d704d695)
    OrderItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_d2f03ed5ef2a33ba)
    Return 0
    Return 0
End Function
Function OrderItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderItemsHelperFactory__new_0%()
    Local this%
    OrderItemsHelperFactory__clinit()
    this = jnew(jcid_OrderItemsHelperFactory, jsize_OrderItemsHelperFactory)
    OrderItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(OrderItemsHelperFactory__uget_FACTORYNAME(this), OrderItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_38167361d704d695 "admin.taghelpers.OrderItemsHelper"
; jstr jls_d2f03ed5ef2a33ba "OrderItemsHelperFactory"

