; jpackage views.generic.inventory
; jclass AutoSearchValidationInventoryView extends InventorySearch
Global AutoSearchValidationInventoryView__sinit% = 0
Function AutoSearchValidationInventoryView__clinit%()
    If (AutoSearchValidationInventoryView__sinit <> 0) Then
        Return 0
    EndIf
    AutoSearchValidationInventoryView__sinit = 1
    InventorySearch__clinit()
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__initFields%(this%)
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__init_1%(this%, p_searchRequest%)
    Local l_searchRequest%
    l_searchRequest = p_searchRequest
    InventorySearch__init_1(this, l_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AutoSearchValidationInventoryView__initFields(this)
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__new_1%(p_searchRequest%)
    Local this%
    AutoSearchValidationInventoryView__clinit()
    this = jnew(jcid_AutoSearchValidationInventoryView, jsize_AutoSearchValidationInventoryView)
    AutoSearchValidationInventoryView__init_1(this, p_searchRequest)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AutoSearchValidationInventoryView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AutoSearchValidationInventoryView__m_validationInfo_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

