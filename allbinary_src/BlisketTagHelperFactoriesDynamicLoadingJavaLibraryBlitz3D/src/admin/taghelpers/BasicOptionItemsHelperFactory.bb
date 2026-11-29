; jpackage admin.taghelpers
; jclass BasicOptionItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global BasicOptionItemsHelperFactory__sinit% = 0
Global BasicOptionItemsHelperFactory__sv_CLASSNAME% = 0
Function BasicOptionItemsHelperFactory__sget_CLASSNAME%()
    BasicOptionItemsHelperFactory__clinit()
    Return BasicOptionItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function BasicOptionItemsHelperFactory__sset_CLASSNAME%(v%)
    BasicOptionItemsHelperFactory__clinit()
    BasicOptionItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global BasicOptionItemsHelperFactory__sv_FACTORYNAME% = 0
Function BasicOptionItemsHelperFactory__sget_FACTORYNAME%()
    BasicOptionItemsHelperFactory__clinit()
    Return BasicOptionItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function BasicOptionItemsHelperFactory__sset_FACTORYNAME%(v%)
    BasicOptionItemsHelperFactory__clinit()
    BasicOptionItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function BasicOptionItemsHelperFactory__clinit%()
    If (BasicOptionItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsHelperFactory__sinit = 1
    Object__clinit()
    BasicOptionItemsHelperFactory__sv_CLASSNAME = jr_str(jls_71a7d4c9c07f9695)
    BasicOptionItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_8b3e8bf4eac89d0b)
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicOptionItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BasicOptionItemsHelperFactory__new_0%()
    Local this%
    BasicOptionItemsHelperFactory__clinit()
    this = jnew(jcid_BasicOptionItemsHelperFactory, jsize_BasicOptionItemsHelperFactory)
    BasicOptionItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicOptionItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(BasicOptionItemsHelperFactory__uget_FACTORYNAME(this), BasicOptionItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_71a7d4c9c07f9695 "admin.taghelpers.BasicOptionItemsHelper"
; jstr jls_8b3e8bf4eac89d0b "BasicOptionItemsHelperFactory"

