; jpackage org.allbinary.business.advertisement
; jclass GameAdStateBase extends Object
; jfield GameAdStateBase adConfigurationP advertisementsP okayToShowAdsP
Global GameAdStateBase__sinit% = 0
Function GameAdStateBase__clinit%()
    If (GameAdStateBase__sinit <> 0) Then
        Return 0
    EndIf
    GameAdStateBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GameAdStateBase__initFields%(this%)
    GameAdStateBase__uset_advertisementsP(this, Advertisements__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameAdStateBase__init_1%(this%, p_adConfiguration%)
    Local l_adConfiguration%
    l_adConfiguration = p_adConfiguration
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameAdStateBase__initFields(this)
    GameAdStateBase__uset_adConfigurationP(this, l_adConfiguration)
    Return 0
    Return 0
End Function
Function GameAdStateBase__new_1%(p_adConfiguration%)
    Local this%
    GameAdStateBase__clinit()
    this = jnew(jcid_GameAdStateBase, jsize_GameAdStateBase)
    GameAdStateBase__init_1(this, p_adConfiguration)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameAdStateBase__m_initViewArray_1__pA%(this%, p_viewArray%)
    Local l_viewArray%
    l_viewArray = p_viewArray
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_onStart_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isShowingAtLocation_1__pI%(this%, p_location%)
    Local l_location%
    l_location = p_location
    Return 0
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isShowingAt_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_show_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_hide_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_processAdState_2__pOO%(this%, p_gameState%, p_gameType%)
    Local l_gameState%, l_gameType%
    l_gameState = p_gameState
    l_gameType = p_gameType
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_processPageAdState_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_playingAdState_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_playingAdStateWH_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%
    l_width = p_width
    l_height = p_height
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_notPlayingAdState_0%(this%)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_setGameIsReady_1__pZ%(this%, p_gameIsReady%)
    Local l_gameIsReady%
    l_gameIsReady = p_gameIsReady
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isGameIsReady_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_getAdvertisements_0%(this%)
    Return GameAdStateBase__uget_advertisementsP(this)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_getAdConfiguration_0%(this%)
    Return GameAdStateBase__uget_adConfigurationP(this)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isOkayToShowPageAd_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_setOkayToShowAds_1__pZ%(this%, p_okayToShowAds%)
    Local l_okayToShowAds%
    l_okayToShowAds = p_okayToShowAds
    GameAdStateBase__uset_okayToShowAdsP(this, l_okayToShowAds)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isOkayToShowAds_0%(this%)
    Return GameAdStateBase__uget_okayToShowAdsP(this)
    Return 0
    Return 0
End Function
Function GameAdStateBase__m_isEnabled_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

