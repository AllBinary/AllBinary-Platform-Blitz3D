; jpackage views.generic.address.billing
; jclass ValidationView extends BillingAddressesView implements ValidationComponentInterface
Global ValidationView__sinit% = 0
Function ValidationView__clinit%()
    If (ValidationView__sinit <> 0) Then
        Return 0
    EndIf
    ValidationView__sinit = 1
    BillingAddressesView__clinit()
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
    BillingAddressesView__init_1(this, l_transformInfoInterface)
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
    Local l_billingAddressesEntity%
    l_billingAddressesEntity = BillingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ValidationView__uset_streetAddresses(this, jm_get_0(l_billingAddressesEntity))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (ValidationView__uget_streetAddresses(this) = 0) Then
        Return 0
    EndIf
    If (jm_size_0(ValidationView__uget_streetAddresses(this)) < 1) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_366daa6b33b2a2d0)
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
    Return BillingAddressesView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_366daa6b33b2a2d0 "No Billing Addresses to display.<br />"

