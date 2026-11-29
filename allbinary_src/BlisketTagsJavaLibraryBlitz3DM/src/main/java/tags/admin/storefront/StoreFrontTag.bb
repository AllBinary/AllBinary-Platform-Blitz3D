; jpackage tags.admin.storefront
; jclass StoreFrontTag extends StoreValidationTransformTag
Global StoreFrontTag__sinit% = 0
Function StoreFrontTag__clinit%()
    If (StoreFrontTag__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontTag__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontTag__new_0%()
    Local this%
    StoreFrontTag__clinit()
    this = jnew(jcid_StoreFrontTag, jsize_StoreFrontTag)
    StoreFrontTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(StoreFrontTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5b7cd05406eb577b))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_713eb9a2bb30683a))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_1715fecd714ef7bd))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_e43956a09a5bc8f9))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(StoreFrontTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_45495ded58917faa))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_8e2fb6c7083685d0))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(StoreFrontTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_1307bfeb058a76c9))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_7f4f9c20b060f0f6))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_BACKUP()) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_RESTORE()) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(StoreFrontTag__uget_commonStrings(this))) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(StoreFrontTag__uget_commonStrings(this))) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(StoreFrontTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return StoreFrontTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(StoreFrontTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return StoreFrontTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_1307bfeb058a76c9 "Delete Validation StoreFront View"
; jstr jls_1715fecd714ef7bd "Edit Validation StoreFront View"
; jstr jls_45495ded58917faa "Update Validation StoreFront View"
; jstr jls_5b7cd05406eb577b "Add Validation StoreFront View"
; jstr jls_713eb9a2bb30683a "views.admin.storefront.AddValidationStoreFrontView"
; jstr jls_7f4f9c20b060f0f6 "views.admin.storefront.DeleteValidationStoreFrontView"
; jstr jls_8e2fb6c7083685d0 "views.admin.storefront.UpdateValidationStoreFrontView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_e43956a09a5bc8f9 "views.admin.storefront.EditValidationStoreFrontView"
; jstr jls_fe2d65709fa57c7e "View not implemented"

