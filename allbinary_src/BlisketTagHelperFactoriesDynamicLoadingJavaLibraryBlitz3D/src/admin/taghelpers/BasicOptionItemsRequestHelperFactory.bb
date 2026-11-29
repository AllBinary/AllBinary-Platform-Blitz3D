; jpackage admin.taghelpers
; jclass BasicOptionItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global BasicOptionItemsRequestHelperFactory__sinit% = 0
Global BasicOptionItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function BasicOptionItemsRequestHelperFactory__sget_CLASSNAME%()
    BasicOptionItemsRequestHelperFactory__clinit()
    Return BasicOptionItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    BasicOptionItemsRequestHelperFactory__clinit()
    BasicOptionItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasicOptionItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function BasicOptionItemsRequestHelperFactory__sget_FACTORYNAME%()
    BasicOptionItemsRequestHelperFactory__clinit()
    Return BasicOptionItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    BasicOptionItemsRequestHelperFactory__clinit()
    BasicOptionItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__clinit%()
    If (BasicOptionItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    BasicOptionItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_fd90f3e69cfebdd6)
    BasicOptionItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_d31ec78f95fdb559)
    Return 0
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__new_0%()
    Local this%
    BasicOptionItemsRequestHelperFactory__clinit()
    this = jnew(jcid_BasicOptionItemsRequestHelperFactory, jsize_BasicOptionItemsRequestHelperFactory)
    BasicOptionItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicOptionItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasicOptionItemsRequestHelperFactory__uget_FACTORYNAME(this), BasicOptionItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_d31ec78f95fdb559 "BasicOptionItemsRequestHelperFactory"
; jstr jls_fd90f3e69cfebdd6 "admin.taghelpers.BasicOptionItemsRequestHelper"

