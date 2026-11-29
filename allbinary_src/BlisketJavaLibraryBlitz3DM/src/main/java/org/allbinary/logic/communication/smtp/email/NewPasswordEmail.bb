; jpackage org.allbinary.logic.communication.smtp.email
; jclass NewPasswordEmail extends Object
; jfield NewPasswordEmail logUtil commonStrings abeClientInformation userInterface newPassword
Global NewPasswordEmail__sinit% = 0
Function NewPasswordEmail__clinit%()
    If (NewPasswordEmail__sinit <> 0) Then
        Return 0
    EndIf
    NewPasswordEmail__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function NewPasswordEmail__initFields%(this%)
    NewPasswordEmail__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewPasswordEmail__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewPasswordEmail__init_3%(this%, p_abeClientInformation%, p_userInterface%, p_newPassword%)
    Local l_abeClientInformation%, l_userInterface%, l_newPassword%
    l_abeClientInformation = p_abeClientInformation
    l_userInterface = p_userInterface
    l_newPassword = p_newPassword
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewPasswordEmail__initFields(this)
    NewPasswordEmail__uset_abeClientInformation(this, l_abeClientInformation)
    NewPasswordEmail__uset_userInterface(this, l_userInterface)
    NewPasswordEmail__uset_newPassword(this, l_newPassword)
    Return 0
    Return 0
End Function
Function NewPasswordEmail__new_3%(p_abeClientInformation%, p_userInterface%, p_newPassword%)
    Local this%
    NewPasswordEmail__clinit()
    this = jnew(jcid_NewPasswordEmail, jsize_NewPasswordEmail)
    NewPasswordEmail__init_3(this, p_abeClientInformation, p_userInterface, p_newPassword)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewPasswordEmail__m_process_0%(this%)
    jm_notifyStoreAdmin_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_notifyUser_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewPasswordEmail__m_notifyStoreAdmin_0%(this%)
    Local l_emailSubject%, l_emailBody%, l_basicEmailInfo%, l_emailInfo%, l_adminUserEmailEventHandler%
    Local jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NewPasswordEmail__uget_logUtil(this), jr_str(jls_359db876b29292d0), this, jr_str(jls_359db876b29292d0))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_emailSubject = jr_concat(jr_str(jls_6d6e2e5ab7534af4), jm_getUserName_0(NewPasswordEmail__uget_userInterface(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emailBody = jr_concat(jr_str(jls_39f0b20edf57b461), NewPasswordEmail__uget_newPassword(this))
        l_basicEmailInfo = AdminEmailInfo__new_2(l_emailSubject, l_emailBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emailInfo = EmailInfo__new_1(l_basicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminUserEmailEventHandler = jm_getInstance_2__hOU(AdminUserEmailEventHandlerSingletons__s_getInstance_0(), NewPasswordEmail__uget_abeClientInformation(this), UserEmailEventNameData__sget_NEWPASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hUO(l_adminUserEmailEventHandler, UserEmailEventNameData__sget_NEWPASSWORD(), l_emailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(NewPasswordEmail__uget_logUtil(this), jgetf_EXCEPTION(NewPasswordEmail__uget_commonStrings(this)), this, jr_str(jls_5cc59c438af7c433), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewPasswordEmail__m_notifyUser_0%(this%)
    Local l_subject%, l_body%, l_basicEmailInfo%, l_emailInfo%, l_userEmailEventHandler%, jt_0%
    Local l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(NewPasswordEmail__uget_logUtil(this), jr_str(jls_b7349b140e4d7f01), this, jr_str(jls_ea2dc025d9bb2dc3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_subject = jr_str(jls_ae3bb2a1ac617501)
        l_body = jr_concat(jr_str(jls_39f0b20edf57b461), NewPasswordEmail__uget_newPassword(this))
        l_basicEmailInfo = AdminEmailInfo__new_2(l_subject, l_body)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_emailInfo = EmailInfo__new_1(l_basicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_userEmailEventHandler = jm_getInstance_3__hOUO(UserEmailEventHandlerSingletons__s_getInstance_0(), NewPasswordEmail__uget_abeClientInformation(this), UserEmailEventNameData__sget_NEWPASSWORD(), NewPasswordEmail__uget_userInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hUO(l_userEmailEventHandler, UserEmailEventNameData__sget_NEWPASSWORD(), l_emailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(NewPasswordEmail__uget_logUtil(this), jgetf_EXCEPTION(NewPasswordEmail__uget_commonStrings(this)), this, jr_str(jls_d979f8ba892df4a7), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_359db876b29292d0 "notifyStoreAdmin"
; jstr jls_39f0b20edf57b461 "New Password: "
; jstr jls_5cc59c438af7c433 "emailAdmin"
; jstr jls_6d6e2e5ab7534af4 "New Password For User: "
; jstr jls_ae3bb2a1ac617501 "New Password"
; jstr jls_b7349b140e4d7f01 "Email User"
; jstr jls_d979f8ba892df4a7 "notifyUser"
; jstr jls_ea2dc025d9bb2dc3 "notifyUser()"

