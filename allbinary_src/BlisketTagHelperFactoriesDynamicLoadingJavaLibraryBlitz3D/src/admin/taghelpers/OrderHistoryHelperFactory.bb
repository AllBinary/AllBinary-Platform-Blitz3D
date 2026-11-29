; jpackage admin.taghelpers
; jclass OrderHistoryHelperFactory extends Object implements TagHelperFactoryInterface
Global OrderHistoryHelperFactory__sinit% = 0
Global OrderHistoryHelperFactory__sv_CLASSNAME% = 0
Function OrderHistoryHelperFactory__sget_CLASSNAME%()
    OrderHistoryHelperFactory__clinit()
    Return OrderHistoryHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function OrderHistoryHelperFactory__sset_CLASSNAME%(v%)
    OrderHistoryHelperFactory__clinit()
    OrderHistoryHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global OrderHistoryHelperFactory__sv_FACTORYNAME% = 0
Function OrderHistoryHelperFactory__sget_FACTORYNAME%()
    OrderHistoryHelperFactory__clinit()
    Return OrderHistoryHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function OrderHistoryHelperFactory__sset_FACTORYNAME%(v%)
    OrderHistoryHelperFactory__clinit()
    OrderHistoryHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function OrderHistoryHelperFactory__clinit%()
    If (OrderHistoryHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelperFactory__sinit = 1
    Object__clinit()
    OrderHistoryHelperFactory__sv_CLASSNAME = jr_str(jls_b3d4e4e9c243746c)
    OrderHistoryHelperFactory__sv_FACTORYNAME = jr_str(jls_207d7e9b8b7f8c68)
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHistoryHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHistoryHelperFactory__new_0%()
    Local this%
    OrderHistoryHelperFactory__clinit()
    this = jnew(jcid_OrderHistoryHelperFactory, jsize_OrderHistoryHelperFactory)
    OrderHistoryHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHistoryHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(OrderHistoryHelperFactory__uget_FACTORYNAME(this), OrderHistoryHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_207d7e9b8b7f8c68 "OrderHistoryHelperFactory"
; jstr jls_b3d4e4e9c243746c "admin.taghelpers.OrderHistoryHelper"

