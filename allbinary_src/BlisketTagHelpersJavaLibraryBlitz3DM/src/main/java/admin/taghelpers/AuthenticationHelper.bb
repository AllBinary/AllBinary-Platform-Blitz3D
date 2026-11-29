; jpackage admin.taghelpers
; jclass AuthenticationHelper extends TagHelper
; jfield AuthenticationHelper logUtil weblisketSession authenticated sessionUserName role timeout attemptsInteger
Global AuthenticationHelper__sinit% = 0
Function AuthenticationHelper__clinit%()
    If (AuthenticationHelper__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function AuthenticationHelper__initFields%(this%)
    AuthenticationHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    AuthenticationHelper__init_b_2(this, l_hashMap, jm_getRequest_0(l_pageContext))
    Return 0
    Return 0
End Function
Function AuthenticationHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    AuthenticationHelper__clinit()
    this = jnew(jcid_AuthenticationHelper, jsize_AuthenticationHelper)
    AuthenticationHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationHelper__init_b_2%(this%, p_hashMap%, p_httpServletRequest%)
    Local l_hashMap%, l_httpServletRequest%
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__initFields(this)
    AuthenticationHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hOOS(AuthenticationHelper__uget_logUtil(this), jm_outputSessionInfo_0(this), this, jgetf_CONSTRUCTOR(AuthenticationHelper__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__new_b_2%(p_hashMap%, p_httpServletRequest%)
    Local this%
    AuthenticationHelper__clinit()
    this = jnew(jcid_AuthenticationHelper, jsize_AuthenticationHelper)
    AuthenticationHelper__init_b_2(this, p_hashMap, p_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationHelper__m_getFormData_0%(this%)
    AuthenticationHelper__uset_authenticated(this, jm_getAuthentication_0(AuthenticationHelper__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__uset_sessionUserName(this, jm_getUserName_0(AuthenticationHelper__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__uset_role(this, jm_getRole_0(AuthenticationHelper__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__uset_attemptsInteger(this, jm_getAttempts_0(AuthenticationHelper__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationHelper__uset_timeout(this, jm_getTimeout_0(AuthenticationHelper__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_invalidateSession_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_clear_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return Integer__new_1(TagSupport__sget_EVAL_BODY_INCLUDE())
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_5844ebe07d8bbd29), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_isSessionOld_0%(this%)
    Local l_timeCreated%, l_sessionTimout%, l_calendar%, l_timeFirst%, l_stringBuffer%
    If (AuthenticationHelper__uget_role(this) <> 0) Then
        l_timeCreated = jm_getCreationTime_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_sessionTimout = jm_getSessionTimeout_0(AuthenticationHelper__uget_role(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_timeFirst = (jm_getTimeInMillis_0(l_calendar) - l_sessionTimout)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_timeFirst > l_timeCreated) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_2800c066dabb71c9))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendlong_1__hL(l_stringBuffer, l_sessionTimout)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c83458c6c9f27409))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendlong_1__hL(l_stringBuffer, l_timeFirst)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_c30787c07468ff74))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_appendlong_1__hL(l_stringBuffer, l_timeCreated)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_a34d0134ce66729b))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 1
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jr_str(jls_ca97298320df47bf), this, jr_str(jls_a34d0134ce66729b))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return jm_isRarelyUsedSession_0(this)
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_isRarelyUsedSession_0%(this%)
    Local l_timeCreated%, l_lastAccess%, l_inactivityAllowed%, l_calendar%, l_timeFirst%, l_stringBuffer%
    If (AuthenticationHelper__uget_role(this) <> 0) Then
        l_timeCreated = jm_getCreationTime_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastAccess = jm_getLastAccessedTime_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_inactivityAllowed = jm_getSessionInactivityTimeout_0(AuthenticationHelper__uget_role(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_timeFirst = (jm_getTimeInMillis_0(l_calendar) - l_lastAccess)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_7599daec6cdf197f))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, l_lastAccess)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c83458c6c9f27409))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, l_timeFirst)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_c30787c07468ff74))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, l_inactivityAllowed)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_16f2a23418e8b0a9))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jr_str(jls_ca97298320df47bf), this, jr_str(jls_16f2a23418e8b0a9))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_validRole_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%, l_error%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_6e0d65c017e330e8))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_70de973bb12a9858)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_1a58f50b64a764e3), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_invalidRole_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%, l_error%
    Repeat
        jm_setAuthenticated_1__hZ(AuthenticationHelper__uget_weblisketSession(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_76e022905a25e4f3))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_6e0d65c017e330e8))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_ae6b5364db5f7540)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_15cd1ef98add6823), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_isAuthenticated_0%(this%)
    If (jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), AuthenticationHelper__uget_authenticated(this)) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_isAuthenticationSessionValid_1__pO%(this%, p_roles%)
    Local l_roles%, l_basicUserRole%, l_basicUserRoleArray%, l_size%, l_index%, jfirst_N76171%
    Local l_mustBeOfRole%, l_userEntityInterface%, l_userInterface%, jt_0%, l_e%
    l_roles = p_roles
    Repeat
        If (AuthenticationHelper__uget_role(this) <> 0) Then
            If (jm_isAuthenticated_0(this) <> 0) Then
                If (AuthenticationHelper__uget_sessionUserName(this) <> 0) Then
                    l_basicUserRole = jm_getBasicUserRole_0(AuthenticationHelper__uget_role(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_basicUserRoleArray = jm_toArray_0(l_roles)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_size = jr_alen(l_basicUserRoleArray)
                    l_index = 0
                    jfirst_N76171 = 1
                    Repeat
                        If (Not jfirst_N76171) Then
                            l_index = (l_index + 1)
                        EndIf
                        jfirst_N76171 = 0
                        If (Not (l_index < l_size)) Then
                            Exit
                        EndIf
                        l_mustBeOfRole = jr_aget(l_basicUserRoleArray, l_index)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_equals_1__hO(l_basicUserRole, l_mustBeOfRole) <> 0) Then
                            If (jm_equals_1__hU(l_basicUserRole, jgetf_CUSTOMER(UserRoleFactory__s_getInstance_0())) <> 0) Then
                                l_userEntityInterface = UserEntityFactory__s_getInstance_0()
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                                l_userInterface = jm_getUser_1__hS(l_userEntityInterface, AuthenticationHelper__uget_sessionUserName(this))
                                If (jexc <> 0) Then
                                    Exit
                                EndIf
                                If (jm_booleanValue_0(jm_isSessionValid_0(l_userInterface)) = 0) Then
                                    Return 0
                                EndIf
                            EndIf
                            Return 1
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return 0
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jr_str(jls_ca97298320df47bf), this, jr_str(jls_89dc18ee686526b8))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_eb156a1ea4e2ad57), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_nextAttempt_0%(this%)
    Local jt_0%
    jt_0 = (AuthenticationHelper__uget_attemptsInteger(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_intValue_0(AuthenticationHelper__uget_attemptsInteger(this)) > 0)
    EndIf
    If jt_0 Then
        jm_setAttempts_1__hO(AuthenticationHelper__uget_weblisketSession(this), Integer__new_1((jm_intValue_0(AuthenticationHelper__uget_attemptsInteger(this)) + 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setAttempts_1__hO(AuthenticationHelper__uget_weblisketSession(this), Integer__new_1(1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_processIfNewLogin_2__pSS%(this%, p_userName%, p_password%)
    Local l_userName%, l_password%, jt_0%, jt_1%, l_login%, l_userEntityInterface%, l_userInterface%
    Local jt_2%, l_e%
    l_userName = p_userName
    l_password = p_password
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationHelper__uget_logUtil(this), jr_concat(jr_str(jls_9177c83d9480e4ec), l_userName), this, jr_str(jls_6215f322533da299))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (l_userName <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_userName, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
        EndIf
        jt_1 = (jt_0 And (l_password <> 0))
        If jt_1 Then
            jt_1 = (jm_compareTo_1__hS(l_password, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
        EndIf
        If jt_1 Then
            l_login = 0
            l_userEntityInterface = UserEntityFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_login = jm_login_2__hSS(l_userEntityInterface, l_userName, l_password)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(l_login, GLOBALS2__sget_LOGINSUCCESS()) = 0) Then
                l_userInterface = jm_getUser_1__hS(l_userEntityInterface, l_userName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_booleanValue_0(jm_isSessionValid_0(l_userInterface)) <> 0) Then
                    jm_setAttempts_1__hO(AuthenticationHelper__uget_weblisketSession(this), Integer__new_1(0))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return 1
                EndIf
            EndIf
            jm_nextAttempt_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 0
        EndIf
        jm_nextAttempt_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_6215f322533da299), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_processInvalidation_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), AuthenticationHelper__uget_timeout(this)) <> 0) Then
            jm_invalidateSession_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
        jm_setTimeout_1__hS(AuthenticationHelper__uget_weblisketSession(this), jgetf_TRUE_STRING(BooleanFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationHelper__uget_commonStrings(this)), this, jr_str(jls_3f46b7f67586033f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_outputSessionInfo_0%(this%)
    Local l_calendar%, l_timeCreated%, l_stringBuffer%, l_lastAccess%, jt_0%, l_e%
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_timeCreated = jm_getCreationTime_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lastAccess = jm_getLastAccessedTime_0(AuthenticationHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_355fbf53cbe3cf5f), jr_strOfLong(((jm_getTimeInMillis_0(l_calendar) - l_lastAccess)))), jr_str(jls_f011944f48cebc43)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (AuthenticationHelper__uget_role(this) <> 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_cc8ba9a292556176))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AuthenticationHelper__uget_authenticated(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_65cf8c1eb2de18ea))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, AuthenticationHelper__uget_sessionUserName(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_45c90286ef808e25))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(AuthenticationHelper__uget_role(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f011944f48cebc43))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_6ef586107a3cb491))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, ((jm_getSessionTimeout_0(AuthenticationHelper__uget_role(this)) - ((jm_getTimeInMillis_0(l_calendar) - l_timeCreated)))))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f011944f48cebc43))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2478dc8722f47b42))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, jm_getSessionTimeout_0(AuthenticationHelper__uget_role(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f011944f48cebc43))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2478dc8722f47b42))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_appendlong_1__hL(l_stringBuffer, jm_getSessionInactivityTimeout_0(AuthenticationHelper__uget_role(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_f011944f48cebc43))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_append_1__hS(l_stringBuffer, jr_str(jls_6793ffcee50e28a1))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_902b0d55fddef6f8)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationHelper__m_getRole_0%(this%)
    Return AuthenticationHelper__uget_role(this)
    Return 0
    Return 0
End Function
; jstr jls_15cd1ef98add6823 "invalidRole()"
; jstr jls_16f2a23418e8b0a9 "isRarelyUsedSession()"
; jstr jls_1a58f50b64a764e3 "validRole()"
; jstr jls_2478dc8722f47b42 "Inactivity Time Allowed: "
; jstr jls_2800c066dabb71c9 "Session Is Old - Timeout: "
; jstr jls_355fbf53cbe3cf5f "Time Since Last Access: "
; jstr jls_3f46b7f67586033f "processInvalidation()"
; jstr jls_45c90286ef808e25 " Role: "
; jstr jls_5844ebe07d8bbd29 "invalidateSession()"
; jstr jls_6215f322533da299 "processIfNewLogin()"
; jstr jls_65cf8c1eb2de18ea " UserName: "
; jstr jls_6793ffcee50e28a1 "Role Is Not Set<br/>~000A"
; jstr jls_6e0d65c017e330e8 "Trying New login<p/>"
; jstr jls_6ef586107a3cb491 "Time Left: "
; jstr jls_70de973bb12a9858 "Failed to set valid role"
; jstr jls_7599daec6cdf197f "Session Is Rarely Used - Timeout: "
; jstr jls_76e022905a25e4f3 "Sorry your username and password is invalid on this page. "
; jstr jls_89dc18ee686526b8 "isAuthenticationSessionValid()"
; jstr jls_902b0d55fddef6f8 "Error"
; jstr jls_9177c83d9480e4ec "Starting: "
; jstr jls_a34d0134ce66729b "isSessionOld()"
; jstr jls_ae6b5364db5f7540 "Failed to set role invalid"
; jstr jls_c30787c07468ff74 " > "
; jstr jls_c83458c6c9f27409 " Eval: "
; jstr jls_ca97298320df47bf "Role Is Not In Session"
; jstr jls_cc8ba9a292556176 "Auth: "
; jstr jls_eb156a1ea4e2ad57 "isAuthenticatedSessionValid()"
; jstr jls_f011944f48cebc43 "<br/>~000A"

