; jpackage views.generic.address.shipping
; jclass DeleteValidationView extends ShippingAddressView implements ValidationComponentInterface
; jfield DeleteValidationView value
Global DeleteValidationView__sinit% = 0
Function DeleteValidationView__clinit%()
    If (DeleteValidationView__sinit <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function DeleteValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function DeleteValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%, l_httpTransformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__initFields(this)
    l_httpTransformInfoInterface = jm_getTransformInfoInterface_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__uset_value(this, jm_getParameter_1__hS(jm_getRequest_0(jm_getPageContext_0(l_httpTransformInfoInterface)), StreetAddressData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    DeleteValidationView__clinit()
    this = jnew(jcid_DeleteValidationView, jsize_DeleteValidationView)
    DeleteValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DeleteValidationView__m_isValid_0%(this%)
    Local l_billingAddressesEntity%
    If (jm_getUserName_0(jm_getWeblisketSession_0(this)) <> 0) Then
        Return 0
    EndIf
    l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteValidationView__uset_streetAddress(this, jm_get_1__hO(l_billingAddressesEntity, Integer__new_1(DeleteValidationView__uget_value(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DeleteValidationView__uget_streetAddress(this) = 0) Then
        Return 0
    EndIf
    Return jm_isValid_0(DeleteValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_validationInfo_0%(this%)
    Return jm_validationInfo_0(DeleteValidationView__uget_streetAddress(this))
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function DeleteValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function

