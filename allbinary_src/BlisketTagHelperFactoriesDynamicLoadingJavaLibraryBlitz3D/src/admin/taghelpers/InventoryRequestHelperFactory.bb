; jpackage admin.taghelpers
; jclass InventoryRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global InventoryRequestHelperFactory__sinit% = 0
Global InventoryRequestHelperFactory__sv_CLASSNAME% = 0
Function InventoryRequestHelperFactory__sget_CLASSNAME%()
    InventoryRequestHelperFactory__clinit()
    Return InventoryRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function InventoryRequestHelperFactory__sset_CLASSNAME%(v%)
    InventoryRequestHelperFactory__clinit()
    InventoryRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global InventoryRequestHelperFactory__sv_FACTORYNAME% = 0
Function InventoryRequestHelperFactory__sget_FACTORYNAME%()
    InventoryRequestHelperFactory__clinit()
    Return InventoryRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function InventoryRequestHelperFactory__sset_FACTORYNAME%(v%)
    InventoryRequestHelperFactory__clinit()
    InventoryRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function InventoryRequestHelperFactory__clinit%()
    If (InventoryRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelperFactory__sinit = 1
    Object__clinit()
    InventoryRequestHelperFactory__sv_CLASSNAME = jr_str(jls_56c11e76cb92b935)
    InventoryRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_3cd9a34aa15feede)
    Return 0
    Return 0
End Function
Function InventoryRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryRequestHelperFactory__new_0%()
    Local this%
    InventoryRequestHelperFactory__clinit()
    this = jnew(jcid_InventoryRequestHelperFactory, jsize_InventoryRequestHelperFactory)
    InventoryRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(InventoryRequestHelperFactory__uget_FACTORYNAME(this), InventoryRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3cd9a34aa15feede "InventoryRequestHelperFactory"
; jstr jls_56c11e76cb92b935 "admin.taghelpers.InventoryRequestHelper"

