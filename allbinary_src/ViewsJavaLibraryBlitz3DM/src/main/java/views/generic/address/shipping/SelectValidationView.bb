; jpackage views.generic.address.shipping
; jclass SelectValidationView extends ShippingAddressView implements ValidationComponentInterface
Global SelectValidationView__sinit% = 0
Function SelectValidationView__clinit%()
    If (SelectValidationView__sinit <> 0) Then
        Return 0
    EndIf
    SelectValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function SelectValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function SelectValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    SelectValidationView__clinit()
    this = jnew(jcid_SelectValidationView, jsize_SelectValidationView)
    SelectValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectValidationView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function SelectValidationView__m_validationInfo_0%(this%)
    Return MESSAGES__sget_CONTACTADMIN()
    Return 0
    Return 0
End Function
Function SelectValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function SelectValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

