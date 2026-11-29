; jpackage tags.admin.payment.gateways
; jclass ViewUnusedTag extends StoreValidationTransformTag
Global ViewUnusedTag__sinit% = 0
Function ViewUnusedTag__clinit%()
    If (ViewUnusedTag__sinit <> 0) Then
        Return 0
    EndIf
    ViewUnusedTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function ViewUnusedTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewUnusedTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewUnusedTag__initFields(this)
    Return 0
    Return 0
End Function
Function ViewUnusedTag__new_0%()
    Local this%
    ViewUnusedTag__clinit()
    this = jnew(jcid_ViewUnusedTag, jsize_ViewUnusedTag)
    ViewUnusedTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewUnusedTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_3a50c30613c35866))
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(ViewUnusedTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ViewUnusedTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_3a50c30613c35866 "views.admin.payment.gateways.SelectNewValidationView"
; jstr jls_3af9719d6154adeb "Validation User View"
; jstr jls_9dc8fcc0780ca77c "Command Null"

