; jpackage admin.taghelpers
; jclass StoreFrontHelperFactory extends Object implements TagHelperFactoryInterface
Global StoreFrontHelperFactory__sinit% = 0
Global StoreFrontHelperFactory__sv_CLASSNAME% = 0
Function StoreFrontHelperFactory__sget_CLASSNAME%()
    StoreFrontHelperFactory__clinit()
    Return StoreFrontHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StoreFrontHelperFactory__sset_CLASSNAME%(v%)
    StoreFrontHelperFactory__clinit()
    StoreFrontHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StoreFrontHelperFactory__sv_FACTORYNAME% = 0
Function StoreFrontHelperFactory__sget_FACTORYNAME%()
    StoreFrontHelperFactory__clinit()
    Return StoreFrontHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StoreFrontHelperFactory__sset_FACTORYNAME%(v%)
    StoreFrontHelperFactory__clinit()
    StoreFrontHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StoreFrontHelperFactory__clinit%()
    If (StoreFrontHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontHelperFactory__sinit = 1
    Object__clinit()
    StoreFrontHelperFactory__sv_CLASSNAME = jr_str(jls_0c4ca8c63c433431)
    StoreFrontHelperFactory__sv_FACTORYNAME = jr_str(jls_f3649906c6bb3b67)
    Return 0
    Return 0
End Function
Function StoreFrontHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontHelperFactory__new_0%()
    Local this%
    StoreFrontHelperFactory__clinit()
    this = jnew(jcid_StoreFrontHelperFactory, jsize_StoreFrontHelperFactory)
    StoreFrontHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StoreFrontHelperFactory__uget_FACTORYNAME(this), StoreFrontHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_0c4ca8c63c433431 "admin.taghelpers.StoreFrontHelper"
; jstr jls_f3649906c6bb3b67 "StoreFrontHelperFactory"

