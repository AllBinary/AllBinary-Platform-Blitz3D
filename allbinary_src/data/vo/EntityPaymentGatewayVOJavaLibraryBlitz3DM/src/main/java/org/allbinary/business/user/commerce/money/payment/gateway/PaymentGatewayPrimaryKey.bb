; jpackage org.allbinary.business.user.commerce.money.payment.gateway
; jclass PaymentGatewayPrimaryKey extends Object implements Serializable
; jfield PaymentGatewayPrimaryKey storeName name
Global PaymentGatewayPrimaryKey__sinit% = 0
Function PaymentGatewayPrimaryKey__clinit%()
    If (PaymentGatewayPrimaryKey__sinit <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPrimaryKey__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__init_2%(this%, p_storeName%, p_gatewayName%)
    Local l_storeName%, l_gatewayName%
    l_storeName = p_storeName
    l_gatewayName = p_gatewayName
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentGatewayPrimaryKey__initFields(this)
    jm_setStoreName_1__hS(this, l_storeName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setName_1__hS(this, l_gatewayName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__new_2%(p_storeName%, p_gatewayName%)
    Local this%
    PaymentGatewayPrimaryKey__clinit()
    this = jnew(jcid_PaymentGatewayPrimaryKey, jsize_PaymentGatewayPrimaryKey)
    PaymentGatewayPrimaryKey__init_2(this, p_storeName, p_gatewayName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentGatewayPrimaryKey__m_getStoreName_0%(this%)
    Return PaymentGatewayPrimaryKey__uget_storeName(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__m_setStoreName_1__pS%(this%, p_storeName%)
    Local l_storeName%
    l_storeName = p_storeName
    PaymentGatewayPrimaryKey__uset_storeName(this, l_storeName)
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__m_getName_0%(this%)
    Return PaymentGatewayPrimaryKey__uget_name(this)
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    PaymentGatewayPrimaryKey__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function PaymentGatewayPrimaryKey__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_str(jls_c1b433a4b93fb45c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_str(jls_52bbad71a92829d7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_375ec27bfad65b17))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(l_stringBuffer, jr_strOf(jm_getStoreName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(jr_str(jls_d5d91bd31c464e02)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_43ec3e5dee6e706a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_375ec27bfad65b17 " ="
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_52bbad71a92829d7 "StoreFront"
; jstr jls_c1b433a4b93fb45c "PaymentGatewayPrimaryKey"
; jstr jls_d5d91bd31c464e02 "PaymentGateway"

