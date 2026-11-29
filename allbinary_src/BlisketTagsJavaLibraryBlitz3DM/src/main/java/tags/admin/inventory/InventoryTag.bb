; jpackage tags.admin.inventory
; jclass InventoryTag extends StoreValidationTransformTag
Global InventoryTag__sinit% = 0
Function InventoryTag__clinit%()
    If (InventoryTag__sinit <> 0) Then
        Return 0
    EndIf
    InventoryTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function InventoryTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryTag__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryTag__new_0%()
    Local this%
    InventoryTag__clinit()
    this = jnew(jcid_InventoryTag, jsize_InventoryTag)
    InventoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(InventoryTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5c26d60f41c1fb41))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_0eea5a671258f0b3))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(InventoryTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_ddd7b4b900aa06ad))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_d4f73ebbd2b09300))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_31513efc26b87f0b))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_12fb9d1138e2263d))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_b51c3ec940707c53))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_67603a7587bf4944))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(InventoryTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_49474e5691f6609a))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_7883b58d4b8d39a8))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Return StoreValidationTransformTag__m_doStartTag_0(this)
        EndIf
        jthrow(Exception__new_1(jr_str(jls_9dc8fcc0780ca77c)))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_LicensingException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(InventoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return InventoryTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(InventoryTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return InventoryTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0eea5a671258f0b3 "views.admin.inventory.AddFileValidationView"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_12fb9d1138e2263d "views.admin.inventory.EditValidationView"
; jstr jls_31513efc26b87f0b "Edit Inventory Item Validation View"
; jstr jls_49474e5691f6609a "Update Inventory Item Validation View"
; jstr jls_5c26d60f41c1fb41 "Add Inventory Item Validation View"
; jstr jls_67603a7587bf4944 "views.admin.inventory.NewValidationView"
; jstr jls_7883b58d4b8d39a8 "views.admin.inventory.UpdateFileValidationView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_b51c3ec940707c53 "New Inventory Item Validation View"
; jstr jls_d4f73ebbd2b09300 "views.admin.inventory.DeleteFileValidationView"
; jstr jls_ddd7b4b900aa06ad "Delete Inventory Item Validation View"

