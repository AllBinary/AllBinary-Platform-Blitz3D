; jpackage org.allbinary.data.tables.user.commerce.money.payment.transaction
; jclass TransactionEntity extends AbSqlBean implements TransactionEntityInterface
; jfield TransactionEntity logUtil tableName
Global TransactionEntity__sinit% = 0
Function TransactionEntity__clinit%()
    If (TransactionEntity__sinit <> 0) Then
        Return 0
    EndIf
    TransactionEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function TransactionEntity__initFields%(this%)
    TransactionEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionEntity__uset_tableName(this, jr_str(jls_8273779b7a65fd62))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionEntity__initFields(this)
    jm_setTableName_1__hS(this, TransactionEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionEntity__new_0%()
    Local this%
    TransactionEntity__clinit()
    this = jnew(jcid_TransactionEntity, jsize_TransactionEntity)
    TransactionEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionEntity__m_remove_2__pSS%(this%, p_userName%, p_orderNumber%)
    Local l_userName%, l_orderNumber%, l_whereHashMap%, jt_0%, l_e%
    l_userName = p_userName
    l_orderNumber = p_orderNumber
    Repeat
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_whereHashMap, OrderData__sget_ID(), l_orderNumber)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, UserData__sget_USERNAME(), l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_deleteWhere_1__hO(this, l_whereHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransactionEntity__uget_logUtil(this), jgetf_SUCCESS(TransactionEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926))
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
            jm_put_4__hSOSU(TransactionEntity__uget_logUtil(this), jgetf_FAILURE(TransactionEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926), l_e)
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
Function TransactionEntity__m_add_3__pSSO%(this%, p_userName%, p_orderNumber%, p_paymentTransactionInterface%)
    Local l_userName%, l_orderNumber%, l_paymentTransactionInterface%, l_values%, l_calendar%
    Local l_time%, jt_0%, l_e%
    l_userName = p_userName
    l_orderNumber = p_orderNumber
    l_paymentTransactionInterface = p_paymentTransactionInterface
    Repeat
        l_values = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_orderNumber)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_values, l_userName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_values, jm_toVector_0(l_paymentTransactionInterface))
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
        jm_add_1__hS(l_values, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_insert_1__hO(this, l_values)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(TransactionEntity__uget_logUtil(this), jgetf_SUCCESS(TransactionEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e))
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
            jm_put_4__hSOSU(TransactionEntity__uget_logUtil(this), jgetf_FAILURE(TransactionEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e), l_e)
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
Function TransactionEntity__m_createTableStatement_0%(this%)
    Local l_paymentTransactionKeysFactory%, l_stringBuffer%
    l_paymentTransactionKeysFactory = PaymentTransactionKeysFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(TransactionEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, TransactionEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(TransactionEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, OrderData__sget_ID()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), UserData__sget_USERNAME()), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_TRXTYPE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_TENDER(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ACCT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_EXPDATE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_AMT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_AUTHCODE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_MICR(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_CHECKNUM(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_NAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_STREET(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_CITY(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_STATE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ZIP(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DL(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_EMAIL(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_COMMENT1(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_COMMENT2(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ORIGID(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_PONUM(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DESC(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DESC1TO4(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_INVNUM(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOZIP(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SWIPE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_TAXAMT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_COMMCARD(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DUTYAMT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_FREIGHTAMT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ORDERDATE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_TAXEXEMPT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_COUNTRYCODE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_CUSTCODE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_CVV2(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ABA(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_ACCTTYPE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DISCOUNT(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_FIRSTNAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_LASTNAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPFROMZIP(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_PRENOTE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_CHKTYPE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_DOB(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_PHONENUM(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SS(l_paymentTransactionKeysFactory))), jr_str(jls_3f30a3e456a869b8)), jm_toString_0(jgetf_COMPANYNAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_COUNTRY(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOCITY(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOFIRSTNAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOLASTNAME(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOSTATE(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SHIPTOSTREET(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SPECIAL1(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SPECIAL2(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jm_toString_0(jgetf_SPECIAL3(l_paymentTransactionKeysFactory))), jgetf_MAX_CHAR_COLUMN_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jgetf_LASTMODIFIED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jgetf_TIMECREATED(EntryData__s_getInstance_0())), jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(TransactionEntity__uget_sqlTypeStrings(this))), jgetf_PRIMARY_KEY(TransactionEntity__uget_sqlStrings(this))), OrderData__sget_ID()), jgetf_END(TransactionEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function TransactionEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function TransactionEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_34ec78fcc91ffb1e "add"
; jstr jls_3f30a3e456a869b8 " VARCHAR(30) NOT NULL,"
; jstr jls_8273779b7a65fd62 "vtrans"

