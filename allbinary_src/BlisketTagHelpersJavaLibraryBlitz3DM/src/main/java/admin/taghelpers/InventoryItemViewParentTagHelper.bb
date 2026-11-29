; jpackage admin.taghelpers
; jclass InventoryItemViewParentTagHelper extends Object
Global InventoryItemViewParentTagHelper__sinit% = 0
Global InventoryItemViewParentTagHelper__sv_instance% = 0
Function InventoryItemViewParentTagHelper__sget_instance%()
    InventoryItemViewParentTagHelper__clinit()
    Return InventoryItemViewParentTagHelper__sv_instance
    Return 0
End Function
Function InventoryItemViewParentTagHelper__sset_instance%(v%)
    InventoryItemViewParentTagHelper__clinit()
    InventoryItemViewParentTagHelper__sv_instance = v
    Return v
    Return 0
End Function
Function InventoryItemViewParentTagHelper__clinit%()
    If (InventoryItemViewParentTagHelper__sinit <> 0) Then
        Return 0
    EndIf
    InventoryItemViewParentTagHelper__sinit = 1
    Object__clinit()
    InventoryItemViewParentTagHelper__sv_instance = InventoryItemViewParentTagHelper__new_0()
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventoryItemViewParentTagHelper__initFields(this)
    Return 0
End Function
Function InventoryItemViewParentTagHelper__new_0%()
    Local this%
    InventoryItemViewParentTagHelper__clinit()
    this = jnew(jcid_InventoryItemViewParentTagHelper, jsize_InventoryItemViewParentTagHelper)
    InventoryItemViewParentTagHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryItemViewParentTagHelper__s_getInstance_0%()
    InventoryItemViewParentTagHelper__clinit()
    Return InventoryItemViewParentTagHelper__sget_instance()
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__m_getInventoryItemView_1__pO%(this%, p_inventoryTag%)
    Local l_inventoryTag%, l_validationViewHelper%, l_viewObject%, l_stringBuffer%
    l_inventoryTag = p_inventoryTag
    If (l_inventoryTag <> 0) Then
        jm_checkForValidationViewHelper_1__hU(this, jm_getHelper_0(l_inventoryTag))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_validationViewHelper = jm_getHelper_0(l_inventoryTag)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_viewObject = jm_getViewObject_0(l_validationViewHelper)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getTypeId_0(l_viewObject) <> InventoryItemView__sget_TYPE_ID()) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_29e8909c9c7e8e5d))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_203433bb15278a57))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(jm_getHelper_0(l_inventoryTag)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_viewObject
    Else
        jthrow(Exception__new_1(jr_str(jls_9921a217fc4e70b7)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__m_getDownloadableInventoryItemView_1__pO%(this%, p_inventoryTag%)
    Local l_inventoryTag%, l_validationViewHelper%, l_viewObject%, l_stringBuffer%
    l_inventoryTag = p_inventoryTag
    If (l_inventoryTag <> 0) Then
        jm_checkForValidationViewHelper_1__hU(this, jm_getHelper_0(l_inventoryTag))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_validationViewHelper = jm_getHelper_0(l_inventoryTag)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_viewObject = jm_getViewObject_0(l_validationViewHelper)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_getTypeId_0(l_viewObject) <> DownloadableInventoryItemView__sget_TYPE_ID()) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_29e8909c9c7e8e5d))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_e78a91c9551a877d))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(jm_getHelper_0(l_inventoryTag)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_viewObject
    Else
        jthrow(Exception__new_1(jr_str(jls_9921a217fc4e70b7)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__m_getRequestMapInterface_1__pO%(this%, p_inventoryTag%)
    Local l_inventoryTag%, l_validationViewHelper%, l_viewObject%, jt_0%, l_stringBuffer%
    l_inventoryTag = p_inventoryTag
    If (l_inventoryTag <> 0) Then
        jm_checkForValidationViewHelper_1__hU(this, jm_getHelper_0(l_inventoryTag))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_validationViewHelper = jm_getHelper_0(l_inventoryTag)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_viewObject = jm_getViewObject_0(l_validationViewHelper)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_getTypeId_0(l_viewObject) <> InventoryItemView__sget_TYPE_ID())
        If jt_0 Then
            jt_0 = (jm_getTypeId_0(l_viewObject) <> DownloadableInventoryItemView__sget_TYPE_ID())
        EndIf
        If jt_0 Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_29e8909c9c7e8e5d))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_8c375b6f1c1aa34b))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_classNameOf(jm_getHelper_0(l_inventoryTag)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_viewObject
    Else
        jthrow(Exception__new_1(jr_str(jls_9921a217fc4e70b7)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InventoryItemViewParentTagHelper__m_checkForValidationViewHelper_1__pO%(this%, p_helperObject%)
    Local l_helperObject%, l_stringBuffer%
    l_helperObject = p_helperObject
    If ((jisa(jclass(l_helperObject), jcid_ValidationViewHelper)) = 0) Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_29e8909c9c7e8e5d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_292bc1175c6b740b))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4531a1e94b281398))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_classNameOf(l_helperObject))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_203433bb15278a57 "InventoryItemView and not: "
; jstr jls_292bc1175c6b740b "ValidationViewHelper"
; jstr jls_29e8909c9c7e8e5d "Must have "
; jstr jls_4531a1e94b281398 "and not: "
; jstr jls_8c375b6f1c1aa34b "specific TYPE_ID and not: "
; jstr jls_9921a217fc4e70b7 "Must have parent tag."
; jstr jls_e78a91c9551a877d "DownloadableInventoryItemView and not: "

