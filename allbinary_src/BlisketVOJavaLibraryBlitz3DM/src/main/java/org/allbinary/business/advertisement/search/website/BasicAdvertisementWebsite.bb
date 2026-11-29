; jpackage org.allbinary.business.advertisement.search.website
; jclass BasicAdvertisementWebsite extends Object implements AdvertisementWebsiteInterface
; jfield BasicAdvertisementWebsite websiteId
Global BasicAdvertisementWebsite__sinit% = 0
Function BasicAdvertisementWebsite__clinit%()
    If (BasicAdvertisementWebsite__sinit <> 0) Then
        Return 0
    EndIf
    BasicAdvertisementWebsite__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicAdvertisementWebsite__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicAdvertisementWebsite__init_1%(this%, p_websiteId%)
    Local l_websiteId%
    l_websiteId = p_websiteId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAdvertisementWebsite__initFields(this)
    BasicAdvertisementWebsite__uset_websiteId(this, l_websiteId)
    Return 0
    Return 0
End Function
Function BasicAdvertisementWebsite__new_1%(p_websiteId%)
    Local this%
    BasicAdvertisementWebsite__clinit()
    this = jnew(jcid_BasicAdvertisementWebsite, jsize_BasicAdvertisementWebsite)
    BasicAdvertisementWebsite__init_1(this, p_websiteId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicAdvertisementWebsite__m_toString_0%(this%)
    Return BasicAdvertisementWebsite__uget_websiteId(this)
    Return 0
    Return 0
End Function

