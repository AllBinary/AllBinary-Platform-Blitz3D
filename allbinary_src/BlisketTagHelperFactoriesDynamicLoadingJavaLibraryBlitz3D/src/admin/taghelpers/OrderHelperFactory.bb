; jpackage admin.taghelpers
; jclass OrderHelperFactory extends Object implements TagHelperFactoryInterface
Global OrderHelperFactory__sinit% = 0
Global OrderHelperFactory__sv_CLASSNAME% = 0
Function OrderHelperFactory__sget_CLASSNAME%()
    OrderHelperFactory__clinit()
    Return OrderHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function OrderHelperFactory__sset_CLASSNAME%(v%)
    OrderHelperFactory__clinit()
    OrderHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global OrderHelperFactory__sv_FACTORYNAME% = 0
Function OrderHelperFactory__sget_FACTORYNAME%()
    OrderHelperFactory__clinit()
    Return OrderHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function OrderHelperFactory__sset_FACTORYNAME%(v%)
    OrderHelperFactory__clinit()
    OrderHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function OrderHelperFactory__clinit%()
    If (OrderHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    OrderHelperFactory__sinit = 1
    Object__clinit()
    OrderHelperFactory__sv_CLASSNAME = jr_str(jls_b3d59912ef3d8dca)
    OrderHelperFactory__sv_FACTORYNAME = jr_str(jls_22132d759eb922cc)
    Return 0
    Return 0
End Function
Function OrderHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function OrderHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrderHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function OrderHelperFactory__new_0%()
    Local this%
    OrderHelperFactory__clinit()
    this = jnew(jcid_OrderHelperFactory, jsize_OrderHelperFactory)
    OrderHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrderHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(OrderHelperFactory__uget_FACTORYNAME(this), OrderHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_22132d759eb922cc "OrderHelperFactory"
; jstr jls_b3d59912ef3d8dca "admin.taghelpers.OrderHelper"

