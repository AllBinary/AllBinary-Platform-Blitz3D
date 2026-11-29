; jpackage tags.generic.user
; jclass UsersTag extends StoreValidationTransformTag
; jfield UsersTag role
Global UsersTag__sinit% = 0
Function UsersTag__clinit%()
    If (UsersTag__sinit <> 0) Then
        Return 0
    EndIf
    UsersTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function UsersTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function UsersTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UsersTag__initFields(this)
    Return 0
    Return 0
End Function
Function UsersTag__new_0%()
    Local this%
    UsersTag__clinit()
    this = jnew(jcid_UsersTag, jsize_UsersTag)
    UsersTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UsersTag__m_setRole_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    UsersTag__uset_role(this, l_value)
    Return 0
    Return 0
End Function
Function UsersTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_setName_1__hS(this, jr_str(jls_0f18d5573c7a5373))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_ffab3f9374cfc270))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
            jm_put_2__hSS(jm_getPropertiesHashMap_0(this), UserRoleData__sget_NAME(), UsersTag__uget_role(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(UsersTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return UsersTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0f18d5573c7a5373 "Generic Users View"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_ffab3f9374cfc270 "views.generic.user.UsersValidationView"

