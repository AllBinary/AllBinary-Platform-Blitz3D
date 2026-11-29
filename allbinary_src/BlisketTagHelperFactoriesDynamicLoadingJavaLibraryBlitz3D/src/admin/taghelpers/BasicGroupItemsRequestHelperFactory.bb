; jpackage admin.taghelpers
; jclass BasicGroupItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global BasicGroupItemsRequestHelperFactory__sinit% = 0
Global BasicGroupItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function BasicGroupItemsRequestHelperFactory__sget_CLASSNAME%()
    BasicGroupItemsRequestHelperFactory__clinit()
    Return BasicGroupItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    BasicGroupItemsRequestHelperFactory__clinit()
    BasicGroupItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasicGroupItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function BasicGroupItemsRequestHelperFactory__sget_FACTORYNAME%()
    BasicGroupItemsRequestHelperFactory__clinit()
    Return BasicGroupItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    BasicGroupItemsRequestHelperFactory__clinit()
    BasicGroupItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__clinit%()
    If (BasicGroupItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    BasicGroupItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_2f4e1f0d20d70f66)
    BasicGroupItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_f2913f736ad2bb52)
    Return 0
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__new_0%()
    Local this%
    BasicGroupItemsRequestHelperFactory__clinit()
    this = jnew(jcid_BasicGroupItemsRequestHelperFactory, jsize_BasicGroupItemsRequestHelperFactory)
    BasicGroupItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGroupItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasicGroupItemsRequestHelperFactory__uget_FACTORYNAME(this), BasicGroupItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_2f4e1f0d20d70f66 "admin.taghelpers.BasicGroupItemsRequestHelper"
; jstr jls_f2913f736ad2bb52 "BasicGroupItemsRequestHelperFactory"

