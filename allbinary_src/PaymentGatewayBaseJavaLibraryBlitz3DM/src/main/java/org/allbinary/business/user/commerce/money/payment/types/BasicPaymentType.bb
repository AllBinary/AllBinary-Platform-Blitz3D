; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass BasicPaymentType extends Object
; jfield BasicPaymentType name value paymentGatewayInterfaceFactoryInterface paymentGatewayDomNodeFactoryInterface
Global BasicPaymentType__sinit% = 0
Function BasicPaymentType__clinit%()
    If (BasicPaymentType__sinit <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicPaymentType__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicPaymentType__init_1%(this%, p_paymentMethod%)
    Local l_paymentMethod%
    l_paymentMethod = p_paymentMethod
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__initFields(this)
    jm_init_1__hS(this, l_paymentMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaymentType__new_1%(p_paymentMethod%)
    Local this%
    BasicPaymentType__clinit()
    this = jnew(jcid_BasicPaymentType, jsize_BasicPaymentType)
    BasicPaymentType__init_1(this, p_paymentMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPaymentType__init_3%(this%, p_paymentMethod%, p_paymentGatewayInterfaceFactoryInterface%, p_paymentGatewayDomNodeFactoryInterface%)
    Local l_paymentMethod%, l_paymentGatewayInterfaceFactoryInterface%, l_paymentGatewayDomNodeFactoryInterface%
    l_paymentMethod = p_paymentMethod
    l_paymentGatewayInterfaceFactoryInterface = p_paymentGatewayInterfaceFactoryInterface
    l_paymentGatewayDomNodeFactoryInterface = p_paymentGatewayDomNodeFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__initFields(this)
    jm_init_1__hS(this, l_paymentMethod)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__uset_paymentGatewayInterfaceFactoryInterface(this, l_paymentGatewayInterfaceFactoryInterface)
    BasicPaymentType__uset_paymentGatewayDomNodeFactoryInterface(this, l_paymentGatewayDomNodeFactoryInterface)
    Return 0
    Return 0
End Function
Function BasicPaymentType__new_3%(p_paymentMethod%, p_paymentGatewayInterfaceFactoryInterface%, p_paymentGatewayDomNodeFactoryInterface%)
    Local this%
    BasicPaymentType__clinit()
    this = jnew(jcid_BasicPaymentType, jsize_BasicPaymentType)
    BasicPaymentType__init_3(this, p_paymentMethod, p_paymentGatewayInterfaceFactoryInterface, p_paymentGatewayDomNodeFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPaymentType__m_init_1__pS%(this%, p_paymentMethod%)
    Local l_paymentMethod%, l_hashMap%, l_UNDERSCORE%, l_replace%
    l_paymentMethod = p_paymentMethod
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_UNDERSCORE = jr_str(jls_b14a7b8059d9c055)
    jm_put_2__hSS(l_hashMap, jgetf_SPACE(CommonSeps__s_getInstance_0()), l_UNDERSCORE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jgetf_EXTENSION_SEP(AbPathData__s_getInstance_0()), l_UNDERSCORE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jr_str(jls_336d5ebc5436534e), l_UNDERSCORE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_replace = Replace__new_1(l_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__uset_name(this, jm_all_1__hS(l_replace, l_paymentMethod))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPaymentType__uset_value(this, l_paymentMethod)
    jm_add_1__hO(BasicPaymentTypeUtil__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_getName_0%(this%)
    Return BasicPaymentType__uget_name(this)
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_getValue_0%(this%)
    Return BasicPaymentType__uget_value(this)
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_getPaymentGatewayInterfaceFactoryInterface_0%(this%)
    If (BasicPaymentType__uget_paymentGatewayInterfaceFactoryInterface(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_add280cf7d307b4f)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicPaymentType__uget_paymentGatewayInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_getPaymentGatewayDomNodeFactoryInterface_0%(this%)
    If (BasicPaymentType__uget_paymentGatewayDomNodeFactoryInterface(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_9e14a4716732baed)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return BasicPaymentType__uget_paymentGatewayDomNodeFactoryInterface(this)
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_getKey_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, BasicPaymentType__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_vector, BasicPaymentType__uget_value(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_NAME()), BasicPaymentType__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_VALUE()), BasicPaymentType__uget_value(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function BasicPaymentType__m_toString_0%(this%)
    Return BasicPaymentType__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_336d5ebc5436534e "-"
; jstr jls_9e14a4716732baed "PaymentGatewayDomNodeFactoryInterface is Null"
; jstr jls_add280cf7d307b4f "PaymentGatewayInterfaceFactoryInterface is Null"
; jstr jls_b14a7b8059d9c055 "_"

