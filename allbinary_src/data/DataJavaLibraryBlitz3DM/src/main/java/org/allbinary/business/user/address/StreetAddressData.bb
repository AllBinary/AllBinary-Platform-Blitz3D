; jpackage org.allbinary.business.user.address
; jclass StreetAddressData extends Object
Global StreetAddressData__sinit% = 0
Global StreetAddressData__sv_MAX% = 0
Function StreetAddressData__sget_MAX%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_MAX
    Return 0
End Function
Function StreetAddressData__sset_MAX%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_MAX = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_MIN% = 0
Function StreetAddressData__sget_MIN%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_MIN
    Return 0
End Function
Function StreetAddressData__sset_MIN%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_MIN = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_FORM% = 0
Function StreetAddressData__sget_FORM%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_FORM
    Return 0
End Function
Function StreetAddressData__sset_FORM%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_FORM = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_STATES% = 0
Function StreetAddressData__sget_STATES%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_STATES
    Return 0
End Function
Function StreetAddressData__sset_STATES%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_STATES = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_NUMBEROFADDRESSES% = 0
Function StreetAddressData__sget_NUMBEROFADDRESSES%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_NUMBEROFADDRESSES
    Return 0
End Function
Function StreetAddressData__sset_NUMBEROFADDRESSES%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_NUMBEROFADDRESSES = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_ID% = 0
Function StreetAddressData__sget_ID%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_ID
    Return 0
End Function
Function StreetAddressData__sset_ID%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_ID = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_DEFAULT% = 0
Function StreetAddressData__sget_DEFAULT%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_DEFAULT
    Return 0
End Function
Function StreetAddressData__sset_DEFAULT%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_DEFAULT = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_ADDRESS% = 0
Function StreetAddressData__sget_ADDRESS%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_ADDRESS
    Return 0
End Function
Function StreetAddressData__sset_ADDRESS%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_ADDRESS = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_NAME% = 0
Function StreetAddressData__sget_NAME%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_NAME
    Return 0
End Function
Function StreetAddressData__sset_NAME%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_NAME = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_STREET% = 0
Function StreetAddressData__sget_STREET%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_STREET
    Return 0
End Function
Function StreetAddressData__sset_STREET%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_STREET = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_CITY% = 0
Function StreetAddressData__sget_CITY%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_CITY
    Return 0
End Function
Function StreetAddressData__sset_CITY%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_CITY = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_STATE% = 0
Function StreetAddressData__sget_STATE%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_STATE
    Return 0
End Function
Function StreetAddressData__sset_STATE%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_STATE = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_CODE% = 0
Function StreetAddressData__sget_CODE%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_CODE
    Return 0
End Function
Function StreetAddressData__sset_CODE%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_CODE = v
    Return v
    Return 0
End Function
Global StreetAddressData__sv_COUNTRY% = 0
Function StreetAddressData__sget_COUNTRY%()
    StreetAddressData__clinit()
    Return StreetAddressData__sv_COUNTRY
    Return 0
End Function
Function StreetAddressData__sset_COUNTRY%(v%)
    StreetAddressData__clinit()
    StreetAddressData__sv_COUNTRY = v
    Return v
    Return 0
End Function
Function StreetAddressData__clinit%()
    If (StreetAddressData__sinit <> 0) Then
        Return 0
    EndIf
    StreetAddressData__sinit = 1
    Object__clinit()
    StreetAddressData__sv_MAX = 255
    StreetAddressData__sv_MIN = 0
    StreetAddressData__sv_FORM = jr_str(jls_03c37111e264eee4)
    StreetAddressData__sv_STATES = jr_str(jls_0e998de7ed09453a)
    StreetAddressData__sv_NUMBEROFADDRESSES = jr_str(jls_103186ddbeb7b16e)
    StreetAddressData__sv_ID = jr_str(jls_3f171e4f2c2e018b)
    StreetAddressData__sv_DEFAULT = jr_str(jls_a02642a119db9609)
    StreetAddressData__sv_ADDRESS = jr_str(jls_d254205710b8287d)
    StreetAddressData__sv_NAME = jr_str(jls_f742e8a4d859317f)
    StreetAddressData__sv_STREET = jr_str(jls_4a601e16f10766d6)
    StreetAddressData__sv_CITY = jr_str(jls_00f1148fc5b936b0)
    StreetAddressData__sv_STATE = jr_str(jls_50efdcb2f4030436)
    StreetAddressData__sv_CODE = jr_str(jls_063b24e610724da3)
    StreetAddressData__sv_COUNTRY = jr_str(jls_0bd5d92ec022608c)
    Return 0
    Return 0
End Function
Function StreetAddressData__initFields%(this%)
    Return 0
    Return 0
End Function
Function StreetAddressData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StreetAddressData__initFields(this)
    Return 0
    Return 0
End Function
Function StreetAddressData__new_0%()
    Local this%
    StreetAddressData__clinit()
    this = jnew(jcid_StreetAddressData, jsize_StreetAddressData)
    StreetAddressData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_00f1148fc5b936b0 "STREETADDRESS_CITY"
; jstr jls_03c37111e264eee4 "FORM"
; jstr jls_063b24e610724da3 "STREETADDRESS_CODE"
; jstr jls_0bd5d92ec022608c "STREETADDRESS_COUNTRY"
; jstr jls_0e998de7ed09453a "STATES"
; jstr jls_103186ddbeb7b16e "STREETADDRESS_NUMBEROFADDRESSES"
; jstr jls_3f171e4f2c2e018b "STREETADDRESS_ID"
; jstr jls_4a601e16f10766d6 "STREETADDRESS_STREET"
; jstr jls_50efdcb2f4030436 "STREETADDRESS_STATE"
; jstr jls_a02642a119db9609 "STREETADDRESS_DEFAULT_ADDRESS"
; jstr jls_d254205710b8287d "STREETADDRESS_ADDRESS"
; jstr jls_f742e8a4d859317f "STREETADDRESS_NAME"

