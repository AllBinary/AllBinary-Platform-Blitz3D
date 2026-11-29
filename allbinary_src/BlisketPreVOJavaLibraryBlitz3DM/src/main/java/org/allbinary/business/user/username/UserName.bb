; jpackage org.allbinary.business.user.username
; jclass UserName extends Object
; jfield UserName logUtil userName
Global UserName__sinit% = 0
Global UserName__sv_instance% = 0
Function UserName__sget_instance%()
    UserName__clinit()
    Return UserName__sv_instance
    Return 0
End Function
Function UserName__sset_instance%(v%)
    UserName__clinit()
    UserName__sv_instance = v
    Return v
    Return 0
End Function
Function UserName__clinit%()
    If (UserName__sinit <> 0) Then
        Return 0
    EndIf
    UserName__sinit = 1
    Object__clinit()
    UserName__sv_instance = UserName__new_0()
    Return 0
    Return 0
End Function
Function UserName__initFields%(this%)
    UserName__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserName__s_getInstance_0%()
    UserName__clinit()
    Return UserName__sget_instance()
    Return 0
    Return 0
End Function
Function UserName__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserName__initFields(this)
    Return 0
    Return 0
End Function
Function UserName__new_0%()
    Local this%
    UserName__clinit()
    this = jnew(jcid_UserName, jsize_UserName)
    UserName__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserName__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserName__initFields(this)
    UserName__uset_userName(this, jm_get_1__hS(l_hashMap, UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserName__new_1%(p_hashMap%)
    Local this%
    UserName__clinit()
    this = jnew(jcid_UserName, jsize_UserName)
    UserName__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserName__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return jm_isValid_1__hS(this, UserName__uget_userName(this))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserName__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jr_str(jls_a81644216b5bb7ed), l_e)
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
Function UserName__m_get_0%(this%)
    Return UserName__uget_userName(this)
    Return 0
    Return 0
End Function
Function UserName__m_isValid_1__pS%(this%, p_aUserName%)
    Local l_aUserName%, l_commonStrings%, l_booleanFactory%, l_valid%, jt_0%, l_e%
    l_aUserName = p_aUserName
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_booleanFactory = BooleanFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_valid = jgetf_TRUE(l_booleanFactory)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserName__uget_logUtil(this), jr_concat(jr_str(jls_ff1004300fb59aa7), l_aUserName), this, jgetf_IS_VALID(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_aUserName, 5, UserData__sget_MAXLEN()) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(UserName__uget_logUtil(this), jr_str(jls_a4a465f7cab2c18e), this, jgetf_IS_VALID(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_valid = jgetf_FALSE(l_booleanFactory)
        EndIf
        Return l_valid
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserName__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(l_commonStrings), l_e)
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
Function UserName__s_getValidationInfo_1__pS%(p_aUserName%)
    Local l_aUserName%
    UserName__clinit()
    l_aUserName = p_aUserName
    If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), l_aUserName, 5, UserData__sget_MAXLEN()) = 0) Then
        Return jr_str(jls_5d5ef63e3e581c73)
    EndIf
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
; jstr jls_5d5ef63e3e581c73 "Please enter a User Name with more than 5 characters.<br/>"
; jstr jls_a4a465f7cab2c18e "UserName is invalid"
; jstr jls_a81644216b5bb7ed "isUserNameValid()"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_ff1004300fb59aa7 "UserName: "

