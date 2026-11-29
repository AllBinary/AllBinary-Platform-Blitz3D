; jpackage admin.taghelpers
; jclass PermissionItemsRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global PermissionItemsRequestHelperFactory__sinit% = 0
Global PermissionItemsRequestHelperFactory__sv_CLASSNAME% = 0
Function PermissionItemsRequestHelperFactory__sget_CLASSNAME%()
    PermissionItemsRequestHelperFactory__clinit()
    Return PermissionItemsRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__sset_CLASSNAME%(v%)
    PermissionItemsRequestHelperFactory__clinit()
    PermissionItemsRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PermissionItemsRequestHelperFactory__sv_FACTORYNAME% = 0
Function PermissionItemsRequestHelperFactory__sget_FACTORYNAME%()
    PermissionItemsRequestHelperFactory__clinit()
    Return PermissionItemsRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__sset_FACTORYNAME%(v%)
    PermissionItemsRequestHelperFactory__clinit()
    PermissionItemsRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__clinit%()
    If (PermissionItemsRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelperFactory__sinit = 1
    Object__clinit()
    PermissionItemsRequestHelperFactory__sv_CLASSNAME = jr_str(jls_de9443c1dcdc7672)
    PermissionItemsRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_ddb977f496f03c25)
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__new_0%()
    Local this%
    PermissionItemsRequestHelperFactory__clinit()
    this = jnew(jcid_PermissionItemsRequestHelperFactory, jsize_PermissionItemsRequestHelperFactory)
    PermissionItemsRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PermissionItemsRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PermissionItemsRequestHelperFactory__uget_FACTORYNAME(this), PermissionItemsRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_ddb977f496f03c25 "PermissionItemsRequestHelperFactory"
; jstr jls_de9443c1dcdc7672 "admin.taghelpers.PermissionItemsRequestHelper"

