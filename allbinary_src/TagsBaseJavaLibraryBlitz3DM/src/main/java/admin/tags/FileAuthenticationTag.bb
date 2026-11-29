; jpackage admin.tags
; jclass FileAuthenticationTag extends CustomTagSupport
; jfield FileAuthenticationTag logUtil attemptsInteger weblisketSession request command userName password newPassword authenticated sessionUserName role timeout roles
Global FileAuthenticationTag__sinit% = 0
Function FileAuthenticationTag__clinit%()
    If (FileAuthenticationTag__sinit <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__initFields%(this%)
    FileAuthenticationTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__init_0%(this%)
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__initFields(this)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__new_0%()
    Local this%
    FileAuthenticationTag__clinit()
    this = jnew(jcid_FileAuthenticationTag, jsize_FileAuthenticationTag)
    FileAuthenticationTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileAuthenticationTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    FileAuthenticationTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_setUserName_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    FileAuthenticationTag__uset_userName(this, l_userName)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FileAuthenticationTag__uset_password(this, l_value)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_setNewPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    FileAuthenticationTag__uset_newPassword(this, l_value)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_setRoles_1__pO%(this%, p_values%)
    Local l_values%
    l_values = p_values
    FileAuthenticationTag__uset_roles(this, l_values)
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_makeSessionValid_2__pOS%(this%, p_storedRole%, p_userName%)
    Local l_storedRole%, l_userName%
    l_storedRole = p_storedRole
    l_userName = p_userName
    jm_setAuthenticated_0(FileAuthenticationTag__uget_weblisketSession(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRole_1__hO(FileAuthenticationTag__uget_weblisketSession(this), l_storedRole)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(FileAuthenticationTag__uget_weblisketSession(this), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAttribute_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLEPASSWORD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_getFormData_0%(this%)
    FileAuthenticationTag__uset_authenticated(this, jm_getAuthentication_0(FileAuthenticationTag__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__uset_sessionUserName(this, jm_getUserName_0(FileAuthenticationTag__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__uset_role(this, jm_getRole_0(FileAuthenticationTag__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__uset_attemptsInteger(this, jm_getAttempts_0(FileAuthenticationTag__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileAuthenticationTag__uset_timeout(this, jm_getTimeout_0(FileAuthenticationTag__uget_weblisketSession(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_nextAttempt_0%(this%)
    Local jt_0%
    jt_0 = (FileAuthenticationTag__uget_attemptsInteger(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_intValue_0(FileAuthenticationTag__uget_attemptsInteger(this)) > 0)
    EndIf
    If jt_0 Then
        jm_setAttempts_1__hO(FileAuthenticationTag__uget_weblisketSession(this), Integer__new_1((jm_intValue_0(FileAuthenticationTag__uget_attemptsInteger(this)) + 1)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setAttempts_1__hO(FileAuthenticationTag__uget_weblisketSession(this), Integer__new_1(1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_changePassword_0%(this%)
    Local l_userName%, l_password%, l_newPassword%, l_newReenteredPassword%, l_installerInfo%
    Local jt_0%, l_e%, jt_1%
    Repeat
        l_userName = jm_getParameter_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_password = jm_getParameter_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLEPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPassword = jm_getParameter_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLENEWPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newReenteredPassword = jm_getParameter_1__hS(FileAuthenticationTag__uget_request(this), WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_newPassword, l_newReenteredPassword) <> 0) Then
            Return 0
        EndIf
        l_installerInfo = InstallerInfo__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_2__hSS(l_installerInfo, l_userName, l_password) <> 0) Then
            jm_setPassword_1__hS(l_installerInfo, l_newPassword)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_write_0(l_installerInfo)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setUserName_1__hS(FileAuthenticationTag__uget_weblisketSession(this), l_userName)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setPassword_1__hS(FileAuthenticationTag__uget_weblisketSession(this), l_newPassword)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_5844ebe07d8bbd29), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_invalidateSession_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_clear_0(FileAuthenticationTag__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_intValue_0(Integer__new_1(TagSupport__sget_EVAL_BODY_INCLUDE()))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_5844ebe07d8bbd29), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return TagSupport__sget_SKIP_BODY()
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_isSessionOld_0%(this%)
    Local l_timeCreated%, l_sessionTimout%, l_calendar%, l_timeFirst%, l_stringBuffer%, jt_0%
    Local l_e%
    Repeat
        If (FileAuthenticationTag__uget_role(this) <> 0) Then
            l_timeCreated = jm_getCreationTime_0(FileAuthenticationTag__uget_weblisketSession(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_sessionTimout = jm_getSessionTimeout_0(FileAuthenticationTag__uget_role(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_calendar = Calendar__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_timeFirst = (jm_getTimeInMillis_0(l_calendar) - l_sessionTimout)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_timeFirst > l_timeCreated) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_2800c066dabb71c9))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendlong_1__hL(l_stringBuffer, l_sessionTimout)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_c83458c6c9f27409))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendlong_1__hL(l_stringBuffer, l_timeFirst)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_c30787c07468ff74))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_appendlong_1__hL(l_stringBuffer, l_timeCreated)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_a34d0134ce66729b))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return jm_booleanValue_0(1)
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_ca97298320df47bf), this, jr_str(jls_a34d0134ce66729b))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Return jm_booleanValue_0(jm_isRarelyUsedSession_0(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_a34d0134ce66729b), l_e)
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
Function FileAuthenticationTag__m_isRarelyUsedSession_0%(this%)
    Local l_timeCreated%, l_lastAccess%, l_timePassed%, l_calendar%, l_timeFirst%, l_stringBuffer%
    If (FileAuthenticationTag__uget_role(this) <> 0) Then
        l_timeCreated = jm_getCreationTime_0(FileAuthenticationTag__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lastAccess = jm_getLastAccessedTime_0(FileAuthenticationTag__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_timePassed = jm_getSessionInactivityTimeout_0(FileAuthenticationTag__uget_role(this))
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
            jm_appendlong_1__hL(l_stringBuffer, l_timePassed)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_16f2a23418e8b0a9))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_AUTHENTICATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_ca97298320df47bf), this, jr_str(jls_16f2a23418e8b0a9))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function FileAuthenticationTag__m_isRoleValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_makeSessionValid_2__hUS(this, jgetf_INSTALLER(BasicUserRoleFactory__s_getInstance_0()), FileAuthenticationTag__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(1)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_ca7963ef4e362ca1), l_e)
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
Function FileAuthenticationTag__m_validRole_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%, l_error%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_37411a7f54e71ac4))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_1a58f50b64a764e3), l_e)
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
Function FileAuthenticationTag__m_invalidRole_0%(this%)
    Local l_stringBuffer%, jt_0%, l_e%, l_error%
    Repeat
        jm_setAuthenticated_1__hZ(FileAuthenticationTag__uget_weblisketSession(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_bd2509fea0cb5c23))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_37411a7f54e71ac4))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_15cd1ef98add6823), l_e)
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
Function FileAuthenticationTag__m_isAuthenticationSessionValid_0%(this%)
    Local l_size%, l_index%, jfirst_N76196%, l_mustBeOfRole%, jt_0%, jt_1%, l_e%
    Repeat
        If (jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), FileAuthenticationTag__uget_authenticated(this)) <> 0) Then
            l_size = jm_size_0(FileAuthenticationTag__uget_roles(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N76196 = 1
            Repeat
                If (Not jfirst_N76196) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N76196 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_mustBeOfRole = jm_get_1__hI(FileAuthenticationTag__uget_roles(this), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_0 = (FileAuthenticationTag__uget_sessionUserName(this) <> 0)
                If jt_0 Then
                    jt_0 = (jm_equals_1__hO(FileAuthenticationTag__uget_role(this), l_mustBeOfRole) <> 0)
                EndIf
                If jt_0 Then
                    Return jm_booleanValue_0(1)
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_booleanValue_0(0)
        EndIf
        Return jm_booleanValue_0(0)
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_89dc18ee686526b8), l_e)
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
Function FileAuthenticationTag__m_processIfNewLogin_0%(this%)
    Local jt_0%, jt_1%, jt_2%, l_login%, l_installerInfo%, jt_3%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_bb2aaee3bd25f8c1), FileAuthenticationTag__uget_userName(this)), jr_str(jls_2e9624b11a2e6780)), jr_strOf(jm_getAttempts_0(FileAuthenticationTag__uget_weblisketSession(this)))), this, jr_str(jls_6215f322533da299))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (FileAuthenticationTag__uget_userName(this) <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_userName(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
        EndIf
        jt_1 = jt_0
        If jt_1 Then
            jt_1 = (FileAuthenticationTag__uget_password(this) <> 0)
        EndIf
        jt_2 = jt_1
        If jt_2 Then
            jt_2 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_password(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
        EndIf
        If jt_2 Then
            l_login = 0
            l_installerInfo = InstallerInfo__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isValid_2__hSS(l_installerInfo, FileAuthenticationTag__uget_userName(this), FileAuthenticationTag__uget_password(this)) <> 0) Then
                l_login = GLOBALS2__sget_LOGINSUCCESS()
            Else
                l_login = GLOBALS2__sget_LOGINFAILED()
            EndIf
            If (jm_compareTo_1__hS(l_login, GLOBALS2__sget_LOGINSUCCESS()) = 0) Then
                jm_setAttempts_1__hO(FileAuthenticationTag__uget_weblisketSession(this), Integer__new_1(0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jm_booleanValue_0(1)
            EndIf
            jm_nextAttempt_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_booleanValue_0(0)
        EndIf
        jm_nextAttempt_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(0)
        Exit
    Forever
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_Exception))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_6215f322533da299), l_e)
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
Function FileAuthenticationTag__m_processInvalidation_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getFromString_1__hS(BooleanUtil__s_getInstance_0(), FileAuthenticationTag__uget_timeout(this)) <> 0) Then
            jm_invalidateSession_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_booleanValue_0(1)
        EndIf
        jm_setTimeout_1__hS(FileAuthenticationTag__uget_weblisketSession(this), jgetf_TRUE_STRING(BooleanFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(FileAuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(FileAuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_48057f472df110c6), l_e)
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
Function FileAuthenticationTag__m_doStartTag_0%(this%)
    Local l_stringUtil%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    Local l_stringBuffer%, jt_10%, l_e%, jt_11%
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        FileAuthenticationTag__uset_request(this, jm_getRequest_0(FileAuthenticationTag__uget_pageContext(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        FileAuthenticationTag__uset_weblisketSession(this, BasicWeblisketSession__new_1(FileAuthenticationTag__uget_pageContext(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_getFormData_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_8428552d86c0d262), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (FileAuthenticationTag__uget_command(this) <> 0) Then
            If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_CHANGEPASSWORD()) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_8f1e77e0d2be21da), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_changePassword_0(this) = 0) Then
                    jm_print_1__hS(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_str(jls_f75864556cadf3f9))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return FileAuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                Else
                    jm_print_1__hS(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_str(jls_d6834d1a7e9d0514))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return FileAuthenticationTag__uget_SKIP_BODY(this)
                EndIf
            ElseIf (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), WeblisketSessionData__sget_INVALIDATESESSION()) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_4f8edc0f67a6f0ff), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return jm_invalidateSession_0(this)
            Else
                If (jm_isSessionOld_0(this) <> 0) Then
                    If (jm_processInvalidation_0(this) <> 0) Then
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_1b0c46d59a0f9528), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1__hS(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_str(jls_b6819145cec884ec))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return TagSupport__sget_SKIP_BODY()
                        Else
                            Return TagSupport__sget_EVAL_BODY_INCLUDE()
                        EndIf
                    Else
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_8e9fc61d3746219e), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return TagSupport__sget_SKIP_BODY()
                        Else
                            Return TagSupport__sget_EVAL_BODY_INCLUDE()
                        EndIf
                    EndIf
                EndIf
                jt_0 = (FileAuthenticationTag__uget_userName(this) = 0)
                If Not jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_userName(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
                EndIf
                jt_2 = (jt_0)
                If jt_2 Then
                    jt_1 = (FileAuthenticationTag__uget_password(this) = 0)
                    If Not jt_1 Then
                        jt_1 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_password(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
                    EndIf
                    jt_2 = (jt_1)
                EndIf
                jt_3 = jt_2
                If jt_3 Then
                    jt_3 = (FileAuthenticationTag__uget_roles(this) <> 0)
                EndIf
                jt_4 = jt_3
                If jt_4 Then
                    jt_4 = (jm_isAuthenticationSessionValid_0(this) <> 0)
                EndIf
                If jt_4 Then
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_e6bf57802084134b), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                        Return TagSupport__sget_EVAL_BODY_INCLUDE()
                    Else
                        Return TagSupport__sget_SKIP_BODY()
                    EndIf
                EndIf
                jt_5 = (FileAuthenticationTag__uget_userName(this) <> 0)
                If jt_5 Then
                    jt_5 = (FileAuthenticationTag__uget_password(this) <> 0)
                EndIf
                jt_6 = jt_5
                If jt_6 Then
                    jt_6 = (jm_processIfNewLogin_0(this) <> 0)
                EndIf
                If jt_6 Then
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_e0288cfa60318ad1), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_isRoleValid_0(this) <> 0) Then
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_7ce1dedd45843515), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_strOf(FileAuthenticationTag__u_validRole_0(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return FileAuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                        Else
                            Return FileAuthenticationTag__uget_SKIP_BODY(this)
                        EndIf
                    Else
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_0cdfa9dee4a5a72e), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_strOf(FileAuthenticationTag__u_invalidRole_0(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return FileAuthenticationTag__uget_SKIP_BODY(this)
                        Else
                            Return FileAuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                        EndIf
                    EndIf
                Else
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jr_str(jls_29616e349017da1f), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    jt_7 = (FileAuthenticationTag__uget_userName(this) <> 0)
                    If jt_7 Then
                        jt_7 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_userName(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
                    EndIf
                    jt_8 = jt_7
                    If jt_8 Then
                        jt_8 = (FileAuthenticationTag__uget_password(this) <> 0)
                    EndIf
                    jt_9 = jt_8
                    If jt_9 Then
                        jt_9 = (jm_compareTo_1__hS(FileAuthenticationTag__uget_password(this), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) <> 0)
                    EndIf
                    If jt_9 Then
                        jm_print_1__hS(jm_getOut_0(FileAuthenticationTag__uget_pageContext(this)), jr_str(jls_58d8fa797a1f4a36))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    l_stringBuffer = StringMaker__new_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_264a0b950ff38e18))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, FileAuthenticationTag__uget_userName(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_6b68e55f171ff4f1))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, FileAuthenticationTag__uget_password(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jr_str(jls_16c49bb0400897b6))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, FileAuthenticationTag__uget_command(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_putF_3__hSOS(FileAuthenticationTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(FileAuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_compareTo_1__hS(FileAuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                    Return TagSupport__sget_SKIP_BODY()
                Else
                    Return TagSupport__sget_EVAL_BODY_INCLUDE()
                EndIf
            EndIf
        EndIf
        Return FileAuthenticationTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_10 = (jexc <> 0)
    If jt_10 Then
        jt_10 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_10 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(FileAuthenticationTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return FileAuthenticationTag__uget_SKIP_BODY(this)
    Else
        jt_11 = (jexc <> 0)
        If jt_11 Then
            jt_11 = (jr_catch(jcid_Exception))
        EndIf
        If jt_11 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(FileAuthenticationTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return FileAuthenticationTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0cdfa9dee4a5a72e "Role is not valid - Processing new login"
; jstr jls_15cd1ef98add6823 "invalidRole()"
; jstr jls_16c49bb0400897b6 " Command: "
; jstr jls_16f2a23418e8b0a9 "isRarelyUsedSession()"
; jstr jls_1a58f50b64a764e3 "validRole()"
; jstr jls_1b0c46d59a0f9528 "Processing Invalidation"
; jstr jls_264a0b950ff38e18 "Major authentication error - userName: "
; jstr jls_2800c066dabb71c9 "Session Is Old - Timeout: "
; jstr jls_29616e349017da1f "Invalid Login"
; jstr jls_2e9624b11a2e6780 " Attempt: "
; jstr jls_37411a7f54e71ac4 "Trying New login<p>"
; jstr jls_48057f472df110c6 "isSetToInvalidate()"
; jstr jls_4f8edc0f67a6f0ff "INVALIDATESESSION"
; jstr jls_5844ebe07d8bbd29 "invalidateSession()"
; jstr jls_58d8fa797a1f4a36 "Sorry your username and/or password is invalid.<p>"
; jstr jls_6215f322533da299 "processIfNewLogin()"
; jstr jls_6b68e55f171ff4f1 " Password: "
; jstr jls_70de973bb12a9858 "Failed to set valid role"
; jstr jls_7599daec6cdf197f "Session Is Rarely Used - Timeout: "
; jstr jls_7ce1dedd45843515 "Role is valid - Processing new login"
; jstr jls_8428552d86c0d262 "Started"
; jstr jls_89dc18ee686526b8 "isAuthenticationSessionValid()"
; jstr jls_8e9fc61d3746219e "Preparing session for invalidation"
; jstr jls_8f1e77e0d2be21da "Change Password"
; jstr jls_a34d0134ce66729b "isSessionOld()"
; jstr jls_ae6b5364db5f7540 "Failed to set role invalid"
; jstr jls_b6819145cec884ec "Please login again.<p>"
; jstr jls_bb2aaee3bd25f8c1 "Starting for User: "
; jstr jls_bd2509fea0cb5c23 "Sorry your username and password is invalid on this page."
; jstr jls_c30787c07468ff74 " > "
; jstr jls_c83458c6c9f27409 " Eval: "
; jstr jls_ca7963ef4e362ca1 "isRoleValid()"
; jstr jls_ca97298320df47bf "Role Is Not In Session"
; jstr jls_d6834d1a7e9d0514 "Password Changed Successfully.<p>"
; jstr jls_e0288cfa60318ad1 "Processing new login."
; jstr jls_e6bf57802084134b "Authenticated session is valid"
; jstr jls_f75864556cadf3f9 "Password Change Attempt Failed.<p>"

