; jpackage admin.taghelpers
; jclass AuthenticationHelperFactory extends Object implements TagHelperFactoryInterface
Global AuthenticationHelperFactory__sinit% = 0
Global AuthenticationHelperFactory__sv_CLASSNAME% = 0
Function AuthenticationHelperFactory__sget_CLASSNAME%()
    AuthenticationHelperFactory__clinit()
    Return AuthenticationHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function AuthenticationHelperFactory__sset_CLASSNAME%(v%)
    AuthenticationHelperFactory__clinit()
    AuthenticationHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global AuthenticationHelperFactory__sv_FACTORYNAME% = 0
Function AuthenticationHelperFactory__sget_FACTORYNAME%()
    AuthenticationHelperFactory__clinit()
    Return AuthenticationHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function AuthenticationHelperFactory__sset_FACTORYNAME%(v%)
    AuthenticationHelperFactory__clinit()
    AuthenticationHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function AuthenticationHelperFactory__clinit%()
    If (AuthenticationHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationHelperFactory__sinit = 1
    Object__clinit()
    AuthenticationHelperFactory__sv_CLASSNAME = jr_str(jls_3eead1a560cf99f4)
    AuthenticationHelperFactory__sv_FACTORYNAME = jr_str(jls_faed8f3132416d02)
    Return 0
    Return 0
End Function
Function AuthenticationHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AuthenticationHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AuthenticationHelperFactory__new_0%()
    Local this%
    AuthenticationHelperFactory__clinit()
    this = jnew(jcid_AuthenticationHelperFactory, jsize_AuthenticationHelperFactory)
    AuthenticationHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(AuthenticationHelperFactory__uget_FACTORYNAME(this), AuthenticationHelperFactory__uget_CLASSNAME(this), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
Function AuthenticationHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_httpServletRequest%)
    Local l_hashMap%, l_httpServletRequest%
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    Return HelperFactory__s_getInstance_4__hSSOO(AuthenticationHelperFactory__uget_FACTORYNAME(this), AuthenticationHelperFactory__uget_CLASSNAME(this), l_hashMap, l_httpServletRequest)
    Return 0
    Return 0
End Function
; jstr jls_3eead1a560cf99f4 "admin.taghelpers.AuthenticationHelper"
; jstr jls_faed8f3132416d02 "AuthenticationHelperFactory"

