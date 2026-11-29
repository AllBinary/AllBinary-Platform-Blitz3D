; jpackage admin.taghelpers
; jclass AuthenticationHelperUtil extends Object
; jfield AuthenticationHelperUtil logUtil
Global AuthenticationHelperUtil__sinit% = 0
Global AuthenticationHelperUtil__sv_instance% = 0
Function AuthenticationHelperUtil__sget_instance%()
    AuthenticationHelperUtil__clinit()
    Return AuthenticationHelperUtil__sv_instance
    Return 0
End Function
Function AuthenticationHelperUtil__sset_instance%(v%)
    AuthenticationHelperUtil__clinit()
    AuthenticationHelperUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AuthenticationHelperUtil__clinit%()
    If (AuthenticationHelperUtil__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationHelperUtil__sinit = 1
    Object__clinit()
    AuthenticationHelperUtil__sv_instance = AuthenticationHelperUtil__new_0()
    Return 0
    Return 0
End Function
Function AuthenticationHelperUtil__initFields%(this%)
    AuthenticationHelperUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelperUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AuthenticationHelperUtil__initFields(this)
    Return 0
End Function
Function AuthenticationHelperUtil__new_0%()
    Local this%
    AuthenticationHelperUtil__clinit()
    this = jnew(jcid_AuthenticationHelperUtil, jsize_AuthenticationHelperUtil)
    AuthenticationHelperUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationHelperUtil__s_getInstance_0%()
    AuthenticationHelperUtil__clinit()
    Return AuthenticationHelperUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AuthenticationHelperUtil__m_isAuthorized_2__pOS%(this%, p_authenticationHelper%, p_filePath%)
    Local l_authenticationHelper%, l_filePath%, l_endIndex%, l_fullPath%, l_downloadFilePermissions%
    Local l_userRoles%, l_userRole%, l_basicUserRole%
    l_authenticationHelper = p_authenticationHelper
    l_filePath = p_filePath
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(AuthenticationHelperUtil__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), l_filePath), this, jr_str(jls_9c60a62e35923e15))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_endIndex = jm_getLastSeparatorIndex_1__hS(HttpRequestUtil__s_getInstance_0(), l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fullPath = AbPath__new_2(jr_concat(URLGLOBALS__s_getWebappPath_0(), jm_substring_2__hII(l_filePath, 0, l_endIndex)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_downloadFilePermissions = HttpFilePermissions__new_1(l_fullPath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userRoles = jm_getUserRoles_0(l_downloadFilePermissions)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userRole = jm_getRole_0(l_authenticationHelper)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicUserRole = jm_getBasicUserRole_0(l_userRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hO(l_userRoles, l_basicUserRole) <> 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationHelperUtil__uget_logUtil(this), jr_str(jls_a206428462686af4), this, jr_str(jls_9c60a62e35923e15))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 1
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationHelperUtil__uget_logUtil(this), jr_concat(jr_str(jls_af2ee94feefba1fd), jm_toString_0(l_basicUserRole)), this, jr_str(jls_9c60a62e35923e15))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_9c60a62e35923e15 "isAuthorized()"
; jstr jls_a206428462686af4 "Authorized"
; jstr jls_af2ee94feefba1fd "Not Authorized: "

