; jpackage admin.taghelpers
; jclass StoreFrontsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global StoreFrontsRequestHelperFactory__sinit% = 0
Global StoreFrontsRequestHelperFactory__sv_CLASSNAME% = 0
Function StoreFrontsRequestHelperFactory__sget_CLASSNAME%()
    StoreFrontsRequestHelperFactory__clinit()
    Return StoreFrontsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__sset_CLASSNAME%(v%)
    StoreFrontsRequestHelperFactory__clinit()
    StoreFrontsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StoreFrontsRequestHelperFactory__sv_FACTORYNAME% = 0
Function StoreFrontsRequestHelperFactory__sget_FACTORYNAME%()
    StoreFrontsRequestHelperFactory__clinit()
    Return StoreFrontsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__sset_FACTORYNAME%(v%)
    StoreFrontsRequestHelperFactory__clinit()
    StoreFrontsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__clinit%()
    If (StoreFrontsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsRequestHelperFactory__sinit = 1
    Object__clinit()
    StoreFrontsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_dfb31057ed9505a0)
    StoreFrontsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_3c6a50930b7ab475)
    Return 0
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__new_0%()
    Local this%
    StoreFrontsRequestHelperFactory__clinit()
    this = jnew(jcid_StoreFrontsRequestHelperFactory, jsize_StoreFrontsRequestHelperFactory)
    StoreFrontsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StoreFrontsRequestHelperFactory__uget_FACTORYNAME(this), StoreFrontsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_3c6a50930b7ab475 "StoreFrontsRequestHelperFactory"
; jstr jls_dfb31057ed9505a0 "admin.taghelpers.StoreFrontsRequestHelper"

