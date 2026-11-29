; jpackage org.allbinary.data.tables.user.address.shipping
; jclass ShippingAddressesEntity extends StreetAddressesEntity
; jfield ShippingAddressesEntity TABLENAME
Global ShippingAddressesEntity__sinit% = 0
Function ShippingAddressesEntity__clinit%()
    If (ShippingAddressesEntity__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressesEntity__sinit = 1
    StreetAddressesEntity__clinit()
    Return 0
    Return 0
End Function
Function ShippingAddressesEntity__initFields%(this%)
    ShippingAddressesEntity__uset_TABLENAME(this, jr_str(jls_31211b6813083b13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesEntity__init_1%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    StreetAddressesEntity__init_1(this, l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressesEntity__initFields(this)
    ShippingAddressesEntity__u_setTableName_1__hS(this, ShippingAddressesEntity__uget_TABLENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ShippingAddressesEntity__new_1%(p_userName%)
    Local this%
    ShippingAddressesEntity__clinit()
    this = jnew(jcid_ShippingAddressesEntity, jsize_ShippingAddressesEntity)
    ShippingAddressesEntity__init_1(this, p_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_31211b6813083b13 "shipping"

