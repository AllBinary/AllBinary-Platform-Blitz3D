; jpackage tags.admin.inventory
; jclass DownloadItemTag extends StoreValidationTransformTag
Global DownloadItemTag__sinit% = 0
Function DownloadItemTag__clinit%()
    If (DownloadItemTag__sinit <> 0) Then
        Return 0
    EndIf
    DownloadItemTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function DownloadItemTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function DownloadItemTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DownloadItemTag__initFields(this)
    Return 0
    Return 0
End Function
Function DownloadItemTag__new_0%()
    Local this%
    DownloadItemTag__clinit()
    this = jnew(jcid_DownloadItemTag, jsize_DownloadItemTag)
    DownloadItemTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DownloadItemTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jthrow(Exception__new_1(jr_concat(jr_str(jls_1249c38411b28ec9), jr_strOf(jm_getCommand_0(this)))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(DownloadItemTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5c26d60f41c1fb41))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_5015124b0e15afe8))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(DownloadItemTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_ddd7b4b900aa06ad))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_57c4fb69a8f1d7d1))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_31513efc26b87f0b))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_f31a4d85f910c536))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_b51c3ec940707c53))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_a771f384a2796039))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(DownloadItemTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_49474e5691f6609a))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_32be80cc839edfd1))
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(DownloadItemTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return DownloadItemTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(DownloadItemTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return DownloadItemTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_31513efc26b87f0b "Edit Inventory Item Validation View"
; jstr jls_32be80cc839edfd1 "views.admin.inventory.download.UpdateFileValidationView"
; jstr jls_49474e5691f6609a "Update Inventory Item Validation View"
; jstr jls_5015124b0e15afe8 "views.admin.inventory.download.AddFileValidationView"
; jstr jls_57c4fb69a8f1d7d1 "views.admin.inventory.download.DeleteFileValidationView"
; jstr jls_5c26d60f41c1fb41 "Add Inventory Item Validation View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_a771f384a2796039 "views.admin.inventory.download.NewValidationView"
; jstr jls_b51c3ec940707c53 "New Inventory Item Validation View"
; jstr jls_ddd7b4b900aa06ad "Delete Inventory Item Validation View"
; jstr jls_f31a4d85f910c536 "views.admin.inventory.download.EditValidationView"

