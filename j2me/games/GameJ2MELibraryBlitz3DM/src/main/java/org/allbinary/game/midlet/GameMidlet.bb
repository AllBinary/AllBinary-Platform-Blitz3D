; jpackage org.allbinary.game.midlet
; jclass GameMidlet extends ProgressMidlet implements CommandListener
; jfield GameMidlet enumerationUtil basicColorFactory features midletStrings myCommandsFactory gameStrings gameAdStateFactory gameStateFactory tsUtil DISPLAYABLE COMMAND_NAME NO_COMMAND NO_DISPLAYABLE COMMAND_ACTION PAUSE_APP_BACKGROUND UN_PAUSE_APP_BACKGROUND aboutCommandProcessor webCommandProcessor gameMidletStateFactory gameStartTimeHelper fullScreenUtil debugInterface allbinaryGameCanvasRunnableInterface thread loadGameForm isFullScreen resized startedBefore
Global GameMidlet__sinit% = 0
Function GameMidlet__clinit%()
    If (GameMidlet__sinit <> 0) Then
        Return 0
    EndIf
    GameMidlet__sinit = 1
    ProgressMidlet__clinit()
    Return 0
    Return 0
End Function
Function GameMidlet__initFields%(this%)
    GameMidlet__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_features(this, Features__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_midletStrings(this, MidletStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_myCommandsFactory(this, MyCommandsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_gameStrings(this, GameStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_gameAdStateFactory(this, GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_DISPLAYABLE(this, jr_str(jls_f8269f4b7e81c04c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_COMMAND_NAME(this, jr_str(jls_b8b6d55d6ca2149f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_NO_COMMAND(this, jr_str(jls_93b17c265989dcd7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_NO_DISPLAYABLE(this, jr_str(jls_61d9da8e28f9eed5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_COMMAND_ACTION(this, jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_97c9c0a356ccea0a)), jgetf_COMMAND_ACTION(GameMidlet__uget_midletStrings(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_PAUSE_APP_BACKGROUND(this, jr_str(jls_6c12c0e71d232a0d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_UN_PAUSE_APP_BACKGROUND(this, jr_str(jls_2a88451733fa892b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_aboutCommandProcessor(this, AboutCommandProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_webCommandProcessor(this, WebCommandProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_gameMidletStateFactory(this, GameMidletStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_gameStartTimeHelper(this, TimeDelayHelper__new_1(240))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_fullScreenUtil(this, FullScreenUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_allbinaryGameCanvasRunnableInterface(this, NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_thread(this, NullThread__sget_NULL_THREAD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_startedBefore(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__init_1%(this%, p_clientInformationFactory%)
    Local l_clientInformationFactory%, l_progressCanvas%
    l_clientInformationFactory = p_clientInformationFactory
    ProgressMidlet__init_1(this, l_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__initFields(this)
    jm_initWithRange_2__hII(SmallIntegerSingletonFactory__s_getInstance_0(), 657, 6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_loadGameForm(this, CommandForm__s_getNullCommandForm_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hO(l_progressCanvas, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hU(GameFeatureEventHandler__s_getInstance_0(), ChangedGameFeatureListener__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GamePersistanceSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_debugInterface(this, DebugFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__new_1%(p_clientInformationFactory%)
    Local this%
    GameMidlet__clinit()
    this = jnew(jcid_GameMidlet, jsize_GameMidlet)
    GameMidlet__init_1(this, p_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameMidlet__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function GameMidlet__m_setDemo_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(GameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_createGame_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(GameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_mediaShutdown_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(GameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_stopAll_0%(this%)
    Return 0
    Return 0
End Function
Function GameMidlet__m_pauseApp_0%(this%)
    Local l_gameAdState%
    jm_pauseAppBackground_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(GameMidlet__uget_gameAdStateFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_stopAll_0(jm_getAdvertisements_0(l_gameAdState))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_pauseAppBackground_1__pZ%(this%, p_background%)
    Local l_background%
    l_background = p_background
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, GameMidlet__uget_PAUSE_APP_BACKGROUND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this) <> NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()) Then
        jm_pause_0(GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_1d6d1979f9846123), this, GameMidlet__uget_PAUSE_APP_BACKGROUND(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_shutdown_0(AllBinarySensorManager__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_unPauseApp_0%(this%)
    Local l_gameAdState%
    jm_unPauseAppBackground_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(GameMidlet__uget_gameAdStateFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_startAll_0(jm_getAdvertisements_0(l_gameAdState))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_unPauseAppBackground_1__pZ%(this%, p_background%)
    Local l_background%, l_gameCanvasRunnableInterface%
    l_background = p_background
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, GameMidlet__uget_UN_PAUSE_APP_BACKGROUND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(AllBinarySensorManager__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameCanvasRunnableInterface = GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)
    If (l_gameCanvasRunnableInterface <> NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()) Then
        jm_unPause_0(l_gameCanvasRunnableInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_1d6d1979f9846123), this, GameMidlet__uget_UN_PAUSE_APP_BACKGROUND(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_destroyAppInRunnable_2__pZZ%(this%, p_unconditional%, p_isProgress%)
    Local l_unconditional%, l_isProgress%, l_progressCanvas%
    l_unconditional = p_unconditional
    l_isProgress = p_isProgress
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isProgress <> 0) Then
        jm_start_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_commandAction_2__hUO(this, jgetf_SET_DISPLAYABLE(GameMidlet__uget_myCommandsFactory(this)), l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_destroyApp_1__hZ(this, l_unconditional)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isProgress <> 0) Then
        jm_end_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_destroyApp_1__pZ%(this%, p_unconditional%)
    Local l_unconditional%, l_METHOD_NAME%, l_gameAdState%, jt_0%, l_e%
    l_unconditional = p_unconditional
    l_METHOD_NAME = jr_str(jls_b18601cf11e303a0)
    Repeat
        PreLogUtil__s_put_3__hSOS(jm_toString_0(GameStatisticsFactory__s_getInstance_0()), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameAdState = jm_getCurrentInstance_0(GameMidlet__uget_gameAdStateFactory(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stopAll_0(jm_getAdvertisements_0(l_gameAdState))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDestroyed_0(this) = 0) Then
            jm_stopGameCanvasRunnableInterface_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setGameCanvasRunnableInterface_1__hU(this, NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_mediaShutdown_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_f0b0a4633d49d5d7), this, l_METHOD_NAME)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        ProgressMidlet__m_destroyApp_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jgetf_END(GameMidlet__uget_commonStrings(this)), this, l_METHOD_NAME)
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
        jm_put_4__hSOSU(GameMidlet__uget_logUtil(this), jgetf_EXCEPTION(GameMidlet__uget_commonStrings(this)), this, l_METHOD_NAME, l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_END(GameMidlet__uget_commonStrings(this)), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_startApp_0%(this%)
    Local l_gameAdState%, l_START_APP%, l_gameCanvasRunnableInterface%, jt_0%, l_e%
    Repeat
        l_gameAdState = jm_getCurrentInstance_0(GameMidlet__uget_gameAdStateFactory(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_startAll_0(jm_getAdvertisements_0(l_gameAdState))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_START_APP = jr_str(jls_718de9bca33182f6)
        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, l_START_APP)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameCanvasRunnableInterface = GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)
        If (l_gameCanvasRunnableInterface = NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()) Then
            jm_setCurrentGameState_1__hU(GameMidlet__uget_gameMidletStateFactory(this), jgetf_NO_GAME_STATE(GameMidlet__uget_gameStateFactory(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setDemo_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_f53b55e1dabfa8e1), this, l_START_APP)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_gameCanvasRunnableInterface = jm_getCurrentDisplayable_0(this)) Then
                jm_unPauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_07f083f11ba00e9d), this, l_START_APP)
                If (jexc <> 0) Then
                    Exit
                EndIf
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
        jm_put_4__hSOSU(GameMidlet__uget_logUtil(this), jgetf_EXCEPTION(GameMidlet__uget_commonStrings(this)), this, jr_str(jls_718de9bca33182f6), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_destroyApp_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_notifyDestroyed_0(this)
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
Function GameMidlet__m_commandAction_2__pOO%(this%, p_command%, p_displayable%)
    Local l_command%, l_displayable%, l_displayableAsString%, l_label%, l_gameCommandsFactory%
    Local l_allbinaryGameCanvasRunnableInterface%, l_gameCanvasRunnableInterface%, jt_0%, l_menuListener%
    Local jt_1%, jt_2%, jt_3%, jt_4%, l_inApplicationPurchaseFactory%, l_list%, l_lockableFeature%
    Local jt_5%, l_gameCanvas%, l_tempDisplayable%, l_gameInputMappingCanvas%, l_highScoresCanvas%
    Local l_progressCanvas%, l_layerManager%, l_inGameOptionsFormFactory%, l_inGameOptionsForm%
    Local l_mainFeatureFactory%, l_stringBuffer%, jt_6%, l_keyValuePersistance%, l_loadGameForm%
    Local l_index%, l_highScoreTextBox%, l_virtualKeyboardEventHandler%, l_isFullScreen%, jt_7%
    Local l_e%
    l_command = p_command
    l_displayable = p_displayable
    Repeat
        l_displayableAsString = GameMidlet__uget_NO_DISPLAYABLE(this)
        If (l_displayable <> 0) Then
            l_displayableAsString = jm_toString_0(l_displayable)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_label = GameMidlet__uget_NO_COMMAND(this)
        If (l_command <> 0) Then
            l_label = jm_getLabel_0(l_command)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), GameMidlet__uget_COMMAND_NAME(this)), l_label), GameMidlet__uget_DISPLAYABLE(this)), l_displayableAsString)), this, GameMidlet__uget_COMMAND_ACTION(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_allbinaryGameCanvasRunnableInterface = GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)
        l_gameCanvasRunnableInterface = l_allbinaryGameCanvasRunnableInterface
        If (l_command = jgetf_SHOW_GAME_CANVAS(l_gameCommandsFactory)) Then
            jt_0 = (jm_getCurrent_0(jm_getDisplay_0(this)) <> l_gameCanvasRunnableInterface)
            If jt_0 Then
                jt_0 = (jm_getType_0(l_allbinaryGameCanvasRunnableInterface) <> jm_getType_0(NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()))
            EndIf
            If jt_0 Then
                jm_setDisplay_1__hO__xDisplayable(this, l_gameCanvasRunnableInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_unPauseAppBackground_1__hZ(this, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_command = jgetf_CLOSE_AND_SHOW_GAME_CANVAS(l_gameCommandsFactory)) Then
            l_menuListener = l_displayable
            jm_close_0(l_menuListener)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setDisplay_1__hO__xDisplayable(this, l_gameCanvasRunnableInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_unPauseAppBackground_1__hZ(this, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_command = jgetf_EXIT_COMMAND(l_gameCommandsFactory)) Then
            If (jm_size_0(jm_getEventListenerInterfaceListP_0(GameMidletEventHandler__s_getInstance_0())) = 0) Then
                jm_exitProgress_1__hZ(this, 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_fireEvent_1__hO__xDemoGameMidletEvent(GameMidletEventHandler__s_getInstance_0(), DemoGameMidletEvent__new_2(this, jgetf_NONE(DemoGameMidletStateFactory__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_command = jgetf_EXIT_WITHOUT_PROGRESS_COMMAND(l_gameCommandsFactory)) Then
            jm_exitProgress_1__hZ(this, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jt_1 = (l_command = jgetf_START_COMMAND(l_gameCommandsFactory))
            If Not jt_1 Then
                jt_1 = (l_command = jgetf_RESTART_COMMAND(l_gameCommandsFactory))
            EndIf
            jt_2 = jt_1
            If Not jt_2 Then
                jt_2 = (l_command = jgetf_CONTINUE_COMMAND(l_gameCommandsFactory))
            EndIf
            If jt_2 Then
                jt_3 = (jm_getCurrentGameState_0(GameMidlet__uget_gameMidletStateFactory(this)) <> jgetf_PLAYING_GAME_STATE(GameMidlet__uget_gameStateFactory(this)))
                If Not jt_3 Then
                    jt_3 = (l_command = jgetf_RESTART_COMMAND(l_gameCommandsFactory))
                EndIf
                If jt_3 Then
                    If (jm_isTimeTNT_0(GameMidlet__uget_gameStartTimeHelper(this)) <> 0) Then
                        jt_4 = (l_command = jgetf_START_COMMAND(l_gameCommandsFactory))
                        If jt_4 Then
                            jt_4 = (jm_isDemoLoading_0(this) <> 0)
                        EndIf
                        If jt_4 Then
                            jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_8a9954c1f8b9271f), this, jgetf_COMMAND_ACTION(GameMidlet__uget_midletStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        Else
                            GameMidlet__uset_startedBefore(this, 1)
                            jm_createGame_0(this)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_setCurrentGameState_1__hU(GameMidlet__uget_gameMidletStateFactory(this), jgetf_PLAYING_GAME_STATE(GameMidlet__uget_gameStateFactory(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    Else
                        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_f8ebed2a18829682), this, jgetf_COMMAND_ACTION(GameMidlet__uget_midletStrings(this)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Else
                    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_245c9295698c8095), this, GameMidlet__uget_COMMAND_ACTION(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_BUY_COMMAND(l_gameCommandsFactory)) Then
                l_inApplicationPurchaseFactory = InApplicationPurchaseFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_list = jm_getList_0(LockableFeatureFactory__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_lockableFeature = jm_get_1__hI(l_list, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_5 = (jm_size_0(l_list) > 0)
                If jt_5 Then
                    jt_5 = (jm_isPurchased_1__hO__xLockableFeature(l_inApplicationPurchaseFactory, l_lockableFeature) = 0)
                EndIf
                If jt_5 Then
                    jm_purchase_1__hO__xLockableFeature(l_inApplicationPurchaseFactory, l_lockableFeature)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_fireSuccess_1__hS(TextNotificationUtil__s_getInstance_0(), jr_str(jls_ad539ac16fc87f1d))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_QUIT_COMMAND(l_gameCommandsFactory)) Then
                If (jm_isTimeTNT_0(GameMidlet__uget_gameStartTimeHelper(this)) <> 0) Then
                    If jisa(jclass(l_displayable), jcid_HighScoreTextBox) Then
                        l_menuListener = l_displayable
                        jm_close_0(l_menuListener)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    jm_stopGameCanvasRunnableInterface_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setCurrentGameState_1__hU(GameMidlet__uget_gameMidletStateFactory(this), jgetf_NO_GAME_STATE(GameMidlet__uget_gameStateFactory(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setDemo_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_RESUME_COMMAND(GameMidlet__uget_myCommandsFactory(this))) Then
                jm_unPauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_PAUSE_COMMAND(GameMidlet__uget_myCommandsFactory(this))) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_SET_DISPLAYABLE(GameMidlet__uget_myCommandsFactory(this))) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setDisplay_1__hO__xDisplayable(this, l_displayable)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory)) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_menuListener = l_displayable
                jm_open_0(l_menuListener)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setDisplay_1__hO__xDisplayable(this, l_displayable)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_START_TRACE(l_gameCommandsFactory)) Then
                jm_start_0(GameMidlet__uget_debugInterface(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_gameCanvas = l_allbinaryGameCanvasRunnableInterface
                jm_addCommand_1__hU(l_gameCanvas, jgetf_STOP_TRACE(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeCommand_1__hU(l_gameCanvas, jgetf_START_TRACE(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_STOP_TRACE(l_gameCommandsFactory)) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_stop_0(GameMidlet__uget_debugInterface(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_unPauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_gameCanvas = l_allbinaryGameCanvasRunnableInterface
                jm_addCommand_1__hU(l_gameCanvas, jgetf_START_TRACE(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeCommand_1__hU(l_gameCanvas, jgetf_STOP_TRACE(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_DEFAULT_OPTIONS(l_gameCommandsFactory)) Then
                l_tempDisplayable = l_displayable
                If jisa(jclass(l_tempDisplayable), jcid_GameOptionsForm) Then
                    jm_setDefault_1__hO__xCommandForm(GameFeatureFormUtil__s_getInstance_0(), l_tempDisplayable)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = GameInputMappingInstructionsCanvas__sget_DISPLAY()) Then
                l_tempDisplayable = l_displayable
                If jisa(jclass(l_tempDisplayable), jcid_GameInputMappingCanvas) Then
                    l_gameInputMappingCanvas = l_tempDisplayable
                    jm_update_0(l_gameInputMappingCanvas)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_getInputMappingInstructionsCanvas_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_isHighScoreCommand_1__hO__xCommand(HighScoreCommandsFactory__s_getInstance_0(), l_command) <> 0) Then
                l_tempDisplayable = l_displayable
                If jisa(jclass(l_tempDisplayable), jcid_HighScoresCanvas) Then
                    l_highScoresCanvas = l_tempDisplayable
                    jm_updateCommand_1__hO__xCommand(l_highScoresCanvas, l_command)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_DISPLAY(HighScoreCommands__s_getInstance_0())) Then
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_createHighScoresCanvas_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = GameInputMappingInstructionsCanvas__sget_CLOSE()) Then
                l_menuListener = l_displayable
                jm_close_0(l_menuListener)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_commandAction_2__hUU(this, GameInputMappingCanvas__sget_DISPLAY(), NullCanvas__sget_NULL_CANVAS())
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = GameInputMappingCanvas__sget_DISPLAY()) Then
                If (J2MEUtil__s_isHTML_0() <> 0) Then
                    jm_pauseAppBackground_1__hZ(this, 0)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_getInputMappingCanvas_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = GameInputMappingCanvas__sget_DEFAULT()) Then
                l_tempDisplayable = l_displayable
                If jisa(jclass(l_tempDisplayable), jcid_GameInputMappingCanvas) Then
                    l_gameInputMappingCanvas = l_tempDisplayable
                    jm_setDefault_0(l_gameInputMappingCanvas)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = InGameOptionsForm__sget_DISPLAY()) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_0e5269d782516702))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_layerManager = jm_createGameLayerManager_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inGameOptionsFormFactory = InGameOptionsFormFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_init_5__hOOSUU(l_inGameOptionsFormFactory, this, InGameFeatures__new_0(), jr_str(jls_993e518e5dec5c39), jm_getBackgroundBasicColor_0(l_layerManager), jm_getForegroundBasicColor_0(l_layerManager))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inGameOptionsForm = jm_get_0(l_inGameOptionsFormFactory)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setItemStateListener_1__hO__xGameCanvasRunnableInterface(l_inGameOptionsForm, l_allbinaryGameCanvasRunnableInterface)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), l_inGameOptionsForm)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = InGameOptionsForm__sget_DEFAULT()) Then
                l_inGameOptionsForm = jm_get_0(InGameOptionsFormFactory__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setDefault_1__hO__xInGameOptionsForm(GameFeatureFormUtil__s_getInstance_0(), l_inGameOptionsForm)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_DISPLAY_OPTIONS(l_gameCommandsFactory)) Then
                AllBinaryMediaManager__s_setMuted_1__hZ(1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_stopAll_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                GameMidlet__uset_isFullScreen(this, jm_isFeature_1__hU(GameMidlet__uget_features(this), jgetf_FULL_SCREEN(l_mainFeatureFactory)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hZ(ResizableListenerHandler__s_getInstance_0(), 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setResized_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_getGameOptionsForm_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_CLOSE_OPTIONS(l_gameCommandsFactory)) Then
                jm_fireEvent_1__hZ(ResizableListenerHandler__s_getInstance_0(), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_commandAction_2__hUO(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(l_gameCommandsFactory), l_displayable)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_stringBuffer = StringMaker__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_4e1e592be0aac4ce))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, GameMidlet__uget_isFullScreen(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, jm_isScreenChange_1__hZ(GameMidlet__uget_fullScreenUtil(this), GameMidlet__uget_isFullScreen(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, jr_str(jls_6b687e602a1fe615))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendboolean_1__hZ(l_stringBuffer, jm_isResized_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, GameMidlet__uget_COMMAND_ACTION(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jt_6 = (jm_isResized_0(this) <> 0)
                If Not jt_6 Then
                    jt_6 = (jm_isScreenChange_1__hZ(GameMidlet__uget_fullScreenUtil(this), GameMidlet__uget_isFullScreen(this)) <> 0)
                EndIf
                If jt_6 Then
                    jm_updateFullScreen_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                AllBinaryMediaManager__s_setMuted_1__hZ(0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_DISPLAY_LOAD_FORM(l_gameCommandsFactory)) Then
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_keyValuePersistance = GamePersistanceSingleton__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_clear_0(l_keyValuePersistance)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_loadAll_1__hU(l_keyValuePersistance, GameMidlet__uget_abeClientInformation(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_getLoadGameForm_0(this) = CommandForm__s_getNullCommandForm_0()) Then
                    l_layerManager = jm_createGameLayerManager_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setLoadGameForm_1__hO__xLoadGameForm(this, LoadGameForm__new_4(this, jr_str(jls_1c65c5c9e0040e26), jm_getBackgroundBasicColor_0(l_layerManager), jm_getForegroundBasicColor_0(l_layerManager)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_update_0(jm_getLoadGameForm_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_commandAction_2__hUO(this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_getLoadGameForm_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_LOAD_FILE(l_gameCommandsFactory)) Then
                l_loadGameForm = jm_getLoadGameForm_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = jm_getSelectedId_0(l_loadGameForm)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_index <> ($FFFFFFFF)) Then
                    l_keyValuePersistance = GamePersistanceSingleton__s_getInstance_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_setStartStateHashtable_1__hU(this, jm_get_1__hI(l_keyValuePersistance, l_index))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_menuListener = jm_getLoadGameForm_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_close_0(l_menuListener)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    PreLogUtil__s_put_3__hSOS(jm_toString_0(BasicMotionGesturesHandler__s_getInstance_0()), this, GameMidlet__uget_COMMAND_ACTION(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_commandAction_2__hUU(this, jgetf_START_COMMAND(l_gameCommandsFactory), NullCanvas__sget_NULL_CANVAS())
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    PreLogUtil__s_put_3__hSOS(jm_toString_0(BasicMotionGesturesHandler__s_getInstance_0()), this, GameMidlet__uget_COMMAND_ACTION(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_DELETE_FILE(l_gameCommandsFactory)) Then
                l_loadGameForm = jm_getLoadGameForm_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = jm_getSelectedText_0(l_loadGameForm)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_index <> ($FFFFFFFF)) Then
                    l_keyValuePersistance = GamePersistanceSingleton__s_getInstance_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_delete_2__hUI(l_keyValuePersistance, GameMidlet__uget_abeClientInformation(this), l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_clear_0(l_keyValuePersistance)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_loadAllSize_2__hUI(l_keyValuePersistance, GameMidlet__uget_abeClientInformation(this), 1)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_update_0(jm_getLoadGameForm_0(this))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            ElseIf (l_command = jgetf_SAVE(l_gameCommandsFactory)) Then
                l_keyValuePersistance = GamePersistanceSingleton__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_pauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_save_2__hUO(l_keyValuePersistance, GameMidlet__uget_abeClientInformation(this), jm_getCurrentStateHashtable_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_unPauseAppBackground_1__hZ(this, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = HighScoreUtil__sget_SUBMIT_TEXTBOX_COMMAND()) Then
                jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_d368fef83155da8d), this, GameMidlet__uget_COMMAND_ACTION(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If jisa(jclass(l_displayable), jcid_HighScoreTextBox) Then
                    l_highScoreTextBox = l_displayable
                    jsetf_submitted(l_highScoreTextBox, 1)
                EndIf
                jm_setHighScoreSubmitted_1__hZ(l_allbinaryGameCanvasRunnableInterface, 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_commandAction_2__hUO(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(l_gameCommandsFactory), l_displayable)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_DISPLAY_ABOUT(l_gameCommandsFactory)) Then
                jm_process_3__hOUO(GameMidlet__uget_aboutCommandProcessor(this), this, jgetf_SET_MENU_DISPLAYABLE(l_gameCommandsFactory), jm_getAboutCanvas_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_OPEN_WEB_URL(l_gameCommandsFactory)) Then
                jm_process_3__hOUU(GameMidlet__uget_webCommandProcessor(this), this, jgetf_OPEN_WEB_URL(l_gameCommandsFactory), NullCanvas__sget_NULL_CANVAS())
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_command = jgetf_TOGGLE_KEYBOARD(l_gameCommandsFactory)) Then
                l_virtualKeyboardEventHandler = VirtualKeyboardEventHandler__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_fireEvent_1__hU(l_virtualKeyboardEventHandler, jgetf_SHOW_EVENT(l_virtualKeyboardEventHandler))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_compareTo_2__hSS(GameMidlet__uget_tsUtil(this), jm_getLabel_0(l_command), jm_getLabel_0(jgetf_TOGGLE_FULLSCREEN(l_gameCommandsFactory))) = 0) Then
                l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_isFullScreen = jm_isFeature_1__hU(GameMidlet__uget_features(this), jgetf_FULL_SCREEN(l_mainFeatureFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_isFullScreen <> 0) Then
                    jm_removeDefault_1__hU(GameMidlet__uget_features(this), jgetf_FULL_SCREEN(l_mainFeatureFactory))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_addDefault_1__hU(GameMidlet__uget_features(this), jgetf_FULL_SCREEN(l_mainFeatureFactory))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_updateFullScreen_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_7 = (jexc <> 0)
    If jt_7 Then
        jt_7 = (jr_catch(jcid_Exception))
    EndIf
    If jt_7 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(GameMidlet__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(GameMidlet__uget_commonStrings(this))), jm_getLabel_0(l_command))), this, jgetf_COMMAND_ACTION(GameMidlet__uget_midletStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_command <> jgetf_EXIT_COMMAND(GameCommandsFactory__s_getInstance_0())) Then
            jm_exitProgress_1__hZ(this, 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_updateFullScreen_0%(this%)
    Local l_mainFeatureFactory%, l_isFullScreen%, l_displayable%, l_canvas%
    l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isFullScreen = jm_isFeature_1__hU(GameMidlet__uget_features(this), jgetf_FULL_SCREEN(l_mainFeatureFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayable = jm_getCurrent_0(jm_getDisplay_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If jisa(jclass(l_displayable), jcid_Canvas) Then
        l_canvas = l_displayable
        jm_setFullScreenMode_1__hZ(l_canvas, l_isFullScreen)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_getInputMappingInstructionsCanvas_0%(this%)
    Return GameInputMappingInstructionsCanvas__new_2(this, jm_createGameLayerManager_0(this))
    Return 0
    Return 0
End Function
Function GameMidlet__m_getInputMappingCanvas_0%(this%)
    Return GameInputMappingCanvas__new_4(GameMidlet__uget_abeClientInformation(this), this, jm_createGameLayerManager_0(this), jm_getHelpPaintable_0(this))
    Return 0
    Return 0
End Function
Function GameMidlet__m_getAboutCanvas_0%(this%)
    Return BasicPaintablesCanvas__new_4(this, jgetf_ABOUT(CanvasStrings__s_getInstance_0()), jm_createGameLayerManager_0(this), jgetf_paintableArray(AboutPaintableFactory__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function GameMidlet__m_getHelpPaintable_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(GameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_createHighScoresCanvas_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(GameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_startGameCanvasRunnableInterface_0%(this%)
    Local l_threadFactoryUtil%
    l_threadFactoryUtil = ThreadFactoryUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameMidlet__uset_thread(this, jm_getInstanceGameCanvasRunnable_1__hO(l_threadFactoryUtil, GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_551be9adbb12e01f)), jm_getPriority_0(GameMidlet__uget_thread(this)))), this, jr_str(jls_d4a86a06a8a57508))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setThread_1__hO(GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this), GameMidlet__uget_thread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_1__hO(l_threadFactoryUtil, GameMidlet__uget_thread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_stopGameCanvasRunnableInterface_0%(this%)
    Local l_gameCanvasRunnableInterface%, l_progressCanvas%
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE(GameMidlet__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(GameNotificationEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(ColorChangeEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameEventHandlerUtil__s_removeAllListeners_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameCanvasRunnableInterface = GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)
    If (l_gameCanvasRunnableInterface <> NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()) Then
        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_b09f16bba37d1e96)), jm_toString_0(l_gameCanvasRunnableInterface))), this, jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE(GameMidlet__uget_gameStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunning_1__hZ(l_gameCanvasRunnableInterface, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jr_str(jls_b2d3143d9c1b00b9), this, jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE(GameMidlet__uget_gameStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_join_1__hO(ThreadUtil__s_getInstance_0(), GameMidlet__uget_thread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(GameMidlet__uget_features(this), jgetf_LOAD_ALL(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_e87124739d1d5eb7))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_f117687048616c92))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_END(GameMidlet__uget_commonStrings(this)), this, jgetf_STOP_GAME_CANVAS_RUNNABLE_INTERFACE(GameMidlet__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_getGameCanvasRunnableInterface_0%(this%)
    Return GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this)
    Return 0
    Return 0
End Function
Function GameMidlet__m_setGameCanvasRunnableInterface_1__pO%(this%, p_gameCanvasRunnableInterface%)
    Local l_gameCanvasRunnableInterface%
    l_gameCanvasRunnableInterface = p_gameCanvasRunnableInterface
    GameMidlet__uset_allbinaryGameCanvasRunnableInterface(this, l_gameCanvasRunnableInterface)
    Return 0
    Return 0
End Function
Function GameMidlet__m_createGameLayerManager_0%(this%)
    Local l_gameInfo%
    l_gameInfo = GameInfo__new_5(jgetf_SINGLE_PLAYER(GameTypeFactory__s_getInstance_0()), GameMode__sget_SERVER(), jgetf_PLAYER_TYPE_ONE(PlayerTypesFactory__s_getInstance_0()), 1, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryGameLayerManager__new_3(jgetf_BLACK(GameMidlet__uget_basicColorFactory(this)), jgetf_WHITE(GameMidlet__uget_basicColorFactory(this)), l_gameInfo)
    Return 0
    Return 0
End Function
Function GameMidlet__m_getGameOptionsForm_0%(this%)
    Local l_layerManager%
    l_layerManager = jm_createGameLayerManager_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_init_4__hOSUU(GameOptionsFormFactory__s_getInstance_0(), this, jr_str(jls_6d1ff9d9f38c6486), jm_getBackgroundBasicColor_0(l_layerManager), jm_getForegroundBasicColor_0(l_layerManager))
    Return 0
    Return 0
End Function
Function GameMidlet__m_save_0%(this%)
    Local l_hashtable%
    jm_putF_3__hSOU(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, jgetf_SAVE(GameMidlet__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_getCurrentStateHashtable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_save_2__hUO(GamePersistanceSingleton__s_getInstance_0(), GameMidlet__uget_abeClientInformation(this), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameMidlet__m_getCurrentStateHashtable_0%(this%)
    Local l_hashtable%, l_currentHashtable%, l_enumeration%, l_key%
    jm_putF_3__hSOS(GameMidlet__uget_logUtil(this), jgetf_START(GameMidlet__uget_commonStrings(this)), this, jr_str(jls_97fa66c46c50a88b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this) <> NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()) Then
        l_currentHashtable = jm_getCurrentStateHashtable_0(GameMidlet__uget_allbinaryGameCanvasRunnableInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_enumeration = jm_keys_0(l_currentHashtable)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_key = 0
        While (jm_hasMoreElements_1__hO__xEnumeration(GameMidlet__uget_enumerationUtil(this), l_enumeration) <> 0)
            l_key = jm_nextElement_1__hO__xEnumeration(GameMidlet__uget_enumerationUtil(this), l_enumeration)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hOU(l_hashtable, l_key, jm_get_1__hO__xAny(l_currentHashtable, l_key))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function
Function GameMidlet__m_setLoadGameForm_1__pO%(this%, p_loadGameForm%)
    Local l_loadGameForm%
    l_loadGameForm = p_loadGameForm
    GameMidlet__uset_loadGameForm(this, l_loadGameForm)
    Return 0
    Return 0
End Function
Function GameMidlet__m_getLoadGameForm_0%(this%)
    Return GameMidlet__uget_loadGameForm(this)
    Return 0
    Return 0
End Function
Function GameMidlet__m_setResized_1__pZ%(this%, p_resized%)
    Local l_resized%
    l_resized = p_resized
    GameMidlet__uset_resized(this, l_resized)
    Return 0
    Return 0
End Function
Function GameMidlet__m_isResized_0%(this%)
    Return GameMidlet__uget_resized(this)
    Return 0
    Return 0
End Function
Function GameMidlet__m_isDemoLoading_0%(this%)
    Local l_displayable%, l_demoCanvas%
    If (GameMidlet__uget_startedBefore(this) <> 0) Then
        Return 0
    EndIf
    l_displayable = jm_getCurrent_0(jm_getDisplay_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If jisa(jclass(l_displayable), jcid_DemoCanvas) Then
        l_demoCanvas = l_displayable
        If (jm_isDemoLoading_0(l_demoCanvas) <> 0) Then
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_07f083f11ba00e9d "GameCanvasRunnableInterface is not current displayable"
; jstr jls_0e5269d782516702 "In Game Options"
; jstr jls_1c65c5c9e0040e26 "Load Game"
; jstr jls_1d6d1979f9846123 "<<<<<< Null"
; jstr jls_245c9295698c8095 "Already in playing state"
; jstr jls_2a88451733fa892b "unPauseAppBackground"
; jstr jls_4e1e592be0aac4ce "Close isFullScreen/change: "
; jstr jls_551be9adbb12e01f "Thread Priority: "
; jstr jls_61d9da8e28f9eed5 "No Displayable"
; jstr jls_6b687e602a1fe615 " isResized: "
; jstr jls_6c12c0e71d232a0d "pauseAppBackground"
; jstr jls_6d1ff9d9f38c6486 "Game Options"
; jstr jls_718de9bca33182f6 "startApp"
; jstr jls_8a9954c1f8b9271f "Trying to Start Game Before Loading Complete"
; jstr jls_93b17c265989dcd7 "No Command"
; jstr jls_97c9c0a356ccea0a "GameMidlet::"
; jstr jls_97fa66c46c50a88b "getCurrentStateHashtable"
; jstr jls_993e518e5dec5c39 "Options In Game"
; jstr jls_ad539ac16fc87f1d "Already Purchased"
; jstr jls_b09f16bba37d1e96 "Set Running False: "
; jstr jls_b18601cf11e303a0 "GameMidlet::destroyApp"
; jstr jls_b2d3143d9c1b00b9 "StopGame - Could Not Stop"
; jstr jls_b8b6d55d6ca2149f "command Name/Label: "
; jstr jls_d368fef83155da8d "Submitted Score"
; jstr jls_d4a86a06a8a57508 "startGameCanvasRunnableInterface"
; jstr jls_e87124739d1d5eb7 "Stopped Game Runnable"
; jstr jls_f0b0a4633d49d5d7 "Midlet Managment Error: Midlet Should Only Be Destroyed Once"
; jstr jls_f117687048616c92 "Stopped Main Runnable"
; jstr jls_f53b55e1dabfa8e1 "GameCanvasRunnableInterface is available"
; jstr jls_f8269f4b7e81c04c " Displayable: "
; jstr jls_f8ebed2a18829682 "Starting Game Too Often"

