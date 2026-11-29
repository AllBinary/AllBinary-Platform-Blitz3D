; jpackage tags.admin.payment.gateway
; jclass ViewTag extends StoreValidationTransformTag
Global ViewTag__sinit% = 0
Function ViewTag__clinit%()
    If (ViewTag__sinit <> 0) Then
        Return 0
    EndIf
    ViewTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function ViewTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewTag__initFields(this)
    Return 0
    Return 0
End Function
Function ViewTag__new_0%()
    Local this%
    ViewTag__clinit()
    this = jnew(jcid_ViewTag, jsize_ViewTag)
    ViewTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_7035a99ab46a775f))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_fd72ee8b1467d69a))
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
        AbResponseHandler__s_sendJspTagRedirect_2__hUU(ViewTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ViewTag__uget_SKIP_BODY(this)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_7035a99ab46a775f "Validation Gateway View"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_fd72ee8b1467d69a "views.admin.payment.gateway.GatewayValidationView"

