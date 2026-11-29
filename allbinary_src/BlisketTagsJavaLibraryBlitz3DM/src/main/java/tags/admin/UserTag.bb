; jpackage tags.admin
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
    Local jt_0%, jt_1%, jt_2%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3a0e47a5d53c37a3))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_e6fea77dd5864b58))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(UserTag__uget_commonStrings(this))) = 0)
                If Not jt_0 Then
                    jt_0 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT_INTO(SqlStrings__s_getInstance_0())) = 0)
                EndIf
                If jt_0 Then
                    jm_setName_1__hS(this, jr_str(jls_99c9b768998a0ff2))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setObjectFile_1__hS(this, jr_str(jls_c531ffebfb280b8d))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                    jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setObjectFile_1__hS(this, jr_str(jls_ec14bea0a6a361ad))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                    jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setObjectFile_1__hS(this, jr_str(jls_acb5209a565697d7))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(UserTag__uget_commonStrings(this))) = 0)
                    If Not jt_1 Then
                        jt_1 = (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(SqlStrings__s_getInstance_0())) = 0)
                    EndIf
                    If jt_1 Then
                        jm_setName_1__hS(this, jr_str(jls_5f8473bfe4f98636))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setObjectFile_1__hS(this, jr_str(jls_7e7e1d89ad6225be))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(UserTag__uget_commonStrings(this))) = 0) Then
                        jm_setName_1__hS(this, jr_str(jls_ed981ac26f2de477))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_setObjectFile_1__hS(this, jr_str(jls_00454946edd6e0fb))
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
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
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
; jstr jls_00454946edd6e0fb "views.admin.user.DeleteValidationUserView"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_3a0e47a5d53c37a3 "New User View"
; jstr jls_3af9719d6154adeb "Validation User View"
; jstr jls_5f8473bfe4f98636 "Update Validation User View"
; jstr jls_7e7e1d89ad6225be "views.admin.user.UpdateValidationUserView"
; jstr jls_99c9b768998a0ff2 "Add Validation User View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_acb5209a565697d7 "views.admin.user.EditValidationUserView"
; jstr jls_c531ffebfb280b8d "views.admin.user.AddValidationUserView"
; jstr jls_e6fea77dd5864b58 "views.admin.user.NewUserView"
; jstr jls_ec14bea0a6a361ad "views.admin.user.ViewValidationUserView"
; jstr jls_ed981ac26f2de477 "Delete Validation User View"
; jstr jls_fe2d65709fa57c7e "View not implemented"

