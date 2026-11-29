; jpackage admin.taghelpers
; jclass AdminConfigurationHelperFactory extends Object implements TagHelperFactoryInterface
Global AdminConfigurationHelperFactory__sinit% = 0
Global AdminConfigurationHelperFactory__sv_CLASSNAME% = 0
Function AdminConfigurationHelperFactory__sget_CLASSNAME%()
    AdminConfigurationHelperFactory__clinit()
    Return AdminConfigurationHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function AdminConfigurationHelperFactory__sset_CLASSNAME%(v%)
    AdminConfigurationHelperFactory__clinit()
    AdminConfigurationHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global AdminConfigurationHelperFactory__sv_FACTORYNAME% = 0
Function AdminConfigurationHelperFactory__sget_FACTORYNAME%()
    AdminConfigurationHelperFactory__clinit()
    Return AdminConfigurationHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function AdminConfigurationHelperFactory__sset_FACTORYNAME%(v%)
    AdminConfigurationHelperFactory__clinit()
    AdminConfigurationHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function AdminConfigurationHelperFactory__clinit%()
    If (AdminConfigurationHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfigurationHelperFactory__sinit = 1
    Object__clinit()
    AdminConfigurationHelperFactory__sv_CLASSNAME = jr_str(jls_d53a2c8330922326)
    AdminConfigurationHelperFactory__sv_FACTORYNAME = jr_str(jls_d71917f2db788135)
    Return 0
    Return 0
End Function
Function AdminConfigurationHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdminConfigurationHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfigurationHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdminConfigurationHelperFactory__new_0%()
    Local this%
    AdminConfigurationHelperFactory__clinit()
    this = jnew(jcid_AdminConfigurationHelperFactory, jsize_AdminConfigurationHelperFactory)
    AdminConfigurationHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfigurationHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(AdminConfigurationHelperFactory__uget_FACTORYNAME(this), AdminConfigurationHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_d53a2c8330922326 "admin.taghelpers.AdminConfigurationHelper"
; jstr jls_d71917f2db788135 "AdminConfigurationHelperFactory"

