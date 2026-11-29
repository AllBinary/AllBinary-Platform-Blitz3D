; jpackage views.generic.address.shipping
; jclass AddTaxValidationView extends ShippingAddressView implements ValidationComponentInterface
; jfield AddTaxValidationView logUtil
Global AddTaxValidationView__sinit% = 0
Function AddTaxValidationView__clinit%()
    If (AddTaxValidationView__sinit <> 0) Then
        Return 0
    EndIf
    AddTaxValidationView__sinit = 1
    ShippingAddressView__clinit()
    Return 0
    Return 0
End Function
Function AddTaxValidationView__initFields%(this%)
    AddTaxValidationView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddTaxValidationView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    ShippingAddressView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AddTaxValidationView__initFields(this)
    Return 0
    Return 0
End Function
Function AddTaxValidationView__new_1%(p_transformInfoInterface%)
    Local this%
    AddTaxValidationView__clinit()
    this = jnew(jcid_AddTaxValidationView, jsize_AddTaxValidationView)
    AddTaxValidationView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AddTaxValidationView__m_isValid_0%(this%)
    Local l_storeFrontInterface%, l_taxInterface%, l_billingAddressesEntity%, l_streetAddressList%
    Local l_size%, l_index%, jfirst_N75681%, l_aStreetAddress%, jt_0%, l_e%
    Repeat
        AddTaxValidationView__uset_streetAddress(this, StreetAddress__new_1(jm_getRequest_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_taxInterface = jm_getInstance_2__hUO(TaxFactory__s_getInstance_0(), AddTaxValidationView__uget_abeClientInformation(this), l_storeFrontInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_taxInterface = 0) Then
            Return 0
        EndIf
        If (jm_isValid_2__hUO(l_taxInterface, AddTaxValidationView__uget_streetAddress(this), l_storeFrontInterface) = 0) Then
            Return 0
        EndIf
        l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streetAddressList = jm_get_0(l_billingAddressesEntity)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_streetAddressList = 0) Then
            Return 0
        EndIf
        l_size = jm_size_0(l_streetAddressList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N75681 = 1
        Repeat
            If (Not jfirst_N75681) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75681 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_aStreetAddress = jm_get_1__hI(l_streetAddressList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hU(jm_getName_0(l_aStreetAddress), ShippingAddressData__sget_TAX()) = 0) Then
                Return 0
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 1
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AddTaxValidationView__uget_logUtil(this), jr_str(jls_fa7c2c1185ef4b84), this, jgetf_IS_VALID(AddTaxValidationView__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddTaxValidationView__m_validationInfo_0%(this%)
    Local l_stringBuffer%, l_storeFrontInterface%, l_taxInterface%, l_billingAddressesEntity%
    Local l_streetAddressList%, l_size%, l_index%, jfirst_N76638%, l_aStreetAddress%, jt_0%
    Local l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(jm_getStoreName_0(jm_getTransformInfoInterface_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_taxInterface = jm_getInstance_2__hUO(TaxFactory__s_getInstance_0(), AddTaxValidationView__uget_abeClientInformation(this), l_storeFrontInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_taxInterface = 0) Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_46377f3eb71f8adb))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (jm_isValid_2__hUO(l_taxInterface, AddTaxValidationView__uget_streetAddress(this), l_storeFrontInterface) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_871bc189e9b68685))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        l_billingAddressesEntity = ShippingAddressesEntity__new_1(jm_getUserName_0(jm_getWeblisketSession_0(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_streetAddressList = jm_get_0(l_billingAddressesEntity)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_streetAddressList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N76638 = 1
        Repeat
            If (Not jfirst_N76638) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76638 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_aStreetAddress = jm_get_1__hI(l_streetAddressList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_compareTo_1__hU(jm_getName_0(l_aStreetAddress), ShippingAddressData__sget_TAX()) = 0) Then
                jm_append_1__hS(l_stringBuffer, jr_str(jls_cdd9626fac04dd26))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(AddTaxValidationView__uget_logUtil(this), jr_str(jls_185873497eb1bfd5), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_84cce75997c6d41e)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AddTaxValidationView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AddTaxValidationView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function AddTaxValidationView__m_getTransformInfoInterface_0%(this%)
    Return ShippingAddressView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_185873497eb1bfd5 "Failed to create validateInfo"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_46377f3eb71f8adb "Unable to Load Tax Component<br/>"
; jstr jls_84cce75997c6d41e "Error Creating ValidationInfo"
; jstr jls_871bc189e9b68685 "Unable to validate address with Tax Component<br/>"
; jstr jls_cdd9626fac04dd26 "Not a valid tax location<br/>"
; jstr jls_fa7c2c1185ef4b84 "Failed to validate"

