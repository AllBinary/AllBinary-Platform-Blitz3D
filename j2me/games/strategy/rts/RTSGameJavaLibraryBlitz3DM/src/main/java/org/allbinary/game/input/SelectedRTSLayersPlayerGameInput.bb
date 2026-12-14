; jpackage org.allbinary.game.input
; jclass SelectedRTSLayersPlayerGameInput extends PlayerGameInput
; jfield SelectedRTSLayersPlayerGameInput inputProcessorArray list isSingleKeyProcessing selectedRTSLayersList preSelectedRTSLayersList paintSelectedRTSLayersList rtsPlayerLayerInterface selectRTSLayerVisitorInterface upgradeGameNotificationEvent noMoneyGameNotificationEvent downgradeGameNotificationEvent
Global SelectedRTSLayersPlayerGameInput__sinit% = 0
Function SelectedRTSLayersPlayerGameInput__clinit%()
    If (SelectedRTSLayersPlayerGameInput__sinit <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__initFields%(this%)
    Local jt_0%, jt_1%
    SelectedRTSLayersPlayerGameInput__uset_inputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_PRESS(InputFeatureFactory__s_getInstance_0())) <> 0)
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_isSingleKeyProcessing(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_selectedRTSLayersList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_preSelectedRTSLayersList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__init_5%(this%, p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_list%, p_playerInputId%, p_selectRTSLayerVisitorFactoryInterface%)
    Local l_towerInfoPaintable%, l_rtsPlayerLayerInterface%, l_list%, l_playerInputId%, l_selectRTSLayerVisitorFactoryInterface%
    Local l_smallIntegerSingletonFactory%, l_basicColorFactory%
    l_towerInfoPaintable = p_towerInfoPaintable
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_list = p_list
    l_playerInputId = p_playerInputId
    l_selectRTSLayerVisitorFactoryInterface = p_selectRTSLayerVisitorFactoryInterface
    PlayerGameInput__init_3(this, l_list, BasicArrayListD__new_0(), l_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__initFields(this)
    jm_initInputProcessors_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_rtsPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    SelectedRTSLayersPlayerGameInput__uset_list(this, l_list)
    SelectedRTSLayersPlayerGameInput__uset_selectRTSLayerVisitorInterface(this, jm_create_1__hO(l_selectRTSLayerVisitorFactoryInterface, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_upgradeGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_UPGRADE(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_noMoneyGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NO_MONEY(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_downgradeGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_DOWNGRADE(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(l_smallIntegerSingletonFactory, 2), jgetf_PINK(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__new_5%(p_towerInfoPaintable%, p_rtsPlayerLayerInterface%, p_list%, p_playerInputId%, p_selectRTSLayerVisitorFactoryInterface%)
    Local this%
    SelectedRTSLayersPlayerGameInput__clinit()
    this = jnew(jcid_SelectedRTSLayersPlayerGameInput, jsize_SelectedRTSLayersPlayerGameInput)
    SelectedRTSLayersPlayerGameInput__init_5(this, p_towerInfoPaintable, p_rtsPlayerLayerInterface, p_list, p_playerInputId, p_selectRTSLayerVisitorFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(SelectedRTSLayersPlayerGameInput__uget_upgradeGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(SelectedRTSLayersPlayerGameInput__uget_noMoneyGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(SelectedRTSLayersPlayerGameInput__uget_downgradeGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_isSelected_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    If (jm_contains_1__hO__xRTSLayer(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_rtsLayer) <> 0) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_upgrade_0%(this%)
    Local l_anyChanged%, l_index%, jfirst_N90874%, l_rtsLayer%, l_capital%, l_upgradeCost%, l_rtsPlayerGameInput%
    l_anyChanged = 0
    l_index = (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)) - 1)
    jfirst_N90874 = 1
    Repeat
        If (Not jfirst_N90874) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N90874 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isUpgradeable_0(l_rtsLayer) <> 0) Then
            l_capital = jm_getCapital_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_upgradeCost = jm_getUpgradeCost_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_upgradeCost <= jm_getTotalMoney_0(l_capital)) Then
                l_anyChanged = 1
                jm_add_1__hU(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this), UpgradeSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_upgrade_0(l_rtsLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeMoney_1__hI(l_capital, l_upgradeCost)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_implmentsArtificialIntelligenceCompositeInterface_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this)) = 0) Then
                    jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), SelectedRTSLayersPlayerGameInput__uget_upgradeGameNotificationEvent(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            Else
                jm_add_1__hU(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this), ErrorSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_implmentsArtificialIntelligenceCompositeInterface_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this)) = 0) Then
                    jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), SelectedRTSLayersPlayerGameInput__uget_noMoneyGameNotificationEvent(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_anyChanged <> 0) Then
        l_rtsPlayerGameInput = (jm_getPlayerGameInput_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updatePaintable_0(l_rtsPlayerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_downgrade_0%(this%)
    Local l_anyChanged%, l_index%, jfirst_N91689%, l_rtsLayer%, l_downgradeCost%, l_capital%
    Local l_rtsPlayerGameInput%
    l_anyChanged = 0
    l_index = jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this))
    jfirst_N91689 = 1
    Repeat
        jfirst_N91689 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDowngradeable_0(l_rtsLayer) <> 0) Then
            l_anyChanged = 1
            jm_add_1__hU(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this), DowngradeSound__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_downgradeCost = jm_getDowngradeCost_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_downgrade_0(l_rtsLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_capital = jm_getCapital_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addMoney_1__hI(l_capital, l_downgradeCost)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this)) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), SelectedRTSLayersPlayerGameInput__uget_downgradeGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_anyChanged <> 0) Then
        l_rtsPlayerGameInput = (jm_getPlayerGameInput_0(SelectedRTSLayersPlayerGameInput__uget_rtsPlayerLayerInterface(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updatePaintable_0(l_rtsPlayerGameInput)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_initInputProcessors_0%(this%)
    jr_aset(SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM1(), SelectedRTSLayersPlayerUpgradeGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM3(), SelectedRTSLayersPlayerDowngradeGameInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__s_init_1__hA(SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_processInputKey_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    If (SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this) <> 0) Then
        jm_processEvent_2__hUU(jr_aget(SelectedRTSLayersPlayerGameInput__uget_inputProcessorArray(this), l_key), AllBinaryGameLayerManager__s_getNullInstance_0(), GameKeyEvent__sget_NONE())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_size%, l_key%, l_index%, jfirst_N92691%, l_gameKeyEvent%, jt_0%
    Local l_e%
    l_layerManager = p_layerManager
    Repeat
        l_size = jm_size_0(SelectedRTSLayersPlayerGameInput__uget_list(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = 0
        l_index = 0
        jfirst_N92691 = 1
        Repeat
            If (Not jfirst_N92691) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N92691 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameKeyEvent = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_list(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_key = jm_getKey_0(l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_processInputKey_1__hI(this, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        If (SelectedRTSLayersPlayerGameInput__uget_isSingleKeyProcessing(this) <> 0) Then
            jm_clear_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_update_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(SelectedRTSLayersPlayerGameInput__uget_logUtil(this), jgetf_EXCEPTION(SelectedRTSLayersPlayerGameInput__uget_commonStrings(this)), this, jgetf_PROCESS_INPUT(SelectedRTSLayersPlayerGameInput__uget_gameInputStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_getSelectedBasicArrayList_0%(this%)
    Return SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_addSelectedRTSLayer_1__pO%(this%, p_selectedLayer%)
    Local l_selectedLayer%
    l_selectedLayer = p_selectedLayer
    SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_selectedLayer = CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jm_deselectAll_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_clear_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        If (jm_contains_1__hO__xRTSLayer(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_selectedLayer) = 0) Then
            jm_add_1__hO__xRTSLayer(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_selectedLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList(this, SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this))
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_setSelectedRTSLayer_1__pO%(this%, p_selectedLayer%)
    Local l_selectedLayer%, l_stringBuffer%, l_tempList%
    l_selectedLayer = p_selectedLayer
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_a39494a99ae85330))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_selectedLayer <> 0) Then
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_selectedLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(SelectedRTSLayersPlayerGameInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_4245b608966df1ea))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_visit_1__hO__xCollidableDestroyableDamageableLayer(SelectedRTSLayersPlayerGameInput__uget_selectRTSLayerVisitorInterface(this), l_selectedLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_deselectAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)) > 0) Then
        jm_clear_0(jm_getPreSelectedRTSLayersList_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_tempList = jm_getPreSelectedRTSLayersList_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        SelectedRTSLayersPlayerGameInput__uset_preSelectedRTSLayersList(this, SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this))
        SelectedRTSLayersPlayerGameInput__uset_selectedRTSLayersList(this, l_tempList)
        jm_putF_3__hSOS(SelectedRTSLayersPlayerGameInput__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_6c2848933d5da199)), jm_toString_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)))), this, jr_str(jls_4245b608966df1ea))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_selectedLayer <> CollidableDestroyableDamageableLayer__s_getNullInstance_0()) Then
        jm_add_1__hO__xCollidableDestroyableDamageableLayer(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_selectedLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    SelectedRTSLayersPlayerGameInput__uset_paintSelectedRTSLayersList(this, SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this))
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_getLastSelectedRtsLayer_0%(this%)
    If (jm_isAnyRTSLayerSelected_0(this) <> 0) Then
        Return jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)) - 1))
    Else
        Return CollidableDestroyableDamageableLayer__s_getNullInstance_0()
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_selectAllPreselected_0%(this%)
    Local l_stringBuffer%, l_index%, jfirst_N94467%, l_rtsLayer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_bfca5363f6b499c6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(SelectedRTSLayersPlayerGameInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_9f6a50d38cf8bc48))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)) - 1)
    jfirst_N94467 = 1
    Repeat
        If (Not jfirst_N94467) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N94467 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_select_0(l_rtsLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_deselectAllPreselected_0%(this%)
    Local l_stringBuffer%, l_index%, jfirst_N94839%, l_rtsLayer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8e322dadf282c5ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(SelectedRTSLayersPlayerGameInput__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_9aa62b71c99a10f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)) - 1)
    jfirst_N94839 = 1
    Repeat
        If (Not jfirst_N94839) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N94839 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deselect_0(l_rtsLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_deselectAll_0%(this%)
    Local l_index%, jfirst_N95070%, l_rtsLayer%
    l_index = (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)) - 1)
    jfirst_N95070 = 1
    Repeat
        If (Not jfirst_N95070) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N95070 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_rtsLayer = jm_get_1__hI(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deselect_0(l_rtsLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_isAnyRTSLayerSelected_0%(this%)
    If (jm_size_0(SelectedRTSLayersPlayerGameInput__uget_selectedRTSLayersList(this)) = 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_getPaintSelectedRTSLayersList_0%(this%)
    Return SelectedRTSLayersPlayerGameInput__uget_paintSelectedRTSLayersList(this)
    Return 0
    Return 0
End Function
Function SelectedRTSLayersPlayerGameInput__m_getPreSelectedRTSLayersList_0%(this%)
    Return SelectedRTSLayersPlayerGameInput__uget_preSelectedRTSLayersList(this)
    Return 0
    Return 0
End Function
; jstr jls_4245b608966df1ea "setSelectedRTSLayer"
; jstr jls_6c2848933d5da199 "Preselected: "
; jstr jls_8e322dadf282c5ff "Deselect all Preselected: "
; jstr jls_9aa62b71c99a10f7 "deselectAllPreselected"
; jstr jls_9f6a50d38cf8bc48 "selectAllPreselected"
; jstr jls_a39494a99ae85330 "Selected Layer: "
; jstr jls_bfca5363f6b499c6 "Select all Preselected: "

