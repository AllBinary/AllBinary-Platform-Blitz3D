; jpackage org.allbinary.game.input.form
; jclass TechRTSFormInput extends RTSFormInput
; jfield TechRTSFormInput EVENT noMoneyGameNotificationEvent
Global TechRTSFormInput__sinit% = 0
Function TechRTSFormInput__clinit%()
    If (TechRTSFormInput__sinit <> 0) Then
        Return 0
    EndIf
    TechRTSFormInput__sinit = 1
    RTSFormInput__clinit()
    Return 0
    Return 0
End Function
Function TechRTSFormInput__initFields%(this%)
    TechRTSFormInput__uset_EVENT(this, AllBinaryEventObject__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechRTSFormInput__init_1%(this%, p_groupInterface%)
    Local l_groupInterface%, l_basicColorFactory%
    l_groupInterface = p_groupInterface
    RTSFormInput__init_1(this, l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechRTSFormInput__initFields(this)
    l_basicColorFactory = BasicColorFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    TechRTSFormInput__uset_noMoneyGameNotificationEvent(this, GameNotificationEvent__new_5(this, jgetf_NO_MONEY(RTSGameStrings__s_getInstance_0()), jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2), jgetf_WHITE(l_basicColorFactory), jgetf_FALSE(BooleanFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechRTSFormInput__new_1%(p_groupInterface%)
    Local this%
    TechRTSFormInput__clinit()
    this = jnew(jcid_TechRTSFormInput, jsize_TechRTSFormInput)
    TechRTSFormInput__init_1(this, p_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TechRTSFormInput__m_setAllBinaryGameLayerManager_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    RTSFormInput__m_setAllBinaryGameLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_allBinaryGameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = l_allBinaryGameLayerManager
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(TechRTSFormInput__uget_noMoneyGameNotificationEvent(this), jm_getForegroundBasicColor_0(l_geographicMapInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TechRTSFormInput__m_processGameSpecific_5__pOOOOI%(this%, p_associatedRtsLayer%, p_rtsPlayerLayerInterface%, p_layerManager%, p_item%, p_itemIndex%)
    Local l_associatedRtsLayer%, l_rtsPlayerLayerInterface%, l_layerManager%, l_item%, l_itemIndex%
    Local l_commonStrings%, l_stringMaker%, l_technologyRTSInterfaceImageItem%, l_rtsInterface%
    Local l_cost%, l_capital%
    l_associatedRtsLayer = p_associatedRtsLayer
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    l_layerManager = p_layerManager
    l_item = p_item
    l_itemIndex = p_itemIndex
    RTSFormInput__m_process_1__hO__xAllBinaryLayerManager(this, l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_technologyRTSInterfaceImageItem = l_item
    l_rtsInterface = jm_getRtsInterface_0(l_technologyRTSInterfaceImageItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(TechRTSFormInput__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(l_stringMaker, jr_str(jls_8c7dbd0753142fa2)), jm_isUpgradeable_0(l_rtsInterface))), this, jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isUpgradeable_0(l_rtsInterface) <> 0) Then
        l_cost = jm_getUpgradeCost_0(l_rtsInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_capital = jm_getCapital_0(l_rtsPlayerLayerInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_2__hII(l_stringMaker, 0, jm_length_0(l_stringMaker))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(TechRTSFormInput__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(l_stringMaker, l_cost), jr_str(jls_a7eeaea90b4e8312)), jm_getTotalMoney_0(l_capital))), this, jgetf_PROCESS(l_commonStrings))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_cost <= jm_getTotalMoney_0(l_capital)) Then
            jm_add_1__hU(l_rtsPlayerLayerInterface, BuildingSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_removeMoney_1__hI(l_capital, l_cost)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_upgrade_0(l_rtsInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_update_0(l_technologyRTSInterfaceImageItem)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_fireEvent_1__hO(TechEventHandler__s_getInstance_0(), TechRTSFormInput__uget_EVENT(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_add_1__hU(l_rtsPlayerLayerInterface, ErrorSound__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (jm_implmentsArtificialIntelligenceCompositeInterface_0(l_rtsPlayerLayerInterface) = 0) Then
                jm_fireEvent_1__hO(GameNotificationEventHandler__s_getInstance_0(), TechRTSFormInput__uget_noMoneyGameNotificationEvent(this))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_8c7dbd0753142fa2 "isUpgradeable: "
; jstr jls_a7eeaea90b4e8312 "<="

