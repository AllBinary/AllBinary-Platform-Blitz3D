; jpackage org.allbinary.data.tables.user.commerce.money.payment
; jclass PaymentEntity extends AbSqlBean implements PaymentEntityInterface
; jfield PaymentEntity logUtil tableName
Global PaymentEntity__sinit% = 0
Function PaymentEntity__clinit%()
    If (PaymentEntity__sinit <> 0) Then
        Return 0
    EndIf
    PaymentEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function PaymentEntity__initFields%(this%)
    PaymentEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentEntity__uset_tableName(this, jr_str(jls_f83c2a85d972a892))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentEntity__initFields(this)
    jm_setTableName_1__hS(this, PaymentEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentEntity__new_0%()
    Local this%
    PaymentEntity__clinit()
    this = jnew(jcid_PaymentEntity, jsize_PaymentEntity)
    PaymentEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentEntity__m_getLastId_1__pS%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    Return AbSqlBean__m_getLargestIntegerInColumnWhere_3__hSSS(this, PaymentData__sget_ID(), UserData__sget_USERNAME(), l_userName)
    Return 0
    Return 0
End Function
Function PaymentEntity__m_setDefault_2__pSO%(this%, p_userName%, p_index%)
    Local l_userName%, l_index%, l_updateKeyAndValue%, l_whereKeyAndValue%, l_paymentInterface%
    Local jt_0%, l_e%
    l_userName = p_userName
    l_index = p_index
    Repeat
        l_updateKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, UserData__sget_USERNAME(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentInterface = jm_getDefault_1__hS(this, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_paymentInterface <> 0) Then
            jm_put_2__hSS(l_updateKeyAndValue, jgetf_DEFAULT(EntryData__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(l_whereKeyAndValue, PaymentData__sget_ID(), jm_getId_0(l_paymentInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyAndValue, l_updateKeyAndValue)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, jgetf_DEFAULT(EntryData__s_getInstance_0()), jgetf_DEFAULT(EntryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, PaymentData__sget_ID(), jm_toString_0(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyAndValue, l_updateKeyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_d16b26f218cfb8cd))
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
            jm_put_4__hSOSU(PaymentEntity__uget_logUtil(this), jgetf_FAILURE(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_d16b26f218cfb8cd), l_e)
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
Function PaymentEntity__m_get_1__pS%(this%, p_userName%)
    Local l_userName%, l_paymentVector%, l_keyAndValue%, l_paymentList%, l_size%, l_index%, jfirst_N76910%
    Local l_paymentHashMap%, l_payment%, jt_0%, l_e%
    l_userName = p_userName
    Repeat
        l_paymentVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_keyAndValue, UserData__sget_USERNAME(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentList = AbSqlBean__m_getRows_1__hO(this, l_keyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_paymentList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N76910 = 1
        Repeat
            If (Not jfirst_N76910) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76910 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_paymentHashMap = jm_get_1__hI(l_paymentList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_payment = Payment__new_1(l_paymentHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_payment <> 0) Then
                jm_add_1__hO(l_paymentVector, l_payment)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_paymentVector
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
            jm_put_4__hSOSU(PaymentEntity__uget_logUtil(this), jgetf_FAILURE(PaymentEntity__uget_commonStrings(this)), this, jgetf_GET(PaymentEntity__uget_commonStrings(this)), l_e)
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
Function PaymentEntity__m_getDefault_1__pS%(this%, p_userName%)
    Local l_userName%, l_paymentHashMap%, l_updateKeyAndValue%, l_payment%, jt_0%, l_e%
    l_userName = p_userName
    Repeat
        l_paymentHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_updateKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, jgetf_DEFAULT(EntryData__s_getInstance_0()), jgetf_DEFAULT(EntryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_updateKeyAndValue, UserData__sget_USERNAME(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentHashMap = AbSqlBean__m_getRow_1__hO(this, l_updateKeyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_paymentHashMap <> 0) Then
            l_payment = Payment__new_1(l_paymentHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(PaymentEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_a330146eb288a355))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_payment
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
            jm_put_4__hSOSU(PaymentEntity__uget_logUtil(this), jgetf_FAILURE(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_a330146eb288a355), l_e)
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
Function PaymentEntity__m_remove_2__pSO%(this%, p_userName%, p_index%)
    Local l_userName%, l_index%, l_whereHashMap%, jt_0%, l_e%
    l_userName = p_userName
    l_index = p_index
    Repeat
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, UserData__sget_USERNAME(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_whereHashMap, PaymentData__sget_ID(), jm_toString_0(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_deleteWhere_1__hO(this, l_whereHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926))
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
            jm_put_4__hSOSU(PaymentEntity__uget_logUtil(this), jgetf_FAILURE(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926), l_e)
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
Function PaymentEntity__m_add_2__pSO%(this%, p_userName%, p_paymentInterface%)
    Local l_userName%, l_paymentInterface%, l_vector%, l_random%, l_calendar%, l_time%, jt_0%
    Local l_e%
    l_userName = p_userName
    l_paymentInterface = p_paymentInterface
    Repeat
        l_vector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getNext_0(PaymentIdGenerator__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getName_0(l_paymentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getType_0(l_paymentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_vector, jm_getExpiration_0(l_paymentInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_random = jm_nextInt_1__hI(Random__new_0(), SuperCrypt__sget_KEYMAX())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(l_vector, jm_encrypt_1__hS(SuperCrypt__new_1(l_random), jm_getNumber_0(l_paymentInterface)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_toString_0(Integer__new_1(l_random)))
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
        jm_add_1__hS(l_vector, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_insert_1__hO(this, l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e))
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
            jm_put_4__hSOSU(PaymentEntity__uget_logUtil(this), jgetf_FAILURE(PaymentEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e), l_e)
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
Function PaymentEntity__m_createTableStatement_0%(this%)
    Local l_entryData%, l_stringBuffer%
    l_entryData = EntryData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(PaymentEntity__uget_sqlStrings(this))), PaymentEntity__uget_tableName(this)), jgetf_START(PaymentEntity__uget_sqlStrings(this))), PaymentData__sget_ID()), jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), UserData__sget_USERNAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), jgetf_DEFAULT(l_entryData)), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), PaymentData__sget_NAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), PaymentData__sget_TYPE()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), PaymentData__sget_EXPIRATION()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), PaymentData__sget_NUMBER()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), jgetf_ENCRYPTION(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(l_entryData)), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(PaymentEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(PaymentEntity__uget_sqlStrings(this))), PaymentData__sget_ID()), jgetf_END(PaymentEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function PaymentEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function PaymentEntity__m_drop_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
Function PaymentEntity__m_insert_1__pO%(this%, p_values%)
    Local l_values%
    l_values = p_values
    AbSqlBean__m_insert_1__hO(this, l_values)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_34ec78fcc91ffb1e "add"
; jstr jls_a330146eb288a355 "getDefault"
; jstr jls_d16b26f218cfb8cd "setDefault"
; jstr jls_f83c2a85d972a892 "payment"

