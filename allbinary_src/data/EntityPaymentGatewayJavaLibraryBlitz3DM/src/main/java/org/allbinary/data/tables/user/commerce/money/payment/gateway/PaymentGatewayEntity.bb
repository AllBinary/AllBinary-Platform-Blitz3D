; jpackage org.allbinary.data.tables.user.commerce.money.payment.gateway
; jclass PaymentGatewayEntity extends AbSqlBean implements PaymentGatewayEntityInterface
; jfield PaymentGatewayEntity logUtil tableName
Global PaymentGatewayEntity__sinit% = 0
Function PaymentGatewayEntity__clinit%()
    If (PaymentGatewayEntity__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEntity__sinit = 1
    AbSqlBean__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayEntity__initFields%(this%)
    PaymentGatewayEntity__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEntity__uset_tableName(this, jr_str(jls_ff7605f06a4a0be7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayEntity__init_0%(this%)
    AbSqlBean__init_1(this, UserDbInitInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayEntity__initFields(this)
    jm_setTableName_1__hS(this, PaymentGatewayEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_CONSTRUCTOR(PaymentGatewayEntity__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(PaymentGatewayEntity__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayEntity__new_0%()
    Local this%
    PaymentGatewayEntity__clinit()
    this = jnew(jcid_PaymentGatewayEntity, jsize_PaymentGatewayEntity)
    PaymentGatewayEntity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayEntity__m_add_1__pO%(this%, p_paymentGatewayInterface%)
    Local l_paymentGatewayInterface%, l_vector%, l_calendar%, l_time%, jt_0%, l_e%
    l_paymentGatewayInterface = p_paymentGatewayInterface
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_START(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_vector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(l_vector, jm_getNext_0(PaymentGatewayIdGenerator__new_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hU(l_vector, jm_toVector_0(PaymentGatewayEncryptedMapping__new_1(l_paymentGatewayInterface)))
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
        jm_add_1__hS(l_vector, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_insert_1__hO(this, l_vector)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_END(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e))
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
            jm_put_4__hSOSU(PaymentGatewayEntity__uget_logUtil(this), jgetf_FAILURE(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_34ec78fcc91ffb1e), l_e)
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
Function PaymentGatewayEntity__m_update_1__pO%(this%, p_paymentGatewayInterface%)
    Local l_paymentGatewayInterface%, l_calendar%, l_time%, l_whereKeyValuePairs%, l_updateHashMap%
    Local jt_0%, l_e%
    l_paymentGatewayInterface = p_paymentGatewayInterface
    Repeat
        l_calendar = Calendar__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLastModified_1__hS(l_paymentGatewayInterface, l_time)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereKeyValuePairs = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyValuePairs, jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0())), jm_getStoreName_0(l_paymentGatewayInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyValuePairs, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_getName_0(l_paymentGatewayInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_get_1__hS(l_whereKeyValuePairs, jgetf_TIMECREATED(EntryData__s_getInstance_0())) <> 0) Then
            jthrow(Exception__new_1(jr_str(jls_b04d5143b94ab9e5)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_updateHashMap = jm_toHashMap_0(PaymentGatewayEncryptedMapping__new_1(l_paymentGatewayInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_updateWhere_2__hOO(this, l_whereKeyValuePairs, l_updateHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_3ac340832f29c115))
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
            jm_put_4__hSOSU(PaymentGatewayEntity__uget_logUtil(this), jgetf_FAILURE(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_3ac340832f29c115), l_e)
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
Function PaymentGatewayEntity__m_getPaymentGatewayInterface_2__pSO%(this%, p_storeName%, p_paymentType%)
    Local l_storeName%, l_paymentType%, l_paymentGatewayHashMap%, l_whereKeyAndValue%, l_userName%
    Local l_password%, l_special1%, l_special2%, l_special3%, l_special4%, l_special5%, l_special6%
    Local l_special7%, l_special8%, l_special9%, l_superCrypt%, l_paymentGatewayInterface%, jt_0%
    Local l_e%
    l_storeName = p_storeName
    l_paymentType = p_paymentType
    Repeat
        l_paymentGatewayHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_whereKeyAndValue = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0())), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereKeyAndValue, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_getName_0(l_paymentType))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentGatewayHashMap = AbSqlBean__m_getRow_1__hO(this, l_whereKeyAndValue)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_paymentGatewayHashMap <> 0) Then
            l_userName = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_USERNAME()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_password = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_PASSWORD()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special1 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL1()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special2 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL2()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special3 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL3()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special4 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL4()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special5 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL5()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special6 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL6()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special7 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL7()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special8 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL8()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_special9 = jm_get_1__hS(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL9()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_superCrypt = SuperCrypt__new_1(PaymentGatewayData__sget_CRYPTNUM())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_USERNAME()), jm_decrypt_1__hS(l_superCrypt, l_userName))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(UserData__sget_PASSWORD()), jm_decrypt_1__hS(l_superCrypt, l_password))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL1()), jm_decrypt_1__hS(l_superCrypt, l_special1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL2()), jm_decrypt_1__hS(l_superCrypt, l_special2))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL3()), jm_decrypt_1__hS(l_superCrypt, l_special3))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL4()), jm_decrypt_1__hS(l_superCrypt, l_special4))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL5()), jm_decrypt_1__hS(l_superCrypt, l_special5))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL6()), jm_decrypt_1__hS(l_superCrypt, l_special6))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL7()), jm_decrypt_1__hS(l_superCrypt, l_special7))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL8()), jm_decrypt_1__hS(l_superCrypt, l_special8))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSU(l_paymentGatewayHashMap, jm_toString_0(PaymentGatewayData__sget_SPECIAL9()), jm_decrypt_1__hS(l_superCrypt, l_special9))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_paymentGatewayInterface = jm_getInstance_1__hO(PaymentGatewayInterfaceFactory__new_0(), l_paymentGatewayHashMap)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_80edc251451e2e99))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_paymentGatewayInterface
        Else
            Return jm_getInstance_1__hO(PaymentGatewayInterfaceFactory__new_0(), l_paymentType)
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
            jm_put_4__hSOSU(PaymentGatewayEntity__uget_logUtil(this), jr_concat(jr_str(jls_e2ca06c94b9c2d4c), jm_getName_0(l_paymentType)), this, jr_str(jls_8219c5a59a3b71dd), l_e)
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
Function PaymentGatewayEntity__m_findPaymentTypeVectorByStore_1__pS%(this%, p_storeName%)
    Local l_storeName%, l_paymentGatewayNameVector%, l_paymentGatewayVector%, l_size%, l_i%
    Local jfirst_N80618%, l_paymentTypeString%, l_paymentType%, jt_0%, l_e%
    l_storeName = p_storeName
    Repeat
        l_paymentGatewayNameVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_paymentGatewayNameVector = AbSqlBean__m_getColumnWhere_3__hSSS(this, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0())), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_paymentGatewayNameVector <> 0) Then
            l_paymentGatewayVector = BasicArrayListD__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_paymentGatewayNameVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_i = 0
            jfirst_N80618 = 1
            Repeat
                If (Not jfirst_N80618) Then
                    l_i = (l_i + 1)
                EndIf
                jfirst_N80618 = 0
                If (Not (l_i < l_size)) Then
                    Exit
                EndIf
                l_paymentTypeString = jm_get_1__hI(l_paymentGatewayNameVector, l_i)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_paymentType = jm_get_1__hS(BasicPaymentTypeUtil__s_getInstance_0(), l_paymentTypeString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO(l_paymentGatewayVector, l_paymentType)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_a795b9f43678ecce))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return l_paymentGatewayVector
        Else
            Return BasicArrayListD__new_0()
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
            jm_put_4__hSOSU(PaymentGatewayEntity__uget_logUtil(this), jgetf_FAILURE(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_d228efeac0027cfe), l_e)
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
Function PaymentGatewayEntity__m_remove_2__pSO%(this%, p_storeName%, p_paymentType%)
    Local l_storeName%, l_paymentType%, l_whereHashMap%, jt_0%, l_e%
    l_storeName = p_storeName
    l_paymentType = p_paymentType
    Repeat
        l_whereHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, jm_toString_0(jgetf_NAME(StoreFrontData__s_getInstance_0())), l_storeName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSS(l_whereHashMap, jm_toString_0(PaymentGatewayData__sget_NAME()), jm_getName_0(l_paymentType))
        If (jexc <> 0) Then
            Exit
        EndIf
        AbSqlBean__m_deleteWhere_1__hO(this, l_whereHashMap)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(PaymentGatewayEntity__uget_logUtil(this), jgetf_SUCCESS(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926))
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
            jm_put_4__hSOSU(PaymentGatewayEntity__uget_logUtil(this), jgetf_FAILURE(PaymentGatewayEntity__uget_commonStrings(this)), this, jr_str(jls_0f6969d7052da926), l_e)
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
Function PaymentGatewayEntity__m_createTableStatement_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_CREATE_TABLE(PaymentGatewayEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentGatewayEntity__uget_tableName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(PaymentGatewayEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_AUTO_INCREMENT_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_ENABLE(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NAME(StoreFrontData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, PaymentData__sget_METHOD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_MODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_TESTPROTOCOL()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_TESTSERVER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_TESTPORT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_TESTPATH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SERVERPROTOCOL()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SERVER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SERVERPORT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SERVERPATH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UserData__sget_USERNAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, UserData__sget_PASSWORD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_TIMEOUT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYPROTOCOL()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYSERVER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYPORT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYPATH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYUSERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYPASSWORD()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_PROXYTIMEOUT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL1()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL2()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL3()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL4()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL5()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL6()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL7()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL8()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_SPECIAL9()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_CHAR_COLUMN_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_TIMECREATED(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_MAX_BIG_INT_UNSIGNED_NOT_NULL(PaymentGatewayEntity__uget_sqlTypeStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_PRIMARY_KEY(PaymentGatewayEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(PaymentGatewayData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_END(PaymentGatewayEntity__uget_sqlStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function PaymentGatewayEntity__m_createTable_0%(this%)
    Return AbSqlBean__m_createTable_1__hO(this, jm_createTableStatement_0(this))
    Return 0
    Return 0
End Function
Function PaymentGatewayEntity__m_dropTable_0%(this%)
    Return AbSqlBean__m_dropTable_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_34ec78fcc91ffb1e "add"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_80edc251451e2e99 "getPaymentGatewayInterface()"
; jstr jls_8219c5a59a3b71dd "getPaymentGatewayInterface"
; jstr jls_a795b9f43678ecce "findPaymentTypeVectorByStore()"
; jstr jls_b04d5143b94ab9e5 "Don't update TimeCreated for update"
; jstr jls_d228efeac0027cfe "findPaymentTypeVectorByStore"
; jstr jls_e2ca06c94b9c2d4c "Command Failed for paymentType: "
; jstr jls_ff7605f06a4a0be7 "paymentgateways"

