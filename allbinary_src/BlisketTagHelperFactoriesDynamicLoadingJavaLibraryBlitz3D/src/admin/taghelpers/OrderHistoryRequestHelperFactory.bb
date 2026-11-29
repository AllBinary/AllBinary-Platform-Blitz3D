; jpackage admin.taghelpers
; jclass OrderHistoryRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global OrderHistoryRequestHelperFactory__sinit% = 0
Global OrderHistoryRequestHelperFactory__sv_CLASSNAME% = 0
Function OrderHistoryRequestHelperFactory__sget_CLASSNAME%()
    OrderHistoryRequestHelperFactory__clinit()
    Return OrderHistoryRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__sset_CLASSNAME%(v%)
    OrderHistoryRequestHelperFactory__clinit()
    OrderHistoryRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global OrderHistoryRequestHelperFactory__sv_FACTORYNAME% = 0
Function OrderHistoryRequestHelperFactory__sget_FACTORYNAME%()
    OrderHistoryRequestHelperFactory__clinit()
    Return OrderHistoryRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__sset_FACTORYNAME%(v%)
    OrderHistoryRequestHelperFactory__clinit()
    OrderHistoryRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__clinit%()
    If (OrderHistoryRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelperFactory__sinit = 1
    Object__clinit()
    OrderHistoryRequestHelperFactory__sv_CLASSNAME = jr_str(jls_83734e95338c87d0)
    OrderHistoryRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_6ce34f6af8816ebb)
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__new_0%()
    Local this%
    OrderHistoryRequestHelperFactory__clinit()
    this = jnew(jcid_OrderHistoryRequestHelperFactory, jsize_OrderHistoryRequestHelperFactory)
    OrderHistoryRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(OrderHistoryRequestHelperFactory__uget_FACTORYNAME(this), OrderHistoryRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_6ce34f6af8816ebb "OrderHistoryRequestHelperFactory"
; jstr jls_83734e95338c87d0 "admin.taghelpers.OrderHistoryRequestHelper"

