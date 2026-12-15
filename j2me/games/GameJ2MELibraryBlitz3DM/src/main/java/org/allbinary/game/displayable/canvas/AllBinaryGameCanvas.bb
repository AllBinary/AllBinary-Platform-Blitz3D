; jpackage org.allbinary.game.displayable.canvas
; jclass AllBinaryGameCanvas extends RunnableCanvas implements AllBinaryGameCanvasInterface GameCanvasRunnableInterface MenuListener IntermissionCompositeInterface IntermissionEnableListenerInterface PopupMenuInterface DisplayChangeEventListener UpdateMyFontInterface
; jfield AllBinaryGameCanvas basicColorFactory basicSetColorUtil touchFeatureFactory openGLFeatureFactory touchButtonFactory gameAdStateFactory gameStrings gameInputStrings gameStateFactory gameTickTimeDelayHelper gameTickDisplayInfoSingleton gameRunnable gamePauseRunnable formUtil myFormUtil updateMyFontProcessor myFontProcessor gameSpecificPaintable sensorGameUpdateProcessor endGameInfo startIntermissionInterface endLevelIntermissionInterface gameLayerManager gameState gameOver initialized gameStateTimeHelper highScoresHelper highScoreSubmitted realHighScoresPaintable highScoresPaintable localPlayerGameInputList isCheating hashtable isSingleKeyRepeatableProcessing gameInitializationInterfaceFactoryInterface touchButtonsPaintable touchPaintable cheatProcessor gameInputProcessor endGameProcessor realEndGameProcessor startIntermissionProcessor realStartIntermissionProcessor endGamePaintable endGameStatePaintable nonBotPaintable intermissionPaintable startIntermissionPaintable mainStateProcessor processGameProcessor highScoresFactoryInterface startLevel mainMenuInputProcessor popupMenuInputProcessor menuInputProcessor menuForm formPaintable openMenuPaintable menuPaintable currentTouchInputFactory colorFillPaintable baseGameStatistics primaryPlayerQueue secondaryPlayerQueue BUILD_GAME gameTypeFactory screenCapture basicMotionGesturesHandler gameKeyEventHandler gameBehavior menuBehavior progressPaintable fontHeightP gameCanvasStartListener rawGameInputProcessor rawInputProcessor inputProcessor YIELD_SLEEP
Global AllBinaryGameCanvas__sinit% = 0
Global AllBinaryGameCanvas__sv_id% = 0
Function AllBinaryGameCanvas__sget_id%()
    AllBinaryGameCanvas__clinit()
    Return AllBinaryGameCanvas__sv_id
    Return 0
End Function
Function AllBinaryGameCanvas__sset_id%(v%)
    AllBinaryGameCanvas__clinit()
    AllBinaryGameCanvas__sv_id = v
    Return v
    Return 0
End Function
Global AllBinaryGameCanvas__sv_TYPE% = 0
Function AllBinaryGameCanvas__sget_TYPE%()
    AllBinaryGameCanvas__clinit()
    Return AllBinaryGameCanvas__sv_TYPE
    Return 0
End Function
Function AllBinaryGameCanvas__sset_TYPE%(v%)
    AllBinaryGameCanvas__clinit()
    AllBinaryGameCanvas__sv_TYPE = v
    Return v
    Return 0
End Function
Function AllBinaryGameCanvas__clinit%()
    If (AllBinaryGameCanvas__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__sinit = 1
    RunnableCanvas__clinit()
    AllBinaryGameCanvas__sv_id = 0
    AllBinaryGameCanvas__sv_TYPE = 2
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__initFields%(this%)
    AllBinaryGameCanvas__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_basicSetColorUtil(this, BasicColorSetUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_touchFeatureFactory(this, TouchFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_openGLFeatureFactory(this, OpenGLFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_touchButtonFactory(this, TouchButtonFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameAdStateFactory(this, GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameStrings(this, GameStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameTickTimeDelayHelper(this, GameTickTimeDelayHelperFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameTickDisplayInfoSingleton(this, GameTickDisplayInfoSingleton__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameRunnable(this, GameCanvasRunnable__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gamePauseRunnable(this, GameCanvasPauseRunnable__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_formUtil(this, FormUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_myFormUtil(this, MyFormUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_myFontProcessor(this, AllBinaryGameCanvas__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameSpecificPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_sensorGameUpdateProcessor(this, SingleSensorGameUpdateProcessor__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_endGameInfo(this, EndGameInfo__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_startIntermissionInterface(this, Intermission__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_endLevelIntermissionInterface(this, Intermission__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameLayerManager(this, AllBinaryGameLayerManager__s_getNullInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameState(this, jgetf_NO_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameStateTimeHelper(this, TimeDelayHelper__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_realHighScoresPaintable(this, HighScoresPaintable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_localPlayerGameInputList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_hashtable(this, jgetf_NULL_TABLE(AllBinaryGameCanvas__uget_stdUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameInitializationInterfaceFactoryInterface(this, BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_touchButtonsPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_touchPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_cheatProcessor(this, NoPlayerGameInput__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameInputProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_endGameProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_realEndGameProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_startIntermissionProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_realStartIntermissionProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_endGamePaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_endGameStatePaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_nonBotPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_intermissionPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_startIntermissionPaintable(this, NullInitUpdatePaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_mainStateProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_processGameProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_mainMenuInputProcessor(this, NoMenuInputProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_popupMenuInputProcessor(this, NoMenuInputProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_menuInputProcessor(this, NoMenuInputProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_menuForm(this, ScrollSelectionForm__s_getNullScrollSelectionForm_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_formPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_openMenuPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_menuPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_currentTouchInputFactory(this, NoButtonsTouchInputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_colorFillPaintable(this, jm_getInstance_2__hUZ(ColorFillPaintableFactory__s_getInstance_0(), jgetf_BLACK(AllBinaryGameCanvas__uget_basicColorFactory(this)), 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_baseGameStatistics(this, GameStatisticsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_primaryPlayerQueue(this, PrimaryPlayerQueueFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_secondaryPlayerQueue(this, SecondaryPlayerQueueFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_BUILD_GAME(this, jr_str(jls_6ea6c0d4d364d5a1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameTypeFactory(this, GameTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_screenCapture(this, ScreenCaptureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_basicMotionGesturesHandler(this, BasicMotionGesturesHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameKeyEventHandler(this, GameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_progressPaintable(this, ProgressCanvasFactory__s_getLazyInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameCanvasStartListener(this, NullDemoPaintable__sget_NULL_DEMO_PAINTABLE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_rawGameInputProcessor(this, GameCanvasInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_rawInputProcessor(this, FormInputProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_inputProcessor(this, jm_getRawGameInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_YIELD_SLEEP(this, 100)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__init_5%(this%, p_commandListener%, p_gameLayerManager%, p_highScoresFactoryInterface%, p_gameInitializationInterfaceFactoryInterface%, p_buffered%)
    Local l_commandListener%, l_gameLayerManager%, l_highScoresFactoryInterface%, l_gameInitializationInterfaceFactoryInterface%
    Local l_buffered%, jt_0%
    l_commandListener = p_commandListener
    l_gameLayerManager = p_gameLayerManager
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_gameInitializationInterfaceFactoryInterface = p_gameInitializationInterfaceFactoryInterface
    l_buffered = p_buffered
    RunnableCanvas__init_3(this, l_commandListener, jgetf_EMPTY_CHILD_NAME_LIST(CanvasStrings__s_getInstance_0()), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__initFields(this)
    AllBinaryGameCanvas__uset_highScoresHelper(this, jm_createHighScoresHelper_0(l_highScoresFactoryInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameInitializationInterfaceFactoryInterface(this, l_gameInitializationInterfaceFactoryInterface)
    jm_init_2__hOZ__xAllBinaryGameLayerManager_boolean(this, l_gameLayerManager, l_buffered)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_highScoresFactoryInterface(this, l_highScoresFactoryInterface)
    jt_0 = (jm_getGameType_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))) = jgetf_BOT(AllBinaryGameCanvas__uget_gameTypeFactory(this)))
    If Not jt_0 Then
        jt_0 = (jm_getGameType_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))) = jgetf_NONE(AllBinaryGameCanvas__uget_gameTypeFactory(this)))
    EndIf
    If jt_0 Then
        AllBinaryGameCanvas__uset_gameBehavior(this, DemoGameBehavior__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        AllBinaryGameCanvas__uset_menuBehavior(this, BaseMenuBehavior__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        AllBinaryGameCanvas__uset_gameBehavior(this, BaseGameBehavior__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        AllBinaryGameCanvas__uset_menuBehavior(this, jm_getInGameMenuBehavior_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_initPopupMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initSpecialPaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(DisplayChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__new_5%(p_commandListener%, p_gameLayerManager%, p_highScoresFactoryInterface%, p_gameInitializationInterfaceFactoryInterface%, p_buffered%)
    Local this%
    AllBinaryGameCanvas__clinit()
    this = jnew(jcid_AllBinaryGameCanvas, jsize_AllBinaryGameCanvas)
    AllBinaryGameCanvas__init_5(this, p_commandListener, p_gameLayerManager, p_highScoresFactoryInterface, p_gameInitializationInterfaceFactoryInterface, p_buffered)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateMeasurement_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_popupMenuRectangle%, l_basicPopupMenuPaintable%, l_popupMenuInputProcessor%
    Local jt_0%, l_e%
    l_graphics = p_graphics
    Repeat
        l_font = jm_getFont_0(l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this))), jgetf_FD_WIDTH(AllBinaryGameCanvas__uget_canvasStrings(this))), MyFontProcessor__s_defaultCharWidth_1__hO__xFont(l_font)), jgetf_FD_HEIGHT(AllBinaryGameCanvas__uget_canvasStrings(this))), jm_getHeight_0(l_font))), this, jgetf_UPDATE_MEASUREMENT(AllBinaryGameCanvas__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        AllBinaryGameCanvas__uset_fontHeightP(this, jm_getHeight_0(l_font))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateMeasurement_1__hO__xGraphics(AllBinaryGameCanvas__uget_myFormUtil(this), l_graphics)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_popupMenuRectangle = jm_getPopupMenuRectangle_0(AllBinaryGameCanvas__uget_myFormUtil(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicPopupMenuPaintable = (jm_getOpenMenuPaintable_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_1__hO__xRectangle(l_basicPopupMenuPaintable, l_popupMenuRectangle)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getPopupMenuInputProcessor_0(this) <> NoMenuInputProcessor__s_getInstance_0()) Then
            l_popupMenuInputProcessor = (jm_getPopupMenuInputProcessor_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_init_1__hO__xRectangle(l_popupMenuInputProcessor, l_popupMenuRectangle)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        AllBinaryGameCanvas__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_ON_DISPLAY_CHANGE_EVENT(AllBinaryGameCanvas__uget_canvasStrings(this)), l_e)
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
Function AllBinaryGameCanvas__m_getInGameMenuBehavior_0%(this%)
    Return InGameMenuBehavior__s_getInstance_0()
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setCurrentThread_0%(this%)
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        RunnableCanvas__m_setCurrentThreadFake_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        RunnableCanvas__m_setCurrentThread_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_onEvent_1__pO__xAllBinaryEventObject%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hUO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_onDisplayChangeEvent_1__pO__xDisplayChangeEvent%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this))), jm_toString_0(DisplayInfoSingleton__s_getInstance_0()))), this, jgetf_UPDATE_MEASUREMENT(AllBinaryGameCanvas__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        AllBinaryGameCanvas__uset_myFontProcessor(this, AllBinaryGameCanvas__uget_updateMyFontProcessor(this))
        jm_onDisplayChangeEvent_2__hOO(AllBinaryGameCanvas__uget_menuBehavior(this), this, l_displayChangeEvent)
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_ON_DISPLAY_CHANGE_EVENT(AllBinaryGameCanvas__uget_canvasStrings(this)), l_e)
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
Function AllBinaryGameCanvas__m_updateMenuFromEvent_1__pO__xDisplayChangeEvent%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, l_formType%, l_rectangle%
    l_displayChangeEvent = p_displayChangeEvent
    l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = jm_createFormRectangle_0(AllBinaryGameCanvas__uget_formUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO__xRectangle_FormType(AllBinaryGameCanvas__uget_menuForm(this), l_rectangle, l_formType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryGameCanvas__uget_currentTouchInputFactory(this) <> NoButtonsTouchInputFactory__s_getInstance_0()) Then
        jm_toggle_2__hZU__xboolean_BasicArrayList(AllBinaryGameCanvas__uget_touchButtonFactory(this), jm_isPaused_0(this), jm_getList_0(AllBinaryGameCanvas__uget_currentTouchInputFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    AllBinaryGameCanvas__uset_myFontProcessor(this, AllBinaryGameCanvas__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processSleep_0%(this%)
    RunnableCanvas__m_processSleep_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryMediaManager__s_update_0() <> 0) Then
        If (jm_process_0(AllBinaryGameCanvas__uget_primaryPlayerQueue(this)) = 0) Then
            jm_process_0(AllBinaryGameCanvas__uget_secondaryPlayerQueue(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jm_processInputList_0(AllBinaryGameCanvas__uget_menuInputProcessor(this)) <> ($FFFFFFFF)) Then
        jm_process_0(AllBinaryGameCanvas__uget_runnableCanvasRefreshHelper(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initPopupMenu_0%(this%)
    Local l_features%, l_popupMenuRectangle%
    If (AllBinaryGameCanvas__uget_popupMenuInputProcessor(this) = NoMenuInputProcessor__s_getInstance_0()) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_popupMenuRectangle = jm_getPopupMenuRectangle_0(AllBinaryGameCanvas__uget_myFormUtil(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isFeature_1__hU(l_features, jgetf_TOUCH_ENABLED(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
            jm_setOpenMenuPaintable_1__hO__xBasicPopupMenuPaintable(this, BasicPopupMenuPaintable__new_3(l_popupMenuRectangle, jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this))))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPopupMenuInputProcessor_1__hO__xPopupMenuInputProcessor(this, PopupMenuInputProcessor__new_4(BasicArrayListD__new_0(), ($FFFFFFFF), this, l_popupMenuRectangle))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initMenu_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_initMenu_1__hO(AllBinaryGameCanvas__uget_menuBehavior(this), this)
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jr_str(jls_9d93cf14828758fe), l_e)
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
Function AllBinaryGameCanvas__m_initMenu2_0%(this%)
    Local l_formType%, l_gameLimitedCommandTextItemArrayFactory%, l_commandTextItemArrayFactory%
    Local l_items%, l_rectangle%, l_scrollSelectionForm%, l_features%
    jm_closeMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameLimitedCommandTextItemArrayFactory = GameLimitedCommandTextItemArrayFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandTextItemArrayFactory = jm_getCommandTextItemArrayFactory_0(l_gameLimitedCommandTextItemArrayFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_items = jm_getInstance_3__hUUU(l_commandTextItemArrayFactory, jm_getCommandStack_0(this), jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = jm_createFormRectangle_0(AllBinaryGameCanvas__uget_formUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMenuForm_1__hU(this, CommandCurrentSelectionFormFactory__s_getInstance_8__hSAOOIZUU__xString_ABCustomItemA_Rectangle_FormType_int_boolean_BasicColor_BasicColor(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_items, l_rectangle, l_formType, 25, 0, jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = jm_getMenuForm_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_TOUCH_ENABLED(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
        AllBinaryGameCanvas__uset_mainMenuInputProcessor(this, PopupCommandFormInputProcessor__new_5(BasicArrayListD__new_0(), ($FFFFFFFF), this, l_scrollSelectionForm, jm_getPopupMenuInputProcessor_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    jm_setMenuInputProcessor_1__hO(this, jm_getPopupMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_scrollSelectionForm <> ScrollSelectionFormNoneFactory__s_getInstance_0()) Then
        jm_setFormPaintable_1__hO__xFormPaintable(this, FormPaintable__new_1(l_scrollSelectionForm))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    jm_closeMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateMenu_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_updateMenu_1__hO(AllBinaryGameCanvas__uget_menuBehavior(this), this)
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jr_str(jls_9d93cf14828758fe), l_e)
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
Function AllBinaryGameCanvas__m_updateMenu2_0%(this%)
    Local l_scrollSelectionForm%, l_gameLimitedCommandTextItemArrayFactory%, l_commandTextItemArrayFactory%
    Local l_items%, l_size%, l_index%, jfirst_N87079%, l_formType%, l_rectangle%
    l_scrollSelectionForm = jm_getMenuForm_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_deleteAll_0(l_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameLimitedCommandTextItemArrayFactory = GameLimitedCommandTextItemArrayFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandTextItemArrayFactory = jm_getCommandTextItemArrayFactory_0(l_gameLimitedCommandTextItemArrayFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_items = jm_getInstance_3__hUUU(l_commandTextItemArrayFactory, jm_getCommandStack_0(this), jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_items)
    l_index = 0
    jfirst_N87079 = 1
    Repeat
        If (Not jfirst_N87079) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N87079 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_append_1__hO(l_scrollSelectionForm, jr_aget(l_items, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = jm_createFormRectangle_0(AllBinaryGameCanvas__uget_formUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle, l_formType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_pause_0%(this%)
    jm_pause_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_closeMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__m_pause_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_toggle_2__hZU__xboolean_BasicArrayList(AllBinaryGameCanvas__uget_touchButtonFactory(this), jm_isPaused_0(this), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(AllBinaryGameCanvas__uget_tsUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_unPause_0%(this%)
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_UNPAUSE(AllBinaryGameCanvas__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_closeMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_gc_0(AllBinaryGameCanvas__uget_tsUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RunnableCanvas__m_unPause_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_toggle_2__hZU__xboolean_BasicArrayList(AllBinaryGameCanvas__uget_touchButtonFactory(this), jm_isPaused_0(this), jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_unPause_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isPausable_0%(this%)
    If (jm_getUsedRunnable_0(CurrentDisplayableFactory__s_getInstance_0()) = NullWaitGameRunnable__s_getInstance_0()) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_popupMenu_0%(this%)
    jm_popupMenu_1__hO(AllBinaryGameCanvas__uget_menuBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_popupMenu2_0%(this%)
    jm_add_1__hU(AllBinaryGameCanvas__uget_primaryPlayerQueue(this), SelectSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMenuPaintable_1__hO(this, jm_getFormPaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMenuInputProcessor_1__hO(this, AllBinaryGameCanvas__uget_mainMenuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(AllBinaryGameCanvas__uget_basicMotionGesturesHandler(this), AllBinaryGameCanvas__uget_mainMenuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_mainMenuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_toggleMenu_0%(this%)
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_TOGGLE_MENU(AllBinaryGameCanvas__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getMenuPaintable_0(this) = jm_getOpenMenuPaintable_0(this)) Then
        jm_pause_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateMenu_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_popupMenu_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_getMenuPaintable_0(this) = jm_getFormPaintable_0(this)) Then
        jm_add_1__hU(AllBinaryGameCanvas__uget_primaryPlayerQueue(this), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_unPause_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_closeMenu_0%(this%)
    jm_closeMenu_1__hO(AllBinaryGameCanvas__uget_menuBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_closeMenu2_0%(this%)
    jm_setMenuPaintable_1__hO(this, jm_getOpenMenuPaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(AllBinaryGameCanvas__uget_basicMotionGesturesHandler(this), AllBinaryGameCanvas__uget_mainMenuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_mainMenuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMenuInputProcessor_1__hO(this, jm_getPopupMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_open_0%(this%)
    jm_addListenerInterface_1__hO(AllBinaryGameCanvas__uget_basicMotionGesturesHandler(this), AllBinaryGameCanvas__uget_menuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_menuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_close_0%(this%)
    jm_removeListener_1__hO(AllBinaryGameCanvas__uget_basicMotionGesturesHandler(this), AllBinaryGameCanvas__uget_menuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_menuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(AllBinaryGameCanvas__uget_primaryPlayerQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(AllBinaryGameCanvas__uget_secondaryPlayerQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processorInit_0%(this%)
    jm_setMainStateProcessor_1__hU__xProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProcessGameProcessorInit_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setProcessGameProcessorInit_0%(this%)
    jm_setProcessGameProcessor_1__hO__xGameProcessor(this, GameProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initSpecialPaint_0%(this%)
    jm_initSpecialPaint_1__hO(AllBinaryGameCanvas__uget_menuBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_init_2__pOZ__xAllBinaryGameLayerManager_boolean%(this%, p_gameLayerManager%, p_buffered%)
    Local l_gameLayerManager%, l_buffered%, l_BUFF_MESSAGE%, l_features%
    l_gameLayerManager = p_gameLayerManager
    l_buffered = p_buffered
    jm_setStartTimeTNT_0(AllBinaryGameCanvas__uget_gameStateTimeHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHighScoreSubmitted_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayerManager_1__hO__xAllBinaryGameLayerManager(this, l_gameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_buffered = 0) Then
        l_BUFF_MESSAGE = jr_str(jls_c32096199f6ed288)
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), l_BUFF_MESSAGE, this, jgetf_CONSTRUCTOR(AllBinaryGameCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_3aef6af1dada00c8)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setGameInputProcessor_1__hU__xProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_CHEATING(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        AllBinaryGameCanvas__uset_isCheating(this, 1)
        AllBinaryGameCanvas__uset_cheatProcessor(this, CheatGameInputProcessor__new_1(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_cheatProcessor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        AllBinaryGameCanvas__uset_isCheating(this, 0)
        AllBinaryGameCanvas__uset_cheatProcessor(this, NoPlayerGameInput__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    AllBinaryGameCanvas__uset_realEndGameProcessor(this, EndGameProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEndGameProcessor_1__hU__xProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_realStartIntermissionProcessor(this, StartIntermissionProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_startIntermissionProcessor(this, Processor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEndGameStatePaintable_1__hO__xEndGamePaintable(this, EndGamePaintable__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEndGamePaintable_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIntermissionPaintable_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setListener_1__hO(jm_getStartIntermissionInterface_0(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_notifyIntermission_1__pZ%(this%, p_enable%)
    Local l_enable%
    l_enable = p_enable
    If (l_enable <> 0) Then
        AllBinaryGameCanvas__uset_startIntermissionProcessor(this, AllBinaryGameCanvas__uget_realStartIntermissionProcessor(this))
    Else
        AllBinaryGameCanvas__uset_startIntermissionProcessor(this, Processor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_enable <> 0) Then
        jm_setIntermissionPaintable_1__hO(this, jm_getStartIntermissionPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setIntermissionPaintable_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_mediaInit_0%(this%)
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(AllBinaryGameCanvas__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initConfigurable_1__pO__xAbeClientInformationInterface%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_progressCanvas%, l_gameFeatureFactory%, l_changedGameFeatureListener%
    Local l_features%, l_sensorFeatureFactory%, jt_0%, jt_1%, l_resourceLoadingLevelFactory%
    l_abeClientInformation = p_abeClientInformation
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_b24e22b54faa2a37))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initGame_3__hOOO(GameInitializationUtil__s_getInstance_0(), l_abeClientInformation, this, AllBinaryGameCanvas__uget_gameInitializationInterfaceFactoryInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameFeatureFactory = GameFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_changedGameFeatureListener = ChangedGameFeatureListener__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isChangedFeature_1__hU(l_changedGameFeatureListener, jgetf_SOUND(l_gameFeatureFactory)) <> 0) Then
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hU(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_81cb3a0f12ced522)), jm_isFeature_1__hU(l_features, jgetf_SOUND(l_gameFeatureFactory)))), this, jr_str(jls_60131293397c9017))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_mediaInit_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hU(l_changedGameFeatureListener, jgetf_SOUND(l_gameFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_sensorFeatureFactory = SensorFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isChangedFeature_1__hU(l_changedGameFeatureListener, jgetf_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isChangedFeature_1__hU(l_changedGameFeatureListener, jgetf_NO_ORIENTATION(l_sensorFeatureFactory)) <> 0)
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_isChangedFeature_1__hU(l_changedGameFeatureListener, jgetf_SIMULATED_ORIENTATION_SENSORS(l_sensorFeatureFactory)) <> 0)
    EndIf
    If jt_1 Then
        jm_remove_1__hU(l_changedGameFeatureListener, jgetf_NO_ORIENTATION(l_sensorFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hU(l_changedGameFeatureListener, jgetf_ORIENTATION_SENSORS(l_sensorFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hU(l_changedGameFeatureListener, jgetf_SIMULATED_ORIENTATION_SENSORS(l_sensorFeatureFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_loadResourceLoadingLevel_1__hU(this, jgetf_LOAD_GAME(l_resourceLoadingLevelFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initApp_1__pO__xAbeClientInformationInterface%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    jm_initConfigurable_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processorInit_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_1__hO(AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this), AllBinaryGameCanvas__uget_gameLayerManager(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_sendNotifications_1__hO(AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this), AllBinaryGameCanvas__uget_gameLayerManager(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initTouch_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initTouch_0%(this%)
    Local l_gameInitializedEvent%, l_resourceLoadingLevelFactory%
    l_gameInitializedEvent = jgetf_EVENT(GameInitializationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setResourceLoadingLevel_1__hU(l_gameInitializedEvent, jgetf_LOAD_TOUCH(l_resourceLoadingLevelFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameInitializedEvent(GameInitializedEventHandler__s_getInstance_0(), l_gameInitializedEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_defaultList_0(AllBinaryGameCanvas__uget_touchButtonFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTouch_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_postInitTouch_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateCurrentTouchInputFactory_1__pO__xBaseTouchInput%(this%, p_nextTouchInput%)
    Local l_nextTouchInput%
    l_nextTouchInput = p_nextTouchInput
    If (l_nextTouchInput <> AllBinaryGameCanvas__uget_currentTouchInputFactory(this)) Then
        AllBinaryGameCanvas__uset_currentTouchInputFactory(this, l_nextTouchInput)
        PreLogUtil__s_put_3__hSOU(jm_toString_0(AllBinaryGameCanvas__uget_currentTouchInputFactory(this)), this, jgetf_UDPATE_CURRENT_TOUCH_INPUT_FACTORY(AllBinaryGameCanvas__uget_gameInputStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_toggle_2__hZU__xboolean_BasicArrayList(AllBinaryGameCanvas__uget_touchButtonFactory(this), jm_isPaused_0(this), jm_getList_0(AllBinaryGameCanvas__uget_currentTouchInputFactory(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateTouch_0%(this%)
    jm_updateTouch_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateTouch2_0%(this%)
    Local l_features%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
        If ((jm_getCurrentLevel_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))) - jm_getStartLevel_0(this)) = 1) Then
            jm_setTouchPaintableP_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_postInitTouch_0%(this%)
    jm_setTouchButtonsPaintable_1__hU(this, TouchButtonsPaintableFactory__s_getInstance_1__hU__xBasicColor(jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateScreenButtonPaintable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_initCommands_1__pO__xCommandListener%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCommandListener_1__hO__xCommandListener(this, l_cmdListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_addCommands_0%(this%)
    Local l_gameCommandsFactory%, l_myCommandsFactory%, l_isOverScan%, jt_0%
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_myCommandsFactory = MyCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DebugFactory__s_getInstance_0() <> NoDebug__s_getInstance_0()) Then
        jm_addCommand_1__hU(this, jgetf_START_TRACE(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_addCommand_1__hU(this, jgetf_RESTART_COMMAND(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_PAUSE_COMMAND(l_myCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_QUIT_COMMAND(l_gameCommandsFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isOverScan = jm_isOverScan_0(jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (J2MEUtil__s_isHTML_0() <> 0) Then
    ElseIf (SWTUtil__sget_isSWT() <> 0) Then
    ElseIf (l_isOverScan = 0) Then
        jt_0 = (jm_isTouch_0(TouchScreenFactory__s_getInstance_0()) <> 0)
        If jt_0 Then
            jt_0 = (jm_isAny_0(InGameFeatures__new_0()) <> 0)
        EndIf
        If jt_0 Then
            jm_addCommand_1__hU(this, InGameOptionsForm__sget_DISPLAY())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_addCommand_1__hS(this, jgetf_SAVE(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addCommand_1__hU(this, jgetf_DISPLAY_LOAD_FORM(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_itemStateChanged_1__pO__xLcduiItem%(this%, p_item%)
    Local l_item%, l_itemLabel%, l_gameFeatureUtil%, jt_0%, l_e%
    l_item = p_item
    Repeat
        l_itemLabel = jm_getLabel_0(l_item)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_ITEM_LABEL(AllBinaryGameCanvas__uget_commonLabels(this))), l_itemLabel)), this, jr_str(jls_af349e97947dec35))
        If (jexc <> 0) Then
            Exit
        EndIf
        If jisa(jclass(l_item), jcid_ChoiceGroup) Then
            l_gameFeatureUtil = GameFeatureUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isExclusive_1__hS(l_gameFeatureUtil, l_itemLabel) <> 0) Then
                jm_updateExclusiveForChoiceGroup_1__hO__xChoiceGroup(l_gameFeatureUtil, l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_updateMultiple_1__hO__xChoiceGroup(l_gameFeatureUtil, l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        jm_process_1__hO(AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this), AllBinaryGameCanvas__uget_gameLayerManager(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateTouch_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateScreenButtonPaintable_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_sendNotifications_1__hO(AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this), AllBinaryGameCanvas__uget_gameLayerManager(this))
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jr_str(jls_af349e97947dec35), l_e)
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
Function AllBinaryGameCanvas__m_updateScreenButtonPaintable_0%(this%)
    jm_updateScreenButtonPaintable_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateScreenButtonPaintable2_0%(this%)
    Local l_features%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_AUTO_HIDE_SHOW_SCREEN_BUTTONS(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
        jm_setTouchPaintableP_1__hO(this, jm_getTouchButtonsPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setStartLevel_1__hU(this, jm_getCurrentLevel_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_SHOW_SCREEN_BUTTONS(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
        jm_setTouchPaintableP_1__hO(this, jm_getTouchButtonsPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_HIDE_SCREEN_BUTTONS(AllBinaryGameCanvas__uget_touchFeatureFactory(this))) <> 0) Then
        jm_setTouchPaintableP_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setTouchPaintableP_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getLayerManager_0%(this%)
    Return AllBinaryGameCanvas__uget_gameLayerManager(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setLayerManager_1__pO__xAllBinaryGameLayerManager%(this%, p_layerManager%)
    Local l_layerManager%
    l_layerManager = p_layerManager
    AllBinaryGameCanvas__uset_gameLayerManager(this, l_layerManager)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isGameOver_0%(this%)
    Return AllBinaryGameCanvas__uget_gameOver(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setGameOver_1__pZ%(this%, p_gameOver%)
    Local l_gameOver%
    l_gameOver = p_gameOver
    AllBinaryGameCanvas__uset_gameOver(this, l_gameOver)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processGameOver_0%(this%)
    PreLogUtil__s_put_3__hSOS(jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_SET_GAME_OVER(AllBinaryGameCanvas__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameOver_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removePauseCommand_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameState_1__hU(this, jgetf_SHOW_END_RESULT_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEndGamePaintable_1__hO(this, jm_getEndGameStatePaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isHighScoreSubmitted_0%(this%)
    Return AllBinaryGameCanvas__uget_highScoreSubmitted(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setHighScoreSubmitted_1__pZ%(this%, p_highScoreSubmitted%)
    Local l_highScoreSubmitted%
    l_highScoreSubmitted = p_highScoreSubmitted
    AllBinaryGameCanvas__uset_highScoreSubmitted(this, l_highScoreSubmitted)
    If (l_highScoreSubmitted <> 0) Then
        jm_setSelectedHighScores_1__hU(AllBinaryGameCanvas__uget_highScoresHelper(this), NullHighScoresSingletonFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_8d3afaefa86dbaa9)), l_highScoreSubmitted)), this, jr_str(jls_ee2822211bd61ec1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getGameState_0%(this%)
    Return AllBinaryGameCanvas__uget_gameState(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setGameState_1__pO__xGameState%(this%, p_gameState%)
    Local l_gameState%
    l_gameState = p_gameState
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_GAME_STATE(AllBinaryGameCanvas__uget_gameStrings(this))), jm_toString_1__hO__xGameState(AllBinaryGameCanvas__uget_stringUtil(this), l_gameState))), this, jgetf_SET_GAME_STATE(AllBinaryGameCanvas__uget_gameStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_gameState(this, l_gameState)
    jm_setStartTimeTNT_0(AllBinaryGameCanvas__uget_gameStateTimeHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateEndGameProcessor_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateGameKeyEventProcessor_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameState_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateGameState_0%(this%)
    Local l_gameAdState%
    l_gameAdState = jm_getCurrentInstance_0(AllBinaryGameCanvas__uget_gameAdStateFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processAdState_2__hOU(l_gameAdState, AllBinaryGameCanvas__uget_gameState(this), jm_getGameType_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryGameCanvas__uget_gameState(this) <> jgetf_PLAYING_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this))) Then
        jm_processPageAdState_0(l_gameAdState)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateGameKeyEventProcessor_0%(this%)
    Local jt_0%
    jt_0 = (jm_getGameState_0(this) <> jgetf_PLAYING_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this)))
    If Not jt_0 Then
        jt_0 = (AllBinaryGameCanvas__uget_isCheating(this) <> 0)
    EndIf
    If jt_0 Then
    Else
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_removeAllGameKeyInputListenersOnBuild_0%(this%)
    jm_removeAllGameKeyInputListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_removeAllGameKeyInputListeners_0%(this%)
    jm_removeAllGameKeyInputListeners_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_removeAllGameKeyInputListeners2_0%(this%)
    Local l_index%, jfirst_N95920%, l_playerGameInput%
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jr_str(jls_e6b76201bd8c0902), this, jr_str(jls_cedfdef87eae5664))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(AllBinaryGameCanvas__uget_localPlayerGameInputList(this)) - 1)
    jfirst_N95920 = 1
    Repeat
        If (Not jfirst_N95920) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N95920 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_playerGameInput = jm_get_1__hI(AllBinaryGameCanvas__uget_localPlayerGameInputList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeKeyInputListener_1__hO__xPlayerGameInput(this, l_playerGameInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeNonAIInputGameKeyEvents_0(l_playerGameInput)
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
Function AllBinaryGameCanvas__m_removeKeyInputListener_1__pO__xPlayerGameInput%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    jm_removeListener_1__hO__xPlayerGameInput(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), l_playerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateEndGameProcessor_0%(this%)
    jm_updateEndGameProcessor_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateEndGameProcessor2_0%(this%)
    Local jt_0%
    jt_0 = (jm_getGameState_0(this) = jgetf_SHOW_END_RESULT_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this)))
    If Not jt_0 Then
        jt_0 = (jm_getGameState_0(this) = jgetf_SHOW_HIGH_SCORE_GAME_STATE(AllBinaryGameCanvas__uget_gameStateFactory(this)))
    EndIf
    If jt_0 Then
        jm_setEndGameProcessor_1__hO(this, AllBinaryGameCanvas__uget_realEndGameProcessor(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setEndGameProcessor_1__hU__xProcessor(this, Processor__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_buildGameInit_1__pZ%(this%, p_isPortion%)
    Local l_isPortion%
    l_isPortion = p_isPortion
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_cleanupGame_0%(this%)
    Local l_progressCanvas%
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_CLEANUP(AllBinaryGameCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, 10, jr_str(jls_fe80e4107279bbcd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(AllBinaryGameCanvas__uget_primaryPlayerQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(AllBinaryGameCanvas__uget_secondaryPlayerQueue(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GameLevelDisplayChangeEventListenersFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_loadResourceLoadingLevel_1__pO__xResourceLoadingLevel%(this%, p_resourceLoadingLevel%)
    Local l_resourceLoadingLevel%, l_gameInitializedEvent%
    l_resourceLoadingLevel = p_resourceLoadingLevel
    l_gameInitializedEvent = jgetf_EVENT(GameInitializationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setResourceLoadingLevel_1__hO__xResourceLoadingLevel(l_gameInitializedEvent, l_resourceLoadingLevel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameInitializedEvent(GameInitializedEventHandler__s_getInstance_0(), l_gameInitializedEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_loadResources_1__pI%(this%, p_level%)
    Local l_level%, l_gameInitializedEvent%
    l_level = p_level
    l_gameInitializedEvent = jgetf_EVENT(GameInitializationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLevel_1__hI(l_gameInitializedEvent, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hO__xGameInitializedEvent(GameInitializedEventHandler__s_getInstance_0(), l_gameInitializedEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_updateColor_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_buildGame_1__pI%(this%, p_portion%)
    Local l_portion%, l_progressCanvas%, l_features%, jt_0%
    l_portion = p_portion
    jm_endRecording_0(AllBinaryGameCanvas__uget_screenCapture(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_startRecording_0(AllBinaryGameCanvas__uget_screenCapture(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, l_portion, jr_str(jls_d74c67d1ef8eb30c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllGameKeyInputListenersOnBuild_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTouch_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, l_portion, jr_str(jls_b9df2b066ddec8cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fetchHighScores_2__hUO(AllBinaryGameCanvas__uget_highScoresFactoryInterface(this), jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), AllBinaryGameCanvas__uget_highScoresHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHighScoresPaintable_1__hU__xPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, l_portion, jr_str(jls_d3afe83255f0cdda))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_2__hUO(jm_getEndGameInfoP_0(this), jm_getGameInfo_0(jm_getLayerManager_0(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_isSingleKeyRepeatableProcessing(this, jm_isFeature_1__hU(l_features, jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameOver_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, l_portion, jr_str(jls_a564aca60e479f0a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateColor_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(jm_getStartIntermissionPaintable_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isRunningInAnotherThread_0(this) = 0) Then
        Return 0
    EndIf
    jm_addNormalPortion_2__hIS(l_progressCanvas, l_portion, jr_str(jls_59003a757f256678))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isMainCanvas_0(this) <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isInitialized_0(this) = 0)
    EndIf
    If jt_0 Then
        If (jm_isFeature_1__hU(l_features, jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0())) <> 0) Then
            If (jm_getCustomCommandListener_0(this) <> 0) Then
                jm_end_0(l_progressCanvas)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        Else
            jm_end_0(l_progressCanvas)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_setInitialized_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getCustomCommandListener_0(this) = NullCommandListener__sget_NULL_COMMAND_LISTENER()) Then
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jr_str(jls_5203dd6345142fc1), this, AllBinaryGameCanvas__uget_BUILD_GAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_showGamePaintable_0(AllBinaryGameCanvas__uget_gameCanvasStartListener(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jr_str(jls_f2698a3fedfe7790), this, AllBinaryGameCanvas__uget_BUILD_GAME(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setBasicColorP_1__hU__xBasicColor(AllBinaryGameCanvas__uget_colorFillPaintable(this), jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_buildGame_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_buildGame2_0%(this%)
    Local l_playerGameInput%, l_index%, jfirst_N98516%
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_appendint_1__hI(jm_append_1__hU(StringMaker__new_0(), jgetf_ENABLE_PLAYER_GAME_INPUTS(AllBinaryGameCanvas__uget_gameInputStrings(this))), jm_size_0(AllBinaryGameCanvas__uget_localPlayerGameInputList(this)))), this, AllBinaryGameCanvas__uget_BUILD_GAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_playerGameInput = 0
    l_index = (jm_size_0(AllBinaryGameCanvas__uget_localPlayerGameInputList(this)) - 1)
    jfirst_N98516 = 1
    Repeat
        If (Not jfirst_N98516) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N98516 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_playerGameInput = jm_get_1__hI(AllBinaryGameCanvas__uget_localPlayerGameInputList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hU(StringMaker__new_0(), jgetf_ENABLE_PLAYER_GAME_INPUT(AllBinaryGameCanvas__uget_gameInputStrings(this))), jm_toString_0(l_playerGameInput))), this, AllBinaryGameCanvas__uget_BUILD_GAME(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeNonAIInputGameKeyEvents_0(l_playerGameInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addKeyInputListener_1__hO__xPlayerGameInput(this, l_playerGameInput)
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
Function AllBinaryGameCanvas__m_addKeyInputListener_1__pO__xPlayerGameInput%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    jm_addListenerForPlayer_2__hOU(GameKeyEventHandler__s_getInstance_0(), l_playerGameInput, jm_getPlayerInputId_0(l_playerGameInput))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setGameCanvasStartListener_1__pO__xDemoPaintableInterface%(this%, p_gameCanvasStartListener%)
    Local l_gameCanvasStartListener%
    l_gameCanvasStartListener = p_gameCanvasStartListener
    AllBinaryGameCanvas__uset_gameCanvasStartListener(this, l_gameCanvasStartListener)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_loadState_0%(this%)
    Local l_hashtable%, jt_0%, l_levelAsString%, l_level%, l_gameInfo%
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_START(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_LOAD(AllBinaryGameCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_getLoadStateHashtable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_hashtable <> 0)
    If jt_0 Then
        jt_0 = (jm_size_0(l_hashtable) > 0)
    EndIf
    If jt_0 Then
        l_levelAsString = jm_get_1__hO__xAny(l_hashtable, GameInfo__sget_LEVEL_NAME())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_level = jm_intValue_0(Integer__s_valueOfString_1(l_levelAsString))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gameInfo = jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setCurrentLevel_1__hI(l_gameInfo, l_level)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getLoadStateHashtable_0%(this%)
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(AllBinaryGameCanvas__uget_commonLabels(this))), jm_toString_1__hO(AllBinaryGameCanvas__uget_stringUtil(this), AllBinaryGameCanvas__uget_hashtable(this)))), this, jr_str(jls_ed232145ede1066d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryGameCanvas__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setLoadStateHashtable_1__pO__xABHashtable%(this%, p_hashtable%)
    Local l_hashtable%
    l_hashtable = p_hashtable
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(AllBinaryGameCanvas__uget_commonLabels(this))), jm_toString_1__hO__xABHashtable(AllBinaryGameCanvas__uget_stringUtil(this), l_hashtable))), this, jr_str(jls_06a31f00305967e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryGameCanvas__uset_hashtable(this, l_hashtable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getCurrentStateHashtable_0%(this%)
    Local l_hashtable%, l_level%
    l_hashtable = jm_createHashtable_0(AllBinaryGameCanvas__uget_stdUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_level = jm_getCurrentLevel_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_hashtable, jm_toString_0(GameInfo__sget_LEVEL_NAME()), jr_strOfLong(l_level))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_aa3129515d500b83)), jm_toString_1__hO__xABHashtable(AllBinaryGameCanvas__uget_stringUtil(this), l_hashtable))), this, jr_str(jls_97fa66c46c50a88b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_paintGameOver_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(AllBinaryGameCanvas__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_draw_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_2__hOU__xGraphics_BasicColor(AllBinaryGameCanvas__uget_basicSetColorUtil(this), l_graphics, jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_gameSpecificPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_clear_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_paint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(AllBinaryGameCanvas__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextRefresh_0(AllBinaryGameCanvas__uget_baseGameStatistics(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_draw_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_menuPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_progressPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_paintThreed_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processEndLevelIntermissionGameState_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_nonBotPaint_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_endGamePaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_intermissionPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintIntermission_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(AllBinaryGameCanvas__uget_touchPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_paintIntermission_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyReleased_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyReleasedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyRepeated_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyRepeatedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    jm_keyPressedByDevice_2__hII(AllBinaryGameCanvas__uget_inputProcessor(this), l_keyCode, l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyRepeatedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    If (AllBinaryGameCanvas__uget_isSingleKeyRepeatableProcessing(this) <> 0) Then
        jm_keyPressedByDevice_2__hII(AllBinaryGameCanvas__uget_inputProcessor(this), l_keyCode, l_deviceId)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_keyReleasedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    jm_keyReleasedByDevice_3__hOII(AllBinaryGameCanvas__uget_inputProcessor(this), this, l_keyCode, l_deviceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_handleRawKey_3__pIIZ%(this%, p_keyCode%, p_deviceId%, p_repeated%)
    Local l_keyCode%, l_deviceId%, l_repeated%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    l_repeated = p_repeated
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_endProgress_1__pZ%(this%, p_isProgress%)
    Local l_isProgress%, l_portion%, jt_0%, l_myCommandsFactory%, l_progressCanvas%
    l_isProgress = p_isProgress
    l_portion = 30
    jt_0 = (l_isProgress <> 0)
    If jt_0 Then
        jt_0 = (jm_isMainCanvas_0(this) <> 0)
    EndIf
    If jt_0 Then
        l_myCommandsFactory = MyCommandsFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_start_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_commandAction_2__hUO(jm_getCustomCommandListener_0(this), jgetf_SET_DISPLAYABLE(l_myCommandsFactory), l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_portion = 4
    EndIf
    Return l_portion
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processPlayingGame_0%(this%)
    jm_update_0(AllBinaryGameCanvas__uget_cheatProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(jm_getInputSensor_0(AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(AllBinaryGameCanvas__uget_gameInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(AllBinaryGameCanvas__uget_gameLayerManager(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(AllBinaryGameCanvas__uget_startIntermissionProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_threadInit_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_processGame_0%(this%)
    RunnableCanvas__m_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AllBinaryMediaManager__s_update_0() <> 0) Then
        If (jm_process_0(AllBinaryGameCanvas__uget_primaryPlayerQueue(this)) = 0) Then
            jm_process_0(AllBinaryGameCanvas__uget_secondaryPlayerQueue(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jm_process_0(AllBinaryGameCanvas__uget_mainStateProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processInputList_0(AllBinaryGameCanvas__uget_menuInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(AllBinaryGameCanvas__uget_endGameProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextFrame_0(AllBinaryGameCanvas__uget_baseGameStatistics(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_notifyDonePainting_0%(this%)
    jm_notifyObject_1__hO(AllBinaryGameCanvas__uget_threadObjectUtil(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_shouldWait_0%(this%)
    Local l_features%, l_openGLImageSpecificFactory%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (AndroidUtil__s_isAndroid_0() <> 0) Then
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_OPENGL_2D(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0) Then
    Else
        If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0) Then
            l_openGLImageSpecificFactory = OpenGLImageSpecificFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            While (jgetf_updating(l_openGLImageSpecificFactory) <> 0)
                Thread__s_sleep_1__hL(AllBinaryGameCanvas__uget_YIELD_SLEEP(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_run_0%(this%)
    Local l_progressCanvas%, l_gameAdState%, jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_START_RUNNABLE(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_94609fbd4910742a))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCurrentThread_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setRunning_1__hZ(this, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCustomCommandListener_0(this) = NullCommandListener__sget_NULL_COMMAND_LISTENER()) Then
            Thread__s_sleep_1__hL(AllBinaryGameCanvas__uget_YIELD_SLEEP(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_shouldWait_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_threadInit_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getCustomCommandListener_0(this) = NullCommandListener__sget_NULL_COMMAND_LISTENER()) Then
            Thread__s_sleep_1__hL(AllBinaryGameCanvas__uget_YIELD_SLEEP(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_open_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameAdState = jm_getCurrentInstance_0(AllBinaryGameCanvas__uget_gameAdStateFactory(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_0(l_gameAdState)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setGameIsReady_1__hZ(l_gameAdState, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_run_1__hO(AllBinaryGameCanvas__uget_gameBehavior(this), this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_END_RUNNABLE(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)), l_e)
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
Function AllBinaryGameCanvas__m_run2_0%(this%)
    Local l_features%, jt_0%, l_currentDisplayableFactory%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0)
    If Not jt_0 Then
        jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
    EndIf
    If jt_0 Then
        If (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0) Then
            jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_getName_0(jgetf_OPENGL_AS_GAME_THREAD(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (J2MEUtil__s_isHTML_0() <> 0) Then
            jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jgetf_HTML(GraphicsStrings__s_getInstance_0()), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunnable_1__hO(l_currentDisplayableFactory, AllBinaryGameCanvas__uget_gameRunnable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setDisplayable_1__hO(l_currentDisplayableFactory, this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_onResume_0(OpenGLThreadUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0) Then
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jm_getName_0(jgetf_OPENGL_AND_GAME_HAVE_DIFFERENT_THREADS(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_onResume_0(OpenGLThreadUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        While (jm_isRunning_0(this) <> 0)
            jm_run3_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_end_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(AllBinaryGameCanvas__uget_logUtil(this), jr_str(jls_a7edf9de01c324fd), this, jgetf_RUN(AllBinaryGameCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        While (jm_isRunning_0(this) <> 0)
            jm_run3_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_end_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_run3_0%(this%)
    jm_setStartTime_1__hU(AllBinaryGameCanvas__uget_loopTimeHelper(this), jm_setStartTime_0(AllBinaryGameCanvas__uget_gameTickTimeDelayHelper(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_update_0(AllBinaryGameCanvas__uget_gameTickDisplayInfoSingleton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processGame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processLoopSleep_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%, l_features%, jt_0%, l_currentDisplayableFactory%, jt_1%, l_e%
    l_running = p_running
    RunnableCanvas__m_setRunning_1__hZ(this, l_running)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_running <> 0) Then
        Else
            jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(AllBinaryGameCanvas__uget_openGLFeatureFactory(this))) <> 0)
            If Not jt_0 Then
                jt_0 = (SWTUtil__sget_isSWT() <> 0)
            EndIf
            If jt_0 Then
                If (jm_getGameType_0(jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))) <> jgetf_BOT(AllBinaryGameCanvas__uget_gameTypeFactory(this))) Then
                    l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_clearRunnable_0(l_currentDisplayableFactory)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_end_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOUU(AllBinaryGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(AllBinaryGameCanvas__uget_commonStrings(this)), this, AllBinaryGameCanvas__uget_SET_RUNNING(this), l_e)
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
Function AllBinaryGameCanvas__m_end_0%(this%)
    jm_endRecording_0(AllBinaryGameCanvas__uget_screenCapture(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(AllBinaryGameCanvas__uget_baseGameStatistics(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_toString_0(AllBinaryGameCanvas__uget_baseGameStatistics(this))), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(AllBinaryGameCanvas__uget_baseGameStatistics(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), AllBinaryGameCanvas__uget_cheatProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllGameKeyInputListeners_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_endGameThread_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_endGameThread_0%(this%)
    Local l_gameAdState%
    jm_removeListener_1__hO(DisplayChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GameLevelDisplayChangeEventListenersFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(AllBinaryGameCanvas__uget_gameAdStateFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_notPlayingAdState_0(l_gameAdState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_createHighScore_1__pL%(this%, p_score%)
    Local l_score%, l_gameInfo%
    l_score = p_score
    l_gameInfo = jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScore__new_4(0, jr_str(jls_b50339a10e1de285), GameInfo__new_5(jm_getGameType_0(l_gameInfo), jm_getGameMode_0(l_gameInfo), jgetf_PLAYER_TYPE_ONE(PlayerTypesFactory__s_getInstance_0()), 0, 0), l_score)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setHighScore_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean%(this%, p_abeClientInformation%, p_name%, p_score%, p_autoSubmit%, p_isLast%)
    Local l_abeClientInformation%, l_name%, l_score%, l_autoSubmit%, l_isLast%
    l_abeClientInformation = p_abeClientInformation
    l_name = p_name
    l_score = p_score
    l_autoSubmit = p_autoSubmit
    l_isLast = p_isLast
    jm_setHighScore_6__hOOSLZZ(AllBinaryGameCanvas__uget_gameBehavior(this), l_abeClientInformation, this, l_name, l_score, l_autoSubmit, l_isLast)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setHighScore2_5__pOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean%(this%, p_abeClientInformation%, p_name%, p_score%, p_autoSubmit%, p_isLast%)
    Local l_abeClientInformation%, l_name%, l_score%, l_autoSubmit%, l_isLast%, l_highScore%
    Local l_textBox%
    l_abeClientInformation = p_abeClientInformation
    l_name = p_name
    l_score = p_score
    l_autoSubmit = p_autoSubmit
    l_isLast = p_isLast
    l_highScore = jm_createHighScore_1__hL(this, l_score)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_textBox = HighScoreTextBox__new_9(AllBinaryGameCanvas__uget_highScoresFactoryInterface(this), AllBinaryGameCanvas__uget_highScoresHelper(this), l_abeClientInformation, jm_getGameInfo_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getCustomCommandListener_0(this), l_name, l_highScore, jm_getBackgroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)), jm_getForegroundBasicColor_0(AllBinaryGameCanvas__uget_gameLayerManager(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isLast <> 0) Then
        jm_commandAction_2__hUO(jm_getCustomCommandListener_0(this), jgetf_SET_MENU_DISPLAYABLE(GameCommandsFactory__s_getInstance_0()), l_textBox)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_autoSubmit <> 0) Then
        jm_runTask_1__hO__xSaveHighScoreRunnable(SecondaryThreadPool__s_getInstance_0(), SaveHighScoreRunnable__new_2(l_isLast, l_textBox))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getGameStateTimeHelper_0%(this%)
    Return AllBinaryGameCanvas__uget_gameStateTimeHelper(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setInitialized_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    AllBinaryGameCanvas__uset_initialized(this, l_initialized)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isInitialized_0%(this%)
    Return AllBinaryGameCanvas__uget_initialized(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getSourceId_0%(this%)
    Return AllBinaryGameCanvas__sget_id()
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setProgressPaintable_1__pO__xPaintableInterface%(this%, p_paintable%)
    Local l_paintable%
    l_paintable = p_paintable
    AllBinaryGameCanvas__uset_progressPaintable(this, l_paintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getStartIntermissionInterface_0%(this%)
    Return AllBinaryGameCanvas__uget_startIntermissionInterface(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getEndLevelIntermissionInterface_0%(this%)
    Return AllBinaryGameCanvas__uget_endLevelIntermissionInterface(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setTouchPaintableP_1__pO__xPaintable%(this%, p_paintable%)
    Local l_paintable%
    l_paintable = p_paintable
    AllBinaryGameCanvas__uset_touchPaintable(this, l_paintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getTouchPaintableP_0%(this%)
    Return AllBinaryGameCanvas__uget_touchPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setEndGamePaintable_1__pO__xPaintable%(this%, p_endGamePaintable%)
    Local l_endGamePaintable%
    l_endGamePaintable = p_endGamePaintable
    AllBinaryGameCanvas__uset_endGamePaintable(this, l_endGamePaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getEndGamePaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_endGamePaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setIntermissionPaintable_1__pO__xPaintable%(this%, p_intermissionPaintable%)
    Local l_intermissionPaintable%
    l_intermissionPaintable = p_intermissionPaintable
    AllBinaryGameCanvas__uset_intermissionPaintable(this, l_intermissionPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getIntermissionPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_intermissionPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getEndGameInfoP_0%(this%)
    Return AllBinaryGameCanvas__uget_endGameInfo(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setHighScoresPaintable_1__pO__xPaintable%(this%, p_highScoresPaintable%)
    Local l_highScoresPaintable%
    l_highScoresPaintable = p_highScoresPaintable
    AllBinaryGameCanvas__uset_highScoresPaintable(this, l_highScoresPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getHighScoresPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_highScoresPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getRealHighScoresPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_realHighScoresPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_clearPlayerGameInputList_0%(this%)
    Local l_playerGameInput%, l_index%, jfirst_N107915%
    l_playerGameInput = 0
    l_index = (jm_size_0(AllBinaryGameCanvas__uget_localPlayerGameInputList(this)) - 1)
    jfirst_N107915 = 1
    Repeat
        If (Not jfirst_N107915) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N107915 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_playerGameInput = jm_get_1__hI(AllBinaryGameCanvas__uget_localPlayerGameInputList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xPlayerGameInput(AllBinaryGameCanvas__uget_gameKeyEventHandler(this), l_playerGameInput)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(AllBinaryGameCanvas__uget_localPlayerGameInputList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_addPlayerGameInput_1__pO__xPlayerGameInput%(this%, p_playerGameInput%)
    Local l_playerGameInput%
    l_playerGameInput = p_playerGameInput
    jm_add_1__hO__xPlayerGameInput(AllBinaryGameCanvas__uget_localPlayerGameInputList(this), l_playerGameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setMenuInputProcessor_1__pO__xBasicMenuInputProcessor%(this%, p_menuInputProcessor%)
    Local l_menuInputProcessor%
    l_menuInputProcessor = p_menuInputProcessor
    AllBinaryGameCanvas__uset_menuInputProcessor(this, l_menuInputProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getMenuInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_menuInputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getMenuForm_0%(this%)
    Return AllBinaryGameCanvas__uget_menuForm(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setMenuForm_1__pO__xScrollSelectionForm%(this%, p_menuForm%)
    Local l_menuForm%
    l_menuForm = p_menuForm
    AllBinaryGameCanvas__uset_menuForm(this, l_menuForm)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getStartLevel_0%(this%)
    Return AllBinaryGameCanvas__uget_startLevel(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setStartLevel_1__pI%(this%, p_startLevel%)
    Local l_startLevel%
    l_startLevel = p_startLevel
    AllBinaryGameCanvas__uset_startLevel(this, l_startLevel)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setTouchButtonsPaintable_1__pO__xPaintable%(this%, p_touchButtonsPaintable%)
    Local l_touchButtonsPaintable%
    l_touchButtonsPaintable = p_touchButtonsPaintable
    AllBinaryGameCanvas__uset_touchButtonsPaintable(this, l_touchButtonsPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getTouchButtonsPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_touchButtonsPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setGameInputProcessor_1__pO__xProcessor%(this%, p_gameInputProcessor%)
    Local l_gameInputProcessor%
    l_gameInputProcessor = p_gameInputProcessor
    AllBinaryGameCanvas__uset_gameInputProcessor(this, l_gameInputProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getGameInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_gameInputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setEndGameProcessor_1__pO__xProcessor%(this%, p_endGameProcessor%)
    Local l_endGameProcessor%
    l_endGameProcessor = p_endGameProcessor
    AllBinaryGameCanvas__uset_endGameProcessor(this, l_endGameProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getEndGameProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_endGameProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setEndGameStatePaintable_1__pO__xPaintable%(this%, p_endGameStatePaintable%)
    Local l_endGameStatePaintable%
    l_endGameStatePaintable = p_endGameStatePaintable
    AllBinaryGameCanvas__uset_endGameStatePaintable(this, l_endGameStatePaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getEndGameStatePaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_endGameStatePaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setNonBotPaintableP_1__pO__xPaintable%(this%, p_nonBotPaintable%)
    Local l_nonBotPaintable%
    l_nonBotPaintable = p_nonBotPaintable
    AllBinaryGameCanvas__uset_nonBotPaintable(this, l_nonBotPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getNonBotPaintableP_0%(this%)
    Return AllBinaryGameCanvas__uget_nonBotPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setStartIntermissionPaintable_1__pO__xInitUpdatePaintable%(this%, p_startIntermissionPaintable%)
    Local l_startIntermissionPaintable%
    l_startIntermissionPaintable = p_startIntermissionPaintable
    AllBinaryGameCanvas__uset_startIntermissionPaintable(this, l_startIntermissionPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getStartIntermissionPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_startIntermissionPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setMainStateProcessor_1__pO__xProcessor%(this%, p_mainStateProcessor%)
    Local l_mainStateProcessor%
    l_mainStateProcessor = p_mainStateProcessor
    AllBinaryGameCanvas__uset_mainStateProcessor(this, l_mainStateProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getMainStateProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_mainStateProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setProcessGameProcessor_1__pO__xProcessor%(this%, p_processGameProcessor%)
    Local l_processGameProcessor%
    l_processGameProcessor = p_processGameProcessor
    AllBinaryGameCanvas__uset_processGameProcessor(this, l_processGameProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getProcessGameProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_processGameProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setOpenMenuPaintable_1__pO__xPaintable%(this%, p_openMenuPaintable%)
    Local l_openMenuPaintable%
    l_openMenuPaintable = p_openMenuPaintable
    AllBinaryGameCanvas__uset_openMenuPaintable(this, l_openMenuPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getOpenMenuPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_openMenuPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setPopupMenuInputProcessor_1__pO__xBasicMenuInputProcessor%(this%, p_popupMenuInputProcessor%)
    Local l_popupMenuInputProcessor%
    l_popupMenuInputProcessor = p_popupMenuInputProcessor
    AllBinaryGameCanvas__uset_popupMenuInputProcessor(this, l_popupMenuInputProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getPopupMenuInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_popupMenuInputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getSensorGameUpdateProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_sensorGameUpdateProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getRawGameInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_rawGameInputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getRawInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_rawInputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setInputProcessor_1__pO__xInputProcessor%(this%, p_inputProcessor%)
    Local l_inputProcessor%
    l_inputProcessor = p_inputProcessor
    AllBinaryGameCanvas__uset_inputProcessor(this, l_inputProcessor)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getInputProcessor_0%(this%)
    Return AllBinaryGameCanvas__uget_inputProcessor(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setMenuPaintable_1__pO__xPaintable%(this%, p_menuPaintable%)
    Local l_menuPaintable%
    l_menuPaintable = p_menuPaintable
    AllBinaryGameCanvas__uset_menuPaintable(this, l_menuPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getMenuPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_menuPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setFormPaintable_1__pO__xPaintable%(this%, p_formPaintable%)
    Local l_formPaintable%
    l_formPaintable = p_formPaintable
    AllBinaryGameCanvas__uset_formPaintable(this, l_formPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getFormPaintable_0%(this%)
    Return AllBinaryGameCanvas__uget_formPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_setGameSpecificPaintableP_1__pO__xPaintable%(this%, p_gameSpecificPaintable%)
    Local l_gameSpecificPaintable%
    l_gameSpecificPaintable = p_gameSpecificPaintable
    AllBinaryGameCanvas__uset_gameSpecificPaintable(this, l_gameSpecificPaintable)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getGameSpecificPaintableP_0%(this%)
    Return AllBinaryGameCanvas__uget_gameSpecificPaintable(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isSingleThread_0%(this%)
    Local jt_0%
    jt_0 = (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0)
    If Not jt_0 Then
        jt_0 = (SWTUtil__sget_isSWT() <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isRunningInAnotherThread_0%(this%)
    Local l_features%, l_openGLFeatureFactory%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory)) <> 0) Then
        Return 1
    Else
        Return jm_isRunning_0(this)
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getType_0%(this%)
    Return AllBinaryGameCanvas__sget_TYPE()
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_getTitle_0%(this%)
    Return RunnableCanvas__m_getTitle_0(this)
    Return 0
    Return 0
End Function
Function AllBinaryGameCanvas__m_isPaused_0%(this%)
    Return RunnableCanvas__m_isPaused_0(this)
    Return 0
    Return 0
End Function
; jstr jls_06a31f00305967e0 "setLoadStateHashtable"
; jstr jls_3aef6af1dada00c8 "Buffering is disabled"
; jstr jls_5203dd6345142fc1 "Show Game Paintable in DemoCanvas Thread"
; jstr jls_59003a757f256678 "Finishing..."
; jstr jls_60131293397c9017 "initConfigurable"
; jstr jls_6ea6c0d4d364d5a1 "buildGame"
; jstr jls_81cb3a0f12ced522 "Sound Changing To: "
; jstr jls_8d3afaefa86dbaa9 "isHighScoreSubmitted: "
; jstr jls_94609fbd4910742a "Game Thread"
; jstr jls_97fa66c46c50a88b "getCurrentStateHashtable"
; jstr jls_9d93cf14828758fe "initMenu"
; jstr jls_a564aca60e479f0a "Finishing.."
; jstr jls_a7edf9de01c324fd "this thread"
; jstr jls_aa3129515d500b83 "End: "
; jstr jls_af349e97947dec35 "itemStateChanged"
; jstr jls_b24e22b54faa2a37 "Setting Configurables"
; jstr jls_b50339a10e1de285 "NONE"
; jstr jls_b9df2b066ddec8cf "High Scores"
; jstr jls_c32096199f6ed288 "XXX Not Buffering Causes Concurrency Issues XXX"
; jstr jls_cedfdef87eae5664 "removeAllGameKeyInputListeners"
; jstr jls_d3afe83255f0cdda "Finishing."
; jstr jls_d74c67d1ef8eb30c "Generic Build"
; jstr jls_e6b76201bd8c0902 "Remove PlayerInput Listeners"
; jstr jls_ed232145ede1066d "getLoadStateHashtable"
; jstr jls_ee2822211bd61ec1 "setHighScoreSubmitted"
; jstr jls_f2698a3fedfe7790 "No GameCanvasStartListener"
; jstr jls_fe80e4107279bbcd "Cleaning Up"

