; jpackage org.allbinary.game.combat.canvas
; jclass CombatGameCanvas extends AllBinaryGameCanvas
Global CombatGameCanvas__sinit% = 0
Global CombatGameCanvas__sv_basicLayerProcessor% = 0
Function CombatGameCanvas__sget_basicLayerProcessor%()
    CombatGameCanvas__clinit()
    Return CombatGameCanvas__sv_basicLayerProcessor
    Return 0
End Function
Function CombatGameCanvas__sset_basicLayerProcessor%(v%)
    CombatGameCanvas__clinit()
    CombatGameCanvas__sv_basicLayerProcessor = v
    Return v
    Return 0
End Function
Function CombatGameCanvas__clinit%()
    If (CombatGameCanvas__sinit <> 0) Then
        Return 0
    EndIf
    CombatGameCanvas__sinit = 1
    AllBinaryGameCanvas__clinit()
    CombatGameCanvas__sv_basicLayerProcessor = jr_newArray(0)
    Return 0
    Return 0
End Function
Function CombatGameCanvas__initFields%(this%)
    Return 0
    Return 0
End Function
Function CombatGameCanvas__init_5%(this%, p_cmdListener%, p_gameLayerManager%, p_highScoresFactoryInterface%, p_gameInitializationInterfaceFactoryInterface%, p_buffered%)
    Local l_cmdListener%, l_gameLayerManager%, l_highScoresFactoryInterface%, l_gameInitializationInterfaceFactoryInterface%
    Local l_buffered%
    l_cmdListener = p_cmdListener
    l_gameLayerManager = p_gameLayerManager
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_gameInitializationInterfaceFactoryInterface = p_gameInitializationInterfaceFactoryInterface
    l_buffered = p_buffered
    AllBinaryGameCanvas__init_5(this, l_cmdListener, l_gameLayerManager, l_highScoresFactoryInterface, l_gameInitializationInterfaceFactoryInterface, l_buffered)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CombatGameCanvas__initFields(this)
    Return 0
    Return 0
End Function
Function CombatGameCanvas__new_5%(p_cmdListener%, p_gameLayerManager%, p_highScoresFactoryInterface%, p_gameInitializationInterfaceFactoryInterface%, p_buffered%)
    Local this%
    CombatGameCanvas__clinit()
    this = jnew(jcid_CombatGameCanvas, jsize_CombatGameCanvas)
    CombatGameCanvas__init_5(this, p_cmdListener, p_gameLayerManager, p_highScoresFactoryInterface, p_gameInitializationInterfaceFactoryInterface, p_buffered)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CombatGameCanvas__m_CombatGameCanvas_init_0%(this%)
    jm_init_1__hO(DestroyEventCircularStaticPool__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(ProgressCanvasFactory__s_getInstance_0(), 50, jr_str(jls_040a517bc3ec9e95))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CombatGameCanvas__m_initApp_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    jm_CombatGameCanvas_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__m_initApp_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CombatGameCanvas__m_initConfigurablePortion_1__pI%(this%, p_portion%)
    Local l_portion%, l_features%, l_gameFeatureFactory%, jt_0%
    l_portion = p_portion
    DestroyedLayerProcessor__s_init_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(ProgressCanvasFactory__s_getInstance_0(), l_portion, jr_str(jls_32f8607406293334))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeatureFactory = GameFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isFeature_1__hU(l_features, jgetf_DROPPED_ITEMS(l_gameFeatureFactory)) <> 0)
    If jt_0 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_DROPPED_ITEMS_FROM_DEATH(l_gameFeatureFactory)) <> 0)
    EndIf
    If jt_0 Then
        CombatGameCanvas__sset_basicLayerProcessor(jr_newArray(2))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(CombatGameCanvas__sget_basicLayerProcessor(), 0, DestroyedLayerProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(CombatGameCanvas__sget_basicLayerProcessor(), 1, DropLayerProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        CombatGameCanvas__sset_basicLayerProcessor(jr_newArray(1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jr_aset(CombatGameCanvas__sget_basicLayerProcessor(), 0, DestroyedLayerProcessor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CombatGameCanvas__m_processPlayingGame_0%(this%)
    Local l_index%, jfirst_N84503%
    AllBinaryGameCanvas__m_processPlayingGame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(CombatGameCanvas__sget_basicLayerProcessor())
    jfirst_N84503 = 1
    Repeat
        jfirst_N84503 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_process_1__hU(jr_aget(CombatGameCanvas__sget_basicLayerProcessor(), l_index), CombatGameCanvas__uget_gameLayerManager(this))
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
Function CombatGameCanvas__m_cleanupGame_0%(this%)
    Local l_index%, jfirst_N84698%
    AllBinaryGameCanvas__m_cleanupGame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = jr_alen(CombatGameCanvas__sget_basicLayerProcessor())
    jfirst_N84698 = 1
    Repeat
        jfirst_N84698 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_clear_0(jm_getList_0(jr_aget(CombatGameCanvas__sget_basicLayerProcessor(), l_index)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GroupLayerManagerListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(GroupLayerManagerListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(DestroyedEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_cleanupManager_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CombatGameCanvas__m_cleanupManager_0%(this%)
    jm_cleanup_0(CombatGameCanvas__uget_gameLayerManager(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_040a517bc3ec9e95 "Destroy Events"
; jstr jls_32f8607406293334 "Basic Processors"

