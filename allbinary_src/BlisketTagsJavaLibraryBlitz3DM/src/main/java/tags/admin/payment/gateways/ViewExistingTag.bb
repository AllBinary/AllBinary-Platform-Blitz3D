; jpackage tags.admin.payment.gateways
; jclass ViewExistingTag extends StoreValidationTransformTag
Global ViewExistingTag__sinit% = 0
Function ViewExistingTag__clinit%()
    If (ViewExistingTag__sinit <> 0) Then
        Return 0
    EndIf
    ViewExistingTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function ViewExistingTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewExistingTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewExistingTag__initFields(this)
    Return 0
    Return 0
End Function
Function ViewExistingTag__new_0%()
    Local this%
    ViewExistingTag__clinit()
    this = jnew(jcid_ViewExistingTag, jsize_ViewExistingTag)
    ViewExistingTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewExistingTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_3af9719d6154adeb))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_a08f3b7e6a6f8b5c))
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(ViewExistingTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ViewExistingTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_3af9719d6154adeb "Validation User View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_a08f3b7e6a6f8b5c "views.admin.payment.gateways.SelectExistingValidationView"

