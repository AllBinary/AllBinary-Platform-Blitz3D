; jpackage admin.taghelpers
; jclass AdminConfigurationRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global AdminConfigurationRequestHelperFactory__sinit% = 0
Global AdminConfigurationRequestHelperFactory__sv_CLASSNAME% = 0
Function AdminConfigurationRequestHelperFactory__sget_CLASSNAME%()
    AdminConfigurationRequestHelperFactory__clinit()
    Return AdminConfigurationRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__sset_CLASSNAME%(v%)
    AdminConfigurationRequestHelperFactory__clinit()
    AdminConfigurationRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global AdminConfigurationRequestHelperFactory__sv_FACTORYNAME% = 0
Function AdminConfigurationRequestHelperFactory__sget_FACTORYNAME%()
    AdminConfigurationRequestHelperFactory__clinit()
    Return AdminConfigurationRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__sset_FACTORYNAME%(v%)
    AdminConfigurationRequestHelperFactory__clinit()
    AdminConfigurationRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__clinit%()
    If (AdminConfigurationRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdminConfigurationRequestHelperFactory__sinit = 1
    Object__clinit()
    AdminConfigurationRequestHelperFactory__sv_CLASSNAME = jr_str(jls_43596fe0d07ecc90)
    AdminConfigurationRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_bf7d515fe99b8a9c)
    Return 0
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminConfigurationRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__new_0%()
    Local this%
    AdminConfigurationRequestHelperFactory__clinit()
    this = jnew(jcid_AdminConfigurationRequestHelperFactory, jsize_AdminConfigurationRequestHelperFactory)
    AdminConfigurationRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminConfigurationRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(AdminConfigurationRequestHelperFactory__uget_FACTORYNAME(this), AdminConfigurationRequestHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
; jstr jls_43596fe0d07ecc90 "admin.taghelpers.AdminConfigurationRequestHelper"
; jstr jls_bf7d515fe99b8a9c "AdminConfigurationRequestHelperFactory"

