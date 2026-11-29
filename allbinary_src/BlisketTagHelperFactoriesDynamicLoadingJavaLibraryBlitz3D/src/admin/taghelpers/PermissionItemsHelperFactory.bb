; jpackage admin.taghelpers
; jclass PermissionItemsHelperFactory extends Object implements TagHelperFactoryInterface
Global PermissionItemsHelperFactory__sinit% = 0
Global PermissionItemsHelperFactory__sv_CLASSNAME% = 0
Function PermissionItemsHelperFactory__sget_CLASSNAME%()
    PermissionItemsHelperFactory__clinit()
    Return PermissionItemsHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function PermissionItemsHelperFactory__sset_CLASSNAME%(v%)
    PermissionItemsHelperFactory__clinit()
    PermissionItemsHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global PermissionItemsHelperFactory__sv_FACTORYNAME% = 0
Function PermissionItemsHelperFactory__sget_FACTORYNAME%()
    PermissionItemsHelperFactory__clinit()
    Return PermissionItemsHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function PermissionItemsHelperFactory__sset_FACTORYNAME%(v%)
    PermissionItemsHelperFactory__clinit()
    PermissionItemsHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function PermissionItemsHelperFactory__clinit%()
    If (PermissionItemsHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    PermissionItemsHelperFactory__sinit = 1
    Object__clinit()
    PermissionItemsHelperFactory__sv_CLASSNAME = jr_str(jls_d303cefafb8e89bb)
    PermissionItemsHelperFactory__sv_FACTORYNAME = jr_str(jls_2b014351d60944cd)
    Return 0
    Return 0
End Function
Function PermissionItemsHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function PermissionItemsHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PermissionItemsHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function PermissionItemsHelperFactory__new_0%()
    Local this%
    PermissionItemsHelperFactory__clinit()
    this = jnew(jcid_PermissionItemsHelperFactory, jsize_PermissionItemsHelperFactory)
    PermissionItemsHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PermissionItemsHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(PermissionItemsHelperFactory__uget_FACTORYNAME(this), PermissionItemsHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_2b014351d60944cd "PermissionItemsHelperFactory"
; jstr jls_d303cefafb8e89bb "admin.taghelpers.PermissionItemsHelper"

