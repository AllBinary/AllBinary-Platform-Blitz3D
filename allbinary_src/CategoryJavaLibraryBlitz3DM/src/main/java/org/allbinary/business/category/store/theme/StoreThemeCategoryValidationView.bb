; jpackage org.allbinary.business.category.store.theme
; jclass StoreThemeCategoryValidationView extends StoreThemeCategoryView implements ValidationInterface
Global StoreThemeCategoryValidationView__sinit% = 0
Function StoreThemeCategoryValidationView__clinit%()
    If (StoreThemeCategoryValidationView__sinit <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryValidationView__sinit = 1
    StoreThemeCategoryView__clinit()
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__init_1%(this%, p_categoryInterface%)
    Local l_categoryInterface%
    l_categoryInterface = p_categoryInterface
    StoreThemeCategoryView__init_1(this, l_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreThemeCategoryValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__new_1%(p_categoryInterface%)
    Local this%
    StoreThemeCategoryValidationView__clinit()
    this = jnew(jcid_StoreThemeCategoryValidationView, jsize_StoreThemeCategoryValidationView)
    StoreThemeCategoryValidationView__init_1(this, p_categoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreThemeCategoryValidationView__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function StoreThemeCategoryValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_902b0d55fddef6f8)
    Return 0
    Return 0
End Function
; jstr jls_902b0d55fddef6f8 "Error"

