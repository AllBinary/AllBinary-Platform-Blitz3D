; jpackage admin.taghelpers
; jclass StaticPagesHelperFactory extends Object implements TagHelperFactoryInterface
Global StaticPagesHelperFactory__sinit% = 0
Global StaticPagesHelperFactory__sv_CLASSNAME% = 0
Function StaticPagesHelperFactory__sget_CLASSNAME%()
    StaticPagesHelperFactory__clinit()
    Return StaticPagesHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StaticPagesHelperFactory__sset_CLASSNAME%(v%)
    StaticPagesHelperFactory__clinit()
    StaticPagesHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StaticPagesHelperFactory__sv_FACTORYNAME% = 0
Function StaticPagesHelperFactory__sget_FACTORYNAME%()
    StaticPagesHelperFactory__clinit()
    Return StaticPagesHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StaticPagesHelperFactory__sset_FACTORYNAME%(v%)
    StaticPagesHelperFactory__clinit()
    StaticPagesHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StaticPagesHelperFactory__clinit%()
    If (StaticPagesHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesHelperFactory__sinit = 1
    Object__clinit()
    StaticPagesHelperFactory__sv_CLASSNAME = jr_str(jls_924dc2e19e79380f)
    StaticPagesHelperFactory__sv_FACTORYNAME = jr_str(jls_ed684080a3ee4c54)
    Return 0
    Return 0
End Function
Function StaticPagesHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticPagesHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StaticPagesHelperFactory__new_0%()
    Local this%
    StaticPagesHelperFactory__clinit()
    this = jnew(jcid_StaticPagesHelperFactory, jsize_StaticPagesHelperFactory)
    StaticPagesHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StaticPagesHelperFactory__uget_FACTORYNAME(this), StaticPagesHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_924dc2e19e79380f "admin.taghelpers.StaticPagesHelper"
; jstr jls_ed684080a3ee4c54 "StaticPagesHelperFactory"

