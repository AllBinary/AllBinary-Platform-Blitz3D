; jpackage org.allbinary.business.user.address
; jclass ShippingAddressData extends Object
Global ShippingAddressData__sinit% = 0
Global ShippingAddressData__sv_SETTOBILLINGADDRESS% = 0
Function ShippingAddressData__sget_SETTOBILLINGADDRESS%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_SETTOBILLINGADDRESS
    Return 0
End Function
Function ShippingAddressData__sset_SETTOBILLINGADDRESS%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_SETTOBILLINGADDRESS = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_SELECT% = 0
Function ShippingAddressData__sget_SELECT%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_SELECT
    Return 0
End Function
Function ShippingAddressData__sset_SELECT%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_SELECT = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_SELECTNAME% = 0
Function ShippingAddressData__sget_SELECTNAME%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_SELECTNAME
    Return 0
End Function
Function ShippingAddressData__sset_SELECTNAME%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_SELECTNAME = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_MULTIPLE% = 0
Function ShippingAddressData__sget_MULTIPLE%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_MULTIPLE
    Return 0
End Function
Function ShippingAddressData__sset_MULTIPLE%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_MULTIPLE = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_SHIPPINGADDRESSES% = 0
Function ShippingAddressData__sget_SHIPPINGADDRESSES%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_SHIPPINGADDRESSES
    Return 0
End Function
Function ShippingAddressData__sset_SHIPPINGADDRESSES%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_SHIPPINGADDRESSES = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_SHIPPINGADDRESS% = 0
Function ShippingAddressData__sget_SHIPPINGADDRESS%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_SHIPPINGADDRESS
    Return 0
End Function
Function ShippingAddressData__sset_SHIPPINGADDRESS%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_SHIPPINGADDRESS = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_ID% = 0
Function ShippingAddressData__sget_ID%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_ID
    Return 0
End Function
Function ShippingAddressData__sset_ID%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_ID = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_ADDRESS% = 0
Function ShippingAddressData__sget_ADDRESS%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_ADDRESS
    Return 0
End Function
Function ShippingAddressData__sset_ADDRESS%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_ADDRESS = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_NAME% = 0
Function ShippingAddressData__sget_NAME%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_NAME
    Return 0
End Function
Function ShippingAddressData__sset_NAME%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_NAME = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_STREET% = 0
Function ShippingAddressData__sget_STREET%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_STREET
    Return 0
End Function
Function ShippingAddressData__sset_STREET%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_STREET = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_CITY% = 0
Function ShippingAddressData__sget_CITY%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_CITY
    Return 0
End Function
Function ShippingAddressData__sset_CITY%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_CITY = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_STATE% = 0
Function ShippingAddressData__sget_STATE%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_STATE
    Return 0
End Function
Function ShippingAddressData__sset_STATE%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_STATE = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_CODE% = 0
Function ShippingAddressData__sget_CODE%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_CODE
    Return 0
End Function
Function ShippingAddressData__sset_CODE%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_CODE = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_COUNTRY% = 0
Function ShippingAddressData__sget_COUNTRY%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_COUNTRY
    Return 0
End Function
Function ShippingAddressData__sset_COUNTRY%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_COUNTRY = v
    Return v
    Return 0
End Function
Global ShippingAddressData__sv_TAX% = 0
Function ShippingAddressData__sget_TAX%()
    ShippingAddressData__clinit()
    Return ShippingAddressData__sv_TAX
    Return 0
End Function
Function ShippingAddressData__sset_TAX%(v%)
    ShippingAddressData__clinit()
    ShippingAddressData__sv_TAX = v
    Return v
    Return 0
End Function
Function ShippingAddressData__clinit%()
    If (ShippingAddressData__sinit <> 0) Then
        Return 0
    EndIf
    ShippingAddressData__sinit = 1
    Object__clinit()
    ShippingAddressData__sv_SETTOBILLINGADDRESS = jr_str(jls_4b47ed1d5f52db01)
    ShippingAddressData__sv_SELECT = jr_str(jls_ab98d56799556f85)
    ShippingAddressData__sv_SELECTNAME = jr_str(jls_123b269543c5af71)
    ShippingAddressData__sv_MULTIPLE = jr_str(jls_c952bfece9a843ce)
    ShippingAddressData__sv_SHIPPINGADDRESSES = jr_str(jls_c952bfece9a843ce)
    ShippingAddressData__sv_SHIPPINGADDRESS = jr_str(jls_04d037b7280c7847)
    ShippingAddressData__sv_ID = jr_str(jls_42a30411537a16b8)
    ShippingAddressData__sv_ADDRESS = jr_str(jls_62997847255c42e6)
    ShippingAddressData__sv_NAME = jr_str(jls_5258b24557324de4)
    ShippingAddressData__sv_STREET = jr_str(jls_555b8756a5f2b398)
    ShippingAddressData__sv_CITY = jr_str(jls_5f24c788203bc923)
    ShippingAddressData__sv_STATE = jr_str(jls_fac63d93def5a59f)
    ShippingAddressData__sv_CODE = jr_str(jls_528889ea4c394a5d)
    ShippingAddressData__sv_COUNTRY = jr_str(jls_a46eabdbbee90f8e)
    ShippingAddressData__sv_TAX = jr_str(jls_cf36fa512cf029e4)
    Return 0
    Return 0
End Function
Function ShippingAddressData__initFields%(this%)
    Return 0
    Return 0
End Function
Function ShippingAddressData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ShippingAddressData__initFields(this)
    Return 0
    Return 0
End Function
Function ShippingAddressData__new_0%()
    Local this%
    ShippingAddressData__clinit()
    this = jnew(jcid_ShippingAddressData, jsize_ShippingAddressData)
    ShippingAddressData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_04d037b7280c7847 "SHIPPINGADDRESS"
; jstr jls_123b269543c5af71 "SELECTSHIPPINGADDRESS"
; jstr jls_42a30411537a16b8 "SHIPPINGADDRESS_ID"
; jstr jls_4b47ed1d5f52db01 "Set To Billing Address"
; jstr jls_5258b24557324de4 "SHIPPINGADDRESS_NAME"
; jstr jls_528889ea4c394a5d "SHIPPINGADDRESS_CODE"
; jstr jls_555b8756a5f2b398 "SHIPPINGADDRESS_STREET"
; jstr jls_5f24c788203bc923 "SHIPPINGADDRESS_CITY"
; jstr jls_62997847255c42e6 "SHIPPINGADDRESS_ADDRESS"
; jstr jls_a46eabdbbee90f8e "SHIPPINGADDRESS_COUNTRY"
; jstr jls_ab98d56799556f85 "Select Shipping Address"
; jstr jls_c952bfece9a843ce "SHIPPINGADDRESSES"
; jstr jls_cf36fa512cf029e4 "SHIPPINGADDRESS_TAX"
; jstr jls_fac63d93def5a59f "SHIPPINGADDRESS_STATE"

