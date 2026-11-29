; jpackage admin.taghelpers
; jclass CustomItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global CustomItemsRequestHelperFactory__sinit% = 0
Global CustomItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function CustomItemsRequestHelperFactory__sget_CLASSNAME%()
    CustomItemsRequestHelperFactory__clinit()
    Return CustomItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function CustomItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    CustomItemsRequestHelperFactory__clinit()
    CustomItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global CustomItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function CustomItemsRequestHelperFactory__sget_FACTORYNAME%()
    CustomItemsRequestHelperFactory__clinit()
    Return CustomItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function CustomItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    CustomItemsRequestHelperFactory__clinit()
    CustomItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function CustomItemsRequestHelperFactory__clinit%()
    If (CustomItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CustomItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    CustomItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_300c1e18e7948139)
    CustomItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_e0c09bc76021b806)
    Return 0
    Return 0
End Function
Function CustomItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CustomItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CustomItemsRequestHelperFactory__new_0%()
    Local this%
    CustomItemsRequestHelperFactory__clinit()
    this = jnew(jcid_CustomItemsRequestHelperFactory, jsize_CustomItemsRequestHelperFactory)
    CustomItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CustomItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(CustomItemsRequestHelperFactory__uget_FACTORYNAME(this), CustomItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_300c1e18e7948139 "admin.taghelpers.CustomItemsRequestHelper"
; jstr jls_e0c09bc76021b806 "CustomItemsRequestHelperFactory"

