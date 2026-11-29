; jpackage org.allbinary.business.user.commerce.money.payment.gateway.transaction
; jclass TransactionResult extends Object implements TransactionResultInterface
; jfield TransactionResult logUtil commonStrings keyValuePairs result
Global TransactionResult__sinit% = 0
Function TransactionResult__clinit%()
    If (TransactionResult__sinit <> 0) Then
        Return 0
    EndIf
    TransactionResult__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TransactionResult__initFields%(this%)
    TransactionResult__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionResult__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TransactionResult__init_1%(this%, p_result%)
    Local l_result%, l_tokenizer%, l_tokens%, l_tokenizer2%, l_hashtable%, jt_0%, l_e%, l_exceptionMessage%
    l_result = p_result
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionResult__initFields(this)
    Repeat
        TransactionResult__uset_result(this, l_result)
        l_tokenizer = Tokenizer__new_1(jgetf_AMPERSAND(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tokens = jm_getTokensFromString_2__hSO(l_tokenizer, l_result, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tokenizer2 = Tokenizer__new_1(jgetf_EQUALS(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashtable = jm_getTokens_1__hO(l_tokenizer2, l_tokens)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putAll_1__hO(TransactionResult__uget_keyValuePairs(this), l_hashtable)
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
        l_exceptionMessage = jr_str(jls_1ce99ed6d944b19f)
        jm_putF_3__hSOS(TransactionResult__uget_logUtil(this), l_exceptionMessage, this, jgetf_CONSTRUCTOR(TransactionResult__uget_commonStrings(this)))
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
Function TransactionResult__new_1%(p_result%)
    Local this%
    TransactionResult__clinit()
    this = jnew(jcid_TransactionResult, jsize_TransactionResult)
    TransactionResult__init_1(this, p_result)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionResult__init_b_1%(this%, p_keyValuePairs%)
    Local l_keyValuePairs%
    l_keyValuePairs = p_keyValuePairs
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TransactionResult__initFields(this)
    l_keyValuePairs = l_keyValuePairs
    TransactionResult__uset_result(this, jr_str(jls_aefa9246a1be1fa0))
    Return 0
    Return 0
End Function
Function TransactionResult__new_b_1%(p_keyValuePairs%)
    Local this%
    TransactionResult__clinit()
    this = jnew(jcid_TransactionResult, jsize_TransactionResult)
    TransactionResult__init_b_1(this, p_keyValuePairs)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TransactionResult__m_toString_0%(this%)
    Return TransactionResult__uget_result(this)
    Return 0
    Return 0
End Function
Function TransactionResult__m_toHashMap_0%(this%)
    Return TransactionResult__uget_keyValuePairs(this)
    Return 0
    Return 0
End Function
Function TransactionResult__m_getAllPossibleKeys_0%(this%)
    Local l_paymentTransactionKeysFactory%, l_verisignResponseKeys%
    l_paymentTransactionKeysFactory = PaymentTransactionKeysFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_verisignResponseKeys = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_RESULT(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_PNREF(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_RESPMSG(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_AUTHCODE(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_AVSADDR(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_AVSZIP(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_ORIGRESULT(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_STATUS(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_FRAUDCODE(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_FRAUDMSG(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_ERRCODE(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_SCORE(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_REASON1(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_REASON2(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_REASON3(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION1(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION2(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION3(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION4(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION5(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION6(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_verisignResponseKeys, jm_toString_0(jgetf_EXCEPTION7(l_paymentTransactionKeysFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_verisignResponseKeys
    Return 0
    Return 0
End Function
Function TransactionResult__m_getValues_0%(this%)
    Local l_keyVector%, l_valueVector%, l_size%, l_i%, jfirst_N71551%, l_key%, l_stringUtil%
    l_keyVector = jm_getAllPossibleKeys_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_valueVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_keyVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N71551 = 1
    Repeat
        If (Not jfirst_N71551) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N71551 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_key = jm_get_1__hI(l_keyVector, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_containsKey_1__hS(TransactionResult__uget_keyValuePairs(this), l_key) <> 0) Then
            jm_add_1__hU(l_valueVector, jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), l_key))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_stringUtil = StringUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hS(l_valueVector, jgetf_EMPTY_STRING(l_stringUtil))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_valueVector
    Return 0
    Return 0
End Function
Function TransactionResult__m_getPnRef_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_PNREF(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getRespMsg_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_RESPMSG(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getResult_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_RESULT(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getScore_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_SCORE(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getStatus_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_STATUS(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getFraudCode_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_FRAUDCODE(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getFraudMsg_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_FRAUDMSG(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getOrigResult_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_ORIGRESULT(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getAvsAddr_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_AVSADDR(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getAvsZip_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_AVSZIP(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getErrCode_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_ERRCODE(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException1_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION1(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException2_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION2(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException3_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION3(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException4_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION4(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException5_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION5(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException6_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION6(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getException7_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_EXCEPTION7(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getReason1_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_REASON1(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getReason2_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_REASON2(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function TransactionResult__m_getReason3_0%(this%)
    Return jm_get_1__hS(TransactionResult__uget_keyValuePairs(this), jm_toString_0(jgetf_REASON3(PaymentTransactionKeysFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
; jstr jls_1ce99ed6d944b19f "TransactionResult Constructor Failed"
; jstr jls_aefa9246a1be1fa0 "Needs to have the hashmap converted to string for other constructor"

