; jpackage org.allbinary.business.advertisement.campaign
; jclass AdvertisementCampaigns extends Object implements AdvertisementCampaignsInterface
; jfield AdvertisementCampaigns advertisementsVector
Global AdvertisementCampaigns__sinit% = 0
Function AdvertisementCampaigns__clinit%()
    If (AdvertisementCampaigns__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaigns__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__init_1%(this%, p_vector%)
    Local l_vector%
    l_vector = p_vector
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaigns__initFields(this)
    AdvertisementCampaigns__uset_advertisementsVector(this, AdvertisementCampaigns__uget_advertisementsVector(this))
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__new_1%(p_vector%)
    Local this%
    AdvertisementCampaigns__clinit()
    this = jnew(jcid_AdvertisementCampaigns, jsize_AdvertisementCampaigns)
    AdvertisementCampaigns__init_1(this, p_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementCampaigns__m_add_1__pO%(this%, p_advertisementInterface%)
    Local l_advertisementInterface%
    l_advertisementInterface = p_advertisementInterface
    jm_add_1__hO(AdvertisementCampaigns__uget_advertisementsVector(this), l_advertisementInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__m_get_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jm_get_1__hI(AdvertisementCampaigns__uget_advertisementsVector(this), l_index)
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__m_size_0%(this%)
    Return jm_size_0(AdvertisementCampaigns__uget_advertisementsVector(this))
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__m_isEnabled_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function AdvertisementCampaigns__m_search_1__pO%(this%, p_advertisementSearchInterface%)
    Local l_advertisementSearchInterface%
    l_advertisementSearchInterface = p_advertisementSearchInterface
    Return 0
    Return 0
    Return 0
End Function

