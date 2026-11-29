; jpackage org.allbinary.business.user.modules
; jclass User extends Object implements UserInterface
; jfield User logUtil userName prefixName firstName lastName middleName suffixName company positionAtCompany mainEmail secondaryEmail homePhone cellPhone workPhone otherContact electronicDevice fax role encryption secret password enable permissions userConfigurationInterface
Global User__sinit% = 0
Function User__clinit%()
    If (User__sinit <> 0) Then
        Return 0
    EndIf
    User__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function User__initFields%(this%)
    User__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__initFields(this)
    User__uset_userConfigurationInterface(this, UserConfigurationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_password(this, Password__new_1(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__new_0%()
    Local this%
    User__clinit()
    this = jnew(jcid_User, jsize_User)
    User__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function User__init_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__initFields(this)
    jm_getFormData_1__hU(this, jm_toHashMap_0(RequestParams__new_1(l_request)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_userConfigurationInterface(this, UserConfigurationInterfaceFactory__s_getInstance_1__hO(jm_getRole_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__new_1%(p_request%)
    Local this%
    User__clinit()
    this = jnew(jcid_User, jsize_User)
    User__init_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function User__init_b_1%(this%, p_userHashMap%)
    Local l_userHashMap%
    l_userHashMap = p_userHashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__initFields(this)
    jm_getFormData_1__hO(this, l_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_userConfigurationInterface(this, UserConfigurationInterfaceFactory__s_getInstance_1__hO(jm_getRole_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__new_b_1%(p_userHashMap%)
    Local this%
    User__clinit()
    this = jnew(jcid_User, jsize_User)
    User__init_b_1(this, p_userHashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function User__m_getFormData_1__pO%(this%, p_userHashMap%)
    Local l_userHashMap%, l_stringUtil%, l_passwordString%, l_stringValidationUtil%, jt_0%, l_encryption%
    Local l_secret%, jt_1%
    l_userHashMap = p_userHashMap
    User__uset_userName(this, jm_get_0(UserName__new_1(l_userHashMap)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_passwordString = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_PASSWORD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, User__uget_userName(this)) <> 0)
    If jt_0 Then
        jt_0 = (jm_isEmpty_1__hS(l_stringValidationUtil, l_passwordString) <> 0)
    EndIf
    If jt_0 Then
        User__uset_userName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, WeblisketSessionData__sget_REMOVABLEUSERNAME())))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_passwordString = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, WeblisketSessionData__sget_REMOVABLEPASSWORD()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_encryption = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, jgetf_ENCRYPTION(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_secret = jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_SECRET()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_password(this, Password__new_1(l_passwordString))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_prefixName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_PREFIXNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_firstName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_FIRSTNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_lastName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_LASTNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_middleName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_MIDDLENAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_suffixName(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_SUFFIXNAME())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_company(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_COMPANY())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_positionAtCompany(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_POSITIONATCOMPANY())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_mainEmail(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_MAINEMAIL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_secondaryEmail(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_SECONDARYEMAIL())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_homePhone(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_HOMEPHONE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_cellPhone(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_CELLPHONE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_workPhone(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_WORKPHONE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_otherContact(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_OTHERCONTACT())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_electronicDevice(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_ELECTRONICDEVICE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_fax(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_FAX())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_role(this, UserRoleB__s_getRole_1__hO(jm_get_1__hS(l_userHashMap, jm_toString_0(UserRoleData__sget_NAME()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    User__uset_permissions(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, UserData__sget_PERMISSIONS())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isEmpty_1__hS(l_stringValidationUtil, User__uget_permissions(this)) = 0)
    If jt_1 Then
        jt_1 = (jm_compareTo_1__hS(User__uget_permissions(this), jgetf_NAME(StoreFrontData__s_getInstance_0())) = 0)
    EndIf
    If jt_1 Then
        User__uset_permissions(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, jgetf_NAME(StoreFrontData__s_getInstance_0()))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (User__uget_permissions(this) = 0) Then
        User__uset_permissions(this, jr_str(jls_e885f2c56f959230))
    EndIf
    User__uset_enable(this, jm_getNonNull_1__hO(l_stringUtil, jm_get_1__hS(l_userHashMap, jgetf_ENABLE(EntryData__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_isValid_0%(this%)
    Local l_valid%, l_stringValidationUtil%, jt_0%, jt_1%, l_e%, l_commonStrings%
    Repeat
        l_valid = 1
        If (jm_booleanValue_0(jm_isValid_1__hS(UserName__s_getInstance_0(), User__uget_userName(this))) = 0) Then
            l_valid = 0
        EndIf
        If (jm_booleanValue_0(jm_isValid_0(User__uget_password(this))) = 0) Then
            l_valid = 0
        EndIf
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_firstName(this), 1, UserData__sget_MAXLEN()) = 0) Then
            l_valid = 0
        EndIf
        If (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_lastName(this), 1, UserData__sget_MAXLEN()) = 0) Then
            l_valid = 0
        EndIf
        jt_0 = (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_mainEmail(this), 1, UserData__sget_MAXLEN()) = 0)
        If Not jt_0 Then
            jt_0 = (jm_indexOf_1__hS(User__uget_mainEmail(this), jr_str(jls_518ed29525738ceb)) = ($FFFFFFFF))
        EndIf
        If jt_0 Then
            l_valid = 0
        EndIf
        Return l_valid
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VALIDATIONERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(User__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(l_commonStrings), l_e)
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
Function User__m_validationInfo_0%(this%)
    Local l_stringValidationUtil%, l_stringBuffer%, jt_0%, jt_1%, l_e%
    Repeat
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, UserName__s_getValidationInfo_1__hS(User__uget_userName(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getValidationInfo_0(User__uget_password(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_firstName(this), 1, UserData__sget_MAXLEN()) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_b8cdd3fe530815d3))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_lastName(this), 1, UserData__sget_MAXLEN()) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0ce4c8e764812166))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (jm_isValidRequired_3__hSII(l_stringValidationUtil, User__uget_mainEmail(this), 1, UserData__sget_MAXLEN()) = 0)
        If Not jt_0 Then
            jt_0 = (jm_indexOf_1__hS(User__uget_mainEmail(this), jr_str(jls_518ed29525738ceb)) = ($FFFFFFFF))
        EndIf
        If jt_0 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_81f4fac0e01dee8f))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(User__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_userName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setPrefixName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_prefixName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setFirstName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_firstName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setLastName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_lastName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setMiddleName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_middleName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setSuffixName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_suffixName(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setCompany_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_company(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setPositionAtCompany_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_positionAtCompany(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setMainEmail_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_mainEmail(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setSecondaryEmail_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_secondaryEmail(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setHomePhone_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_homePhone(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setCellPhone_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_cellPhone(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setWorkPhone_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_workPhone(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setOtherContact_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_otherContact(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setElectronicContact_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_electronicDevice(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setFax_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_fax(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setRole_1__pO%(this%, p_role%)
    Local l_role%
    l_role = p_role
    User__uset_role(this, l_role)
    Return 0
    Return 0
End Function
Function User__m_setPermissions_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_permissions(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setEncryption_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_encryption(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setSecret_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    User__uset_secret(this, l_value)
    Return 0
    Return 0
End Function
Function User__m_setPassword_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    jm_set_1__hS(User__uget_password(this), l_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_enable_0%(this%)
    jm_setEnable_1__hS(this, jr_str(jls_93cba07454f06a4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_disable_0%(this%)
    jm_setEnable_1__hS(this, jr_str(jls_bafd7322c6e97d25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_setEnable_1__pS%(this%, p_enable%)
    Local l_enable%
    l_enable = p_enable
    User__uset_enable(this, l_enable)
    Return 0
    Return 0
End Function
Function User__m_getUserName_0%(this%)
    Return User__uget_userName(this)
    Return 0
    Return 0
End Function
Function User__m_getPrefixName_0%(this%)
    Return User__uget_prefixName(this)
    Return 0
    Return 0
End Function
Function User__m_getFirstName_0%(this%)
    Return User__uget_firstName(this)
    Return 0
    Return 0
End Function
Function User__m_getLastName_0%(this%)
    Return User__uget_lastName(this)
    Return 0
    Return 0
End Function
Function User__m_getMiddleName_0%(this%)
    Return User__uget_middleName(this)
    Return 0
    Return 0
End Function
Function User__m_getSuffixName_0%(this%)
    Return User__uget_suffixName(this)
    Return 0
    Return 0
End Function
Function User__m_getCompany_0%(this%)
    Return User__uget_company(this)
    Return 0
    Return 0
End Function
Function User__m_getPositionAtCompany_0%(this%)
    Return User__uget_positionAtCompany(this)
    Return 0
    Return 0
End Function
Function User__m_getMainEmail_0%(this%)
    Return User__uget_mainEmail(this)
    Return 0
    Return 0
End Function
Function User__m_getSecondaryEmail_0%(this%)
    Return User__uget_secondaryEmail(this)
    Return 0
    Return 0
End Function
Function User__m_getHomePhone_0%(this%)
    Return User__uget_homePhone(this)
    Return 0
    Return 0
End Function
Function User__m_getCellPhone_0%(this%)
    Return User__uget_cellPhone(this)
    Return 0
    Return 0
End Function
Function User__m_getWorkPhone_0%(this%)
    Return User__uget_workPhone(this)
    Return 0
    Return 0
End Function
Function User__m_getOtherContact_0%(this%)
    Return User__uget_otherContact(this)
    Return 0
    Return 0
End Function
Function User__m_getElectronicContact_0%(this%)
    Return User__uget_electronicDevice(this)
    Return 0
    Return 0
End Function
Function User__m_getFax_0%(this%)
    Return User__uget_fax(this)
    Return 0
    Return 0
End Function
Function User__m_getRole_0%(this%)
    Return User__uget_role(this)
    Return 0
    Return 0
End Function
Function User__m_getPermissions_0%(this%)
    Return User__uget_permissions(this)
    Return 0
    Return 0
End Function
Function User__m_getEncryption_0%(this%)
    Return User__uget_encryption(this)
    Return 0
    Return 0
End Function
Function User__m_getSecret_0%(this%)
    Return User__uget_secret(this)
    Return 0
    Return 0
End Function
Function User__m_getPassword_0%(this%)
    Return jm_get_0(User__uget_password(this))
    Return 0
    Return 0
End Function
Function User__m_toVector_0%(this%)
    Local l_values%, l_userConfigurationDomDocumentMapping%, l_calendar%, l_time%
    l_values = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_prefixName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_firstName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_lastName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_middleName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_suffixName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_company(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_positionAtCompany(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_mainEmail(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_secondaryEmail(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_homePhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_cellPhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_workPhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_otherContact(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_electronicDevice(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_fax(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, jm_toString_0(jm_getRole_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userConfigurationDomDocumentMapping = UserConfigurationDomDocumentMapping__new_1(jm_getUserConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, jm_toDomDocumentString_0(l_userConfigurationDomDocumentMapping))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_permissions(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAllList_1__hU(l_values, jm_toVector_1__hS(User__uget_password(this), User__uget_secret(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, User__uget_enable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function User__m_toHashMap_0%(this%)
    Local l_values%, l_userConfigurationDomDocumentMapping%, l_calendar%, l_time%
    l_values = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_USERNAME(), User__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_PREFIXNAME(), User__uget_prefixName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_FIRSTNAME(), User__uget_firstName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_LASTNAME(), User__uget_lastName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_MIDDLENAME(), User__uget_middleName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_SUFFIXNAME(), User__uget_suffixName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_COMPANY(), User__uget_company(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_POSITIONATCOMPANY(), User__uget_positionAtCompany(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_MAINEMAIL(), User__uget_mainEmail(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_SECONDARYEMAIL(), User__uget_secondaryEmail(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_HOMEPHONE(), User__uget_homePhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_CELLPHONE(), User__uget_cellPhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_WORKPHONE(), User__uget_workPhone(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_OTHERCONTACT(), User__uget_otherContact(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_ELECTRONICDEVICE(), User__uget_electronicDevice(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_FAX(), User__uget_fax(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getRole_0(this) <> 0) Then
        jm_put_2__hSS(l_values, jm_toString_0(UserRoleData__sget_NAME()), jm_toString_0(jm_getRole_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_userConfigurationDomDocumentMapping = UserConfigurationDomDocumentMapping__new_1(jm_getUserConfigurationInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_CONFIGURATION(), jm_toDomDocumentString_0(l_userConfigurationDomDocumentMapping))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_PERMISSIONS(), User__uget_permissions(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putAll_1__hU(l_values, jm_toHashMap_1__hS(User__uget_password(this), User__uget_secret(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_ENABLE(EntryData__s_getInstance_0()), User__uget_enable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function User__m_toPasswordHashMap_0%(this%)
    Return jm_toHashMap_1__hS(User__uget_password(this), User__uget_secret(this))
    Return 0
    Return 0
End Function
Function User__m_validateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    jm_setAuthenticated_0(l_weblisketSession)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRole_1__hO(l_weblisketSession, jm_getRole_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hO(l_weblisketSession, jm_getUserName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function User__m_updateSession_1__pO%(this%, p_weblisketSession%)
    Local l_weblisketSession%
    l_weblisketSession = p_weblisketSession
    Return 0
    Return 0
End Function
Function User__m_isSessionValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function User__m_getKey_0%(this%)
    Return User__uget_userName(this)
    Return 0
    Return 0
End Function
Function User__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function User__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function User__m_getUserConfigurationInterface_0%(this%)
    Return User__uget_userConfigurationInterface(this)
    Return 0
    Return 0
End Function
Function User__m_setUserConfigurationInterface_1__pO%(this%, p_userConfigurationInterface%)
    Local l_userConfigurationInterface%
    l_userConfigurationInterface = p_userConfigurationInterface
    User__uset_userConfigurationInterface(this, l_userConfigurationInterface)
    Return 0
    Return 0
End Function
; jstr jls_0ce4c8e764812166 "Please enter a valid Last Name.<br />"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_518ed29525738ceb "@"
; jstr jls_81f4fac0e01dee8f "Please enter a valid email address.<br />"
; jstr jls_93cba07454f06a4a "Yes"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_b8cdd3fe530815d3 "Please enter a valid First Name.<br />"
; jstr jls_bafd7322c6e97d25 "No"
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_e885f2c56f959230 "No Permissions"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

