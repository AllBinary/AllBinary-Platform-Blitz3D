; jpackage views.generic.address.shipping
; jclass TaxValidationView extends ShippingAddressView implements ValidationComponentInterface
Global TaxValidationView__sinit% = 0
Function TaxValidationView__clinit%()
    If (TaxValidationView__sinit <> 0) Then
        Return 0
    EndIf
    TaxValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function TaxValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function TaxValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function TaxValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    TaxValidationView__clinit()
    this = jnew(jcid_TaxValidationView, jsize_TaxValidationView)
    TaxValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TaxValidationView__m_isValid_0%(this%)
    Local l_billingAddressesEntity%, l_streetAddressList%, l_size%, l_index%, jfirst_N72579%
    Local l_aStreetAddress%
    l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_streetAddressList = jm_get_0(l_billingAddressesEntity)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_streetAddressList = 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_streetAddressList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72579 = 1
    Repeat
        If (Not jfirst_N72579) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72579 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_aStreetAddress = jm_get_1__hI(l_streetAddressList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_aStreetAddress), ShippingAddressData__sget_TAX()) = 0) Then
            TaxValidationView__uset_streetAddress(this, l_aStreetAddress)
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function TaxValidationView__m_validationInfo_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function TaxValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function TaxValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function TaxValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

