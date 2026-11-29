; jpackage views.generic.address.shipping
; jclass AddValidationView extends ShippingAddressView implements ValidationComponentInterface
Global AddValidationView__sinit% = 0
Function AddValidationView__clinit%()
    If (AddValidationView__sinit <> 0) Then
        Return 0
    EndIf
    AddValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function AddValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function AddValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function AddValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    AddValidationView__clinit()
    this = jnew(jcid_AddValidationView, jsize_AddValidationView)
    AddValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AddValidationView__m_isValid_0%(this%)
    AddValidationView__uset_streetAddress(this, StreetAddress__new_1(jm_getRequest_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValid_0(AddValidationView__uget_streetAddress(this)) = 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function AddValidationView__m_validationInfo_0%(this%)
    Return jm_validationInfo_0(AddValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function AddValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AddValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

