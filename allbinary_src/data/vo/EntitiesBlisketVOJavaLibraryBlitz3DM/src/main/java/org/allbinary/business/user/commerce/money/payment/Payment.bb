; jpackage org.allbinary.business.user.commerce.money.payment
; jclass Payment extends Object implements PaymentInterface DomNodeInterface
; jfield Payment name expiration encryption number id type tenderType transactionType aba account accountType authorizationCode checkNumber checkType driversLicense magneticInkCheckReader isDefault
Global Payment__sinit% = 0
Function Payment__clinit%()
    If (Payment__sinit <> 0) Then
        Return 0
    EndIf
    Payment__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Payment__initFields%(this%)
    Payment__uset_isDefault(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Payment__init_1%(this%, p_payment%)
    Local l_payment%, l_def%, jt_0%
    l_payment = p_payment
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__initFields(this)
    Payment__uset_name(this, jm_get_1__hS(l_payment, PaymentData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_type(this, jm_get_1__hS(l_payment, PaymentData__sget_TYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_expiration(this, jm_get_1__hS(l_payment, PaymentData__sget_EXPIRATION()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_encryption(this, jm_get_1__hS(l_payment, jgetf_ENCRYPTION(EntryData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_number(this, jm_decrypt_1__hO(SuperCrypt__new_1(jm_intValue_0(Integer__new_1(Payment__uget_encryption(this)))), jm_get_1__hS(l_payment, PaymentData__sget_NUMBER())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_id(this, jm_get_1__hS(l_payment, PaymentData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_def = jm_get_1__hS(l_payment, jgetf_DEFAULT(EntryData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_def <> 0)
    If jt_0 Then
        jt_0 = (jm_compareTo_1__hS(l_def, jgetf_DEFAULT(EntryData__s_getInstance_0())) = 0)
    EndIf
    If jt_0 Then
        Payment__uset_isDefault(this, 1)
    Else
        Payment__uset_isDefault(this, 0)
    EndIf
    Payment__uset_tenderType(this, jm_get_1__hS(l_payment, PaymentData__sget_TENDERTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_transactionType(this, jm_get_1__hS(l_payment, PaymentData__sget_TRANSACTIONTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_aba(this, jm_get_1__hS(l_payment, PaymentData__sget_ABA()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_account(this, jm_get_1__hS(l_payment, PaymentData__sget_ACCOUNT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_accountType(this, jm_get_1__hS(l_payment, PaymentData__sget_ACCOUNTTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_authorizationCode(this, jm_get_1__hS(l_payment, PaymentData__sget_AUTHORIZATIONCODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_checkNumber(this, jm_get_1__hS(l_payment, PaymentData__sget_CHECKNUMBER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_checkType(this, jm_get_1__hS(l_payment, PaymentData__sget_CHECKTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_driversLicense(this, jm_get_1__hS(l_payment, PaymentData__sget_DRIVERSLICENSE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_magneticInkCheckReader(this, jm_get_1__hS(l_payment, PaymentData__sget_MAGNETICINKCHECKREADER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Payment__new_1%(p_payment%)
    Local this%
    Payment__clinit()
    this = jnew(jcid_Payment, jsize_Payment)
    Payment__init_1(this, p_payment)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Payment__init_b_1%(this%, p_request%)
    Local l_request%
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__initFields(this)
    Payment__uset_name(this, jm_getParameter_1__hS(l_request, PaymentData__sget_NAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_type(this, jm_getParameter_1__hS(l_request, PaymentData__sget_TYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_expiration(this, jm_getParameter_1__hS(l_request, PaymentData__sget_EXPIRATION()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_number(this, jm_getParameter_1__hS(l_request, PaymentData__sget_NUMBER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_tenderType(this, jm_getParameter_1__hS(l_request, PaymentData__sget_TENDERTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_transactionType(this, jm_getParameter_1__hS(l_request, PaymentData__sget_TRANSACTIONTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_aba(this, jm_getParameter_1__hS(l_request, PaymentData__sget_ABA()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_account(this, jm_getParameter_1__hS(l_request, PaymentData__sget_ACCOUNT()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_accountType(this, jm_getParameter_1__hS(l_request, PaymentData__sget_ACCOUNTTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_authorizationCode(this, jm_getParameter_1__hS(l_request, PaymentData__sget_AUTHORIZATIONCODE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_checkNumber(this, jm_getParameter_1__hS(l_request, PaymentData__sget_CHECKNUMBER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_checkType(this, jm_getParameter_1__hS(l_request, PaymentData__sget_CHECKTYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_driversLicense(this, jm_getParameter_1__hS(l_request, PaymentData__sget_DRIVERSLICENSE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__uset_magneticInkCheckReader(this, jm_getParameter_1__hS(l_request, PaymentData__sget_MAGNETICINKCHECKREADER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Payment__new_b_1%(p_request%)
    Local this%
    Payment__clinit()
    this = jnew(jcid_Payment, jsize_Payment)
    Payment__init_b_1(this, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Payment__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Payment__initFields(this)
    Return 0
    Return 0
End Function
Function Payment__new_0%()
    Local this%
    Payment__clinit()
    this = jnew(jcid_Payment, jsize_Payment)
    Payment__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Payment__m_isValid_0%(this%)
    Local l_stringUtil%, l_aFalse%, jt_0%, jt_1%, jt_2%, jt_3%
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_aFalse = 0
    jt_0 = (Payment__uget_name(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_compareTo_1__hS(Payment__uget_name(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
    EndIf
    If jt_0 Then
        Return l_aFalse
    EndIf
    jt_1 = (Payment__uget_type(this) = 0)
    If Not jt_1 Then
        jt_1 = (jm_compareTo_1__hS(Payment__uget_type(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
    EndIf
    If jt_1 Then
        Return l_aFalse
    EndIf
    jt_2 = (Payment__uget_expiration(this) = 0)
    If Not jt_2 Then
        jt_2 = (jm_compareTo_1__hS(Payment__uget_expiration(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
    EndIf
    If jt_2 Then
        Return l_aFalse
    EndIf
    jt_3 = (Payment__uget_number(this) = 0)
    If Not jt_3 Then
        jt_3 = (jm_compareTo_1__hS(Payment__uget_number(this), jgetf_EMPTY_STRING(l_stringUtil)) = 0)
    EndIf
    If jt_3 Then
        Return l_aFalse
    EndIf
    If (jm_length_0(Payment__uget_number(this)) > CreditCardType__sget_MAXLEN()) Then
        Return l_aFalse
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function Payment__m_setTenderType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_tenderType(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setTransactionType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_transactionType(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setAuthorizationCode_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_authorizationCode(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setCheckType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_checkType(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setCheckNumber_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_checkNumber(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setDriversLicense_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_driversLicense(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setMagneticInkCheckReader_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_magneticInkCheckReader(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setAba_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_aba(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setAccountType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_accountType(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setType_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_type(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setExpiration_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_expiration(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_setNumber_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Payment__uset_number(this, l_value)
    Return 0
    Return 0
End Function
Function Payment__m_getId_0%(this%)
    Return Payment__uget_id(this)
    Return 0
    Return 0
End Function
Function Payment__m_getName_0%(this%)
    Return Payment__uget_name(this)
    Return 0
    Return 0
End Function
Function Payment__m_getType_0%(this%)
    Return Payment__uget_type(this)
    Return 0
    Return 0
End Function
Function Payment__m_getExpiration_0%(this%)
    Return Payment__uget_expiration(this)
    Return 0
    Return 0
End Function
Function Payment__m_getEncryption_0%(this%)
    Return Payment__uget_encryption(this)
    Return 0
    Return 0
End Function
Function Payment__m_getNumber_0%(this%)
    Return Payment__uget_number(this)
    Return 0
    Return 0
End Function
Function Payment__m_getTenderType_0%(this%)
    Return Payment__uget_tenderType(this)
    Return 0
    Return 0
End Function
Function Payment__m_getTransactionType_0%(this%)
    Return Payment__uget_transactionType(this)
    Return 0
    Return 0
End Function
Function Payment__m_getAba_0%(this%)
    Return Payment__uget_aba(this)
    Return 0
    Return 0
End Function
Function Payment__m_getAccount_0%(this%)
    Return Payment__uget_account(this)
    Return 0
    Return 0
End Function
Function Payment__m_getAccountType_0%(this%)
    Return Payment__uget_accountType(this)
    Return 0
    Return 0
End Function
Function Payment__m_getAuthorizationCode_0%(this%)
    Return Payment__uget_authorizationCode(this)
    Return 0
    Return 0
End Function
Function Payment__m_getCheckNumber_0%(this%)
    Return Payment__uget_checkNumber(this)
    Return 0
    Return 0
End Function
Function Payment__m_getCheckType_0%(this%)
    Return Payment__uget_checkType(this)
    Return 0
    Return 0
End Function
Function Payment__m_getDriversLicense_0%(this%)
    Return Payment__uget_driversLicense(this)
    Return 0
    Return 0
End Function
Function Payment__m_getMagneticInkCheckReader_0%(this%)
    Return Payment__uget_magneticInkCheckReader(this)
    Return 0
    Return 0
End Function
Function Payment__m_getLastFour_0%(this%)
    Local jt_0%
    jt_0 = (jm_length_0(Payment__uget_number(this)) > PaymentData__sget_MIN())
    If jt_0 Then
        jt_0 = (jm_length_0(Payment__uget_number(this)) <= PaymentData__sget_MAX())
    EndIf
    If jt_0 Then
        Return jm_substring_1__hI(Payment__uget_number(this), (jm_length_0(Payment__uget_number(this)) - 4))
    Else
        Return jr_str(jls_dfe59446b0dd6f1e)
    EndIf
    Return 0
    Return 0
End Function
Function Payment__m_isDefault_0%(this%)
    Return Payment__uget_isDefault(this)
    Return 0
    Return 0
End Function
Function Payment__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_NAME(), Payment__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_TYPE(), Payment__uget_type(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_EXPIRATION(), Payment__uget_expiration(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSO(l_hashMap, PaymentData__sget_NUMBER(), jm_getLastFour_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_TENDERTYPE(), Payment__uget_tenderType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_TRANSACTIONTYPE(), Payment__uget_transactionType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_ABA(), Payment__uget_aba(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_ACCOUNT(), Payment__uget_account(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_ACCOUNTTYPE(), Payment__uget_accountType(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_AUTHORIZATIONCODE(), Payment__uget_authorizationCode(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_CHECKNUMBER(), Payment__uget_checkNumber(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_DRIVERSLICENSE(), Payment__uget_driversLicense(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, PaymentData__sget_MAGNETICINKCHECKREADER(), Payment__uget_magneticInkCheckReader(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (Payment__uget_isDefault(this) <> 0) Then
        jm_put_2__hSS(l_hashMap, jgetf_DEFAULT(EntryData__s_getInstance_0()), jgetf_DEFAULT(EntryData__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_put_2__hSS(l_hashMap, jgetf_DEFAULT(EntryData__s_getInstance_0()), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function Payment__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_hashMap%, l_node%
    l_document = p_document
    l_hashMap = jm_toHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, PaymentData__sget_PAYMENT(), l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function Payment__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Payment__m_view_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Payment__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function Payment__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function Payment__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_dfe59446b0dd6f1e "Invalid #"

