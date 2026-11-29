; jpackage views.generic.address.shipping
; jclass ValidationView extends ShippingAddressesView implements ValidationComponentInterface
Global ValidationView__sinit% = 0
Function ValidationView__clinit%()
    If (ValidationView__sinit <> 0) Then
        Return 0
    EndIf
    ValidationView__sinit = 1
    ShippingAddressesView__clinit()
    Return 0
    Return 0
End Function
Function ValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function ValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressesView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function ValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    ValidationView__clinit()
    this = jnew(jcid_ValidationView, jsize_ValidationView)
    ValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ValidationView__m_isValid_0%(this%)
    Local l_billingAddressesEntity%, l_size%, l_index%, jfirst_N72273%, l_streetAddress%
    l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationView__uset_streetAddressList(this, jm_get_0(l_billingAddressesEntity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ValidationView__uget_streetAddressList(this) = 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(ValidationView__uget_streetAddressList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72273 = 1
    Repeat
        If (Not jfirst_N72273) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72273 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_streetAddress = jm_get_1__hI(ValidationView__uget_streetAddressList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isValid_0(l_streetAddress) = 0) Then
            jm_remove_1__hO(ValidationView__uget_streetAddressList(this), l_streetAddress)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(ValidationView__uget_streetAddressList(this)) < 1) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_19473992ef8c60d4)
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function ValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressesView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_19473992ef8c60d4 "No Shipping Addresses to display.<br />"

