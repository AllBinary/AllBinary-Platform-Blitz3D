; jpackage org.allbinary.data.tables.advertisement.campaign.internal
; jclass AdvertisementCampaignInternalEntityFactory extends Object
Global AdvertisementCampaignInternalEntityFactory__sinit% = 0
Global AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME% = 0
Function AdvertisementCampaignInternalEntityFactory__sget_CLASSNAME%()
    AdvertisementCampaignInternalEntityFactory__clinit()
    Return AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__sset_CLASSNAME%(v%)
    AdvertisementCampaignInternalEntityFactory__clinit()
    AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME = v
    Return v
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__clinit%()
    If (AdvertisementCampaignInternalEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignInternalEntityFactory__sinit = 1
    Object__clinit()
    AdvertisementCampaignInternalEntityFactory__sv_CLASSNAME = jr_str(jls_ffbc3b5e443f4976)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementCampaignInternalEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__new_0%()
    Local this%
    AdvertisementCampaignInternalEntityFactory__clinit()
    this = jnew(jcid_AdvertisementCampaignInternalEntityFactory, jsize_AdvertisementCampaignInternalEntityFactory)
    AdvertisementCampaignInternalEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementCampaignInternalEntityFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    AdvertisementCampaignInternalEntityFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return AdvertisementCampaignInternalEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_53073e71cb55ae98), jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_53073e71cb55ae98 "AdvertisementCampaignEntityFactory"
; jstr jls_ffbc3b5e443f4976 "org.allbinary.data.tables.AdvertisementCampaignEntity"

