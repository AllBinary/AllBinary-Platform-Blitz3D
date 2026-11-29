; jpackage views.admin.inventory.download
; jclass NewValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
Global NewValidationView__sinit% = 0
Function NewValidationView__clinit%()
    If (NewValidationView__sinit <> 0) Then
        Return 0
    EndIf
    NewValidationView__sinit = 1
    DownloadableInventoryItemView__clinit()
    Return 0
    Return 0
End Function
Function NewValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    DownloadableInventoryItemView__init_2(this, l_transformInfoInterface, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewValidationView__initFields(this)
    NewValidationView__uset_itemInterface(this, BasicItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewValidationView__uset_downloadableItem(this, DownloadableItem__new_1(jm_getId_0(NewValidationView__uget_itemInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    NewValidationView__clinit()
    this = jnew(jcid_NewValidationView, jsize_NewValidationView)
    NewValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewValidationView__m_isValid_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NewValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function NewValidationView__m_validationInfo_0%(this%)
    Return jr_str(jls_eaad72c0c9885af9)
    Return 0
    Return 0
End Function
Function NewValidationView__m_getTransformInfoInterface_0%(this%)
    Return DownloadableInventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_eaad72c0c9885af9 "Error Creating New Downloadable Item"

