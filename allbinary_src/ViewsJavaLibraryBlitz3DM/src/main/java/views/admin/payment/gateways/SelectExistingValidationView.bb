; jpackage views.admin.payment.gateways
; jclass SelectExistingValidationView extends HttpStoreComponentView implements ValidationComponentInterface
Global SelectExistingValidationView__sinit% = 0
Function SelectExistingValidationView__clinit%()
    If (SelectExistingValidationView__sinit <> 0) Then
        Return 0
    EndIf
    SelectExistingValidationView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectExistingValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    SelectExistingValidationView__clinit()
    this = jnew(jcid_SelectExistingValidationView, jsize_SelectExistingValidationView)
    SelectExistingValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectExistingValidationView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_validationInfo_0%(this%)
    jthrow(Exception__new_1(jr_str(jls_a34f2628e4ee4eb6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_toXmlDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_view_0%(this%)
    Return jm_view_0(SelectExistingView__new_1(jm_getTransformInfoInterface_0(this)))
    Return 0
    Return 0
End Function
Function SelectExistingValidationView__m_getTransformInfoInterface_0%(this%)
    Return HttpStoreComponentView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_a34f2628e4ee4eb6 "validationInfo"

