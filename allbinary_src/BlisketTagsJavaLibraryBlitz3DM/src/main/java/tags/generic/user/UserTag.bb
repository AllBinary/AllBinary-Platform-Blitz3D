; jpackage tags.generic.user
; jclass UserTag extends StoreValidationTransformTag
; jfield UserTag role
Global UserTag__sinit% = 0
Function UserTag__clinit%()
    If (UserTag__sinit <> 0) Then
        Return 0
    EndIf
    UserTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function UserTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserTag__initFields(this)
    Return 0
    Return 0
End Function
Function UserTag__new_0%()
    Local this%
    UserTag__clinit()
    this = jnew(jcid_UserTag, jsize_UserTag)
    UserTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserTag__m_setRole_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    UserTag__uset_role(this, l_value)
    jm_put_2__hSS(jm_getPropertiesHashMap_0(this), UserRoleData__sget_NAME(), UserTag__uget_role(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), jr_concat(GLOBALS2__sget_EDIT(), GLOBALS2__sget_EDIT())) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_1a4fb8eb2bdec109))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_97811fe3995fc134))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3a0e47a5d53c37a3))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_b4c608541c2883ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(UserTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_99c9b768998a0ff2))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_d96f0d37b2f53d77))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_a1a01a3b519eec1e))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_a17bec378bdc57a7))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(UserTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_5f8473bfe4f98636))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_f160a3ce4cddeaaf))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(UserTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_ed981ac26f2de477))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_7d86fd4d3ce2767e))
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
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DROP(UserTag__uget_commonStrings(this))) = 0) Then
                jthrow(Exception__new_1(jr_str(jls_fe2d65709fa57c7e)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_CREATE(UserTag__uget_commonStrings(this))) = 0) Then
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(UserTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return UserTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_1a4fb8eb2bdec109 "Edit Session Validation User View - i.e. User Profile Edit"
; jstr jls_3a0e47a5d53c37a3 "New User View"
; jstr jls_3af9719d6154adeb "Validation User View"
; jstr jls_5f8473bfe4f98636 "Update Validation User View"
; jstr jls_7d86fd4d3ce2767e "views.generic.user.DeleteValidationUserView"
; jstr jls_97811fe3995fc134 "views.generic.user.EditValidationView"
; jstr jls_99c9b768998a0ff2 "Add Validation User View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_a17bec378bdc57a7 "views.generic.user.EditValidationUserView"
; jstr jls_a1a01a3b519eec1e "views.generic.user.ViewValidationUserView"
; jstr jls_b4c608541c2883ec "views.generic.user.NewUserView"
; jstr jls_d96f0d37b2f53d77 "views.generic.user.AddValidationUserView"
; jstr jls_ed981ac26f2de477 "Delete Validation User View"
; jstr jls_f160a3ce4cddeaaf "views.generic.user.UpdateValidationUserView"
; jstr jls_fe2d65709fa57c7e "View not implemented"

