; jpackage org.allbinary.business.advertisement.campaign
; jclass AdvertisementCampaignData extends Object
; jfield AdvertisementCampaignData NAME DESCRIPTION CONFIG
Global AdvertisementCampaignData__sinit% = 0
Global AdvertisementCampaignData__sv_instance% = 0
Function AdvertisementCampaignData__sget_instance%()
    AdvertisementCampaignData__clinit()
    Return AdvertisementCampaignData__sv_instance
    Return 0
End Function
Function AdvertisementCampaignData__sset_instance%(v%)
    AdvertisementCampaignData__clinit()
    AdvertisementCampaignData__sv_instance = v
    Return v
    Return 0
End Function
Function AdvertisementCampaignData__clinit%()
    If (AdvertisementCampaignData__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignData__sinit = 1
    Object__clinit()
    AdvertisementCampaignData__sv_instance = AdvertisementCampaignData__new_0()
    Return 0
    Return 0
End Function
Function AdvertisementCampaignData__initFields%(this%)
    AdvertisementCampaignData__uset_NAME(this, jr_str(jls_c24b40e94af4f534))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignData__uset_DESCRIPTION(this, jr_str(jls_a2686c2c2c7257fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignData__uset_CONFIG(this, jr_str(jls_08018c9cb521f50d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementCampaignData__s_getInstance_0%()
    AdvertisementCampaignData__clinit()
    Return AdvertisementCampaignData__sget_instance()
    Return 0
    Return 0
End Function
Function AdvertisementCampaignData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignData__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignData__new_0%()
    Local this%
    AdvertisementCampaignData__clinit()
    this = jnew(jcid_AdvertisementCampaignData, jsize_AdvertisementCampaignData)
    AdvertisementCampaignData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_08018c9cb521f50d "ADVERTISEMENTCAMPAIGN_CONFIG"
; jstr jls_a2686c2c2c7257fc "ADVERTISEMENTCAMPAIGN_DESCRIPTION"
; jstr jls_c24b40e94af4f534 "ADVERTISEMENTCAMPAIGN_NAME"

