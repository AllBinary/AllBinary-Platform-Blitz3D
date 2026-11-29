; jpackage tags.generic.address.shipping
; jclass ShippingAddressTag extends StoreValidationTransformTag
; jfield ShippingAddressTag value
Global ShippingAddressTag__sinit% = 0
Function ShippingAddressTag__clinit%()
    If (ShippingAddressTag__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressTag__sinit = 1
    StoreValidationTransformTag__clinit()
    Return 0
    Return 0
End Function
Function ShippingAddressTag__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingAddressTag__init_0%(this%)
    StoreValidationTransformTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressTag__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingAddressTag__new_0%()
    Local this%
    ShippingAddressTag__clinit()
    this = jnew(jcid_ShippingAddressTag, jsize_ShippingAddressTag)
    ShippingAddressTag__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressTag__m_doStartTag_0%(this%)
    Local jt_0%, l_e%, jt_1%
    Repeat
        If (jm_getCommand_0(this) <> 0) Then
            If (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_VIEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_25def92546f4c4ed))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_EDIT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_8096a6aa3002deb6))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), GLOBALS2__sget_NEW()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_fbc3a276e05ac5db))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_INSERT(ShippingAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_79d74758a4ebb92d))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), jgetf_DELETE(ShippingAddressTag__uget_commonStrings(this))) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_2f31d037a9440c9b))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), ShippingAddressData__sget_SELECT()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_0125e4bf667a8f97))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_1__hS(jm_getCommand_0(this), ShippingAddressData__sget_SETTOBILLINGADDRESS()) = 0) Then
                jm_setName_1__hS(this, jr_str(jls_48f5662d484c4353))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setObjectFile_1__hS(this, jr_str(jls_eaa16f0674f67b24))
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
        AbResponseHandler__s_sendJspTagLicensingRedirect_2__hUU(ShippingAddressTag__uget_pageContext(this), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ShippingAddressTag__uget_SKIP_BODY(this)
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            AbResponseHandler__s_sendJspTagRedirect_2__hUU(ShippingAddressTag__uget_pageContext(this), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return ShippingAddressTag__uget_SKIP_BODY(this)
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0125e4bf667a8f97 "views.generic.address.shipping.SelectShippingAddressesView"
; jstr jls_1249c38411b28ec9 "No Such View Command: "
; jstr jls_25def92546f4c4ed "views.generic.address.shipping.ViewShippingAddressesView"
; jstr jls_2f31d037a9440c9b "views.generic.address.shipping.DeleteShippingAddressesView"
; jstr jls_48f5662d484c4353 "Basic Shipping Address View"
; jstr jls_79d74758a4ebb92d "views.generic.address.shipping.AddShippingAddressesView"
; jstr jls_8096a6aa3002deb6 "views.generic.address.shipping.EditShippingAddressesView"
; jstr jls_9dc8fcc0780ca77c "Command Null"
; jstr jls_eaa16f0674f67b24 "views.generic.address.shipping.SetShippingAddressesView"
; jstr jls_fbc3a276e05ac5db "views.generic.address.shipping.NewShippingAddressesView"

