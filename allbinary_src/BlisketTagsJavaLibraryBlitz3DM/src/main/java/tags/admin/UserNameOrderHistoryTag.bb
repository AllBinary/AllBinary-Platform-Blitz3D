; jpackage tags.admin
; jclass UserNameOrderHistoryTag extends StoreValidationTransformTag
; jfield UserNameOrderHistoryTag status
Global UserNameOrderHistoryTag__sinit% = 0
Function UserNameOrderHistoryTag__clinit%()
    If (UserNameOrderHistoryTag__sinit <> 0) Then
        Return 0
    EndIf
    UserNameOrderHistoryTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function UserNameOrderHistoryTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function UserNameOrderHistoryTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserNameOrderHistoryTag__initFields(this)
    Return 0
    Return 0
End Function
Function UserNameOrderHistoryTag__new_0%()
    Local this%
    UserNameOrderHistoryTag__clinit()
    this = jnew(jcid_UserNameOrderHistoryTag, jsize_UserNameOrderHistoryTag)
    UserNameOrderHistoryTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserNameOrderHistoryTag__m_setStatus_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    UserNameOrderHistoryTag__uset_status(this, l_value)
    Return 0
    Return 0
End Function
Function UserNameOrderHistoryTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_setName_1__hS(this, jr_str(jls_d06d2b1fa0ee61d4))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setObjectFile_1__hS(this, jr_str(jls_e14306daf91a8d67))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCommand_0(this) <> 0) Then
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(UserNameOrderHistoryTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return UserNameOrderHistoryTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_d06d2b1fa0ee61d4 "Range Order History View"
; jstr jls_e14306daf91a8d67 "views.admin.orderhistory.UserNameOrderHistoryView"

