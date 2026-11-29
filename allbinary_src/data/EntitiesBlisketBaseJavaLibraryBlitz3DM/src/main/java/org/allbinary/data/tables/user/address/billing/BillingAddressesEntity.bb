; jpackage org.allbinary.data.tables.user.address.billing
; jclass BillingAddressesEntity extends StreetAddressesEntity
; jfield BillingAddressesEntity TABLENAME
Global BillingAddressesEntity__sinit% = 0
Function BillingAddressesEntity__clinit%()
    If (BillingAddressesEntity__sinit <> 0) Then
        Return 0
    EndIf
    BillingAddressesEntity__sinit = 1
    StreetAddressesEntity__clinit()
    Return 0
    Return 0
End Function
Function BillingAddressesEntity__initFields%(this%)
    BillingAddressesEntity__uset_TABLENAME(this, jr_str(jls_8efdd10756595e9a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressesEntity__init_1%(this%, p_userName%)
    Local l_userName%
    l_userName = p_userName
    StreetAddressesEntity__init_1(this, l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BillingAddressesEntity__initFields(this)
    BillingAddressesEntity__u_setTableName_1__hS(this, BillingAddressesEntity__uget_TABLENAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BillingAddressesEntity__new_1%(p_userName%)
    Local this%
    BillingAddressesEntity__clinit()
    this = jnew(jcid_BillingAddressesEntity, jsize_BillingAddressesEntity)
    BillingAddressesEntity__init_1(this, p_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_8efdd10756595e9a "billing"

