; jpackage org.allbinary.data.tables.user.address.shipping
; jclass ShippingAddressesEntityFactory extends Object
; jfield ShippingAddressesEntityFactory logUtil
Global ShippingAddressesEntityFactory__sinit% = 0
Global ShippingAddressesEntityFactory__sv_instance% = 0
Function ShippingAddressesEntityFactory__sget_instance%()
    ShippingAddressesEntityFactory__clinit()
    Return ShippingAddressesEntityFactory__sv_instance
    Return 0
End Function
Function ShippingAddressesEntityFactory__sset_instance%(v%)
    ShippingAddressesEntityFactory__clinit()
    ShippingAddressesEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ShippingAddressesEntityFactory__clinit%()
    If (ShippingAddressesEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressesEntityFactory__sinit = 1
    Object__clinit()
    ShippingAddressesEntityFactory__sv_instance = ShippingAddressesEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function ShippingAddressesEntityFactory__initFields%(this%)
    ShippingAddressesEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesEntityFactory__s_getInstance_0%()
    ShippingAddressesEntityFactory__clinit()
    Return ShippingAddressesEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function ShippingAddressesEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressesEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingAddressesEntityFactory__new_0%()
    Local this%
    ShippingAddressesEntityFactory__clinit()
    this = jnew(jcid_ShippingAddressesEntityFactory, jsize_ShippingAddressesEntityFactory)
    ShippingAddressesEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingAddressesEntityFactory__m_getInstance_1__pS%(this%, p_userName%)
    Local l_userName%, jt_0%, l_e%, l_commonStrings%
    l_userName = p_userName
    Repeat
        Return ShippingAddressesEntity__new_1(l_userName)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(ShippingAddressesEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_05891fb6fc70d469), l_e)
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
; jstr jls_05891fb6fc70d469 "getShippingAddressesEntityInstance()"

