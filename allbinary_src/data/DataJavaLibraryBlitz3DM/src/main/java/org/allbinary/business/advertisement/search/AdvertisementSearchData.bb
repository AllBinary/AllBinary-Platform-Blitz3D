; jpackage org.allbinary.business.advertisement.search
; jclass AdvertisementSearchData extends Object
; jfield AdvertisementSearchData TITLE PRICE RELEVANCY POPULARITY
Global AdvertisementSearchData__sinit% = 0
Global AdvertisementSearchData__sv_instance% = 0
Function AdvertisementSearchData__sget_instance%()
    AdvertisementSearchData__clinit()
    Return AdvertisementSearchData__sv_instance
    Return 0
End Function
Function AdvertisementSearchData__sset_instance%(v%)
    AdvertisementSearchData__clinit()
    AdvertisementSearchData__sv_instance = v
    Return v
    Return 0
End Function
Function AdvertisementSearchData__clinit%()
    If (AdvertisementSearchData__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementSearchData__sinit = 1
    Object__clinit()
    AdvertisementSearchData__sv_instance = AdvertisementSearchData__new_0()
    Return 0
    Return 0
End Function
Function AdvertisementSearchData__initFields%(this%)
    AdvertisementSearchData__uset_TITLE(this, jr_str(jls_ff303179c73e54bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementSearchData__uset_PRICE(this, jr_str(jls_35bbcc2570d90715))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementSearchData__uset_RELEVANCY(this, jr_str(jls_dc7e82f488bd127b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementSearchData__uset_POPULARITY(this, jr_str(jls_8d3258108bc5b797))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementSearchData__s_getInstance_0%()
    AdvertisementSearchData__clinit()
    Return AdvertisementSearchData__sget_instance()
    Return 0
    Return 0
End Function
Function AdvertisementSearchData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementSearchData__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementSearchData__new_0%()
    Local this%
    AdvertisementSearchData__clinit()
    this = jnew(jcid_AdvertisementSearchData, jsize_AdvertisementSearchData)
    AdvertisementSearchData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_35bbcc2570d90715 "AFFILIATE_PRICE"
; jstr jls_8d3258108bc5b797 "AFFILIATE_POPULARITY"
; jstr jls_dc7e82f488bd127b "AFFILIATE_RELEVANCY"
; jstr jls_ff303179c73e54bf "AFFILIATE_TITLE"

