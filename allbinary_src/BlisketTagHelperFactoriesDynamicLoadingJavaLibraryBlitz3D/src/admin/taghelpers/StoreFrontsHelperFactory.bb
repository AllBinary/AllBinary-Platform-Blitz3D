; jpackage admin.taghelpers
; jclass StoreFrontsHelperFactory extends Object implements TagHelperFactoryInterface
Global StoreFrontsHelperFactory__sinit% = 0
Global StoreFrontsHelperFactory__sv_CLASSNAME% = 0
Function StoreFrontsHelperFactory__sget_CLASSNAME%()
    StoreFrontsHelperFactory__clinit()
    Return StoreFrontsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function StoreFrontsHelperFactory__sset_CLASSNAME%(v%)
    StoreFrontsHelperFactory__clinit()
    StoreFrontsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global StoreFrontsHelperFactory__sv_FACTORYNAME% = 0
Function StoreFrontsHelperFactory__sget_FACTORYNAME%()
    StoreFrontsHelperFactory__clinit()
    Return StoreFrontsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function StoreFrontsHelperFactory__sset_FACTORYNAME%(v%)
    StoreFrontsHelperFactory__clinit()
    StoreFrontsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function StoreFrontsHelperFactory__clinit%()
    If (StoreFrontsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontsHelperFactory__sinit = 1
    Object__clinit()
    StoreFrontsHelperFactory__sv_CLASSNAME = jr_str(jls_63df7fd8d93037de)
    StoreFrontsHelperFactory__sv_FACTORYNAME = jr_str(jls_c208d783d35a31da)
    Return 0
    Return 0
End Function
Function StoreFrontsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontsHelperFactory__new_0%()
    Local this%
    StoreFrontsHelperFactory__clinit()
    this = jnew(jcid_StoreFrontsHelperFactory, jsize_StoreFrontsHelperFactory)
    StoreFrontsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(StoreFrontsHelperFactory__uget_FACTORYNAME(this), StoreFrontsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_63df7fd8d93037de "admin.taghelpers.StoreFrontsHelper"
; jstr jls_c208d783d35a31da "StoreFrontsHelperFactory"

