; jpackage org.allbinary.business.advertisement.campaign
; jclass AdvertisementCampaign extends Object implements AdvertisementCampaignInterface
; jfield AdvertisementCampaign hashMap
Global AdvertisementCampaign__sinit% = 0
Function AdvertisementCampaign__clinit%()
    If (AdvertisementCampaign__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaign__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaign__initFields(this)
    AdvertisementCampaign__uset_hashMap(this, l_hashMap)
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__new_1%(p_hashMap%)
    Local this%
    AdvertisementCampaign__clinit()
    this = jnew(jcid_AdvertisementCampaign, jsize_AdvertisementCampaign)
    AdvertisementCampaign__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementCampaign__m_getComponent_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__m_getName_0%(this%)
    Return jm_get_1__hS(AdvertisementCampaign__uget_hashMap(this), jgetf_NAME(AdvertisementCampaignData__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__m_setComponentName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_put_2__hSS(AdvertisementCampaign__uget_hashMap(this), DynamicObjectData__sget_NAME(), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    jm_put_2__hSS(AdvertisementCampaign__uget_hashMap(this), jgetf_NAME(AdvertisementCampaignData__s_getInstance_0()), l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaign__m_search_1__pO%(this%, p_advertisementSearchInterface%)
    Local l_advertisementSearchInterface%
    l_advertisementSearchInterface = p_advertisementSearchInterface
    Return 0
    Return 0
    Return 0
End Function

