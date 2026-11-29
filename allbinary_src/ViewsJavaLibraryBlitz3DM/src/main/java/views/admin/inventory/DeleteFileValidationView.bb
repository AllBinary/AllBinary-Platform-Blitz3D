; jpackage views.admin.inventory
; jclass DeleteFileValidationView extends InventoryItemView implements ValidationComponentInterface
; jfield DeleteFileValidationView id
Global DeleteFileValidationView__sinit% = 0
Function DeleteFileValidationView__clinit%()
    If (DeleteFileValidationView__sinit <> 0) Then
        Return 0
    EndIf
    DeleteFileValidationView__sinit = 1
    InventoryItemView__clinit()
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__initFields%(this%)
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    InventoryItemView__init_2(this, l_transformInfoInterface, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DeleteFileValidationView__initFields(this)
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    DeleteFileValidationView__clinit()
    this = jnew(jcid_DeleteFileValidationView, jsize_DeleteFileValidationView)
    DeleteFileValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DeleteFileValidationView__m_getFormData_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_toHashMap_0(RequestParams__new_1(DeleteFileValidationView__uget_request(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_hashMap = 0) Then
        jthrow(Exception__new_1(jr_str(jls_187f5c781b4ba7db)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    DeleteFileValidationView__uset_id(this, jm_get_1__hS(l_hashMap, jgetf_ID(DeleteFileValidationView__uget_basicItemData(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__m_isValid_0%(this%)
    Local jt_0%, jt_1%, l_e%
    Repeat
        jt_0 = (DeleteFileValidationView__uget_id(this) = 0)
        If Not jt_0 Then
            jt_0 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), DeleteFileValidationView__uget_id(this)) = 0)
        EndIf
        If jt_0 Then
            Return 0
        EndIf
        DeleteFileValidationView__uset_itemInterface(this, jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), DeleteFileValidationView__uget_id(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (DeleteFileValidationView__uget_itemInterface(this) = 0) Then
            Return 0
        EndIf
        Return 1
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, jt_1%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (DeleteFileValidationView__uget_id(this) = 0)
        If Not jt_0 Then
            jt_0 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), DeleteFileValidationView__uget_id(this)) = 0)
        EndIf
        If jt_0 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_104379eaf270fad4))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If (jm_getItem_1__hS(jm_getInventoryEntityInstance_0(InventoryEntityFactory__s_getInstance_0()), DeleteFileValidationView__uget_id(this)) = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_0f680a03cc7b9bab))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        Return jr_str(jls_23c02c4e7da37044)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DeleteFileValidationView__m_getTransformInfoInterface_0%(this%)
    Return InventoryItemView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_0f680a03cc7b9bab "Item does not exist.<br />"
; jstr jls_104379eaf270fad4 "Id is not valid.<br />"
; jstr jls_187f5c781b4ba7db "No Request Params Found"
; jstr jls_23c02c4e7da37044 "Unkown Validation Error.<br />"

