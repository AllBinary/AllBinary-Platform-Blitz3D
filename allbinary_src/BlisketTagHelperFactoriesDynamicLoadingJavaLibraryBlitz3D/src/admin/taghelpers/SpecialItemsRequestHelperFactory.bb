; jpackage admin.taghelpers
; jclass SpecialItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global SpecialItemsRequestHelperFactory__sinit% = 0
Global SpecialItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function SpecialItemsRequestHelperFactory__sget_CLASSNAME%()
    SpecialItemsRequestHelperFactory__clinit()
    Return SpecialItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    SpecialItemsRequestHelperFactory__clinit()
    SpecialItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global SpecialItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function SpecialItemsRequestHelperFactory__sget_FACTORYNAME%()
    SpecialItemsRequestHelperFactory__clinit()
    Return SpecialItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    SpecialItemsRequestHelperFactory__clinit()
    SpecialItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__clinit%()
    If (SpecialItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpecialItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    SpecialItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_cd8275f03f752bd0)
    SpecialItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_47537ad32845e9b1)
    Return 0
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__new_0%()
    Local this%
    SpecialItemsRequestHelperFactory__clinit()
    this = jnew(jcid_SpecialItemsRequestHelperFactory, jsize_SpecialItemsRequestHelperFactory)
    SpecialItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(SpecialItemsRequestHelperFactory__uget_FACTORYNAME(this), SpecialItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_47537ad32845e9b1 "SpecialItemsRequestHelperFactory"
; jstr jls_cd8275f03f752bd0 "admin.taghelpers.SpecialItemsRequestHelper"

