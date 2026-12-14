; jpackage org.allbinary.game.displayable.canvas
; jclass DemoCanvas extends RunnableCanvas implements GameCanvasRunnableInterface MenuListener DisplayChangeEventListener DemoPaintableInterface
; jfield DemoCanvas basicColorFactory myCommandsFactory gameAdStateFactory gameInputStrings gameStateFactory threadFactoryUtil formUtil fullscreenPaintable basicGameDemoPaintable specialAnimationInterface paintedSpecialAnimationInterface fullScreenUtil gameCanvas highScoresHelper realHighScoresPaintable highScoresPaintable state canvasThread timeDelayHelper basicColor abeClientInformation highScoresFactoryInterface menuInputProcessor menuForm gameInitializationInterfaceFactoryInterface initialized demoGameRunnable defaultPaintableInterface paintableInterface overlayPaintable progressPaintable tempWait inputToGameKeyMapping gameRunnable isSingleKeyRepeatableProcessing NONE gameKeyEventFactory lastKeyNotMapped SET_STATE baseGameStatistics
Global DemoCanvas__sinit% = 0
Global DemoCanvas__sv_id% = 0
Function DemoCanvas__sget_id%()
    DemoCanvas__clinit()
    Return DemoCanvas__sv_id
    Return 0
End Function
Function DemoCanvas__sset_id%(v%)
    DemoCanvas__clinit()
    DemoCanvas__sv_id = v
    Return v
    Return 0
End Function
Global DemoCanvas__sv_BOT_GAME_STATS% = 0
Function DemoCanvas__sget_BOT_GAME_STATS%()
    DemoCanvas__clinit()
    Return DemoCanvas__sv_BOT_GAME_STATS
    Return 0
End Function
Function DemoCanvas__sset_BOT_GAME_STATS%(v%)
    DemoCanvas__clinit()
    DemoCanvas__sv_BOT_GAME_STATS = v
    Return v
    Return 0
End Function
Global DemoCanvas__sv_TYPE% = 0
Function DemoCanvas__sget_TYPE%()
    DemoCanvas__clinit()
    Return DemoCanvas__sv_TYPE
    Return 0
End Function
Function DemoCanvas__sset_TYPE%(v%)
    DemoCanvas__clinit()
    DemoCanvas__sv_TYPE = v
    Return v
    Return 0
End Function
Function DemoCanvas__clinit%()
    If (DemoCanvas__sinit <> 0) Then
        Return 0
    EndIf
    DemoCanvas__sinit = 1
    RunnableCanvas__clinit()
    DemoCanvas__sv_id = 0
    DemoCanvas__sv_BOT_GAME_STATS = jr_str(jls_9bcc95636d813051)
    DemoCanvas__sv_TYPE = 3
    Return 0
    Return 0
End Function
Function DemoCanvas__initFields%(this%)
    DemoCanvas__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_myCommandsFactory(this, MyCommandsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameAdStateFactory(this, GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_threadFactoryUtil(this, ThreadFactoryUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_formUtil(this, FormUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_fullscreenPaintable(this, jgetf_paintable(FullScreenPaintableFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_basicGameDemoPaintable(this, StatePaintableFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_specialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_paintedSpecialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_fullScreenUtil(this, FullScreenUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameCanvas(this, NullGameCanvas__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_highScoresHelper(this, HighScoresHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_realHighScoresPaintable(this, HighScoresPaintable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_state(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_canvasThread(this, NullThread__sget_NULL_THREAD())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_timeDelayHelper(this, TimeDelayHelper__new_1(6000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_basicColor(this, jgetf_RED(DemoCanvas__uget_basicColorFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_menuInputProcessor(this, NoMenuInputProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_menuForm(this, ScrollSelectionForm__s_getNullScrollSelectionForm_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_defaultPaintableInterface(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_paintableInterface(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_progressPaintable(this, ProgressCanvasFactory__s_getLazyInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_tempWait(this, jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_inputToGameKeyMapping(this, jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameRunnable(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_isSingleKeyRepeatableProcessing(this, jm_isFeature_1__hU(Features__s_getInstance_0(), jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameKeyEventFactory(this, GameKeyEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_lastKeyNotMapped(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_SET_STATE(this, jr_str(jls_075363380323b479))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_baseGameStatistics(this, GameStatisticsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__init_7%(this%, p_abeClientInformation%, p_commandListener%, p_highScoresFactoryInterface%, p_paintable%, p_overlayPaintable%, p_gameInitializationInterfaceFactoryInterface%, p_isContinue%)
    Local l_abeClientInformation%, l_commandListener%, l_highScoresFactoryInterface%, l_paintable%
    Local l_overlayPaintable%, l_gameInitializationInterfaceFactoryInterface%, l_isContinue%
    l_abeClientInformation = p_abeClientInformation
    l_commandListener = p_commandListener
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_paintable = p_paintable
    l_overlayPaintable = p_overlayPaintable
    l_gameInitializationInterfaceFactoryInterface = p_gameInitializationInterfaceFactoryInterface
    l_isContinue = p_isContinue
    RunnableCanvas__init_3(this, l_commandListener, jgetf_DEFAULT_CHILD_NAME_LIST(CurrentDisplayableFactory__s_getInstance_0()), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__initFields(this)
    DemoCanvas__uset_abeClientInformation(this, l_abeClientInformation)
    jm_setWait_1__hI(this, jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameInitializationInterfaceFactoryInterface(this, l_gameInitializationInterfaceFactoryInterface)
    jm_initDemo_3__hOOO(GameInitializationUtil__s_getInstance_0(), l_abeClientInformation, this, l_gameInitializationInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hZ(ResizableListenerHandler__s_getInstance_0(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_overlayPaintable(this, l_overlayPaintable)
    DemoCanvas__uset_highScoresFactoryInterface(this, l_highScoresFactoryInterface)
    jm_setDefaultPaintableInterface_1__hO__xPaintable(this, l_paintable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaintableInterface_1__hO(this, jm_getDefaultPaintableInterface_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_isContinue <> 0) Then
        jm_addCommand_1__hU(this, jgetf_CONTINUE_COMMAND(GameCommandsFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_SOUND(GameFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_mediaInit_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    DemoCanvas__uset_demoGameRunnable(this, DemoGameStartupRunnable__new_1(this))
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
Function DemoCanvas__new_7%(p_abeClientInformation%, p_commandListener%, p_highScoresFactoryInterface%, p_paintable%, p_overlayPaintable%, p_gameInitializationInterfaceFactoryInterface%, p_isContinue%)
    Local this%
    DemoCanvas__clinit()
    this = jnew(jcid_DemoCanvas, jsize_DemoCanvas)
    DemoCanvas__init_7(this, p_abeClientInformation, p_commandListener, p_highScoresFactoryInterface, p_paintable, p_overlayPaintable, p_gameInitializationInterfaceFactoryInterface, p_isContinue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoCanvas__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, l_scrollSelectionForm%, l_formType%, l_rectangle%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(DemoCanvas__uget_commonLabels(this))), jm_toString_0(DemoCanvas__uget_displayInfo(this)))), this, jgetf_ON_DISPLAY_CHANGE_EVENT(DemoCanvas__uget_canvasStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scrollSelectionForm = jm_getMenuForm_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_scrollSelectionForm <> 0) Then
            l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rectangle = jm_createFormRectangle_0(DemoCanvas__uget_formUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle, l_formType)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_init_0(DemoCanvas__uget_overlayPaintable(this))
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
        jm_put_4__hSOSU(DemoCanvas__uget_logUtil(this), jgetf_EXCEPTION(DemoCanvas__uget_commonStrings(this)), this, jgetf_ON_DISPLAY_CHANGE_EVENT(DemoCanvas__uget_canvasStrings(this)), l_e)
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
Function DemoCanvas__m_getCustomCommands_0%(this%)
    Local l_gameCommandsFactory%, jt_0%, l_commandArray%, l_commandList%, l_inApplicationPurchaseFactory%
    Local l_list%, jt_1%, l_isOverScan%, jt_2%, l_e%
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (J2MEUtil__s_isHTML_0() <> 0) Then
        jt_0 = jr_newArray(4)
        jr_aput(jt_0, 0, jgetf_START_COMMAND(l_gameCommandsFactory))
        jr_aput(jt_0, 1, jgetf_DISPLAY(HighScoreCommands__s_getInstance_0()))
        jr_aput(jt_0, 2, GameInputMappingCanvas__sget_DISPLAY())
        jr_aput(jt_0, 3, jgetf_DISPLAY_ABOUT(l_gameCommandsFactory))
        l_commandArray = jt_0
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_commandArray
    Else
        l_commandList = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_commandList, jgetf_START_COMMAND(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_inApplicationPurchaseFactory = InApplicationPurchaseFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isEnabled_0(l_inApplicationPurchaseFactory) <> 0) Then
            l_list = jm_getList_0(LockableFeatureFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
            jt_1 = (jm_size_0(l_list) > 0)
            If jt_1 Then
                jt_1 = (jm_isPurchased_1__hO__xLockableFeature(l_inApplicationPurchaseFactory, jm_get_1__hI(l_list, 0)) = 0)
            EndIf
            If jt_1 Then
                jm_add_1__hU(l_commandList, jgetf_BUY_COMMAND(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
        jm_add_1__hU(l_commandList, jgetf_DISPLAY(HighScoreCommands__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Repeat
            l_isOverScan = jm_isOverScan_0(jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (SWTUtil__sget_isSWT() <> 0) Then
                jm_add_1__hU(l_commandList, GameInputMappingCanvas__sget_DISPLAY())
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (l_isOverScan = 0) Then
                jm_add_1__hU(l_commandList, jgetf_DISPLAY_OPTIONS(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(l_commandList, jgetf_DISPLAY_LOAD_FORM(l_gameCommandsFactory))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(l_commandList, GameInputMappingCanvas__sget_DISPLAY())
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Exit
        Forever
        jt_2 = (jexc <> 0)
        If jt_2 Then
            jt_2 = (jr_catch(jcid_Exception))
        EndIf
        If jt_2 Then
            l_e = jexc
            jexc = 0
        EndIf
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(l_commandList, jgetf_DISPLAY_ABOUT(l_gameCommandsFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_commandArray = jm_toArray_0(l_commandList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_commandArray
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%, l_commandArray%, l_size%, l_index%, jfirst_N106765%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandArray = jm_getCustomCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_commandArray)
    l_index = 0
    jfirst_N106765 = 1
    Repeat
        If (Not jfirst_N106765) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N106765 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_addCommand_1__hO__xCommand(this, jr_aget(l_commandArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    CustomGameMenuUtil__s_add_1__hO(this)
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
Function DemoCanvas__m_initPostPaint_0%(this%)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_mediaInit_0%(this%)
    AllBinaryMediaManager__s_init_1__hU(EarlySoundsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_itemStateChanged_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(DemoCanvas__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_initMenu_0%(this%)
    Local l_commandTextItemArrayFactory%, l_items%, l_formType%, l_rectangle%, l_scrollSelectionForm%
    Local l_formType2%, l_rectangle2%
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commandTextItemArrayFactory = jm_getCommandTextItemArrayFactory_0(DemoLimitedCommandTextItemArrayFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_items = jm_getInstance_3__hUUU(l_commandTextItemArrayFactory, jm_getCommandStack_0(this), jgetf_BLACK(DemoCanvas__uget_basicColorFactory(this)), jgetf_WHITE(DemoCanvas__uget_basicColorFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle = jm_createFormRectangle_0(DemoCanvas__uget_formUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(DemoCanvas__uget_commonLabels(this))), jm_toString_0(DemoCanvas__uget_displayInfo(this)))), this, jr_str(jls_9d93cf14828758fe))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scrollSelectionForm = CommandCurrentSelectionFormFactory__s_getInstance_8__hSAOOIZUU(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), l_items, l_rectangle, l_formType, 15, 1, jgetf_BLACK(DemoCanvas__uget_basicColorFactory(this)), jgetf_WHITE(DemoCanvas__uget_basicColorFactory(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMenuForm_1__hO__xScrollSelectionForm(this, l_scrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_formType2 = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rectangle2 = jm_createFormRectangle_0(DemoCanvas__uget_formUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle2, l_formType2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getMenuForm_0(this) <> ScrollSelectionFormNoneFactory__s_getInstance_0()) Then
        jm_setMenuInputProcessor_1__hO__xCommandFormInputProcessor(this, CommandFormInputProcessor__new_4(BasicArrayListD__new_0(), ($FFFFFFFF), this, jm_getMenuForm_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_open_0%(this%)
    jm_addListenerInterface_1__hO(BasicMotionGesturesHandler__s_getInstance_0(), jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListener_1__hO(GameKeyEventHandler__s_getInstance_0(), jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_close_0%(this%)
    jm_removeListener_1__hO(BasicMotionGesturesHandler__s_getInstance_0(), jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(GameKeyEventHandler__s_getInstance_0(), jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getSourceId_0%(this%)
    Return DemoCanvas__sget_id()
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyReleased_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyReleasedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyRepeated_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyRepeatedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    jm_addGameKeyEvent_2__hIZ(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyReleasedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    jm_removeGameKeyEvent_2__hIZ(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_keyRepeatedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    If (DemoCanvas__uget_isSingleKeyRepeatableProcessing(this) <> 0) Then
        jm_addGameKeyEvent_2__hIZ(this, l_keyCode, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_addGameKeyEvent_2__pIZ%(this%, p_keyCode%, p_repeated%)
    Local l_keyCode%, l_repeated%, l_gameKey%, l_gameKeyEvent%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_repeated = p_repeated
    Repeat
        l_gameKey = jm_getInstanceForCanvas_2__hOI(DemoCanvas__uget_inputToGameKeyMapping(this), this, l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKey <> DemoCanvas__uget_NONE(this)) Then
            l_gameKeyEvent = jm_getInstanceForInput_2__hOO(DemoCanvas__uget_gameKeyEventFactory(this), this, l_gameKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(DownGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            If (DemoCanvas__uget_lastKeyNotMapped(this) <> l_keyCode) Then
                DemoCanvas__uset_lastKeyNotMapped(this, l_keyCode)
                jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_NO_KEY(DemoCanvas__uget_gameInputStrings(this))), l_keyCode)), this, jgetf_ADD_KEY_EVENT(DemoCanvas__uget_gameInputStrings(this)))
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
        jm_put_4__hSOSU(DemoCanvas__uget_logUtil(this), jr_str(jls_63e7df8783eba40b), this, jgetf_ADD_KEY_EVENT(DemoCanvas__uget_gameInputStrings(this)), l_e)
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
Function DemoCanvas__m_removeGameKeyEvent_2__pIZ%(this%, p_keyCode%, p_repeated%)
    Local l_keyCode%, l_repeated%, l_gameKey%, l_gameKeyEvent%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_repeated = p_repeated
    Repeat
        l_gameKey = jm_getInstanceForCanvas_2__hOI(DemoCanvas__uget_inputToGameKeyMapping(this), this, l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKey <> DemoCanvas__uget_NONE(this)) Then
            l_gameKeyEvent = jm_getInstanceForInput_2__hOO(DemoCanvas__uget_gameKeyEventFactory(this), this, l_gameKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(UpGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_NO_KEY(DemoCanvas__uget_gameInputStrings(this))), l_keyCode)), this, jgetf_REMOVE_KEY_EVENT(DemoCanvas__uget_gameInputStrings(this)))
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
        jm_put_4__hSOSU(DemoCanvas__uget_logUtil(this), jr_str(jls_63e7df8783eba40b), this, jgetf_REMOVE_KEY_EVENT(DemoCanvas__uget_gameInputStrings(this)), l_e)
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
Function DemoCanvas__m_pause_0%(this%)
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaused_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameRunnable(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_pause_0(DemoCanvas__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_unPause_0%(this%)
    jm_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_unPause_0(DemoCanvas__uget_gameCanvas(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameRunnable(this, jgetf_gameRunnable(DemoCanvas__uget_gameCanvas(this)))
    jm_setPaused_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isPausable_0%(this%)
    If (jm_getUsedRunnable_0(CurrentDisplayableFactory__s_getInstance_0()) = NullWaitGameRunnable__s_getInstance_0()) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isGameOver_0%(this%)
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NOT_IMPLEMENTED(DemoCanvas__uget_commonStrings(this))), jr_str(jls_6d5049c5f8e8a278))), this, jr_str(jls_b7332d2b91ea9d99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setLoadStateHashtable_1__pO%(this%, p_hashtable%)
    Local l_hashtable%
    l_hashtable = p_hashtable
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_fc55ec9ed20fca8a), this, jr_str(jls_06a31f00305967e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getLoadStateHashtable_0%(this%)
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_fc55ec9ed20fca8a), this, jr_str(jls_ed232145ede1066d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_TABLE(DemoCanvas__uget_stdUtil(this))
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getCurrentStateHashtable_0%(this%)
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_3dbf72bc02aeb57a), this, jr_str(jls_97fa66c46c50a88b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_TABLE(DemoCanvas__uget_stdUtil(this))
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setHighScoreSubmitted_1__pZ%(this%, p_isNotUsed%)
    Local l_isNotUsed%
    l_isNotUsed = p_isNotUsed
    Return 0
    Return 0
End Function
Function DemoCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(DemoCanvas__uget_paintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(DemoCanvas__uget_paintedSpecialAnimationInterface(this), l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(DemoCanvas__uget_highScoresPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(jm_getBasicGameDemoPaintable_0(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(DemoCanvas__uget_overlayPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(DemoCanvas__uget_fullscreenPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(DemoCanvas__uget_progressPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreed_1__hO__xGraphics(DemoCanvas__uget_paintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(DemoCanvas__uget_paintedSpecialAnimationInterface(this), l_graphics, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_processGameOver_0%(this%)
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_d452f8349cc568ff), this, jr_str(jls_7d0a8fddcacef2a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_demoStateChange_0%(this%)
    Local l_newState%, l_highScores%
    l_newState = (DemoCanvas__uget_state(this) + 1)
    If (l_newState > 2) Then
        l_newState = 0
    ElseIf (l_newState = 2) Then
        If (jm_isAnyHighScores_0(DemoCanvas__uget_highScoresHelper(this)) = 0) Then
            l_newState = 0
        Else
            l_highScores = jm_getNextHighScores_0(DemoCanvas__uget_highScoresHelper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_highScores = NullHighScoresSingletonFactory__s_getInstance_0()) Then
                l_newState = 0
            Else
                jm_setHighScores_1__hO__xHighScores(jm_getRealHighScoresPaintable_0(this), l_highScores)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    jm_setState_1__hI(this, l_newState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateDemoState_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_updateDemoState_0%(this%)
    Local jt_0%, l_gameAdState%
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_createInstance_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), DemoCanvas__uget_state(this))), this, DemoCanvas__uget_SET_STATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setState_1__hI(jm_getBasicGameDemoPaintable_0(this), DemoCanvas__uget_state(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DemoCanvas__uget_state(this) = 0) Then
        DemoCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        DemoCanvas__uset_paintedSpecialAnimationInterface(this, jm_getSpecialAnimationInterface_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (jm_isRunning_0(DemoCanvas__uget_demoGameRunnable(this)) = 0)
        If jt_0 Then
            jt_0 = (jm_isInitialized_0(DemoCanvas__uget_gameCanvas(this)) <> 0)
        EndIf
        If jt_0 Then
            jm_reset_0(jm_getSpecialAnimationInterface_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (DemoCanvas__uget_state(this) = 1) Then
        DemoCanvas__uset_paintedSpecialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (DemoCanvas__uget_state(this) = 2) Then
        DemoCanvas__uset_highScoresPaintable(this, jm_getRealHighScoresPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(DemoCanvas__uget_gameAdStateFactory(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processPageAdState_0(l_gameAdState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getNextRandom_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(DemoCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_createGameLayerManager_1__pI%(this%, p_randomValue%)
    Local l_randomValue%
    l_randomValue = p_randomValue
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(DemoCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_createRunnable_1__pI%(this%, p_randomLevel%)
    Local l_randomLevel%
    l_randomLevel = p_randomLevel
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(DemoCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_create_0%(this%)
    Local l_randomLevel%, l_gameInfo%
    PreLogUtil__s_put_3__hSOS(jgetf_START(DemoCanvas__uget_commonStrings(this)), this, jr_str(jls_76ea0bebb3c22822))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomLevel = jm_getNextRandom_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_gameCanvas(this, jm_createRunnable_1__hI(this, l_randomLevel))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_basicColor(this, jm_getForegroundBasicColor_0(jm_getLayerManager_0(DemoCanvas__uget_gameCanvas(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO(jm_getRealHighScoresPaintable_0(this), DemoCanvas__uget_basicColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGameCanvasStartListener_1__hO(DemoCanvas__uget_gameCanvas(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameInfo = jm_getGameInfo_0(jm_getLayerManager_0(DemoCanvas__uget_gameCanvas(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fetchHighScores_2__hOO(jm_getHighScoresFactoryInterface_0(this), l_gameInfo, DemoCanvas__uget_highScoresHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_start_0%(this%)
    Local l_gameCanvas%
    l_gameCanvas = DemoCanvas__uget_gameCanvas(this)
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_ae94ee94d528a460)), jm_toString_1__hO__xAllBinaryGameCanvas(DemoCanvas__uget_stringUtil(this), l_gameCanvas))), this, jgetf_START(DemoCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_canvasThread(this, jm_getInstanceGameCanvasRunnable_1__hO__xAllBinaryGameCanvas(DemoCanvas__uget_threadFactoryUtil(this), l_gameCanvas))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setThread_1__hO(DemoCanvas__uget_gameCanvas(this), DemoCanvas__uget_canvasThread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_start_1__hO(DemoCanvas__uget_threadFactoryUtil(this), DemoCanvas__uget_canvasThread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getWait_0(this) = jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0())) Then
        jm_setWait_1__hI(this, jm_getTempWait_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_preDemoProcess_0%(this%)
    Local jt_0%
    jt_0 = (jm_isInitialized_0(DemoCanvas__uget_gameCanvas(this)) = 0)
    If Not jt_0 Then
        jt_0 = (jm_getTitle_0(DemoCanvas__uget_gameCanvas(this)) = NullGameCanvas__sget_NO_GAME())
    EndIf
    If jt_0 Then
        If (AllBinaryMediaManager__s_update_0() <> 0) Then
            If (jm_process_0(PrimaryPlayerQueueFactory__s_getInstance_0()) = 0) Then
                jm_process_0(SecondaryPlayerQueueFactory__s_getInstance_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    jm_update_0(DemoCanvas__uget_overlayPaintable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_process_0%(this%)
    Local l_indexedAnimationBehavior%, l_demoGameMidlet%, jt_0%, l_randomLevel%, l_gameInfo%
    Local jt_1%, l_thread%
    RunnableCanvas__m_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_processInputList_0(jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_preDemoProcess_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (DemoCanvas__uget_state(this) = 0) Then
        l_indexedAnimationBehavior = (jm_getAnimationBehavior_0(jm_getSpecialAnimationInterface_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jgetf_loopIndex(l_indexedAnimationBehavior) < 1) Then
            jm_setStartTimeTNT_0(DemoCanvas__uget_timeDelayHelper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_demoGameMidlet = jm_getCustomCommandListener_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jt_0 = (DemoCanvas__uget_gameCanvas(this) <> NullGameCanvas__s_getInstance_0())
        If jt_0 Then
            jt_0 = (jm_isGameOver_0(DemoCanvas__uget_gameCanvas(this)) <> 0)
        EndIf
        If jt_0 Then
            jm_stopGameDemo_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_randomLevel = jm_getNextRandom_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_gameInfo = jm_getGameInfo_0(jm_getLayerManager_0(DemoCanvas__uget_gameCanvas(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setCurrentLevel_1__hI(l_gameInfo, l_randomLevel)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setGameOver_1__hZ(DemoCanvas__uget_gameCanvas(this), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_start_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_1 = (DemoCanvas__uget_gameCanvas(this) = NullGameCanvas__s_getInstance_0())
            If jt_1 Then
                jt_1 = (jm_isReady_0(l_demoGameMidlet) <> 0)
            EndIf
            If jt_1 Then
                If (jm_isRunning_0(DemoCanvas__uget_demoGameRunnable(this)) = 0) Then
                    jm_startDemoGame_0(this)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setRunning_1__hZ(DemoCanvas__uget_demoGameRunnable(this), 1)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    l_thread = jm_getInstanceForRunnable_1__hO(DemoCanvas__uget_threadFactoryUtil(this), DemoCanvas__uget_demoGameRunnable(this))
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_setThread_1__hO__xThread(DemoCanvas__uget_demoGameRunnable(this), l_thread)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                    jm_start_1__hO__xThread(DemoCanvas__uget_threadFactoryUtil(this), l_thread)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_startDemoGame_0%(this%)
    DemoCanvasProgressUtil__s_showProgress_1__hO(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_stopGameDemo_0%(this%)
    If (DemoCanvas__uget_gameCanvas(this) <> NullGameCanvas__s_getInstance_0()) Then
        jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_03abbcdebccd8f04), this, jr_str(jls_b40d49a499427446))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunning_1__hZ(DemoCanvas__uget_gameCanvas(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_join_1__hO(ThreadUtil__s_getInstance_0(), DemoCanvas__uget_canvasThread(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_showGamePaintable_0%(this%)
    Local l_METHOD_NAME%, l_isDefault%, jt_0%, jt_1%, jt_2%
    l_METHOD_NAME = jr_str(jls_c49ee010ab9f728d)
    PreLogUtil__s_put_3__hSOS(jgetf_START(DemoCanvas__uget_commonStrings(this)), this, l_METHOD_NAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isDefault = J2MEUtil__s_isHTML_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (DemoCanvas__uget_gameCanvas(this) <> NullGameCanvas__s_getInstance_0())
    If jt_1 Then
        jt_0 = ((jm_isRunning_0(DemoCanvas__uget_gameCanvas(this)) <> 0) Or (l_isDefault <> 0))
        If Not jt_0 Then
            jt_0 = (SWTUtil__sget_isSWT() <> 0)
        EndIf
        jt_1 = (jt_0)
    EndIf
    jt_2 = jt_1
    If jt_2 Then
        jt_2 = (((jm_getType_0(DemoCanvas__uget_gameCanvas(this)) = NullGameCanvas__sget_TYPE())) = 0)
    EndIf
    If jt_2 Then
        DemoCanvas__uset_gameRunnable(this, jgetf_gameRunnable(DemoCanvas__uget_gameCanvas(this)))
        PreLogUtil__s_put_3__hSOS(jr_str(jls_73ee95e9ef74f387), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPaintableInterface_1__hO(this, DemoCanvas__uget_gameCanvas(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        DemoCanvas__uset_gameRunnable(this, NullWaitGameRunnable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        PreLogUtil__s_put_3__hSOS(jr_str(jls_f2467086f531aee0), this, l_METHOD_NAME)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPaintableInterface_1__hO(this, jm_getDefaultPaintableInterface_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isReadyForStateChange_0%(this%)
    Local jt_0%
    jt_0 = (jm_isRunning_0(DemoCanvas__uget_demoGameRunnable(this)) = 0)
    If jt_0 Then
        jt_0 = (jm_isInitialized_0(DemoCanvas__uget_gameCanvas(this)) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function DemoCanvas__m_processGame_0%(this%)
    Local jt_0%, jt_1%
    jm_run_0(DemoCanvas__uget_gameRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isComplete_0(DemoCanvas__uget_specialAnimationInterface(this)) = 0)
    If jt_0 Then
        jt_0 = (jm_isReadyForStateChange_0(this) <> 0)
    EndIf
    If jt_0 Then
        jm_nextFrame_0(DemoCanvas__uget_specialAnimationInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_1 = (jm_isTimeTNT_0(DemoCanvas__uget_timeDelayHelper(this)) <> 0)
    If jt_1 Then
        jt_1 = (jm_isReadyForStateChange_0(this) <> 0)
    EndIf
    If jt_1 Then
        jm_demoStateChange_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_process_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_run_0%(this%)
    Local l_progressCanvas%, l_features%, l_openGLFeatureFactory%, jt_0%, l_demoGameRunnable%
    Local l_currentDisplayableFactory%, jt_1%, jt_2%, l_e%
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jgetf_START_RUNNABLE(DemoCanvas__uget_commonStrings(this)), this, jgetf_RUN(DemoCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_20c09bd116ee680d))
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
        If (jm_isFeature_1__hU(l_features, jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0())) <> 0) Then
            jm_end_0(l_progressCanvas)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_708fe21cf61823ce))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_initOnRun_2__hOU(DemoCanvas__uget_fullScreenUtil(this), this, jm_getCustomCommandListener_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initMenu_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initPostPaint_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateDemoState_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory)) <> 0) Then
            Repeat
                jt_0 = (DemoCanvas__uget_gameCanvas(this) = NullGameCanvas__s_getInstance_0())
                If Not jt_0 Then
                    jt_0 = (jm_isInitialized_0(DemoCanvas__uget_gameCanvas(this)) = 0)
                EndIf
                If Not jt_0 Then Exit
                jm_setStartTimeTNT_0(DemoCanvas__uget_loopTimeHelper(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_processGame_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_processLoopSleep_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
            l_demoGameRunnable = DemoGameRunnable__new_1(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRunnable_1__hO__xDemoGameRunnable(l_currentDisplayableFactory, l_demoGameRunnable)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setMyCanvas_1__hO(l_currentDisplayableFactory, this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onResume_0(OpenGLThreadUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_1 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(l_openGLFeatureFactory)) <> 0)
        If Not jt_1 Then
            jt_1 = (J2MEUtil__s_isHTML_0() <> 0)
        EndIf
        If jt_1 Then
            l_demoGameRunnable = DemoGameRunnable__new_1(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRunnable_1__hO__xDemoGameRunnable(l_currentDisplayableFactory, l_demoGameRunnable)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setMyCanvas_1__hO(l_currentDisplayableFactory, this)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_runCanvasLoop_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(DemoCanvas__uget_logUtil(this), jgetf_EXCEPTION(DemoCanvas__uget_commonStrings(this)), this, jgetf_RUN(DemoCanvas__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jgetf_END_RUNNABLE(DemoCanvas__uget_commonStrings(this)), this, jgetf_RUN(DemoCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_runCanvasLoop_0%(this%)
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
    Return 0
    Return 0
End Function
Function DemoCanvas__m_run3_0%(this%)
    jm_setStartTimeTNT_0(DemoCanvas__uget_loopTimeHelper(this))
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
Function DemoCanvas__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%, l_features%, l_openGLFeatureFactory%, jt_0%, jt_1%, l_currentDisplayableFactory%
    Local jt_2%, l_e%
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
        l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_running <> 0) Then
        Else
            jt_0 = (jm_isDefault_1__hU(l_features, jgetf_OPENGL(l_openGLFeatureFactory)) <> 0)
            If Not jt_0 Then
                jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
            EndIf
            jt_1 = (jt_0)
            If Not jt_1 Then
                jt_1 = (SWTUtil__sget_isSWT() <> 0)
            EndIf
            If jt_1 Then
                l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_clearRunnable_0(l_currentDisplayableFactory)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_end_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOUU(DemoCanvas__uget_logUtil(this), jgetf_EXCEPTION(DemoCanvas__uget_commonStrings(this)), this, DemoCanvas__uget_SET_RUNNING(this), l_e)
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
Function DemoCanvas__m_end_0%(this%)
    Local l_progressCanvas%, l_features%
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(DemoCanvas__uget_baseGameStatistics(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), DemoCanvas__sget_BOT_GAME_STATS()), jm_toString_0(DemoCanvas__uget_baseGameStatistics(this))), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(DemoCanvas__uget_baseGameStatistics(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_start_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_055ac715bc4b2187), this, jgetf_RUN(DemoCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeListener_1__hO(DisplayChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_stopGameDemo_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setGameState_1__pO%(this%, p_gameState%)
    Local l_gameState%
    l_gameState = p_gameState
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getGameState_0%(this%)
    Return jgetf_PLAYING_GAME_STATE(DemoCanvas__uget_gameStateFactory(this))
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getGameCanvasRunnableInterface_0%(this%)
    Return DemoCanvas__uget_gameCanvas(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isDemoLoading_0%(this%)
    Local l_gameCanvas%
    l_gameCanvas = DemoCanvas__uget_gameCanvas(this)
    If (l_gameCanvas = NullGameCanvas__s_getInstance_0()) Then
        Return 1
    ElseIf (jm_isInitialized_0(l_gameCanvas) <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getState_0%(this%)
    Return DemoCanvas__uget_state(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    DemoCanvas__uset_state(this, l_state)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isHighScoreSubmitted_0%(this%)
    jm_putF_3__hSOS(DemoCanvas__uget_logUtil(this), jr_str(jls_2eb799210944f5c7), this, jr_str(jls_d2b25f4a042cc876))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getRealHighScoresPaintable_0%(this%)
    Return DemoCanvas__uget_realHighScoresPaintable(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setSpecialAnimationInterface_1__pO%(this%, p_specialAnimationInterface%)
    Local l_specialAnimationInterface%
    l_specialAnimationInterface = p_specialAnimationInterface
    jm_setFrame_1__hI(l_specialAnimationInterface, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvas__uset_specialAnimationInterface(this, l_specialAnimationInterface)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getSpecialAnimationInterface_0%(this%)
    Return DemoCanvas__uget_specialAnimationInterface(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setPaintableInterface_1__pO%(this%, p_paintableInterface%)
    Local l_paintableInterface%
    l_paintableInterface = p_paintableInterface
    DemoCanvas__uset_paintableInterface(this, l_paintableInterface)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getPaintableInterface_0%(this%)
    Return DemoCanvas__uget_paintableInterface(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setDefaultPaintableInterface_1__pO%(this%, p_defaultPaintableInterface%)
    Local l_defaultPaintableInterface%
    l_defaultPaintableInterface = p_defaultPaintableInterface
    DemoCanvas__uset_defaultPaintableInterface(this, l_defaultPaintableInterface)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getDefaultPaintableInterface_0%(this%)
    Return DemoCanvas__uget_defaultPaintableInterface(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getHighScoresFactoryInterface_0%(this%)
    Return DemoCanvas__uget_highScoresFactoryInterface(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setMenuInputProcessor_1__pO%(this%, p_menuInputProcessor%)
    Local l_menuInputProcessor%
    l_menuInputProcessor = p_menuInputProcessor
    DemoCanvas__uset_menuInputProcessor(this, l_menuInputProcessor)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getMenuInputProcessor_0%(this%)
    Return DemoCanvas__uget_menuInputProcessor(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getMenuForm_0%(this%)
    Return DemoCanvas__uget_menuForm(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setMenuForm_1__pO%(this%, p_menuForm%)
    Local l_menuForm%
    l_menuForm = p_menuForm
    DemoCanvas__uset_menuForm(this, l_menuForm)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isInitialized_0%(this%)
    Return DemoCanvas__uget_initialized(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getOverlayPaintable_0%(this%)
    Return DemoCanvas__uget_overlayPaintable(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setBasicGameDemoPaintable_1__pO%(this%, p_basicGameDemoPaintable%)
    Local l_basicGameDemoPaintable%
    l_basicGameDemoPaintable = p_basicGameDemoPaintable
    DemoCanvas__uset_basicGameDemoPaintable(this, l_basicGameDemoPaintable)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getBasicGameDemoPaintable_0%(this%)
    Return DemoCanvas__uget_basicGameDemoPaintable(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_setTempWait_1__pI%(this%, p_tempWait%)
    Local l_tempWait%
    l_tempWait = p_tempWait
    DemoCanvas__uset_tempWait(this, l_tempWait)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getTempWait_0%(this%)
    Return DemoCanvas__uget_tempWait(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isSingleThread_0%(this%)
    Local jt_0%
    jt_0 = (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0)
    If Not jt_0 Then
        jt_0 = (SWTUtil__sget_isSWT() <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isRunningInAnotherThread_0%(this%)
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
Function DemoCanvas__m_getGameInitializationInterfaceFactoryInterface_0%(this%)
    Return DemoCanvas__uget_gameInitializationInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getType_0%(this%)
    Return DemoCanvas__sget_TYPE()
    Return 0
    Return 0
End Function
Function DemoCanvas__m_getTitle_0%(this%)
    Return RunnableCanvas__m_getTitle_0(this)
    Return 0
    Return 0
End Function
Function DemoCanvas__m_isPaused_0%(this%)
    Return RunnableCanvas__m_isPaused_0(this)
    Return 0
    Return 0
End Function
; jstr jls_03abbcdebccd8f04 "Set Running False"
; jstr jls_055ac715bc4b2187 "Demo End"
; jstr jls_06a31f00305967e0 "setLoadStateHashtable"
; jstr jls_075363380323b479 "setState"
; jstr jls_20c09bd116ee680d "Demo Thread"
; jstr jls_2eb799210944f5c7 "Wow the AI got a high score!"
; jstr jls_3dbf72bc02aeb57a "Trying to save the AI lol"
; jstr jls_63e7df8783eba40b "Key Event Error"
; jstr jls_6d5049c5f8e8a278 " since not a game"
; jstr jls_708fe21cf61823ce "Demo Thread Running"
; jstr jls_73ee95e9ef74f387 "Showing Game"
; jstr jls_76ea0bebb3c22822 "create"
; jstr jls_7d0a8fddcacef2a8 "setGameOver"
; jstr jls_97fa66c46c50a88b "getCurrentStateHashtable"
; jstr jls_9bcc95636d813051 "Bot Game Statistics: "
; jstr jls_9d93cf14828758fe "initMenu"
; jstr jls_ae94ee94d528a460 "Game Thread in DemoCanvas: "
; jstr jls_b40d49a499427446 "stopGameDemo"
; jstr jls_b7332d2b91ea9d99 "isGameOver"
; jstr jls_c49ee010ab9f728d "showGamePaintable"
; jstr jls_d2b25f4a042cc876 "isHighScoreSubmitted"
; jstr jls_d452f8349cc568ff "Not Implemented since not a game"
; jstr jls_ed232145ede1066d "getLoadStateHashtable"
; jstr jls_f2467086f531aee0 "Not Showing Game"
; jstr jls_fc55ec9ed20fca8a "Trying to continue a demo lol - only continue a game canvas not the demo"

