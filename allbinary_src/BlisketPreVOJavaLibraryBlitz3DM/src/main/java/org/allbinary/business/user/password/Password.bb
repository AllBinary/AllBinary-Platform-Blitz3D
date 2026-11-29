; jpackage org.allbinary.business.user.password
; jclass Password extends Object
; jfield Password logUtil password
Global Password__sinit% = 0
Function Password__clinit%()
    If (Password__sinit <> 0) Then
        Return 0
    EndIf
    Password__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Password__initFields%(this%)
    Password__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Password__init_1%(this%, p_password%)
    Local l_password%
    l_password = p_password
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Password__initFields(this)
    Password__uset_password(this, l_password)
    Return 0
    Return 0
End Function
Function Password__new_1%(p_password%)
    Local this%
    Password__clinit()
    this = jnew(jcid_Password, jsize_Password)
    Password__init_1(this, p_password)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Password__m_set_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Password__uset_password(this, l_value)
    Return 0
    Return 0
End Function
Function Password__m_get_0%(this%)
    Return Password__uget_password(this)
    Return 0
    Return 0
End Function
Function Password__m_isValid_0%(this%)
    Local l_commonStrings%, l_valid%, jt_0%, l_e%
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_valid = 1
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(Password__uget_logUtil(this), jr_concat(jr_str(jls_f2d0e7946bfaabc5), Password__uget_password(this)), this, jgetf_IS_VALID(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), Password__uget_password(this), 6, UserData__sget_MAXLEN()) = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATION(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(Password__uget_logUtil(this), jr_str(jls_e641fcd245864ea1), this, jgetf_IS_VALID(l_commonStrings))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_valid = 0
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(Password__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), jr_str(jls_dc647eb65e6711e1), jgetf_IS_VALID(l_commonStrings), l_e)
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
Function Password__m_getValidationInfo_0%(this%)
    Local l_stringUtil%
    If (jm_isValidRequired_3__hSII(StringValidationUtil__s_getInstance_0(), Password__uget_password(this), 6, UserData__sget_MAXLEN()) = 0) Then
        Return jr_str(jls_099df12aabe25b5d)
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_EMPTY_STRING(l_stringUtil)
    Return 0
    Return 0
End Function
Function Password__m_toVector_1__pS%(this%, p_secret%)
    Local l_secret%, l_random%, l_vector%
    l_secret = p_secret
    Password__uset_password(this, jm_getNonNull_1__hS(StringUtil__s_getInstance_0(), Password__uget_password(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_random = jm_nextInt_1__hI(Random__new_0(), SuperCrypt__sget_KEYMAX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, jm_toString_0(Integer__new_1(l_random)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, l_secret)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(l_vector, jm_encrypt_1__hS(SuperCrypt__new_1(l_random), Password__uget_password(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function Password__m_toHashMap_1__pS%(this%, p_secret%)
    Local l_secret%, l_values%, l_random%
    l_secret = p_secret
    Password__uset_password(this, jm_getNonNull_1__hS(StringUtil__s_getInstance_0(), Password__uget_password(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_values = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_random = jm_nextInt_1__hI(Random__new_0(), SuperCrypt__sget_KEYMAX())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ENCRYPTION(EntryData__s_getInstance_0()), jm_toString_0(Integer__new_1(l_random)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_SECRET(), l_secret)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSU(l_values, UserData__sget_PASSWORD(), jm_encrypt_1__hS(SuperCrypt__new_1(l_random), Password__uget_password(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
; jstr jls_099df12aabe25b5d "Please enter a Password with more than 6 characters.<br />"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_dc647eb65e6711e1 "Password"
; jstr jls_e641fcd245864ea1 "Password is invalid"
; jstr jls_f2d0e7946bfaabc5 "Password: "

