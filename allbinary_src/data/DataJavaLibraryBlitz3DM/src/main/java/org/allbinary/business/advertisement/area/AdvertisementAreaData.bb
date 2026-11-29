; jpackage org.allbinary.business.advertisement.area
; jclass AdvertisementAreaData extends Object
; jfield AdvertisementAreaData NAME DESCRIPTION CONSTRAINTS
Global AdvertisementAreaData__sinit% = 0
Global AdvertisementAreaData__sv_instance% = 0
Function AdvertisementAreaData__sget_instance%()
    AdvertisementAreaData__clinit()
    Return AdvertisementAreaData__sv_instance
    Return 0
End Function
Function AdvertisementAreaData__sset_instance%(v%)
    AdvertisementAreaData__clinit()
    AdvertisementAreaData__sv_instance = v
    Return v
    Return 0
End Function
Function AdvertisementAreaData__clinit%()
    If (AdvertisementAreaData__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaData__sinit = 1
    Object__clinit()
    AdvertisementAreaData__sv_instance = AdvertisementAreaData__new_0()
    Return 0
    Return 0
End Function
Function AdvertisementAreaData__initFields%(this%)
    AdvertisementAreaData__uset_NAME(this, jr_str(jls_9bd609ede07ebb94))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaData__uset_DESCRIPTION(this, jr_str(jls_5ffb6e8d48a9dbc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaData__uset_CONSTRAINTS(this, jr_str(jls_ad7c1ae17b93dda6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementAreaData__s_getInstance_0%()
    AdvertisementAreaData__clinit()
    Return AdvertisementAreaData__sget_instance()
    Return 0
    Return 0
End Function
Function AdvertisementAreaData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaData__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementAreaData__new_0%()
    Local this%
    AdvertisementAreaData__clinit()
    this = jnew(jcid_AdvertisementAreaData, jsize_AdvertisementAreaData)
    AdvertisementAreaData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_5ffb6e8d48a9dbc6 "ADVERTISEMENT_DESCRIPTION"
; jstr jls_9bd609ede07ebb94 "ADVERTISEMENT_NAME"
; jstr jls_ad7c1ae17b93dda6 "ADVERTISEMENT_CONSTRAINTS"

