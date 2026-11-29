; jpackage org.allbinary.data.tables.user.address
; jclass StreetAddressesEntity extends AbSqlBean implements StreetAddressesEntityInterface
; jfield StreetAddressesEntity logUtil userName
Global StreetAddressesEntity__sinit% = 0
Function StreetAddressesEntity__clinit%()
    If (StreetAddressesEntity__sinit <> 0) Then
        Return 0
    EndIf
    StreetAddressesEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__initFields%(this%)
    StreetAddressesEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddressesEntity__initFields(this)
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__new_0%()
    Local this%
    StreetAddressesEntity__clinit()
    this = jnew(jcid_StreetAddressesEntity, jsize_StreetAddressesEntity)
    StreetAddressesEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddressesEntity__init_1%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddressesEntity__initFields(this)
    StreetAddressesEntity__uset_userName(this, l_userName)
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__new_1%(p_userName%)
    Local this%
    StreetAddressesEntity__clinit()
    this = jnew(jcid_StreetAddressesEntity, jsize_StreetAddressesEntity)
    StreetAddressesEntity__init_1(this, p_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StreetAddressesEntity__m_remove_1__pO%(this%, p_index%)
    Local l_index%, l_whereHashMap%, jt_0%, l_e%
    l_index = p_index
    Repeat
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_whereHashMap, StreetAddressData__sget_ID(), jm_toString_0(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_deleteWhere_1__hO(this, l_whereHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jgetf_SUCCESS(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926))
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926), l_e)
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
Function StreetAddressesEntity__m_add_1__pO%(this%, p_address%)
    Local l_address%
    l_address = p_address
    jm_add_2__hOS(this, l_address, jgetf_INTEGER_MAX_VALUE_STRING(TableDataFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_add_2__pOS%(this%, p_address%, p_index%)
    Local l_address%, l_index%, l_values%, l_calendar%, l_time%, jt_0%, l_e%
    l_address = p_address
    l_index = p_index
    Repeat
        l_values = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getName_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getStreet_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getCity_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getState_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getCode_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, jm_getCountry_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDefault_1__hO(this, StreetAddressesEntity__u_getLastId_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jgetf_SUCCESS(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e))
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e), l_e)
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
Function StreetAddressesEntity__m_update_1__pO%(this%, p_address%)
    Local l_address%, l_addressHashMap%, l_whereKeyValuePairs%, jt_0%, l_e%
    l_address = p_address
    Repeat
        l_addressHashMap = jm_toHashMap_0(l_address)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereKeyValuePairs = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyValuePairs, StreetAddressData__sget_ID(), jm_getId_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyValuePairs, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyValuePairs, l_addressHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setDefault_1__hS(this, jm_getId_0(l_address))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jgetf_SUCCESS(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_3ac340832f29c115))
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e), l_e)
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
Function StreetAddressesEntity__m_getLastId_0%(this%)
    Return AbSqlBean__m_getLargestIntegerInColumnWhere_3__hSSS(this, StreetAddressData__sget_ID(), UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_get_0%(this%)
    Local l_streetAddressVector%, l_keyAndValue%, l_addressList%, l_size%, l_index%, jfirst_N76792%
    Local l_addressHashMap%, l_streetAddress%, jt_0%, l_e%
    Repeat
        l_streetAddressVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressList = AbSqlBean__m_getRows_1__hO(this, l_keyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_addressList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N76792 = 1
        Repeat
            If (Not jfirst_N76792) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76792 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_addressHashMap = jm_get_1__hI(l_addressList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_streetAddress = StreetAddress__new_1(l_addressHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_streetAddress <> 0) Then
                jm_add_1__hO(l_streetAddressVector, l_streetAddress)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_streetAddressVector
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jgetf_GET(StreetAddressesEntity__uget_commonStrings(this)), l_e)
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
Function StreetAddressesEntity__m_get_1__pO%(this%, p_index%)
    Local l_index%, l_keyAndValue%, l_addressHashMap%, jt_0%, l_e%
    l_index = p_index
    Repeat
        l_keyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, StreetAddressData__sget_ID(), jm_toString_0(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHashMap = AbSqlBean__m_getRow_1__hO(this, l_keyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addressHashMap <> 0) Then
            Return StreetAddress__new_1(l_addressHashMap)
        Else
            Return 0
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jgetf_GET(StreetAddressesEntity__uget_commonStrings(this)), l_e)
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
Function StreetAddressesEntity__m_getDefault_0%(this%)
    Local l_addressHashMap%, l_updateKeyAndValue%, l_streetAddress%, jt_0%, l_e%
    Repeat
        l_addressHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_updateKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, StreetAddressData__sget_DEFAULT(), StreetAddressData__sget_DEFAULT())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addressHashMap = AbSqlBean__m_getRow_1__hO(this, l_updateKeyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addressHashMap <> 0) Then
            l_streetAddress = StreetAddress__new_1(l_addressHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jgetf_SUCCESS(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_a330146eb288a355))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_streetAddress
        Else
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jr_str(jls_49f71a53e00afc7d), this, jr_str(jls_a330146eb288a355))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return 0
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_a330146eb288a355), l_e)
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
Function StreetAddressesEntity__m_setDefault_1__pS%(this%, p_value%)
    Local l_value%, l_updateKeyAndValue%, l_whereKeyAndValue%, l_streetAddress%, jt_0%, l_e%
    l_value = p_value
    Repeat
        l_updateKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, UserData__sget_USERNAME(), StreetAddressesEntity__uget_userName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streetAddress = jm_getDefault_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_streetAddress <> 0) Then
            jm_put_2__hSS(l_updateKeyAndValue, StreetAddressData__sget_DEFAULT(), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(l_whereKeyAndValue, StreetAddressData__sget_ID(), jm_getId_0(l_streetAddress))
            If (jexc <> 0) Then
                Exit
            EndIf
            AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyAndValue, l_updateKeyAndValue)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, StreetAddressData__sget_ID(), l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, StreetAddressData__sget_DEFAULT(), StreetAddressData__sget_DEFAULT())
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyAndValue, l_updateKeyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StreetAddressesEntity__uget_logUtil(this), jgetf_SUCCESS(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_d16b26f218cfb8cd))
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
            jm_put_4__hSOSU(StreetAddressesEntity__uget_logUtil(this), jgetf_FAILURE(StreetAddressesEntity__uget_commonStrings(this)), this, jr_str(jls_6e817722c7aa471d), l_e)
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
Function StreetAddressesEntity__m_getUserName_0%(this%)
    Return StreetAddressesEntity__uget_userName(this)
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hU(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(StreetAddressesEntity__uget_sqlStrings(this))), jm_getTableName_0(this)), jgetf_START(StreetAddressesEntity__uget_sqlStrings(this))), StreetAddressData__sget_ID()), jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL(StreetAddressesEntity__uget_sqlTypeStrings(this))), UserData__sget_USERNAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_DEFAULT()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_NAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_STREET()), jgetf_MAX_CHAR_COLUMN(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_CITY()), jgetf_MAX_CHAR_COLUMN(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_STATE()), jgetf_MAX_CHAR_COLUMN(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_CODE()), jgetf_MAX_CHAR_COLUMN(StreetAddressesEntity__uget_sqlTypeStrings(this))), StreetAddressData__sget_COUNTRY()), jgetf_MAX_CHAR_COLUMN(StreetAddressesEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(StreetAddressesEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(StreetAddressesEntity__uget_sqlStrings(this))), StreetAddressData__sget_ID()), jgetf_END(StreetAddressesEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_drop_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function StreetAddressesEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_34ec78fcc91ffb1e "add"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_49f71a53e00afc7d "No Default Address Found"
; jstr jls_6e817722c7aa471d "setShippingAddress"
; jstr jls_a330146eb288a355 "getDefault"
; jstr jls_d16b26f218cfb8cd "setDefault"

