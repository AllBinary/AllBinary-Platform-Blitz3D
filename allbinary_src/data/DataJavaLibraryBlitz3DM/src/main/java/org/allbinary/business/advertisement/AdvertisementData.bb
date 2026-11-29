; jpackage org.allbinary.business.advertisement
; jclass AdvertisementData extends Object
; jfield AdvertisementData NAME DESCRIPTION
Global AdvertisementData__sinit% = 0
Global AdvertisementData__sv_instance% = 0
Function AdvertisementData__sget_instance%()
    AdvertisementData__clinit()
    Return AdvertisementData__sv_instance
    Return 0
End Function
Function AdvertisementData__sset_instance%(v%)
    AdvertisementData__clinit()
    AdvertisementData__sv_instance = v
    Return v
    Return 0
End Function
Function AdvertisementData__clinit%()
    If (AdvertisementData__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementData__sinit = 1
    Object__clinit()
    AdvertisementData__sv_instance = AdvertisementData__new_0()
    Return 0
    Return 0
End Function
Function AdvertisementData__initFields%(this%)
    AdvertisementData__uset_NAME(this, jr_str(jls_9bd609ede07ebb94))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementData__uset_DESCRIPTION(this, jr_str(jls_5ffb6e8d48a9dbc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementData__s_getInstance_0%()
    AdvertisementData__clinit()
    Return AdvertisementData__sget_instance()
    Return 0
    Return 0
End Function
Function AdvertisementData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementData__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementData__new_0%()
    Local this%
    AdvertisementData__clinit()
    this = jnew(jcid_AdvertisementData, jsize_AdvertisementData)
    AdvertisementData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_5ffb6e8d48a9dbc6 "ADVERTISEMENT_DESCRIPTION"
; jstr jls_9bd609ede07ebb94 "ADVERTISEMENT_NAME"

