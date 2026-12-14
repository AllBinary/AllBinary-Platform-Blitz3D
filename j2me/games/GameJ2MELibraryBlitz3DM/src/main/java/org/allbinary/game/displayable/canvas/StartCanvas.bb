; jpackage org.allbinary.game.displayable.canvas
; jclass StartCanvas extends RunnableCanvas implements GameCanvasRunnableInterface MenuListener DisplayChangeEventListener
; jfield StartCanvas basicColorFactory features openGLFeatureFactory myCommandsFactory gameAdStateFactory gameStateFactory gameInputStrings formUtil basicGameDemoPaintable specialAnimationInterface paintedSpecialAnimationInterface fullScreenUtil highScoresHelper realHighScoresPaintable highScoresPaintable state timeDelayHelper highScoresFactoryInterface menuInputProcessor menuForm gameInitializationInterfaceFactoryInterface initialized defaultPaintableInterface paintableInterface overlayPaintable tempWait inputToGameKeyMapping gameRunnable progressPaintable isSingleKeyRepeatableProcessing NONE gameKeyEventFactory SET_STATE baseGameStatistics
Global StartCanvas__sinit% = 0
Global StartCanvas__sv_id% = 0
Function StartCanvas__sget_id%()
    StartCanvas__clinit()
    Return StartCanvas__sv_id
    Return 0
End Function
Function StartCanvas__sset_id%(v%)
    StartCanvas__clinit()
    StartCanvas__sv_id = v
    Return v
    Return 0
End Function
Global StartCanvas__sv_BOT_GAME_STATS% = 0
Function StartCanvas__sget_BOT_GAME_STATS%()
    StartCanvas__clinit()
    Return StartCanvas__sv_BOT_GAME_STATS
    Return 0
End Function
Function StartCanvas__sset_BOT_GAME_STATS%(v%)
    StartCanvas__clinit()
    StartCanvas__sv_BOT_GAME_STATS = v
    Return v
    Return 0
End Function
Function StartCanvas__clinit%()
    If (StartCanvas__sinit <> 0) Then
        Return 0
    EndIf
    StartCanvas__sinit = 1
    RunnableCanvas__clinit()
    StartCanvas__sv_id = 0
    StartCanvas__sv_BOT_GAME_STATS = jr_str(jls_9bcc95636d813051)
    Return 0
    Return 0
End Function
Function StartCanvas__initFields%(this%)
    StartCanvas__uset_basicColorFactory(this, BasicColorFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_features(this, Features__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_openGLFeatureFactory(this, OpenGLFeatureFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_myCommandsFactory(this, MyCommandsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameAdStateFactory(this, GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_formUtil(this, FormUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_basicGameDemoPaintable(this, StatePaintableFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_specialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_paintedSpecialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_fullScreenUtil(this, FullScreenUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_highScoresHelper(this, HighScoresHelper__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_realHighScoresPaintable(this, HighScoresPaintable__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_state(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_timeDelayHelper(this, TimeDelayHelper__new_1(6000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_menuInputProcessor(this, NoMenuInputProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_menuForm(this, ScrollSelectionForm__s_getNullScrollSelectionForm_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_defaultPaintableInterface(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_paintableInterface(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_tempWait(this, jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_inputToGameKeyMapping(this, jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameRunnable(this, NullWaitGameRunnable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_progressPaintable(this, ProgressCanvasFactory__s_getLazyInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_isSingleKeyRepeatableProcessing(this, jm_isFeature_1__hU(StartCanvas__uget_features(this), jgetf_SINGLE_KEY_REPEAT_PRESS(InputFeatureFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_NONE(this, jgetf_NONE(GameKeyFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameKeyEventFactory(this, GameKeyEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_SET_STATE(this, jr_str(jls_075363380323b479))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_baseGameStatistics(this, GameStatisticsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__init_7%(this%, p_abeClientInformation%, p_commandListener%, p_highScoresFactoryInterface%, p_paintable%, p_overlayPaintable%, p_gameInitializationInterfaceFactoryInterface%, p_isContinue%)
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
    StartCanvas__initFields(this)
    jm_setWait_1__hI(this, jgetf_WAIT(NullWaitGameRunnable__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_gameInitializationInterfaceFactoryInterface(this, l_gameInitializationInterfaceFactoryInterface)
    jm_initDemo_3__hOOO(GameInitializationUtil__s_getInstance_0(), l_abeClientInformation, this, l_gameInitializationInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_fireEvent_1__hZ(ResizableListenerHandler__s_getInstance_0(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_overlayPaintable(this, l_overlayPaintable)
    StartCanvas__uset_highScoresFactoryInterface(this, l_highScoresFactoryInterface)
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
    jm_addListenerInterface_1__hO(DisplayChangeEventHandler__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__new_7%(p_abeClientInformation%, p_commandListener%, p_highScoresFactoryInterface%, p_paintable%, p_overlayPaintable%, p_gameInitializationInterfaceFactoryInterface%, p_isContinue%)
    Local this%
    StartCanvas__clinit()
    this = jnew(jcid_StartCanvas, jsize_StartCanvas)
    StartCanvas__init_7(this, p_abeClientInformation, p_commandListener, p_highScoresFactoryInterface, p_paintable, p_overlayPaintable, p_gameInitializationInterfaceFactoryInterface, p_isContinue)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StartCanvas__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_onDisplayChangeEvent_1__pO%(this%, p_displayChangeEvent%)
    Local l_displayChangeEvent%, l_scrollSelectionForm%, l_formType%, l_rectangle%, jt_0%, l_e%
    l_displayChangeEvent = p_displayChangeEvent
    Repeat
        l_scrollSelectionForm = jm_getMenuForm_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_scrollSelectionForm <> 0) Then
            l_formType = jm_getFormType_0(FormTypeFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_rectangle = jm_createFormRectangle_0(StartCanvas__uget_formUtil(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_init_2__hOO__xRectangle_FormType(l_scrollSelectionForm, l_rectangle, l_formType)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_init_0(StartCanvas__uget_overlayPaintable(this))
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
        jm_put_4__hSOSU(StartCanvas__uget_logUtil(this), jgetf_EXCEPTION(StartCanvas__uget_commonStrings(this)), this, jgetf_ON_DISPLAY_CHANGE_EVENT(StartCanvas__uget_canvasStrings(this)), l_e)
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
Function StartCanvas__m_getCustomCommands_0%(this%)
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
Function StartCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%, l_commandArray%, l_size%, l_index%, jfirst_N100746%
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
    jfirst_N100746 = 1
    Repeat
        If (Not jfirst_N100746) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N100746 = 0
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
Function StartCanvas__m_initPostPaint_0%(this%)
    Return 0
    Return 0
End Function
Function StartCanvas__m_mediaInit_0%(this%)
    AllBinaryMediaManager__s_init_1__hU(EarlySoundsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_itemStateChanged_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    ForcedLogUtil__s_log_2__hSO(jgetf_NOT_IMPLEMENTED(StartCanvas__uget_commonStrings(this)), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_initMenu_0%(this%)
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_open_0%(this%)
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
Function StartCanvas__m_close_0%(this%)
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
Function StartCanvas__m_getSourceId_0%(this%)
    Return StartCanvas__sget_id()
    Return 0
    Return 0
End Function
Function StartCanvas__m_keyPressed_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyPressedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_keyReleased_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyReleasedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_keyRepeated_1__pI%(this%, p_keyCode%)
    Local l_keyCode%
    l_keyCode = p_keyCode
    jm_keyRepeatedByDevice_2__hII(this, l_keyCode, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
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
Function StartCanvas__m_keyReleasedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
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
Function StartCanvas__m_keyRepeatedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    If (StartCanvas__uget_isSingleKeyRepeatableProcessing(this) <> 0) Then
        jm_addGameKeyEvent_2__hIZ(this, l_keyCode, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_addGameKeyEvent_2__pIZ%(this%, p_keyCode%, p_repeated%)
    Local l_keyCode%, l_repeated%, l_gameKey%, l_gameKeyEvent%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_repeated = p_repeated
    Repeat
        l_gameKey = jm_getInstanceForCanvas_2__hOI(StartCanvas__uget_inputToGameKeyMapping(this), this, l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKey <> StartCanvas__uget_NONE(this)) Then
            l_gameKeyEvent = jm_getInstanceForInput_2__hOO(StartCanvas__uget_gameKeyEventFactory(this), this, l_gameKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(DownGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_NO_KEY(StartCanvas__uget_gameInputStrings(this))), l_keyCode)), this, jgetf_ADD_KEY_EVENT(StartCanvas__uget_gameInputStrings(this)))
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
        jm_put_4__hSOSU(StartCanvas__uget_logUtil(this), jr_str(jls_63e7df8783eba40b), this, jgetf_ADD_KEY_EVENT(StartCanvas__uget_gameInputStrings(this)), l_e)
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
Function StartCanvas__m_removeGameKeyEvent_2__pIZ%(this%, p_keyCode%, p_repeated%)
    Local l_keyCode%, l_repeated%, l_gameKey%, l_gameKeyEvent%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_repeated = p_repeated
    Repeat
        l_gameKey = jm_getInstanceForCanvas_2__hOI(StartCanvas__uget_inputToGameKeyMapping(this), this, l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameKey <> StartCanvas__uget_NONE(this)) Then
            l_gameKeyEvent = jm_getInstanceForInput_2__hOO(StartCanvas__uget_gameKeyEventFactory(this), this, l_gameKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(UpGameKeyEventHandler__s_getInstance_0(), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_NO_KEY(StartCanvas__uget_gameInputStrings(this))), l_keyCode)), this, jgetf_REMOVE_KEY_EVENT(StartCanvas__uget_gameInputStrings(this)))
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
        jm_put_4__hSOSU(StartCanvas__uget_logUtil(this), jr_str(jls_63e7df8783eba40b), this, jgetf_REMOVE_KEY_EVENT(StartCanvas__uget_gameInputStrings(this)), l_e)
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
Function StartCanvas__m_pause_0%(this%)
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaused_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_unPause_0%(this%)
    jm_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPaused_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_isPausable_0%(this%)
    If (jm_getUsedRunnable_0(CurrentDisplayableFactory__s_getInstance_0()) = NullWaitGameRunnable__s_getInstance_0()) Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_isGameOver_0%(this%)
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NOT_IMPLEMENTED(StartCanvas__uget_commonStrings(this))), jr_str(jls_6d5049c5f8e8a278))), this, jr_str(jls_b7332d2b91ea9d99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function StartCanvas__m_setLoadStateHashtable_1__pO%(this%, p_hashtable%)
    Local l_hashtable%
    l_hashtable = p_hashtable
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_fc55ec9ed20fca8a), this, jr_str(jls_06a31f00305967e0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_getLoadStateHashtable_0%(this%)
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_fc55ec9ed20fca8a), this, jr_str(jls_ed232145ede1066d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_TABLE(StartCanvas__uget_stdUtil(this))
    Return 0
    Return 0
End Function
Function StartCanvas__m_getCurrentStateHashtable_0%(this%)
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_3dbf72bc02aeb57a), this, jr_str(jls_97fa66c46c50a88b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jgetf_NULL_TABLE(StartCanvas__uget_stdUtil(this))
    Return 0
    Return 0
End Function
Function StartCanvas__m_setHighScoreSubmitted_1__pZ%(this%, p_isNotUsed%)
    Local l_isNotUsed%
    l_isNotUsed = p_isNotUsed
    Return 0
    Return 0
End Function
Function StartCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(StartCanvas__uget_paintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOII__xGraphics_int_int(StartCanvas__uget_paintedSpecialAnimationInterface(this), l_graphics, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(StartCanvas__uget_highScoresPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(jm_getBasicGameDemoPaintable_0(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(StartCanvas__uget_overlayPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(StartCanvas__uget_progressPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paintThreed_1__hO__xGraphics(StartCanvas__uget_paintableInterface(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintThreedXYZ_4__hOIII__xGraphics_int_int_int(StartCanvas__uget_paintedSpecialAnimationInterface(this), l_graphics, 0, 0, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_processGameOver_0%(this%)
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_d452f8349cc568ff), this, jr_str(jls_7d0a8fddcacef2a8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_demoStateChange_0%(this%)
    Local l_newState%, l_highScores%
    l_newState = (StartCanvas__uget_state(this) + 1)
    If (l_newState > 2) Then
        l_newState = 0
    ElseIf (l_newState = 2) Then
        If (jm_isAnyHighScores_0(StartCanvas__uget_highScoresHelper(this)) = 0) Then
            l_newState = 0
        Else
            l_highScores = jm_getNextHighScores_0(StartCanvas__uget_highScoresHelper(this))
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
Function StartCanvas__m_updateDemoState_0%(this%)
    Local l_gameAdState%
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_createInstance_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), StartCanvas__uget_state(this))), this, StartCanvas__uget_SET_STATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setState_1__hI(jm_getBasicGameDemoPaintable_0(this), StartCanvas__uget_state(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (StartCanvas__uget_state(this) = 0) Then
        StartCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        StartCanvas__uset_paintedSpecialAnimationInterface(this, jm_getSpecialAnimationInterface_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_reset_0(jm_getSpecialAnimationInterface_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (StartCanvas__uget_state(this) = 1) Then
        StartCanvas__uset_paintedSpecialAnimationInterface(this, SpecialAnimation__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (StartCanvas__uget_state(this) = 2) Then
        StartCanvas__uset_highScoresPaintable(this, jm_getRealHighScoresPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_gameAdState = jm_getCurrentInstance_0(StartCanvas__uget_gameAdStateFactory(this))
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
Function StartCanvas__m_getNextRandom_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(StartCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_createGameLayerManager_1__pI%(this%, p_randomValue%)
    Local l_randomValue%
    l_randomValue = p_randomValue
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(StartCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_createRunnable_1__pI%(this%, p_randomLevel%)
    Local l_randomLevel%
    l_randomLevel = p_randomLevel
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(StartCanvas__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_createCanvas_0%(this%)
    Local l_randomLevel%
    StartCanvas__uset_highScoresPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomLevel = jm_getNextRandom_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_start_0%(this%)
    Return 0
    Return 0
End Function
Function StartCanvas__m_preDemoProcess_0%(this%)
    jm_update_0(StartCanvas__uget_overlayPaintable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_process_0%(this%)
    Local l_indexedAnimationBehavior%, l_demoGameMidlet%
    jm_processInputList_0(jm_getMenuInputProcessor_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_preDemoProcess_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (StartCanvas__uget_state(this) = 0) Then
        l_indexedAnimationBehavior = jm_getAnimationBehavior_0(jm_getSpecialAnimationInterface_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jgetf_loopIndex(l_indexedAnimationBehavior) < 1) Then
            jm_setStartTimeTNT_0(StartCanvas__uget_timeDelayHelper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_demoGameMidlet = jm_getCustomCommandListener_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_startDemoGame_0%(this%)
    Return 0
    Return 0
End Function
Function StartCanvas__m_processGame_0%(this%)
    jm_run_0(StartCanvas__uget_gameRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_nextFrame_0(StartCanvas__uget_specialAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_run_0%(this%)
    Local l_progressCanvas%, jt_0%, jt_1%, l_e%
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jgetf_START_RUNNABLE(StartCanvas__uget_commonStrings(this)), this, jgetf_RUN(StartCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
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
        If (jm_isFeature_1__hU(StartCanvas__uget_features(this), jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0())) <> 0) Then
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
        jm_initOnRun_2__hOU(StartCanvas__uget_fullScreenUtil(this), this, jm_getCustomCommandListener_0(this))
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
        If (jm_isDefault_1__hU(StartCanvas__uget_features(this), jgetf_OPENGL_AS_GAME_THREAD(StartCanvas__uget_openGLFeatureFactory(this))) <> 0) Then
            jm_onResume_0(OpenGLThreadUtil__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_0 = (jm_isDefault_1__hU(StartCanvas__uget_features(this), jgetf_OPENGL_AS_GAME_THREAD(StartCanvas__uget_openGLFeatureFactory(this))) <> 0)
        If Not jt_0 Then
            jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
        EndIf
        If jt_0 Then
        Else
            While (jm_isRunning_0(this) <> 0)
                jm_setStartTimeTNT_0(StartCanvas__uget_loopTimeHelper(this))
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
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_end_0(this)
            If (jexc <> 0) Then
                Exit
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
        jm_put_4__hSOSU(StartCanvas__uget_logUtil(this), jgetf_EXCEPTION(StartCanvas__uget_commonStrings(this)), this, jgetf_RUN(StartCanvas__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jgetf_END_RUNNABLE(StartCanvas__uget_commonStrings(this)), this, jgetf_RUN(StartCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StartCanvas__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%, jt_0%, l_currentDisplayableFactory%, jt_1%, l_e%
    l_running = p_running
    RunnableCanvas__m_setRunning_1__hZ(this, l_running)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jt_0 = (jm_isDefault_1__hU(StartCanvas__uget_features(this), jgetf_OPENGL(StartCanvas__uget_openGLFeatureFactory(this))) <> 0)
        If Not jt_0 Then
            jt_0 = (J2MEUtil__s_isHTML_0() <> 0)
        EndIf
        If ((jt_0) And (l_running = 0)) Then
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
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOUU(StartCanvas__uget_logUtil(this), jgetf_EXCEPTION(StartCanvas__uget_commonStrings(this)), this, StartCanvas__uget_SET_RUNNING(this), l_e)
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
Function StartCanvas__m_end_0%(this%)
    Local l_progressCanvas%
    l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(StartCanvas__uget_baseGameStatistics(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), StartCanvas__sget_BOT_GAME_STATS()), jm_toString_0(StartCanvas__uget_baseGameStatistics(this))), jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(StartCanvas__uget_baseGameStatistics(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(StartCanvas__uget_features(this), jgetf_LOAD_ONDEMAND(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_start_0(l_progressCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_055ac715bc4b2187), this, jgetf_RUN(StartCanvas__uget_commonStrings(this)))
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
    Return 0
    Return 0
End Function
Function StartCanvas__m_setGameState_1__pO%(this%, p_gameState%)
    Local l_gameState%
    l_gameState = p_gameState
    Return 0
    Return 0
End Function
Function StartCanvas__m_getGameState_0%(this%)
    Return jgetf_PLAYING_GAME_STATE(StartCanvas__uget_gameStateFactory(this))
    Return 0
    Return 0
End Function
Function StartCanvas__m_getState_0%(this%)
    Return StartCanvas__uget_state(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setState_1__pI%(this%, p_state%)
    Local l_state%
    l_state = p_state
    StartCanvas__uset_state(this, l_state)
    Return 0
    Return 0
End Function
Function StartCanvas__m_isHighScoreSubmitted_0%(this%)
    jm_putF_3__hSOS(StartCanvas__uget_logUtil(this), jr_str(jls_2eb799210944f5c7), this, jr_str(jls_d2b25f4a042cc876))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function StartCanvas__m_getRealHighScoresPaintable_0%(this%)
    Return StartCanvas__uget_realHighScoresPaintable(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setSpecialAnimationInterface_1__pO%(this%, p_specialAnimationInterface%)
    Local l_specialAnimationInterface%
    l_specialAnimationInterface = p_specialAnimationInterface
    jm_setFrame_1__hI(l_specialAnimationInterface, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StartCanvas__uset_specialAnimationInterface(this, l_specialAnimationInterface)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getSpecialAnimationInterface_0%(this%)
    Return StartCanvas__uget_specialAnimationInterface(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setPaintableInterface_1__pO%(this%, p_paintableInterface%)
    Local l_paintableInterface%
    l_paintableInterface = p_paintableInterface
    StartCanvas__uset_paintableInterface(this, l_paintableInterface)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getPaintableInterface_0%(this%)
    Return StartCanvas__uget_paintableInterface(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setDefaultPaintableInterface_1__pO%(this%, p_defaultPaintableInterface%)
    Local l_defaultPaintableInterface%
    l_defaultPaintableInterface = p_defaultPaintableInterface
    StartCanvas__uset_defaultPaintableInterface(this, l_defaultPaintableInterface)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getDefaultPaintableInterface_0%(this%)
    Return StartCanvas__uget_defaultPaintableInterface(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getHighScoresFactoryInterface_0%(this%)
    Return StartCanvas__uget_highScoresFactoryInterface(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setMenuInputProcessor_1__pO%(this%, p_menuInputProcessor%)
    Local l_menuInputProcessor%
    l_menuInputProcessor = p_menuInputProcessor
    StartCanvas__uset_menuInputProcessor(this, l_menuInputProcessor)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getMenuInputProcessor_0%(this%)
    Return StartCanvas__uget_menuInputProcessor(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getMenuForm_0%(this%)
    Return StartCanvas__uget_menuForm(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setMenuForm_1__pO%(this%, p_menuForm%)
    Local l_menuForm%
    l_menuForm = p_menuForm
    StartCanvas__uset_menuForm(this, l_menuForm)
    Return 0
    Return 0
End Function
Function StartCanvas__m_isInitialized_0%(this%)
    Return StartCanvas__uget_initialized(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getOverlayPaintable_0%(this%)
    Return StartCanvas__uget_overlayPaintable(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setBasicGameDemoPaintable_1__pO%(this%, p_basicGameDemoPaintable%)
    Local l_basicGameDemoPaintable%
    l_basicGameDemoPaintable = p_basicGameDemoPaintable
    StartCanvas__uset_basicGameDemoPaintable(this, l_basicGameDemoPaintable)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getBasicGameDemoPaintable_0%(this%)
    Return StartCanvas__uget_basicGameDemoPaintable(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_setTempWait_1__pI%(this%, p_tempWait%)
    Local l_tempWait%
    l_tempWait = p_tempWait
    StartCanvas__uset_tempWait(this, l_tempWait)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getTempWait_0%(this%)
    Return StartCanvas__uget_tempWait(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_isSingleThread_0%(this%)
    Local jt_0%
    jt_0 = (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0)
    If Not jt_0 Then
        jt_0 = (SWTUtil__sget_isSWT() <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function StartCanvas__m_isRunningInAnotherThread_0%(this%)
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
Function StartCanvas__m_getGameInitializationInterfaceFactoryInterface_0%(this%)
    Return StartCanvas__uget_gameInitializationInterfaceFactoryInterface(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getTitle_0%(this%)
    Return RunnableCanvas__m_getTitle_0(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_isPaused_0%(this%)
    Return RunnableCanvas__m_isPaused_0(this)
    Return 0
    Return 0
End Function
Function StartCanvas__m_getType_0%(this%)
    Return RunnableCanvas__m_getType_0(this)
    Return 0
    Return 0
End Function
; jstr jls_055ac715bc4b2187 "Demo End"
; jstr jls_06a31f00305967e0 "setLoadStateHashtable"
; jstr jls_075363380323b479 "setState"
; jstr jls_20c09bd116ee680d "Demo Thread"
; jstr jls_2eb799210944f5c7 "Wow the AI got a high score!"
; jstr jls_3dbf72bc02aeb57a "Trying to save the AI lol"
; jstr jls_63e7df8783eba40b "Key Event Error"
; jstr jls_6d5049c5f8e8a278 " since not a game"
; jstr jls_708fe21cf61823ce "Demo Thread Running"
; jstr jls_7d0a8fddcacef2a8 "setGameOver"
; jstr jls_97fa66c46c50a88b "getCurrentStateHashtable"
; jstr jls_9bcc95636d813051 "Bot Game Statistics: "
; jstr jls_b7332d2b91ea9d99 "isGameOver"
; jstr jls_d2b25f4a042cc876 "isHighScoreSubmitted"
; jstr jls_d452f8349cc568ff "Not Implemented since not a game"
; jstr jls_ed232145ede1066d "getLoadStateHashtable"
; jstr jls_fc55ec9ed20fca8a "Trying to continue a demo lol - only continue a game canvas not the demo"

