; jpackage admin.tags
; jclass AuthenticationTag extends CustomTagSupport
; jfield AuthenticationTag logUtil command userName password newPassword roles propertiesHashMap
Global AuthenticationTag__sinit% = 0
Function AuthenticationTag__clinit%()
    If (AuthenticationTag__sinit <> 0) Then
        Return 0
    EndIf
    AuthenticationTag__sinit = 1
    CustomTagSupport__clinit()
    Return 0
    Return 0
End Function
Function AuthenticationTag__initFields%(this%)
    AuthenticationTag__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationTag__init_0%(this%)
    Local l_stringUtil%
    CustomTagSupport__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationTag__initFields(this)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthenticationTag__uset_userName(this, jgetf_EMPTY_STRING(l_stringUtil))
    AuthenticationTag__uset_password(this, jgetf_EMPTY_STRING(l_stringUtil))
    Return 0
    Return 0
End Function
Function AuthenticationTag__new_0%()
    Local this%
    AuthenticationTag__clinit()
    this = jnew(jcid_AuthenticationTag, jsize_AuthenticationTag)
    AuthenticationTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AuthenticationTag__m_setCommand_1__pS%(this%, p_command%)
    Local l_command%
    l_command = p_command
    AuthenticationTag__uset_command(this, l_command)
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_setUserName_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    AuthenticationTag__uset_userName(this, l_userName)
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    AuthenticationTag__uset_password(this, l_value)
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_setNewPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    AuthenticationTag__uset_newPassword(this, l_value)
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_setRoles_1__pO%(this%, p_values%)
    Local l_values%
    l_values = p_values
    AuthenticationTag__uset_roles(this, l_values)
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_changePassword_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationRequestHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_8fd3951165016a39), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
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
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_81bafe459950f664), l_e)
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
Function AuthenticationTag__m_newPassword_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationRequestHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_14a88b9d2f52c55b), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_result)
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
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_fc35e325c4f76929), l_e)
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
Function AuthenticationTag__m_invalidateSession_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_resultInteger%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_84018305af64e180), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultInteger = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_intValue_0(l_resultInteger)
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
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_5844ebe07d8bbd29), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return TagSupport__sget_SKIP_BODY()
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_isSessionOld_0%(this%)
    Local l_anyType%, l_helperClass%, l_method%, l_resultBoolean%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_helperClass, jr_str(jls_2bc84e1cdb596618), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_resultBoolean)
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
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_a34d0134ce66729b), l_e)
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
Function AuthenticationTag__m_isRoleValid_0%(this%)
    Local l_anyType%, l_addressHelperClass%, jt_0%, l_methodParams%, l_method%, jt_1%, l_methodArgs%
    Local l_resultBoolean%, jt_2%, l_e%, jt_3%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationRequestHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = jr_newArray(3)
        jr_aput(jt_0, 0, jr_classNameOf(AuthenticationTag__uget_userName(this)))
        jr_aput(jt_0, 1, jr_classNameOf(AuthenticationTag__uget_password(this)))
        jr_aput(jt_0, 2, jr_classNameOf(AuthenticationTag__uget_roles(this)))
        l_methodParams = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSA(l_addressHelperClass, jr_str(jls_101382bcde280671), l_methodParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = jr_newArray(3)
        jr_aput(jt_1, 0, AuthenticationTag__uget_userName(this))
        jr_aput(jt_1, 1, AuthenticationTag__uget_password(this))
        jr_aput(jt_1, 2, AuthenticationTag__uget_roles(this))
        l_methodArgs = jt_1
        l_resultBoolean = jm_invoke_2__hOA(l_method, l_anyType, l_methodArgs)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_resultBoolean)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_ca7963ef4e362ca1), l_e)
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
Function AuthenticationTag__m_validRole_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_963795756721ca59), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
            l_error = jr_str(jls_70de973bb12a9858)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_1a58f50b64a764e3), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_invalidRole_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_result%, jt_0%, l_e%, jt_1%, l_error%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_b2005b26b65c717b), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_result = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_result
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
            l_error = jr_str(jls_ae6b5364db5f7540)
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_15cd1ef98add6823), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            Return l_error
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AuthenticationTag__m_isAuthenticationSessionValid_0%(this%)
    Local l_anyType%, l_addressHelperClass%, jt_0%, l_methodParams%, l_method%, jt_1%, l_methodArgs%
    Local l_resultBoolean%, jt_2%, l_e%, jt_3%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = jr_newArray(1)
        jr_aput(jt_0, 0, jr_classNameOf(AuthenticationTag__uget_roles(this)))
        l_methodParams = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSA(l_addressHelperClass, jr_str(jls_929b643f2d947a0e), l_methodParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = jr_newArray(1)
        jr_aput(jt_1, 0, AuthenticationTag__uget_roles(this))
        l_methodArgs = jt_1
        l_resultBoolean = jm_invoke_2__hOA(l_method, l_anyType, l_methodArgs)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_resultBoolean)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_89dc18ee686526b8), l_e)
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
Function AuthenticationTag__m_processIfNewLogin_0%(this%)
    Local l_anyType%, l_helperClass%, jt_0%, l_methodParams%, l_method%, jt_1%, l_methodArgs%
    Local l_resultBoolean%, jt_2%, l_e%, jt_3%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = jr_newArray(2)
        jr_aput(jt_0, 0, jr_classNameOf(AuthenticationTag__uget_userName(this)))
        jr_aput(jt_0, 1, jr_classNameOf(AuthenticationTag__uget_password(this)))
        l_methodParams = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSA(l_helperClass, jr_str(jls_c596d05a75e7196a), l_methodParams)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = jr_newArray(2)
        jr_aput(jt_1, 0, AuthenticationTag__uget_userName(this))
        jr_aput(jt_1, 1, AuthenticationTag__uget_password(this))
        l_methodArgs = jt_1
        l_resultBoolean = jm_invoke_2__hOA(l_method, l_anyType, l_methodArgs)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_resultBoolean)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_3 = (jexc <> 0)
        If jt_3 Then
            jt_3 = (jr_catch(jcid_Exception))
        EndIf
        If jt_3 Then
            l_e = jexc
            jexc = 0
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_6215f322533da299), l_e)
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
Function AuthenticationTag__m_processInvalidation_0%(this%)
    Local l_anyType%, l_addressHelperClass%, l_method%, l_resultBoolean%, jt_0%, l_e%, jt_1%
    Repeat
        l_anyType = jm_getInstance_2__hOU(AuthenticationHelperFactory__new_0(), AuthenticationTag__uget_propertiesHashMap(this), AuthenticationTag__uget_pageContext(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHelperClass = jr_classNameOf(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_method = jm_getMethod_2__hSN(l_addressHelperClass, jr_str(jls_16fa34404ac766ca), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resultBoolean = jm_invoke_2__hON(l_method, l_anyType, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_booleanValue_0(l_resultBoolean)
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
                jm_put_4__hSOSU(AuthenticationTag__uget_logUtil(this), jgetf_EXCEPTION(AuthenticationTag__uget_commonStrings(this)), this, jr_str(jls_48057f472df110c6), l_e)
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
Function AuthenticationTag__m_doStartTag_0%(this%)
    Local l_stringUtil%, l_request%, l_stringBuffer%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%
    Local jt_6%, jt_7%, jt_8%, jt_9%, jt_10%, l_e%, jt_11%
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_request = jm_getRequest_0(AuthenticationTag__uget_pageContext(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_faa7a8be9fa9f0c0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hU(l_stringBuffer, jm_getRequestURI_0(l_request))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (AuthenticationTag__uget_command(this) <> 0) Then
            AuthenticationTag__uset_propertiesHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_NEWPASSWORD()) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_ae3bb2a1ac617501), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_newPassword_0(this) = 0) Then
                    jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_61152755ae360f0e))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return AuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                Else
                    jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_ebbf6a86c6c3eb91))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return AuthenticationTag__uget_SKIP_BODY(this)
                EndIf
            ElseIf (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_CHANGEPASSWORD()) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_8f1e77e0d2be21da), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_changePassword_0(this) = 0) Then
                    jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_c1935f3eaeb242a0))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return AuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                Else
                    jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_07b39f4f5204b8c4))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return AuthenticationTag__uget_SKIP_BODY(this)
                EndIf
            ElseIf (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), WeblisketSessionData__sget_INVALIDATESESSION()) = 0) Then
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_4f8edc0f67a6f0ff), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Return jm_invalidateSession_0(this)
            Else
                If (jm_isSessionOld_0(this) <> 0) Then
                    If (jm_processInvalidation_0(this) <> 0) Then
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_1b0c46d59a0f9528), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_b6819145cec884ec))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return TagSupport__sget_SKIP_BODY()
                        Else
                            Return TagSupport__sget_EVAL_BODY_INCLUDE()
                        EndIf
                    Else
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_8e9fc61d3746219e), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return TagSupport__sget_SKIP_BODY()
                        Else
                            Return TagSupport__sget_EVAL_BODY_INCLUDE()
                        EndIf
                    EndIf
                EndIf
                jt_0 = (AuthenticationTag__uget_userName(this) = 0)
                If Not jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(AuthenticationTag__uget_userName(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
                EndIf
                jt_2 = (jt_0)
                If jt_2 Then
                    jt_1 = (AuthenticationTag__uget_password(this) = 0)
                    If Not jt_1 Then
                        jt_1 = (jm_compareTo_1__hS(AuthenticationTag__uget_password(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
                    EndIf
                    jt_2 = (jt_1)
                EndIf
                jt_3 = jt_2
                If jt_3 Then
                    jt_3 = (AuthenticationTag__uget_roles(this) <> 0)
                EndIf
                jt_4 = jt_3
                If jt_4 Then
                    jt_4 = (jm_isAuthenticationSessionValid_0(this) <> 0)
                EndIf
                If jt_4 Then
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_e6bf57802084134b), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                        Return TagSupport__sget_EVAL_BODY_INCLUDE()
                    Else
                        Return TagSupport__sget_SKIP_BODY()
                    EndIf
                EndIf
                jt_5 = (AuthenticationTag__uget_userName(this) <> 0)
                If jt_5 Then
                    jt_5 = (AuthenticationTag__uget_password(this) <> 0)
                EndIf
                jt_6 = jt_5
                If jt_6 Then
                    jt_6 = (jm_processIfNewLogin_0(this) <> 0)
                EndIf
                If jt_6 Then
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_e0288cfa60318ad1), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_isRoleValid_0(this) <> 0) Then
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_7ce1dedd45843515), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_strOf(AuthenticationTag__u_validRole_0(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return AuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                        Else
                            Return AuthenticationTag__uget_SKIP_BODY(this)
                        EndIf
                    Else
                        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                            jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_0cdfa9dee4a5a72e), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        jm_print_1(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_strOf(AuthenticationTag__u_invalidRole_0(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                            Return AuthenticationTag__uget_SKIP_BODY(this)
                        Else
                            Return AuthenticationTag__uget_EVAL_BODY_INCLUDE(this)
                        EndIf
                    EndIf
                Else
                    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                        jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jr_str(jls_29616e349017da1f), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    jt_7 = (AuthenticationTag__uget_userName(this) <> 0)
                    If jt_7 Then
                        jt_7 = (jm_compareTo_1__hS(AuthenticationTag__uget_userName(this), jgetf_EMPTY_STRING(l_stringUtil)) <> 0)
                    EndIf
                    jt_8 = jt_7
                    If jt_8 Then
                        jt_8 = (AuthenticationTag__uget_password(this) <> 0)
                    EndIf
                    jt_9 = jt_8
                    If jt_9 Then
                        jt_9 = (jm_compareTo_1__hS(AuthenticationTag__uget_password(this), jgetf_EMPTY_STRING(l_stringUtil)) <> 0)
                    EndIf
                    If jt_9 Then
                        jm_print_1__hS(jm_getOut_0(AuthenticationTag__uget_pageContext(this)), jr_str(jls_6e18d3dd2eb831f5))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
                If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_JSPTAG(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                    jm_putF_3__hSOS(AuthenticationTag__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_264a0b950ff38e18)), AuthenticationTag__uget_userName(this)), jr_str(jls_6b68e55f171ff4f1)), AuthenticationTag__uget_password(this)), jr_str(jls_16c49bb0400897b6)), AuthenticationTag__uget_command(this))), this, jgetf_DO_START_TAG(AuthenticationTag__uget_tagStrings(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                If (jm_compareTo_1__hS(AuthenticationTag__uget_command(this), GLOBALS2__sget_PROCESSBODYIFAUTHENTICATED()) = 0) Then
                    Return TagSupport__sget_SKIP_BODY()
                Else
                    Return TagSupport__sget_EVAL_BODY_INCLUDE()
                EndIf
            EndIf
        EndIf
        Return AuthenticationTag__uget_SKIP_BODY(this)
        Exit
    Forever
    jt_10 = (jexc <> 0)
    If jt_10 Then
        jt_10 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_10 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(AuthenticationTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return AuthenticationTag__uget_SKIP_BODY(this)
    Else
        jt_11 = (jexc <> 0)
        If jt_11 Then
            jt_11 = (jr_catch(jcid_Exception))
        EndIf
        If jt_11 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(AuthenticationTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return AuthenticationTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_07b39f4f5204b8c4 "Password Changed Successfully.<p/>"
; jstr jls_0cdfa9dee4a5a72e "Role is not valid - Processing new login"
; jstr jls_101382bcde280671 "isRoleValid"
; jstr jls_14a88b9d2f52c55b "newPassword"
; jstr jls_15cd1ef98add6823 "invalidRole()"
; jstr jls_16c49bb0400897b6 " Command: "
; jstr jls_16fa34404ac766ca "processInvalidation"
; jstr jls_1a58f50b64a764e3 "validRole()"
; jstr jls_1b0c46d59a0f9528 "Processing Invalidation"
; jstr jls_264a0b950ff38e18 "Major authentication error - userName: "
; jstr jls_29616e349017da1f "Invalid Login"
; jstr jls_2bc84e1cdb596618 "isSessionOld"
; jstr jls_48057f472df110c6 "isSetToInvalidate()"
; jstr jls_4f8edc0f67a6f0ff "INVALIDATESESSION"
; jstr jls_5844ebe07d8bbd29 "invalidateSession()"
; jstr jls_61152755ae360f0e "New Password Request Failed.<p/>"
; jstr jls_6215f322533da299 "processIfNewLogin()"
; jstr jls_6b68e55f171ff4f1 " Password: "
; jstr jls_6e18d3dd2eb831f5 "Sorry your username and/or password is invalid.<p/>"
; jstr jls_70de973bb12a9858 "Failed to set valid role"
; jstr jls_7ce1dedd45843515 "Role is valid - Processing new login"
; jstr jls_81bafe459950f664 "changePassword()"
; jstr jls_84018305af64e180 "invalidateSession"
; jstr jls_89dc18ee686526b8 "isAuthenticationSessionValid()"
; jstr jls_8e9fc61d3746219e "Preparing session for invalidation"
; jstr jls_8f1e77e0d2be21da "Change Password"
; jstr jls_8fd3951165016a39 "changePassword"
; jstr jls_929b643f2d947a0e "isAuthenticationSessionValid"
; jstr jls_963795756721ca59 "validRole"
; jstr jls_a34d0134ce66729b "isSessionOld()"
; jstr jls_ae3bb2a1ac617501 "New Password"
; jstr jls_ae6b5364db5f7540 "Failed to set role invalid"
; jstr jls_b2005b26b65c717b "invalidRole"
; jstr jls_b6819145cec884ec "Please login again.<p>"
; jstr jls_c1935f3eaeb242a0 "Password Change Attempt Failed.<p/>"
; jstr jls_c596d05a75e7196a "processIfNewLogin"
; jstr jls_ca7963ef4e362ca1 "isRoleValid()"
; jstr jls_e0288cfa60318ad1 "Processing new login."
; jstr jls_e6bf57802084134b "Authenticated session is valid"
; jstr jls_ebbf6a86c6c3eb91 "New Password Was Sent.<p/>"
; jstr jls_faa7a8be9fa9f0c0 " Request URI: "
; jstr jls_fc35e325c4f76929 "newPassword()"

