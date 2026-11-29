; jpackage admin.taghelpers
; jclass SpecialItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global SpecialItemsHelperFactory__sinit% = 0
Global SpecialItemsHelperFactory__sv_CLASSNAME% = 0
Function SpecialItemsHelperFactory__sget_CLASSNAME%()
    SpecialItemsHelperFactory__clinit()
    Return SpecialItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function SpecialItemsHelperFactory__sset_CLASSNAME%(v%)
    SpecialItemsHelperFactory__clinit()
    SpecialItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global SpecialItemsHelperFactory__sv_FACTORYNAME% = 0
Function SpecialItemsHelperFactory__sget_FACTORYNAME%()
    SpecialItemsHelperFactory__clinit()
    Return SpecialItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function SpecialItemsHelperFactory__sset_FACTORYNAME%(v%)
    SpecialItemsHelperFactory__clinit()
    SpecialItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function SpecialItemsHelperFactory__clinit%()
    If (SpecialItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    SpecialItemsHelperFactory__sinit = 1
    Object__clinit()
    SpecialItemsHelperFactory__sv_CLASSNAME = jr_str(jls_b9ab668346bdd257)
    SpecialItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_8b7c71b9a18d9072)
    Return 0
    Return 0
End Function
Function SpecialItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SpecialItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SpecialItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function SpecialItemsHelperFactory__new_0%()
    Local this%
    SpecialItemsHelperFactory__clinit()
    this = jnew(jcid_SpecialItemsHelperFactory, jsize_SpecialItemsHelperFactory)
    SpecialItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SpecialItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(SpecialItemsHelperFactory__uget_FACTORYNAME(this), SpecialItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_8b7c71b9a18d9072 "SpecialItemsHelperFactory"
; jstr jls_b9ab668346bdd257 "admin.taghelpers.SpecialItemsHelper"

