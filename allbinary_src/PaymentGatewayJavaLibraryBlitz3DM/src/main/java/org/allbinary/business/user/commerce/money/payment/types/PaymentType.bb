; jpackage org.allbinary.business.user.commerce.money.payment.types
; jclass PaymentType extends Object
; jfield PaymentType basicPaymentType paymentTransactionInterfaceFactoryInterface paymentProcessorInterfaceFactoryInterface
Global PaymentType__sinit% = 0
Function PaymentType__clinit%()
    If (PaymentType__sinit <> 0) Then
        Return 0
    EndIf
    PaymentType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function PaymentType__initFields%(this%)
    Return 0
    Return 0
End Function
Function PaymentType__init_1%(this%, p_basicPaymentType%)
    Local l_basicPaymentType%
    l_basicPaymentType = p_basicPaymentType
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentType__initFields(this)
    PaymentType__uset_basicPaymentType(this, l_basicPaymentType)
    PaymentType__uset_paymentTransactionInterfaceFactoryInterface(this, 0)
    PaymentType__uset_paymentProcessorInterfaceFactoryInterface(this, 0)
    jm_add_1__hO(PaymentTypeUtil__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentType__new_1%(p_basicPaymentType%)
    Local this%
    PaymentType__clinit()
    this = jnew(jcid_PaymentType, jsize_PaymentType)
    PaymentType__init_1(this, p_basicPaymentType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentType__init_3%(this%, p_basicPaymentType%, p_paymentTransactionInterfaceFactoryInterface%, p_paymentProcessorInterfaceFactoryInterface%)
    Local l_basicPaymentType%, l_paymentTransactionInterfaceFactoryInterface%, l_paymentProcessorInterfaceFactoryInterface%
    l_basicPaymentType = p_basicPaymentType
    l_paymentTransactionInterfaceFactoryInterface = p_paymentTransactionInterfaceFactoryInterface
    l_paymentProcessorInterfaceFactoryInterface = p_paymentProcessorInterfaceFactoryInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PaymentType__initFields(this)
    PaymentType__uset_basicPaymentType(this, l_basicPaymentType)
    PaymentType__uset_paymentTransactionInterfaceFactoryInterface(this, l_paymentTransactionInterfaceFactoryInterface)
    PaymentType__uset_paymentProcessorInterfaceFactoryInterface(this, l_paymentProcessorInterfaceFactoryInterface)
    jm_add_1__hO(PaymentTypeUtil__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PaymentType__new_3%(p_basicPaymentType%, p_paymentTransactionInterfaceFactoryInterface%, p_paymentProcessorInterfaceFactoryInterface%)
    Local this%
    PaymentType__clinit()
    this = jnew(jcid_PaymentType, jsize_PaymentType)
    PaymentType__init_3(this, p_basicPaymentType, p_paymentTransactionInterfaceFactoryInterface, p_paymentProcessorInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PaymentType__m_getPaymentTransactionInterfaceFactoryInterface_0%(this%)
    If (PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_764cdda89c44df23)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function PaymentType__m_getPaymentProcessorInterfaceFactoryInterface_0%(this%)
    If (PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this) = 0) Then
        jthrow(Exception__new_1(jr_str(jls_26fc43db413fc0c8)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function PaymentType__m_toVector_0%(this%)
    Local l_vector%
    l_vector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addAllList_1__hU(l_vector, jm_toVector_0(jm_getBasicPaymentType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this) <> 0) Then
        jm_add_1__hS(l_vector, jr_classNameOf(PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this) <> 0) Then
        jm_add_1__hS(l_vector, jr_classNameOf(PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_vector
    Return 0
    Return 0
End Function
Function PaymentType__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putAll_1__hU(l_hashMap, jm_toHashMap_0(jm_getBasicPaymentType_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this) <> 0) Then
        jm_put_2__hSS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE()), jr_classNameOf(PaymentType__uget_paymentTransactionInterfaceFactoryInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this) <> 0) Then
        jm_put_2__hSS(l_hashMap, jm_toString_0(PaymentGatewayData__sget_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE()), jr_classNameOf(PaymentType__uget_paymentProcessorInterfaceFactoryInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function PaymentType__m_getBasicPaymentType_0%(this%)
    Return PaymentType__uget_basicPaymentType(this)
    Return 0
    Return 0
End Function
; jstr jls_26fc43db413fc0c8 "PaymentProcessorInterfaceFactoryInterface is Null"
; jstr jls_764cdda89c44df23 "PaymentTransactionInterfaceFactoryInterface is Null"

