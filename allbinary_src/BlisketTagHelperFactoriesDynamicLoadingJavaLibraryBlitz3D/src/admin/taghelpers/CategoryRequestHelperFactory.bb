; jpackage admin.taghelpers
; jclass CategoryRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global CategoryRequestHelperFactory__sinit% = 0
Global CategoryRequestHelperFactory__sv_CLASSNAME% = 0
Function CategoryRequestHelperFactory__sget_CLASSNAME%()
    CategoryRequestHelperFactory__clinit()
    Return CategoryRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function CategoryRequestHelperFactory__sset_CLASSNAME%(v%)
    CategoryRequestHelperFactory__clinit()
    CategoryRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global CategoryRequestHelperFactory__sv_FACTORYNAME% = 0
Function CategoryRequestHelperFactory__sget_FACTORYNAME%()
    CategoryRequestHelperFactory__clinit()
    Return CategoryRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function CategoryRequestHelperFactory__sset_FACTORYNAME%(v%)
    CategoryRequestHelperFactory__clinit()
    CategoryRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function CategoryRequestHelperFactory__clinit%()
    If (CategoryRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryRequestHelperFactory__sinit = 1
    Object__clinit()
    CategoryRequestHelperFactory__sv_CLASSNAME = jr_str(jls_251e10fe6f8702d8)
    CategoryRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_69c48c7f8556b28e)
    Return 0
    Return 0
End Function
Function CategoryRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryRequestHelperFactory__new_0%()
    Local this%
    CategoryRequestHelperFactory__clinit()
    this = jnew(jcid_CategoryRequestHelperFactory, jsize_CategoryRequestHelperFactory)
    CategoryRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(CategoryRequestHelperFactory__uget_FACTORYNAME(this), CategoryRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_251e10fe6f8702d8 "admin.taghelpers.CategoryRequestHelper"
; jstr jls_69c48c7f8556b28e "CategoryRequestHelperFactory"

