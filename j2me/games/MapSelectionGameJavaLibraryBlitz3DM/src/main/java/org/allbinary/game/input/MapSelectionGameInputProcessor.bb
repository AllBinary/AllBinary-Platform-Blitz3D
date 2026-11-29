; jpackage org.allbinary.game.input
; jclass MapSelectionGameInputProcessor extends Processor implements GameInputProcessorInterface PlayerGameInputCompositeInterface
; jfield MapSelectionGameInputProcessor logUtil gameCanvas raceTrackGeographicMapInterfaceFactoryInterface preGameSelectorPaintable inputTimeHelper playerGameInput lockedIndex abRunnable
Global MapSelectionGameInputProcessor__sinit% = 0
Function MapSelectionGameInputProcessor__clinit%()
    If (MapSelectionGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__initFields%(this%)
    MapSelectionGameInputProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__uset_inputTimeHelper(this, TimeDelayHelper__new_1(650))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__uset_abRunnable(this, MapSelectionRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__init_4%(this%, p_gameCanvas%, p_raceTrackGeographicMapInterfaceFactoryInterface%, p_mapSelectorPaintable%, p_lockedIndex%)
    Local l_gameCanvas%, l_raceTrackGeographicMapInterfaceFactoryInterface%, l_mapSelectorPaintable%
    Local l_lockedIndex%
    l_gameCanvas = p_gameCanvas
    l_raceTrackGeographicMapInterfaceFactoryInterface = p_raceTrackGeographicMapInterfaceFactoryInterface
    l_mapSelectorPaintable = p_mapSelectorPaintable
    l_lockedIndex = p_lockedIndex
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__initFields(this)
    MapSelectionGameInputProcessor__uset_gameCanvas(this, l_gameCanvas)
    MapSelectionGameInputProcessor__uset_raceTrackGeographicMapInterfaceFactoryInterface(this, l_raceTrackGeographicMapInterfaceFactoryInterface)
    MapSelectionGameInputProcessor__uset_preGameSelectorPaintable(this, l_mapSelectorPaintable)
    MapSelectionGameInputProcessor__uset_playerGameInput(this, GameInputProcessorComposite__new_2(jr_str(jls_1f11f89928187029), this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__uset_lockedIndex(this, l_lockedIndex)
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__new_4%(p_gameCanvas%, p_raceTrackGeographicMapInterfaceFactoryInterface%, p_mapSelectorPaintable%, p_lockedIndex%)
    Local this%
    MapSelectionGameInputProcessor__clinit()
    this = jnew(jcid_MapSelectionGameInputProcessor, jsize_MapSelectionGameInputProcessor)
    MapSelectionGameInputProcessor__init_4(this, p_gameCanvas, p_raceTrackGeographicMapInterfaceFactoryInterface, p_mapSelectorPaintable, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_process_0%(this%)
    jm_update_0(jm_getPlayerGameInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_onInput_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N85961%, l_anyType%, l_key%, jt_0%, jt_1%, jt_2%
    Local l_selectedIndex%, jt_3%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N85961 = 1
    Repeat
        If (Not jfirst_N85961) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N85961 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_anyType = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = GameKeyEventUtil__s_getKey_1__hO(l_anyType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (l_key = Canvas__sget_LEFT())
        If Not jt_0 Then
            jt_0 = (l_key = Canvas__sget_RIGHT())
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (l_key = Canvas__sget_UP())
        EndIf
        jt_2 = jt_1
        If Not jt_2 Then
            jt_2 = (l_key = Canvas__sget_DOWN())
        EndIf
        If jt_2 Then
            If (jm_isTimeTNT_0(MapSelectionGameInputProcessor__uget_inputTimeHelper(this)) <> 0) Then
                jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_processInputKey_1__hI(jm_getPreGameSelectionForm_0(MapSelectionGameInputProcessor__uget_preGameSelectorPaintable(this)), l_key)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
        ElseIf (l_key = Canvas__sget_KEY_NUM0()) Then
            l_selectedIndex = jm_getSelectedIndex_0(jm_getPreGameSelectionForm_0(MapSelectionGameInputProcessor__uget_preGameSelectorPaintable(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_3 = (l_selectedIndex < MapSelectionGameInputProcessor__uget_lockedIndex(this))
            If Not jt_3 Then
                jt_3 = (jm_isLocked_0(LockedUtil__s_getInstance_0()) = 0)
            EndIf
            If jt_3 Then
                If (jm_isRunning_0(MapSelectionGameInputProcessor__uget_abRunnable(this)) = 0) Then
                    jm_setRunning_1__hZ(MapSelectionGameInputProcessor__uget_abRunnable(this), 1)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_processThread_1__hO(ThreadObjectUtil__s_getInstance_0(), MapSelectionGameInputProcessor__uget_abRunnable(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                Exit
            Else
                jm_fire_0(LockedFeatureNotificationUtil__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        jm_clear_0(l_list)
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
Function MapSelectionGameInputProcessor__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_initInputProcessors_0%(this%)
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_getName_0%(this%)
    Return jm_toString_0(this)
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_getPlayerGameInput_0%(this%)
    Return MapSelectionGameInputProcessor__uget_playerGameInput(this)
    Return 0
    Return 0
End Function
; jclass MapSelectionRunnable extends Processor
; jfield MapSelectionRunnable jouter inputProcessor
; jouter MapSelectionRunnable MapSelectionGameInputProcessor
Global MapSelectionRunnable__sinit% = 0
Function MapSelectionRunnable__clinit%()
    If (MapSelectionRunnable__sinit <> 0) Then
        Return 0
    EndIf
    MapSelectionRunnable__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function MapSelectionRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__init_1%(this%, p_inputProcessor%)
    Local l_inputProcessor%
    l_inputProcessor = p_inputProcessor
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MapSelectionGameInputProcessor__initFields(this)
    MapSelectionGameInputProcessor__uset_inputProcessor(this, l_inputProcessor)
    Return 0
    Return 0
End Function
Function MapSelectionGameInputProcessor__new_1%(p_inputProcessor%)
    Local this%
    MapSelectionGameInputProcessor__clinit()
    this = jnew(jcid_MapSelectionGameInputProcessor, jsize_MapSelectionGameInputProcessor)
    MapSelectionGameInputProcessor__init_1(this, p_inputProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MapSelectionGameInputProcessor__m_run_0%(this%)
    Local l_track%, l_wave%, jt_0%, l_e%, l_logUtil%, l_commonStrings%
    Repeat
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_track = (jm_getSelectedIndex_0(jm_getPreGameSelectionForm_0(jgetf_preGameSelectorPaintable(MapSelectionGameInputProcessor__uget_inputProcessor(this)))) + 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_wave = jm_getFirstWaveWithTrack_1__hI(jgetf_raceTrackGeographicMapInterfaceFactoryInterface(MapSelectionGameInputProcessor__uget_inputProcessor(this)), l_track)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCurrentLevel_1__hI(jm_getGameInfo_0(jm_getLayerManager_0(jgetf_gameCanvas(MapSelectionGameInputProcessor__uget_inputProcessor(this)))), l_wave)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_buildGameInit_1__hZ(jgetf_gameCanvas(MapSelectionGameInputProcessor__uget_inputProcessor(this)), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeListener_1__hU(GameKeyEventHandler__s_getInstance_0(), jm_getPlayerGameInput_0(MapSelectionGameInputProcessor__uget_inputProcessor(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Exit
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
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
; jstr jls_1f11f89928187029 "Map Selection"

