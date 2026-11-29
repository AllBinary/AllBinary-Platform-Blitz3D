; jpackage views.admin.inventory.download
; jclass EditValidationView extends DownloadableInventoryItemView implements ValidationComponentInterface
; jfield EditValidationView downloadItemId
Global EditValidationView__sinit% = 0
Function EditValidationView__clinit%()
    If (EditValidationView__sinit <> 0) Then
        Return 0
    EndIf
    EditValidationView__sinit = 1
    DownloadableInventoryItemView__clinit()
    Return 0
    Return 0
End Function
Function EditValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function EditValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    DownloadableInventoryItemView__init_2(this, l_transformInfoInterface, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationView__initFields(this)
    jm_getFormData_0(this)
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
Function EditValidationView__m_getFormData_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_toHashMap_0(RequestParams__new_1(EditValidationView__uget_request(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_hashMap = 0) Then
        jthrow(Exception__new_1(jr_str(jls_187f5c781b4ba7db)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    EditValidationView__uset_id(this, jm_get_1__hS(l_hashMap, jgetf_ID(EditValidationView__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EditValidationView__uset_downloadItemId(this, jm_get_1__hS(l_hashMap, DownloadItemData__sget_ID()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EditValidationView__m_isValid_0%(this%)
    Local jt_0%, l_downloadable%, l_downloadItemsEntity%, l_vector%
    jt_0 = (EditValidationView__uget_id(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_isNumber_1__hU(StringValidationUtil__s_getInstance_0(), EditValidationView__uget_id(this)) = 0)
    EndIf
    If jt_0 Then
        Return 0
    EndIf
    EditValidationView__uset_itemInterface(this, jm_getItem_1__hU(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), EditValidationView__uget_id(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (EditValidationView__uget_itemInterface(this) = 0) Then
        Return 0
    EndIf
    l_downloadable = Integer__s_parseInt_1__hS(jm_getDownloads_0(EditValidationView__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_downloadable <> 0) Then
        l_downloadItemsEntity = jm_getDownloadItemsEntityInstance_0(DownloadItemsEntityFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_vector = jm_getForItem_2__hUS(l_downloadItemsEntity, EditValidationView__uget_id(this), EditValidationView__uget_downloadItemId(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_size_0(l_vector) <> 1) Then
            Return 0
        EndIf
        EditValidationView__uset_downloadableItem(this, jm_get_1__hI(l_vector, 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        Return 0
    EndIf
    Return 1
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
Function EditValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, l_downloadable%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (EditValidationView__uget_id(this) = 0)
    If Not jt_0 Then
        jt_0 = (jm_isNumber_1__hU(StringValidationUtil__s_getInstance_0(), EditValidationView__uget_id(this)) = 0)
    EndIf
    If jt_0 Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_104379eaf270fad4))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getItem_1__hU(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), EditValidationView__uget_id(this)) = 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_0f680a03cc7b9bab))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_downloadable = Integer__s_parseInt_1__hS(jm_getDownloads_0(EditValidationView__uget_itemInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_downloadable <> 0) Then
        If (EditValidationView__uget_downloadableItem(this) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_2b19861e4b53d822))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4da88c443f0e03b0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function EditValidationView__m_getTransformInfoInterface_0%(this%)
    Return DownloadableInventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f680a03cc7b9bab "Item does not exist.<br />"
; jstr jls_104379eaf270fad4 "Id is not valid.<br />"
; jstr jls_187f5c781b4ba7db "No Request Params Found"
; jstr jls_2b19861e4b53d822 "DownloadableItem does not exist for item.<br />"
; jstr jls_4da88c443f0e03b0 "Item should not have DownloadableItem.<br />"

