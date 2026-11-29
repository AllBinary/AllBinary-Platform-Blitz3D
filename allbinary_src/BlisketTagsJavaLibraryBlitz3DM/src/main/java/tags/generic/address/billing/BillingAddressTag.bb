; jpackage tags.generic.address.billing
; jclass BillingAddressTag extends StoreValidationTransformTag
Global BillingAddressTag__sinit% = 0
Function BillingAddressTag__clinit%()
    If (BillingAddressTag__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function BillingAddressTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function BillingAddressTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressTag__initFields(this)
    Return 0
    Return 0
End Function
Function BillingAddressTag__new_0%()
    Local this%
    BillingAddressTag__clinit()
    this = jnew(jcid_BillingAddressTag, jsize_BillingAddressTag)
    BillingAddressTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BillingAddressTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_17b039dd26a4c23c))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_b07514de8e0d0897))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_105d1dc422074d39))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(BillingAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_c303b0788d99be83))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(BillingAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_92e62f9c5cebe5cc))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), BillingAddressData__sget_SELECT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_ce46dd7d8fc82c82))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), BillingAddressData__sget_SETTOSHIPPINGADDRESS()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_77c26b0731e085ec))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_a25fb383a038ef16))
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(BillingAddressTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return BillingAddressTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(BillingAddressTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return BillingAddressTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_105d1dc422074d39 "views.generic.address.billing.NewValidationView"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_17b039dd26a4c23c "views.generic.address.billing.ValidationView"
; jstr jls_77c26b0731e085ec "Basic Billing Address View"
; jstr jls_92e62f9c5cebe5cc "views.generic.address.billing.DeleteValidationView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_a25fb383a038ef16 "views.generic.address.billing.SetValidationView"
; jstr jls_b07514de8e0d0897 "views.generic.address.billing.EditValidationView"
; jstr jls_c303b0788d99be83 "views.generic.address.billing.AddValidationView"
; jstr jls_ce46dd7d8fc82c82 "views.generic.address.billing.SelectValidationView"

