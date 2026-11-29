; jpackage views.generic.address.shipping
; jclass EditValidationView extends ShippingAddressView implements ValidationComponentInterface
; jfield EditValidationView value
Global EditValidationView__sinit% = 0
Function EditValidationView__clinit%()
    If (EditValidationView__sinit <> 0) Then
        Return 0
    EndIf
    EditValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function EditValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function EditValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationView__initFields(this)
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationView__uset_value(this, jm_getParameter_1__hS(jm_getRequest_0(jm_getPageContext_0(l_httpTransformInfoInterface)), StreetAddressData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    EditValidationView__clinit()
    this = jnew(jcid_EditValidationView, jsize_EditValidationView)
    EditValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function EditValidationView__m_isValid_0%(this%)
    Local l_billingAddressesEntity%
    If (jm_getUserName_0(jm_getWeblisketSession_0(this)) <> 0) Then
        Return 0
    EndIf
    l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationView__uset_streetAddress(this, jm_get_1__hO(l_billingAddressesEntity, Integer__new_1(EditValidationView__uget_value(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (EditValidationView__uget_streetAddress(this) = 0) Then
        Return 0
    EndIf
    Return jm_isValid_0(EditValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function EditValidationView__m_validationInfo_0%(this%)
    Return jm_validationInfo_0(EditValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function EditValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function EditValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function EditValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

