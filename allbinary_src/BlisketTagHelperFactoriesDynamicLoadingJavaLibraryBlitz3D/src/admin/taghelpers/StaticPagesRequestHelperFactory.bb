; jpackage admin.taghelpers
; jclass StaticPagesRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global StaticPagesRequestHelperFactory__sinit% = 0
Global StaticPagesRequestHelperFactory__sv_CLASSNAME% = 0
Function StaticPagesRequestHelperFactory__sget_CLASSNAME%()
    StaticPagesRequestHelperFactory__clinit()
    Return StaticPagesRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StaticPagesRequestHelperFactory__sset_CLASSNAME%(v%)
    StaticPagesRequestHelperFactory__clinit()
    StaticPagesRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StaticPagesRequestHelperFactory__sv_FACTORYNAME% = 0
Function StaticPagesRequestHelperFactory__sget_FACTORYNAME%()
    StaticPagesRequestHelperFactory__clinit()
    Return StaticPagesRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StaticPagesRequestHelperFactory__sset_FACTORYNAME%(v%)
    StaticPagesRequestHelperFactory__clinit()
    StaticPagesRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StaticPagesRequestHelperFactory__clinit%()
    If (StaticPagesRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelperFactory__sinit = 1
    Object__clinit()
    StaticPagesRequestHelperFactory__sv_CLASSNAME = jr_str(jls_5d2c379e13fc3949)
    StaticPagesRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_9095d50e70d8e6de)
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelperFactory__new_0%()
    Local this%
    StaticPagesRequestHelperFactory__clinit()
    this = jnew(jcid_StaticPagesRequestHelperFactory, jsize_StaticPagesRequestHelperFactory)
    StaticPagesRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StaticPagesRequestHelperFactory__uget_FACTORYNAME(this), StaticPagesRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_5d2c379e13fc3949 "admin.taghelpers.StaticPagesRequestHelper"
; jstr jls_9095d50e70d8e6de "StaticPagesRequestHelperFactory"

