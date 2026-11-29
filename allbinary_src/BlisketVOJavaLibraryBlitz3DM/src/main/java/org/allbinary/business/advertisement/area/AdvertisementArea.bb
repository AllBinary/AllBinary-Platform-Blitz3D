; jpackage org.allbinary.business.advertisement.area
; jclass AdvertisementArea extends Object implements AdvertisementAreaInterface
; jfield AdvertisementArea name storeName description advertisementAreaConstraintsInterface campaign
Global AdvertisementArea__sinit% = 0
Function AdvertisementArea__clinit%()
    If (AdvertisementArea__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementArea__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementArea__init_1%(this%, p_hashMap%)
    Local l_hashMap%, l_constraintsDomString%, l_document%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__initFields(this)
    AdvertisementArea__uset_name(this, jm_get_1__hS(l_hashMap, jgetf_NAME(AdvertisementAreaData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__uset_storeName(this, jm_get_1__hS(l_hashMap, jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__uset_description(this, jm_get_1__hS(l_hashMap, jgetf_DESCRIPTION(AdvertisementAreaData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_constraintsDomString = jm_get_1__hS(l_hashMap, jgetf_CONSTRAINTS(AdvertisementAreaData__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_document = DomDocumentHelper__s_create_1__hS(l_constraintsDomString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__uset_advertisementAreaConstraintsInterface(this, AdvertisementAreaConstraints__new_1(l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementArea__uset_campaign(this, jm_get_1__hS(l_hashMap, jgetf_NAME(AdvertisementCampaignData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementArea__new_1%(p_hashMap%)
    Local this%
    AdvertisementArea__clinit()
    this = jnew(jcid_AdvertisementArea, jsize_AdvertisementArea)
    AdvertisementArea__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementArea__m_getName_0%(this%)
    Return AdvertisementArea__uget_name(this)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_getStoreName_0%(this%)
    Return AdvertisementArea__uget_storeName(this)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_getDescription_0%(this%)
    Return AdvertisementArea__uget_description(this)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_getConstraints_0%(this%)
    Return AdvertisementArea__uget_advertisementAreaConstraintsInterface(this)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_getCampaign_0%(this%)
    Return AdvertisementArea__uget_campaign(this)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_setName_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    AdvertisementArea__uset_name(this, l_name)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_setStoreName_1__pS%(this%, p_storeName%)
    Local l_storeName%
    l_storeName = p_storeName
    AdvertisementArea__uset_storeName(this, l_storeName)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_setDescription_1__pS%(this%, p_description%)
    Local l_description%
    l_description = p_description
    AdvertisementArea__uset_description(this, l_description)
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_setConstraints_1__pO%(this%, p_advertisementConstraintsInterface%)
    Local l_advertisementConstraintsInterface%
    l_advertisementConstraintsInterface = p_advertisementConstraintsInterface
    AdvertisementArea__uset_advertisementAreaConstraintsInterface(this, AdvertisementArea__uget_advertisementAreaConstraintsInterface(this))
    Return 0
    Return 0
End Function
Function AdvertisementArea__m_setCampaign_1__pS%(this%, p_campaign%)
    Local l_campaign%
    l_campaign = p_campaign
    AdvertisementArea__uset_campaign(this, l_campaign)
    Return 0
    Return 0
End Function

