; jpackage org.allbinary.business.user.commerce.shipping
; jclass ShippingMethods extends Object implements ShippingMethodsInterface
; jfield ShippingMethods logUtil commonStrings shippingVector defaultShippingMethodInterface
Global ShippingMethods__sinit% = 0
Function ShippingMethods__clinit%()
    If (ShippingMethods__sinit <> 0) Then
        Return 0
    EndIf
    ShippingMethods__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ShippingMethods__initFields%(this%)
    ShippingMethods__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethods__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethods__init_2%(this%, p_abeClientInformation%, p_storeFrontInterface%)
    Local l_abeClientInformation%, l_storeFrontInterface%
    l_abeClientInformation = p_abeClientInformation
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethods__initFields(this)
    ShippingMethods__uset_defaultShippingMethodInterface(this, jm_getDefaultInstance_0(ShippingMethodsFactory__new_2(l_abeClientInformation, l_storeFrontInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingMethods__uset_shippingVector(this, jm_getInstance_0(ShippingMethodsFactory__new_2(l_abeClientInformation, l_storeFrontInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethods__new_2%(p_abeClientInformation%, p_storeFrontInterface%)
    Local this%
    ShippingMethods__clinit()
    this = jnew(jcid_ShippingMethods, jsize_ShippingMethods)
    ShippingMethods__init_2(this, p_abeClientInformation, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ShippingMethods__m_get_0%(this%)
    Return ShippingMethods__uget_shippingVector(this)
    Return 0
    Return 0
End Function
Function ShippingMethods__m_getShippingInterface_1__pS%(this%, p_name%)
    Local l_name%, l_shipping%, l_size%, l_index%, jfirst_N70384%, l_error%
    l_name = p_name
    l_shipping = 0
    l_size = jm_size_0(ShippingMethods__uget_shippingVector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70384 = 1
    Repeat
        If (Not jfirst_N70384) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70384 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_shipping = jm_get_1__hI(ShippingMethods__uget_shippingVector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_name, jm_getName_0(l_shipping)) = 0) Then
            Return l_shipping
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_error = jr_concat(jr_str(jls_f1f6f24f0495aef5), l_name)
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SHIPPINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(ShippingMethods__uget_logUtil(this), jgetf_EXCEPTION(ShippingMethods__uget_commonStrings(this)), this, jr_str(jls_599781131a382f6d))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jthrow(Exception__new_1(l_error))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingMethods__m_getDefault_0%(this%)
    Return ShippingMethods__uget_defaultShippingMethodInterface(this)
    Return 0
    Return 0
End Function
; jstr jls_599781131a382f6d "getShippingInterface(String name)"
; jstr jls_f1f6f24f0495aef5 "Error Finding Shipping: "

