; jpackage admin.taghelpers
; jclass AuthenticationRequestHelper extends TagHelper
; jfield AuthenticationRequestHelper logUtil abeClientInformation weblisketSession request
Global AuthenticationRequestHelper__sinit% = 0
Function AuthenticationRequestHelper__clinit%()
    If (AuthenticationRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__sinit = 1
    TagHelper__clinit()
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelper__initFields%(this%)
    AuthenticationRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelper__init_2%(this%, p_hashMap%, p_pageContext%)
    Local l_hashMap%, l_pageContext%
    l_hashMap = p_hashMap
    l_pageContext = p_pageContext
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__initFields(this)
    AuthenticationRequestHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelper__new_2%(p_hashMap%, p_pageContext%)
    Local this%
    AuthenticationRequestHelper__clinit()
    this = jnew(jcid_AuthenticationRequestHelper, jsize_AuthenticationRequestHelper)
    AuthenticationRequestHelper__init_2(this, p_hashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationRequestHelper__init_b_2%(this%, p_hashMap%, p_httpServletRequest%)
    Local l_hashMap%, l_httpServletRequest%
    l_hashMap = p_hashMap
    l_httpServletRequest = p_httpServletRequest
    TagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__initFields(this)
    AuthenticationRequestHelper__uset_weblisketSession(this, WeblisketSession__new_2(l_hashMap, l_httpServletRequest))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationRequestHelper__uset_request(this, l_httpServletRequest)
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelper__new_b_2%(p_hashMap%, p_httpServletRequest%)
    Local this%
    AuthenticationRequestHelper__clinit()
    this = jnew(jcid_AuthenticationRequestHelper, jsize_AuthenticationRequestHelper)
    AuthenticationRequestHelper__init_b_2(this, p_hashMap, p_httpServletRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationRequestHelper__m_generateNewPassword_0%(this%)
    Local jt_0%, l_startIndex%
    jt_0 = (AuthenticationRequestHelper__uget_weblisketSession(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_getId_0(AuthenticationRequestHelper__uget_weblisketSession(this)) <> 0)
    EndIf
    If jt_0 Then
        l_startIndex = jm_length_0(jm_getId_0(AuthenticationRequestHelper__uget_weblisketSession(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_startIndex >= 8) Then
            Return jm_substring_1__hI(jm_getId_0(AuthenticationRequestHelper__uget_weblisketSession(this)), (l_startIndex - 8))
        Else
            jthrow(Exception__new_1(jr_str(jls_b34a89d80689456d)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_fd4ea38c05893468)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationRequestHelper__m_newPassword_0%(this%)
    Local l_userName%, l_email%, l_userEntityInterface%, l_userInterface%, jt_0%, l_newPassword%
    Local l_newPasswordHashMap%, jt_1%, l_e%
    Repeat
        l_userName = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_email = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), UserData__sget_MAINEMAIL())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_concat(jr_str(jls_8a14ccd7f30b1885), l_userName), this, jr_str(jls_fc35e325c4f76929))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_userEntityInterface = UserEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userInterface = jm_getUser_1__hS(l_userEntityInterface, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getMainEmail_0(l_userInterface), l_email) <> 0) Then
            jt_0 = (jm_getSecondaryEmail_0(l_userInterface) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(jm_getSecondaryEmail_0(l_userInterface), l_email) <> 0)
            EndIf
            If jt_0 Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_cccfb8fa15788fea), this, jr_str(jls_fc35e325c4f76929))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return 0
            EndIf
        EndIf
        l_newPassword = jm_generateNewPassword_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPassword_1__hS(l_userInterface, l_newPassword)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPasswordHashMap = jm_toPasswordHashMap_0(l_userInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_2__hSO(UserEntityFactory__s_getInstance_0(), l_userName, l_newPasswordHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_0(NewPasswordEmail__new_3(AuthenticationRequestHelper__uget_abeClientInformation(this), l_userInterface, l_newPassword))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_concat(jr_str(jls_9cc0ed4504fa714c), l_userName), this, jr_str(jls_fc35e325c4f76929))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationRequestHelper__uget_commonStrings(this)), this, jr_str(jls_fc35e325c4f76929), l_e)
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
Function AuthenticationRequestHelper__m_changePassword_0%(this%)
    Local l_userName%, l_passwordString%, l_newPassword%, l_newReenteredPassword%, l_password%
    Local l_sessionPassword%, l_userEntityInterface%, l_userInterface%, l_login%, l_newPasswordHashMap%
    Local jt_0%, l_e%
    Repeat
        l_userName = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_passwordString = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPassword = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLENEWPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newReenteredPassword = jm_getParameter_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEREENTERNEWPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_concat(jr_str(jls_a2b51e94ee02bf5b), l_userName), this, jr_str(jls_81bafe459950f664))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_password = Password__new_1(l_newPassword)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(l_password)) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_967a1ce21384b510), this, jr_str(jls_81bafe459950f664))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        If (jm_compareTo_1__hS(l_newPassword, l_newReenteredPassword) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_7a5f9d61b4ce0df9), this, jr_str(jls_81bafe459950f664))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_sessionPassword = jm_getPassword_0(AuthenticationRequestHelper__uget_weblisketSession(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEntityInterface = UserEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userInterface = jm_getUser_1__hS(l_userEntityInterface, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_login = jm_login_2__hSS(l_userEntityInterface, l_userName, l_passwordString)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_login, GLOBALS2__sget_LOGINSUCCESS()) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_f366c7ac9f23b8ee), this, jr_str(jls_81bafe459950f664))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_newPasswordHashMap = jm_toHashMap_1__hN(l_password, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_update_2__hSO(UserEntityFactory__s_getInstance_0(), l_userName, l_newPasswordHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_process_0(NewPasswordEmail__new_3(AuthenticationRequestHelper__uget_abeClientInformation(this), l_userInterface, l_newPassword))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_6251f76f321f7b4e), this, jr_str(jls_81bafe459950f664))
            If (jexc <> 0) Then
                Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationRequestHelper__uget_logUtil(this), jr_str(jls_6251f76f321f7b4e), this, jr_str(jls_81bafe459950f664), l_e)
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
Function AuthenticationRequestHelper__m_isRoleValid_3__pSSO%(this%, p_userName%, p_password%, p_roles%)
    Local l_userName%, l_password%, l_roles%, l_userEntityInterface%, l_userInterface%, l_basicUserRoleArray%
    Local l_size%, l_index%, jfirst_N76388%, l_nextRole%, l_stringBuffer%, jt_0%, l_e%
    l_userName = p_userName
    l_password = p_password
    l_roles = p_roles
    Repeat
        l_userEntityInterface = UserEntityFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userInterface = jm_getUser_1__hS(l_userEntityInterface, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getRole_0(l_userInterface) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_5eb035f88c704d20), jr_strOf(jm_getRole_0(l_userInterface))), jr_str(jls_d7bb4377cee38d1b)), jm_toString_0(l_roles)), this, jr_str(jls_ca7963ef4e362ca1))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
        EndIf
        l_basicUserRoleArray = jm_toArray_0(l_roles)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_basicUserRoleArray)
        l_index = 0
        jfirst_N76388 = 1
        Repeat
            If (Not jfirst_N76388) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76388 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_nextRole = jr_aget(l_basicUserRoleArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_equals_1__hO(jm_getBasicUserRole_0(jm_getRole_0(l_userInterface)), l_nextRole) <> 0) Then
                jm_validateSession_1__hO(l_userInterface, AuthenticationRequestHelper__uget_weblisketSession(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeAttribute_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEUSERNAME())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeAttribute_1__hS(AuthenticationRequestHelper__uget_request(this), WeblisketSessionData__sget_REMOVABLEPASSWORD())
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return 1
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_76c41dabcbdb502c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_getRole_0(l_userInterface)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_d7bb4377cee38d1b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_roles))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AuthenticationRequestHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ca7963ef4e362ca1))
            If (jexc <> 0) Then
                Exit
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AuthenticationRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationRequestHelper__uget_commonStrings(this)), this, jr_str(jls_ca7963ef4e362ca1), l_e)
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
; jstr jls_5eb035f88c704d20 "Role is null: "
; jstr jls_6251f76f321f7b4e "Authentication Failed"
; jstr jls_76c41dabcbdb502c "Role is not valid: "
; jstr jls_7a5f9d61b4ce0df9 "New Password Fields Do Not Match"
; jstr jls_81bafe459950f664 "changePassword()"
; jstr jls_8a14ccd7f30b1885 "Generating New Password For: "
; jstr jls_967a1ce21384b510 "New Password Is Not Valid"
; jstr jls_9cc0ed4504fa714c "Generated New Password For: "
; jstr jls_a2b51e94ee02bf5b "Changing Password For User: "
; jstr jls_b34a89d80689456d "Error Generating New Password"
; jstr jls_ca7963ef4e362ca1 "isRoleValid()"
; jstr jls_cccfb8fa15788fea "Requested Email Is Not In User Profile"
; jstr jls_d7bb4377cee38d1b " Valid Roles: "
; jstr jls_f366c7ac9f23b8ee "Authentication Successful"
; jstr jls_fc35e325c4f76929 "newPassword()"
; jstr jls_fd4ea38c05893468 "No Session Available For Generating New Password"

