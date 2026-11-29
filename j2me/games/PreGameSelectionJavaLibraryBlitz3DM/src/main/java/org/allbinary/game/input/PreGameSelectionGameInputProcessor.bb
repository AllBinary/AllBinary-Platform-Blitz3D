; jpackage org.allbinary.game.input
; jclass PreGameSelectionGameInputProcessor extends Processor implements GameInputProcessorInterface PlayerGameInputCompositeInterface
; jfield PreGameSelectionGameInputProcessor logUtil gameCanvas preGameSelectorPaintable inputTimeHelper nextGameState playerGameInput lockedIndex abRunnable
Global PreGameSelectionGameInputProcessor__sinit% = 0
Function PreGameSelectionGameInputProcessor__clinit%()
    If (PreGameSelectionGameInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__initFields%(this%)
    PreGameSelectionGameInputProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__uset_inputTimeHelper(this, TimeDelayHelper__new_1(650))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__uset_abRunnable(this, PreGameSelectionRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__init_4%(this%, p_gameCanvas%, p_preGameSelectorPaintable%, p_nextGameState%, p_lockedIndex%)
    Local l_gameCanvas%, l_preGameSelectorPaintable%, l_nextGameState%, l_lockedIndex%
    l_gameCanvas = p_gameCanvas
    l_preGameSelectorPaintable = p_preGameSelectorPaintable
    l_nextGameState = p_nextGameState
    l_lockedIndex = p_lockedIndex
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__initFields(this)
    PreGameSelectionGameInputProcessor__uset_gameCanvas(this, l_gameCanvas)
    PreGameSelectionGameInputProcessor__uset_preGameSelectorPaintable(this, l_preGameSelectorPaintable)
    PreGameSelectionGameInputProcessor__uset_nextGameState(this, l_nextGameState)
    PreGameSelectionGameInputProcessor__uset_playerGameInput(this, GameInputProcessorComposite__new_2(jr_str(jls_62b239daa3b9cd48), this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__uset_lockedIndex(this, l_lockedIndex)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__new_4%(p_gameCanvas%, p_preGameSelectorPaintable%, p_nextGameState%, p_lockedIndex%)
    Local this%
    PreGameSelectionGameInputProcessor__clinit()
    this = jnew(jcid_PreGameSelectionGameInputProcessor, jsize_PreGameSelectionGameInputProcessor)
    PreGameSelectionGameInputProcessor__init_4(this, p_gameCanvas, p_preGameSelectorPaintable, p_nextGameState, p_lockedIndex)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_process_0%(this%)
    jm_update_0(jm_getPlayerGameInput_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_onInput_1__pO%(this%, p_list%)
    Local l_list%, l_size%, l_index%, jfirst_N85179%, l_anyType%, l_key%, jt_0%, jt_1%, jt_2%
    Local l_selectedIndex%, jt_3%
    l_list = p_list
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N85179 = 1
    Repeat
        If (Not jfirst_N85179) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N85179 = 0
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
            If (jm_isTimeTNT_0(PreGameSelectionGameInputProcessor__uget_inputTimeHelper(this)) <> 0) Then
                jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_processInputKey_1__hI(jm_getPreGameSelectionForm_0(jm_getPreGameSelectorPaintable_0(this)), l_key)
                If (jexc <> 0) Then
                    Exit
                EndIf
                Exit
            EndIf
        ElseIf (l_key = Canvas__sget_KEY_NUM0()) Then
            l_selectedIndex = jm_getSelectedIndex_0(jm_getPreGameSelectionForm_0(PreGameSelectionGameInputProcessor__uget_preGameSelectorPaintable(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_3 = (l_selectedIndex < PreGameSelectionGameInputProcessor__uget_lockedIndex(this))
            If Not jt_3 Then
                jt_3 = (jm_isLocked_0(LockedUtil__s_getInstance_0()) = 0)
            EndIf
            If jt_3 Then
                If (jm_isRunning_0(PreGameSelectionGameInputProcessor__uget_abRunnable(this)) = 0) Then
                    jm_setRunning_1__hZ(PreGameSelectionGameInputProcessor__uget_abRunnable(this), 1)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_processThread_1__hO(ThreadObjectUtil__s_getInstance_0(), PreGameSelectionGameInputProcessor__uget_abRunnable(this))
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
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_getPreGameSelectorPaintable_0%(this%)
    Return PreGameSelectionGameInputProcessor__uget_preGameSelectorPaintable(this)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_processInput_1__pO%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_initInputProcessors_0%(this%)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_getName_0%(this%)
    Return jm_toString_0(this)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_getPlayerGameInput_0%(this%)
    Return PreGameSelectionGameInputProcessor__uget_playerGameInput(this)
    Return 0
    Return 0
End Function
; jclass PreGameSelectionRunnable extends Processor
; jfield PreGameSelectionRunnable jouter inputProcessor
; jouter PreGameSelectionRunnable PreGameSelectionGameInputProcessor
Global PreGameSelectionRunnable__sinit% = 0
Function PreGameSelectionRunnable__clinit%()
    If (PreGameSelectionRunnable__sinit <> 0) Then
        Return 0
    EndIf
    PreGameSelectionRunnable__sinit = 1
    Processor__clinit()
    Return 0
    Return 0
End Function
Function PreGameSelectionRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__init_1%(this%, p_inputProcessor%)
    Local l_inputProcessor%
    l_inputProcessor = p_inputProcessor
    Processor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreGameSelectionGameInputProcessor__initFields(this)
    PreGameSelectionGameInputProcessor__uset_inputProcessor(this, l_inputProcessor)
    Return 0
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__new_1%(p_inputProcessor%)
    Local this%
    PreGameSelectionGameInputProcessor__clinit()
    this = jnew(jcid_PreGameSelectionGameInputProcessor, jsize_PreGameSelectionGameInputProcessor)
    PreGameSelectionGameInputProcessor__init_1(this, p_inputProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PreGameSelectionGameInputProcessor__m_run_0%(this%)
    Local jt_0%, l_e%, l_logUtil%, l_commonStrings%
    Repeat
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(SecondaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setGameState_1__hU(jgetf_gameCanvas(PreGameSelectionGameInputProcessor__uget_inputProcessor(this)), jgetf_nextGameState(PreGameSelectionGameInputProcessor__uget_inputProcessor(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeListener_1__hU(GameKeyEventHandler__s_getInstance_0(), jm_getPlayerGameInput_0(PreGameSelectionGameInputProcessor__uget_inputProcessor(this)))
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
; jstr jls_62b239daa3b9cd48 "Pre Game Selection"

