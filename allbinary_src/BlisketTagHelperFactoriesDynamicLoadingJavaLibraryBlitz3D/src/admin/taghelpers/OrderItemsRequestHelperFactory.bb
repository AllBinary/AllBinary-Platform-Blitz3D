; jpackage admin.taghelpers
; jclass OrderItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global OrderItemsRequestHelperFactory__sinit% = 0
Global OrderItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function OrderItemsRequestHelperFactory__sget_CLASSNAME%()
    OrderItemsRequestHelperFactory__clinit()
    Return OrderItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function OrderItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    OrderItemsRequestHelperFactory__clinit()
    OrderItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global OrderItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function OrderItemsRequestHelperFactory__sget_FACTORYNAME%()
    OrderItemsRequestHelperFactory__clinit()
    Return OrderItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function OrderItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    OrderItemsRequestHelperFactory__clinit()
    OrderItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function OrderItemsRequestHelperFactory__clinit%()
    If (OrderItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    OrderItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_07a845de02287ad5)
    OrderItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_b70af9a86e623184)
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderItemsRequestHelperFactory__new_0%()
    Local this%
    OrderItemsRequestHelperFactory__clinit()
    this = jnew(jcid_OrderItemsRequestHelperFactory, jsize_OrderItemsRequestHelperFactory)
    OrderItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(OrderItemsRequestHelperFactory__uget_FACTORYNAME(this), OrderItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_07a845de02287ad5 "admin.taghelpers.OrderItemsRequestHelper"
; jstr jls_b70af9a86e623184 "OrderItemsRequestHelperFactory"

