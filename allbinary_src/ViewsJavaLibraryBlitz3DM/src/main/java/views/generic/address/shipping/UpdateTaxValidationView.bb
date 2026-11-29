; jpackage views.generic.address.shipping
; jclass UpdateTaxValidationView extends ShippingAddressView implements ValidationComponentInterface
Global UpdateTaxValidationView__sinit% = 0
Function UpdateTaxValidationView__clinit%()
    If (UpdateTaxValidationView__sinit <> 0) Then
        Return 0
    EndIf
    UpdateTaxValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateTaxValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    UpdateTaxValidationView__clinit()
    this = jnew(jcid_UpdateTaxValidationView, jsize_UpdateTaxValidationView)
    UpdateTaxValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateTaxValidationView__m_isValid_0%(this%)
    Local l_storeFrontInterface%, l_billingAddressesEntity%, l_streetAddressList%, l_count%
    Local l_size%, l_index%, jfirst_N74074%, l_aStreetAddress%
    UpdateTaxValidationView__uset_streetAddress(this, StreetAddress__new_1(jm_getRequest_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValid_2__hUO(jm_getInstance_2__hUO(TaxFactory__s_getInstance_0(), UpdateTaxValidationView__uget_abeClientInformation(this), l_storeFrontInterface), UpdateTaxValidationView__uget_streetAddress(this), l_storeFrontInterface) = 0) Then
        Return 0
    EndIf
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
    l_count = 0
    l_size = jm_size_0(l_streetAddressList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74074 = 1
    Repeat
        If (Not jfirst_N74074) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74074 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_aStreetAddress = jm_get_1__hI(l_streetAddressList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getName_0(l_aStreetAddress), ShippingAddressData__sget_TAX()) = 0) Then
            l_count = (l_count + 1)
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_count <> 1) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_ccd31e66afce4ac4)
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function UpdateTaxValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_ccd31e66afce4ac4 "Unable to update tax location."

