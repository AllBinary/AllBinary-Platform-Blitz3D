; jpackage tags.generic.address.shipping
; jclass TaxAddressTag extends StoreValidationTransformTag
Global TaxAddressTag__sinit% = 0
Function TaxAddressTag__clinit%()
    If (TaxAddressTag__sinit <> 0) Then
        Return 0
    EndIf
    TaxAddressTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function TaxAddressTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function TaxAddressTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TaxAddressTag__initFields(this)
    Return 0
    Return 0
End Function
Function TaxAddressTag__new_0%()
    Local this%
    TaxAddressTag__clinit()
    this = jnew(jcid_TaxAddressTag, jsize_TaxAddressTag)
    TaxAddressTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TaxAddressTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_d51c45f82ce2e55a))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_67d4eb033e66e935))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(TaxAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_c28637bc7413f0c7))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_UPDATE(TaxAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_6ec179c0fd72b0e0))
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(TaxAddressTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return TaxAddressTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(TaxAddressTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return TaxAddressTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_48f5662d484c4353 "Basic Shipping Address View"
; jstr jls_67d4eb033e66e935 "views.generic.address.shipping.NewValidationView"
; jstr jls_6ec179c0fd72b0e0 "views.generic.address.shipping.UpdateTaxValidationView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_c28637bc7413f0c7 "views.generic.address.shipping.AddTaxValidationView"
; jstr jls_d51c45f82ce2e55a "views.generic.address.shipping.TaxValidationView"

