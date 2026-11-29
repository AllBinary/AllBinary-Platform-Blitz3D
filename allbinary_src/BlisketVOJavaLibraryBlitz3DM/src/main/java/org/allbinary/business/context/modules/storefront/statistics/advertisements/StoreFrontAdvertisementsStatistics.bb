; jpackage org.allbinary.business.context.modules.storefront.statistics.advertisements
; jclass StoreFrontAdvertisementsStatistics extends Object implements StoreFrontAdvertisementsStatisticsInterface
Global StoreFrontAdvertisementsStatistics__sinit% = 0
Function StoreFrontAdvertisementsStatistics__clinit%()
    If (StoreFrontAdvertisementsStatistics__sinit <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatistics__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__initFields%(this%)
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__init_1%(this%, p_storeFrontInterface%)
    Local l_storeFrontInterface%
    l_storeFrontInterface = p_storeFrontInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StoreFrontAdvertisementsStatistics__initFields(this)
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__new_1%(p_storeFrontInterface%)
    Local this%
    StoreFrontAdvertisementsStatistics__clinit()
    this = jnew(jcid_StoreFrontAdvertisementsStatistics, jsize_StoreFrontAdvertisementsStatistics)
    StoreFrontAdvertisementsStatistics__init_1(this, p_storeFrontInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__m_toHashMap_0%(this%)
    Local l_hashMap%
    l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashMap
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__m_toVector_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function StoreFrontAdvertisementsStatistics__m_getKey_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

