; jpackage org.allbinary.data.tables.user
; jclass UserEntity extends AbSqlBean implements UserEntityInterface
; jfield UserEntity logUtil tableName COMMAND_SUCCESS_FOR_USER PASSWORD_LABEL EQUALS COMMAND_SUCCESS_BUT_LOGIN_FAILED INVALID_PASSWORD_LABEL NOT_EQUAL END_QUOTES
Global UserEntity__sinit% = 0
Function UserEntity__clinit%()
    If (UserEntity__sinit <> 0) Then
        Return 0
    EndIf
    UserEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function UserEntity__initFields%(this%)
    UserEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_tableName(this, jr_str(jls_ee11cbb19052e40b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_COMMAND_SUCCESS_FOR_USER(this, jr_str(jls_26f58ccd80fff46e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_PASSWORD_LABEL(this, jr_str(jls_6b68e55f171ff4f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_EQUALS(this, jr_str(jls_2063849717d32dd1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_COMMAND_SUCCESS_BUT_LOGIN_FAILED(this, jr_str(jls_7f85601a00a5fb0d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_INVALID_PASSWORD_LABEL(this, jr_str(jls_5ec43f2efd325172))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_NOT_EQUAL(this, jr_str(jls_13ecca6f098cfeb3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__uset_END_QUOTES(this, jgetf_QUOTE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserEntity__initFields(this)
    jm_setTableName_1__hS(this, UserEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEntity__new_0%()
    Local this%
    UserEntity__clinit()
    this = jnew(jcid_UserEntity, jsize_UserEntity)
    UserEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%, jt_0%, l_e%
    l_values = p_values
    Repeat
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOU(UserEntity__uget_logUtil(this), jgetf_SUCCESS(UserEntity__uget_commonStrings(this)), this, UserEntity__uget_INSERT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOUU(UserEntity__uget_logUtil(this), jgetf_FAILURE(UserEntity__uget_commonStrings(this)), this, UserEntity__uget_INSERT(this), l_e)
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
Function UserEntity__m_getAdministrators_0%(this%)
    Return jm_getUsersWithRole_1__hU(this, jgetf_ADMINISTRATOR(UserRoleFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function UserEntity__m_getStoreManagers_1__pO%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_keysAndValues%, l_usersVector%, l_usersHashMapVector%, l_size%
    Local l_i%, jfirst_N79182%, l_userHashMap%
    l_storeFrontInterface = p_storeFrontInterface
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jm_toString_0(UserRoleData__sget_NAME()), jm_toString_0(jgetf_STOREMANAGER(UserRoleFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, UserData__sget_PERMISSIONS(), jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_usersHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N79182 = 1
    Repeat
        If (Not jfirst_N79182) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N79182 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_userHashMap = jm_get_1__hI(l_usersHashMapVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_userHashMap <> 0) Then
            jm_add_1__hO(l_usersVector, User__new_1(l_userHashMap))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_usersVector
    Return 0
    Return 0
End Function
Function UserEntity__m_getCustomers_0%(this%)
    Return jm_getUsersWithRole_1__hU(this, jgetf_CUSTOMER(UserRoleFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function UserEntity__m_getUsersWithRole_1__pO%(this%, p_userRole%)
    Local l_userRole%, l_keysAndValues%, l_usersVector%, l_usersHashMapVector%, l_size%, l_index%
    Local jfirst_N79792%, l_userHashMap%
    l_userRole = p_userRole
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jm_toString_0(UserRoleData__sget_NAME()), jm_toString_0(l_userRole))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_usersHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79792 = 1
    Repeat
        If (Not jfirst_N79792) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79792 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userHashMap = jm_get_1__hI(l_usersHashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_userHashMap <> 0) Then
            jm_add_1__hO(l_usersVector, User__new_1(l_userHashMap))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_usersVector
    Return 0
    Return 0
End Function
Function UserEntity__m_getUsers_1__pO%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%, l_keysAndValues%, l_usersVector%, l_usersHashMapVector%, l_size%
    Local l_index%, jfirst_N80319%, l_userHashMap%
    l_storeFrontInterface = p_storeFrontInterface
    l_keysAndValues = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_keysAndValues, jgetf_NAME(StoreFrontData__s_getInstance_0()), jm_getName_0(l_storeFrontInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_usersHashMapVector = AbSqlBean__m_getRows_1__hO(this, l_keysAndValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_usersHashMapVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N80319 = 1
    Repeat
        If (Not jfirst_N80319) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80319 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_userHashMap = jm_get_1__hI(l_usersHashMapVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_userHashMap <> 0) Then
            jm_add_1__hO(l_usersVector, User__new_1(l_userHashMap))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_usersVector
    Return 0
    Return 0
End Function
Function UserEntity__m_getUser_1__pS%(this%, p_userName%)
    Local l_userName%, l_row%, l_userHashMap%
    l_userName = p_userName
    l_row = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_row, UserData__sget_USERNAME(), l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_userHashMap = AbSqlBean__m_getRow_1__hO(this, l_row)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_userHashMap <> 0) Then
        Return CreateUserFactory__s_getInstance_1__hO(l_userHashMap)
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEntity__m_deleteWhere_2__pSS%(this%, p_key%, p_value%)
    Local l_key%, l_value%, jt_0%, l_e%
    l_key = p_key
    l_value = p_value
    Repeat
        AbSqlBean__m_deleteWhere_2__hSS(this, l_key, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(UserEntity__uget_logUtil(this), jgetf_SUCCESS(UserEntity__uget_commonStrings(this)), this, jr_str(jls_3b1f1003ea0789fb))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserEntity__uget_logUtil(this), jgetf_FAILURE(UserEntity__uget_commonStrings(this)), this, jr_str(jls_3b1f1003ea0789fb), l_e)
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
Function UserEntity__m_login_2__pSS%(this%, p_userName%, p_password%)
    Local l_userName%, l_password%, l_isUserNameAndPasswordCorrect%, l_result%, l_encryption%
    Local jt_0%, l_stringBuffer%, jt_1%, l_e%
    l_userName = p_userName
    l_password = p_password
    Repeat
        l_isUserNameAndPasswordCorrect = 0
        l_result = AbSqlBean__m_getField_3__hSSS(this, UserData__sget_USERNAME(), l_userName, UserData__sget_PASSWORD())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_encryption = AbSqlBean__m_getField_3__hSSS(this, UserData__sget_USERNAME(), l_userName, jgetf_ENCRYPTION(EntryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_encryption <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(l_encryption, jgetf_EMPTY_STRING(UserEntity__uget_stringUtil(this))) <> 0)
        EndIf
        If jt_0 Then
            l_isUserNameAndPasswordCorrect = jm_compareTo_1__hU(l_result, jm_encrypt_1__hS(SuperCrypt__new_1(jm_intValue_0(Integer__new_1(l_encryption))), l_password))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(UserEntity__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_7f85601a00a5fb0d), l_userName), jr_str(jls_aff5d1c2cef297f2)), this, jr_str(jls_d56b699830e77ba5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return GLOBALS2__sget_LOGINFAILED()
        EndIf
        If (l_isUserNameAndPasswordCorrect = 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_COMMAND_SUCCESS_FOR_USER(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_userName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_PASSWORD_LABEL(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_password)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_EQUALS(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_result)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(UserEntity__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d56b699830e77ba5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return GLOBALS2__sget_LOGINSUCCESS()
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_COMMAND_SUCCESS_BUT_LOGIN_FAILED(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_userName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_INVALID_PASSWORD_LABEL(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hU(l_stringBuffer, jm_encrypt_1__hS(SuperCrypt__new_1(jm_intValue_0(Integer__new_1(l_encryption))), l_password))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_NOT_EQUAL(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_result)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, UserEntity__uget_END_QUOTES(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(UserEntity__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d56b699830e77ba5))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return GLOBALS2__sget_LOGINFAILED()
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(UserEntity__uget_logUtil(this), jgetf_FAILURE(UserEntity__uget_commonStrings(this)), this, jr_str(jls_d56b699830e77ba5), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_902b0d55fddef6f8)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEntity__m_update_2__pSO%(this%, p_userName%, p_updatedValues%)
    Local l_userName%, l_updatedValues%
    l_userName = p_userName
    l_updatedValues = p_updatedValues
    AbSqlBean__m_updateWhere_3__hSSO(this, UserData__sget_USERNAME(), l_userName, l_updatedValues)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserEntity__m_dropTables_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function UserEntity__m_createTableStatement_0%(this%)
    Local l_entryData%, l_stringBuffer%
    l_entryData = EntryData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(UserEntity__uget_sqlStrings(this))), UserEntity__uget_tableName(this)), jgetf_START(UserEntity__uget_sqlStrings(this))), UserData__sget_USERNAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_PREFIXNAME()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_FIRSTNAME()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_LASTNAME()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_MIDDLENAME()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_SUFFIXNAME()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_COMPANY()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_POSITIONATCOMPANY()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_MAINEMAIL()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_SECONDARYEMAIL()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_HOMEPHONE()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_CELLPHONE()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_WORKPHONE()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_OTHERCONTACT()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_ELECTRONICDEVICE()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_FAX()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), jm_toString_0(UserRoleData__sget_NAME())), jgetf_MAX_CHAR_COLUMN_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_CONFIGURATION()), jgetf_BLOB_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_PERMISSIONS()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), jgetf_ENCRYPTION(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_SECRET()), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), UserData__sget_PASSWORD()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), jgetf_ENABLE(l_entryData)), jgetf_MAX_CHAR_COLUMN(UserEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(UserEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(UserEntity__uget_sqlStrings(this))), UserData__sget_USERNAME()), jgetf_END(UserEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function UserEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function UserEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_13ecca6f098cfeb3 "~0022!=~0022"
; jstr jls_2063849717d32dd1 "=="
; jstr jls_26f58ccd80fff46e "Command Success for user: "
; jstr jls_3b1f1003ea0789fb "deleteWhere"
; jstr jls_5ec43f2efd325172 " Password: ~000A~0022"
; jstr jls_6b68e55f171ff4f1 " Password: "
; jstr jls_7f85601a00a5fb0d "Command Success but login failed for user: "
; jstr jls_902b0d55fddef6f8 "Error"
; jstr jls_aff5d1c2cef297f2 " because user did not exist"
; jstr jls_d56b699830e77ba5 "login"
; jstr jls_ee11cbb19052e40b "user"

