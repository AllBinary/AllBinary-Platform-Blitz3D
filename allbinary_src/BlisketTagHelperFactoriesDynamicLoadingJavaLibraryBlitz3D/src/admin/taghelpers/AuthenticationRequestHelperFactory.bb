; jpackage admin.taghelpers
; jclass AuthenticationRequestHelperFactory extends Object implements TagHelperFactoryInterface
Global AuthenticationRequestHelperFactory__sinit% = 0
Global AuthenticationRequestHelperFactory__sv_CLASSNAME% = 0
Function AuthenticationRequestHelperFactory__sget_CLASSNAME%()
    AuthenticationRequestHelperFactory__clinit()
    Return AuthenticationRequestHelperFactory__sv_CLASSNAME
    Return 0
End Function
Function AuthenticationRequestHelperFactory__sset_CLASSNAME%(v%)
    AuthenticationRequestHelperFactory__clinit()
    AuthenticationRequestHelperFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Global AuthenticationRequestHelperFactory__sv_FACTORYNAME% = 0
Function AuthenticationRequestHelperFactory__sget_FACTORYNAME%()
    AuthenticationRequestHelperFactory__clinit()
    Return AuthenticationRequestHelperFactory__sv_FACTORYNAME
    Return 0
End Function
Function AuthenticationRequestHelperFactory__sset_FACTORYNAME%(v%)
    AuthenticationRequestHelperFactory__clinit()
    AuthenticationRequestHelperFactory__sv_FACTORYNAME = v
    Return v
    Return 0
End Function
Function AuthenticationRequestHelperFactory__clinit%()
    If (AuthenticationRequestHelperFactory__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelperFactory__sinit = 1
    Object__clinit()
    AuthenticationRequestHelperFactory__sv_CLASSNAME = jr_str(jls_6bf00c5c8d3b40c1)
    AuthenticationRequestHelperFactory__sv_FACTORYNAME = jr_str(jls_946203e66f6f44a9)
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelperFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelperFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelperFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelperFactory__new_0%()
    Local this%
    AuthenticationRequestHelperFactory__clinit()
    this = jnew(jcid_AuthenticationRequestHelperFactory, jsize_AuthenticationRequestHelperFactory)
    AuthenticationRequestHelperFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    Return HelperFactory__s_getInstance_4__hSSOO(AuthenticationRequestHelperFactory__sget_FACTORYNAME(), AuthenticationRequestHelperFactory__sget_CLASSNAME(), l_hashMap, l_pageContext)
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelperFactory__m_getInstance_2__pOO%(this%, p_hashMap%, p_httpServletRequest%)
    Local l_hashMap%, l_httpServletRequest%
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    Return HelperFactory__s_getInstance_4__hSSOO(AuthenticationRequestHelperFactory__sget_FACTORYNAME(), AuthenticationRequestHelperFactory__sget_CLASSNAME(), l_hashMap, l_httpServletRequest)
    Return 0
    Return 0
End Function
; jstr jls_6bf00c5c8d3b40c1 "admin.taghelpers.AuthenticationRequestHelper"
; jstr jls_946203e66f6f44a9 "AuthenticationRequestHelperFactory"

