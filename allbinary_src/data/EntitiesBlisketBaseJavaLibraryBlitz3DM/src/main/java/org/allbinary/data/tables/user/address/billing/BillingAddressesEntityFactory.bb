; jpackage org.allbinary.data.tables.user.address.billing
; jclass BillingAddressesEntityFactory extends Object
; jfield BillingAddressesEntityFactory logUtil
Global BillingAddressesEntityFactory__sinit% = 0
Global BillingAddressesEntityFactory__sv_instance% = 0
Function BillingAddressesEntityFactory__sget_instance%()
    BillingAddressesEntityFactory__clinit()
    Return BillingAddressesEntityFactory__sv_instance
    Return 0
End Function
Function BillingAddressesEntityFactory__sset_instance%(v%)
    BillingAddressesEntityFactory__clinit()
    BillingAddressesEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BillingAddressesEntityFactory__clinit%()
    If (BillingAddressesEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressesEntityFactory__sinit = 1
    Object__clinit()
    BillingAddressesEntityFactory__sv_instance = BillingAddressesEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function BillingAddressesEntityFactory__initFields%(this%)
    BillingAddressesEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressesEntityFactory__s_getInstance_0%()
    BillingAddressesEntityFactory__clinit()
    Return BillingAddressesEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function BillingAddressesEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressesEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function BillingAddressesEntityFactory__new_0%()
    Local this%
    BillingAddressesEntityFactory__clinit()
    this = jnew(jcid_BillingAddressesEntityFactory, jsize_BillingAddressesEntityFactory)
    BillingAddressesEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BillingAddressesEntityFactory__m_getInstance_1__pS%(this%, p_userName%)
    Local l_userName%, jt_0%, l_e%, l_commonStrings%
    l_userName = p_userName
    Repeat
        Return BillingAddressesEntity__new_1(l_userName)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(BillingAddressesEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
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

