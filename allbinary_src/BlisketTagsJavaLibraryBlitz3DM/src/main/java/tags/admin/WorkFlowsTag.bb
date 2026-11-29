; jpackage tags.admin
; jclass WorkFlowsTag extends StoreValidationTransformTag
Global WorkFlowsTag__sinit% = 0
Function WorkFlowsTag__clinit%()
    If (WorkFlowsTag__sinit <> 0) Then
        Return 0
    EndIf
    WorkFlowsTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function WorkFlowsTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkFlowsTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkFlowsTag__initFields(this)
    Return 0
    Return 0
End Function
Function WorkFlowsTag__new_0%()
    Local this%
    WorkFlowsTag__clinit()
    this = jnew(jcid_WorkFlowsTag, jsize_WorkFlowsTag)
    WorkFlowsTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkFlowsTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_f3dbce3c8ba4c4b0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_af439088748a6bea))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(WorkFlowsTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_a6a8804971c231eb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_e31743dd5d47c134))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_023d08d0213a547e))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_f8288b1ac3492061))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_023d08d0213a547e))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_cbc487f33bc43941))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(WorkFlowsTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_11c3e3d714fb2065))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_45912cb44d6a95a9))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(WorkFlowsTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_fed7d935f394ccd9))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_c3af604c41861519))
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
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(WorkFlowsTag__uget_commonStrings(this))) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(WorkFlowsTag__uget_commonStrings(this))) = 0) Then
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
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(WorkFlowsTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return WorkFlowsTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_023d08d0213a547e "Validation WorkFlow View"
; jstr jls_11c3e3d714fb2065 "Update Validation WorkFlow View"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_45912cb44d6a95a9 "views.admin.workflow.UpdateValidationView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_a6a8804971c231eb "Add Validation WorkFlow View"
; jstr jls_af439088748a6bea "views.admin.workflow.NewView"
; jstr jls_c3af604c41861519 "views.admin.workflow.DeleteValidationView"
; jstr jls_cbc487f33bc43941 "views.admin.workflow.EditValidationView"
; jstr jls_e31743dd5d47c134 "views.admin.workflow.AddValidationView"
; jstr jls_f3dbce3c8ba4c4b0 "New WorkFlow View"
; jstr jls_f8288b1ac3492061 "views.admin.workflow.WorkflowsValidationView"
; jstr jls_fe2d65709fa57c7e "View not implemented"
; jstr jls_fed7d935f394ccd9 "Delete Validation WorkFlow View"

