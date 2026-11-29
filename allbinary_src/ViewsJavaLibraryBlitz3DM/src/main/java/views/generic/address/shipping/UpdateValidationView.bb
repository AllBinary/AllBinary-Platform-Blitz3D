; jpackage views.generic.address.shipping
; jclass UpdateValidationView extends ShippingAddressView implements ValidationComponentInterface
Global UpdateValidationView__sinit% = 0
Function UpdateValidationView__clinit%()
    If (UpdateValidationView__sinit <> 0) Then
        Return 0
    EndIf
    UpdateValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function UpdateValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function UpdateValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UpdateValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function UpdateValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    UpdateValidationView__clinit()
    this = jnew(jcid_UpdateValidationView, jsize_UpdateValidationView)
    UpdateValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UpdateValidationView__m_isValid_0%(this%)
    UpdateValidationView__uset_streetAddress(this, StreetAddress__new_1(jm_getRequest_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isValid_0(UpdateValidationView__uget_streetAddress(this)) = 0) Then
        Return 0
    EndIf
    Return jm_isValid_0(UpdateValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function UpdateValidationView__m_validationInfo_0%(this%)
    Return jm_validationInfo_0(UpdateValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function UpdateValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function UpdateValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function UpdateValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

