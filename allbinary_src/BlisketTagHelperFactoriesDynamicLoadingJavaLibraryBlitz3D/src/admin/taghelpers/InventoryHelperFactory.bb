; jpackage admin.taghelpers
; jclass InventoryHelperFactory extends Object implements TagHelperFactoryInterface
Global InventoryHelperFactory__sinit% = 0
Global InventoryHelperFactory__sv_CLASSNAME% = 0
Function InventoryHelperFactory__sget_CLASSNAME%()
    InventoryHelperFactory__clinit()
    Return InventoryHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function InventoryHelperFactory__sset_CLASSNAME%(v%)
    InventoryHelperFactory__clinit()
    InventoryHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global InventoryHelperFactory__sv_FACTORYNAME% = 0
Function InventoryHelperFactory__sget_FACTORYNAME%()
    InventoryHelperFactory__clinit()
    Return InventoryHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function InventoryHelperFactory__sset_FACTORYNAME%(v%)
    InventoryHelperFactory__clinit()
    InventoryHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function InventoryHelperFactory__clinit%()
    If (InventoryHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    InventoryHelperFactory__sinit = 1
    Object__clinit()
    InventoryHelperFactory__sv_CLASSNAME = jr_str(jls_5ad07ca1d8fb3cfd)
    InventoryHelperFactory__sv_FACTORYNAME = jr_str(jls_d825e0ddbf086dd9)
    Return 0
    Return 0
End Function
Function InventoryHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryHelperFactory__new_0%()
    Local this%
    InventoryHelperFactory__clinit()
    this = jnew(jcid_InventoryHelperFactory, jsize_InventoryHelperFactory)
    InventoryHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(InventoryHelperFactory__uget_FACTORYNAME(this), InventoryHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_5ad07ca1d8fb3cfd "admin.taghelpers.InventoryHelper"
; jstr jls_d825e0ddbf086dd9 "InventoryHelperFactory"

