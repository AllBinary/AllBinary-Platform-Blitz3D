; jpackage org.allbinary.business.user.commerce.money.payment.gateway.modules.processor.authorizenet.aim
; jclass AuthorizeNetAimData extends Object
Global AuthorizeNetAimData__sinit% = 0
Global AuthorizeNetAimData__sv_X_DELIM_DATA% = 0
Function AuthorizeNetAimData__sget_X_DELIM_DATA%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_DELIM_DATA
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_DELIM_DATA%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_DELIM_DATA = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_DELIM_CHAR% = 0
Function AuthorizeNetAimData__sget_X_DELIM_CHAR%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_DELIM_CHAR
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_DELIM_CHAR%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_DELIM_CHAR = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_ENCAP_CHAR% = 0
Function AuthorizeNetAimData__sget_X_ENCAP_CHAR%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_ENCAP_CHAR
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_ENCAP_CHAR%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_ENCAP_CHAR = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR% = 0
Function AuthorizeNetAimData__sget_X_AUTHENTICATION_INDICATOR%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_AUTHENTICATION_INDICATOR%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE% = 0
Function AuthorizeNetAimData__sget_X_CARDHOLDER_AUTHENTICATION_VALUE%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_CARDHOLDER_AUTHENTICATION_VALUE%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM% = 0
Function AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_NUM%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_NUM%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE% = 0
Function AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_STATE%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_STATE%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE = v
    Return v
    Return 0
End Function
Global AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB% = 0
Function AuthorizeNetAimData__sget_X_DRIVERS_LICENSE_DOB%()
    AuthorizeNetAimData__clinit()
    Return AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB
    Return 0
End Function
Function AuthorizeNetAimData__sset_X_DRIVERS_LICENSE_DOB%(v%)
    AuthorizeNetAimData__clinit()
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB = v
    Return v
    Return 0
End Function
Function AuthorizeNetAimData__clinit%()
    If (AuthorizeNetAimData__sinit <> 0) Then
        Return 0
    EndIf
    AuthorizeNetAimData__sinit = 1
    Object__clinit()
    AuthorizeNetAimData__sv_X_DELIM_DATA = jr_str(jls_3fae058e9c1bfa2c)
    AuthorizeNetAimData__sv_X_DELIM_CHAR = jr_str(jls_d93b7f6ac9cbe33e)
    AuthorizeNetAimData__sv_X_ENCAP_CHAR = jr_str(jls_4be0703c32990efe)
    AuthorizeNetAimData__sv_X_AUTHENTICATION_INDICATOR = jr_str(jls_feb6a248b75acfac)
    AuthorizeNetAimData__sv_X_CARDHOLDER_AUTHENTICATION_VALUE = jr_str(jls_62c1c88c73f33a11)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_NUM = jr_str(jls_63b71b111e17df08)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_STATE = jr_str(jls_d604d507883c471a)
    AuthorizeNetAimData__sv_X_DRIVERS_LICENSE_DOB = jr_str(jls_f1017fb10b353876)
    Return 0
    Return 0
End Function
Function AuthorizeNetAimData__initFields%(this%)
    Return 0
    Return 0
End Function
Function AuthorizeNetAimData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AuthorizeNetAimData__initFields(this)
    Return 0
    Return 0
End Function
Function AuthorizeNetAimData__new_0%()
    Local this%
    AuthorizeNetAimData__clinit()
    this = jnew(jcid_AuthorizeNetAimData, jsize_AuthorizeNetAimData)
    AuthorizeNetAimData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3fae058e9c1bfa2c "x_delim_data"
; jstr jls_4be0703c32990efe "x_encap_char"
; jstr jls_62c1c88c73f33a11 "x_cardholder_authentication_value"
; jstr jls_63b71b111e17df08 "x_drivers_license_num"
; jstr jls_d604d507883c471a "x_drivers_license_state"
; jstr jls_d93b7f6ac9cbe33e "x_delim_char"
; jstr jls_f1017fb10b353876 "x_drivers_license_dob"
; jstr jls_feb6a248b75acfac "x_authentication_indicator"

