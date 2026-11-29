; jpackage admin.taghelpers
; jclass BasicGroupItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global BasicGroupItemsHelperFactory__sinit% = 0
Global BasicGroupItemsHelperFactory__sv_CLASSNAME% = 0
Function BasicGroupItemsHelperFactory__sget_CLASSNAME%()
    BasicGroupItemsHelperFactory__clinit()
    Return BasicGroupItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasicGroupItemsHelperFactory__sset_CLASSNAME%(v%)
    BasicGroupItemsHelperFactory__clinit()
    BasicGroupItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasicGroupItemsHelperFactory__sv_FACTORYNAME% = 0
Function BasicGroupItemsHelperFactory__sget_FACTORYNAME%()
    BasicGroupItemsHelperFactory__clinit()
    Return BasicGroupItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasicGroupItemsHelperFactory__sset_FACTORYNAME%(v%)
    BasicGroupItemsHelperFactory__clinit()
    BasicGroupItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasicGroupItemsHelperFactory__clinit%()
    If (BasicGroupItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsHelperFactory__sinit = 1
    Object__clinit()
    BasicGroupItemsHelperFactory__sv_CLASSNAME = jr_str(jls_b49bed2e24639d70)
    BasicGroupItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_d62bc9447e15f4b5)
    Return 0
    Return 0
End Function
Function BasicGroupItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicGroupItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicGroupItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicGroupItemsHelperFactory__new_0%()
    Local this%
    BasicGroupItemsHelperFactory__clinit()
    this = jnew(jcid_BasicGroupItemsHelperFactory, jsize_BasicGroupItemsHelperFactory)
    BasicGroupItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicGroupItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasicGroupItemsHelperFactory__uget_FACTORYNAME(this), BasicGroupItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_b49bed2e24639d70 "admin.taghelpers.BasicGroupItemsHelper"
; jstr jls_d62bc9447e15f4b5 "BasicGroupItemsHelperFactory"

