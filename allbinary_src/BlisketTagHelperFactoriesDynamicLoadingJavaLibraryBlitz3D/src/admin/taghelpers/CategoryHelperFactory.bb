; jpackage admin.taghelpers
; jclass CategoryHelperFactory extends Object implements TagHelperFactoryInterface
Global CategoryHelperFactory__sinit% = 0
Global CategoryHelperFactory__sv_CLASSNAME% = 0
Function CategoryHelperFactory__sget_CLASSNAME%()
    CategoryHelperFactory__clinit()
    Return CategoryHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function CategoryHelperFactory__sset_CLASSNAME%(v%)
    CategoryHelperFactory__clinit()
    CategoryHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global CategoryHelperFactory__sv_FACTORYNAME% = 0
Function CategoryHelperFactory__sget_FACTORYNAME%()
    CategoryHelperFactory__clinit()
    Return CategoryHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function CategoryHelperFactory__sset_FACTORYNAME%(v%)
    CategoryHelperFactory__clinit()
    CategoryHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function CategoryHelperFactory__clinit%()
    If (CategoryHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    CategoryHelperFactory__sinit = 1
    Object__clinit()
    CategoryHelperFactory__sv_CLASSNAME = jr_str(jls_652ed48f0690a2c6)
    CategoryHelperFactory__sv_FACTORYNAME = jr_str(jls_2655ae9dc4eede07)
    Return 0
    Return 0
End Function
Function CategoryHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CategoryHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryHelperFactory__new_0%()
    Local this%
    CategoryHelperFactory__clinit()
    this = jnew(jcid_CategoryHelperFactory, jsize_CategoryHelperFactory)
    CategoryHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CategoryHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(CategoryHelperFactory__uget_FACTORYNAME(this), CategoryHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_2655ae9dc4eede07 "CategoryHelperFactory"
; jstr jls_652ed48f0690a2c6 "admin.taghelpers.CategoryHelper"

