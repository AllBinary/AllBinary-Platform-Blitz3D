; jpackage org.allbinary.game.score.displayable
; jclass HighScoresCanvas extends GameCommandCanvas implements HighScoresResultsListener
; jfield HighScoresCanvas paintable highScoreCommandsFactory waitPaintable highScoresPaintable highScoresFactoryInterface colorFillPaintable highScoresHelper gameInfo highScoresCanvasInputProcessor currentCommand hasPainted
Global HighScoresCanvas__sinit% = 0
Global HighScoresCanvas__sv_NAME% = 0
Function HighScoresCanvas__sget_NAME%()
    HighScoresCanvas__clinit()
    Return HighScoresCanvas__sv_NAME
    Return 0
End Function
Function HighScoresCanvas__sset_NAME%(v%)
    HighScoresCanvas__clinit()
    HighScoresCanvas__sv_NAME = v
    Return v
    Return 0
End Function
Function HighScoresCanvas__clinit%()
    If (HighScoresCanvas__sinit <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__sinit = 1
    GameCommandCanvas__clinit()
    HighScoresCanvas__sv_NAME = jr_str(jls_9c613eee3c0336b8)
    Return 0
    Return 0
End Function
Function HighScoresCanvas__initFields%(this%)
    HighScoresCanvas__uset_paintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_highScoreCommandsFactory(this, HighScoreCommandsFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_waitPaintable(this, SimpleTextPaintable__new_2(jgetf_PLEASE_WAIT_FOR_SERVER(HighScoresCanvas__uget_commonStrings(this)), jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_highScoresHelper(this, HighScoresHelperBase__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_currentCommand(this, jr_aget(jgetf_HIGH_SCORE_COMMANDS(HighScoresCanvas__uget_highScoreCommandsFactory(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_hasPainted(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvas__init_6%(this%, p_commandListener%, p_allBinaryGameLayerManager%, p_gameInfo%, p_paintable%, p_highScoresFactoryInterface%, p_highScoresCanvasInputProcessorFactoryInterface%)
    Local l_commandListener%, l_allBinaryGameLayerManager%, l_gameInfo%, l_paintable%, l_highScoresFactoryInterface%
    Local l_highScoresCanvasInputProcessorFactoryInterface%
    l_commandListener = p_commandListener
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_gameInfo = p_gameInfo
    l_paintable = p_paintable
    l_highScoresFactoryInterface = p_highScoresFactoryInterface
    l_highScoresCanvasInputProcessorFactoryInterface = p_highScoresCanvasInputProcessorFactoryInterface
    GameCommandCanvas__init_4(this, l_commandListener, HighScoresCanvas__sget_NAME(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__initFields(this)
    jm_putF_3__hSOS(HighScoresCanvas__uget_logUtil(this), jgetf_START(HighScoresCanvas__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(HighScoresCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_highScoresPaintable(this, l_paintable)
    HighScoresCanvas__uset_highScoresFactoryInterface(this, l_highScoresFactoryInterface)
    HighScoresCanvas__uset_highScoresCanvasInputProcessor(this, jm_getInstance_1__hO(l_highScoresCanvasInputProcessorFactoryInterface, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_gameInfo(this, l_gameInfo)
    jm_setBasicColorP_1__hU(HighScoresCanvas__uget_waitPaintable(this), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(jm_getHighScoresPaintable_0(this), jm_getForegroundBasicColor_0(l_allBinaryGameLayerManager))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_colorFillPaintable(this, jm_getInstance_2__hUZ(ColorFillPaintableFactory__s_getInstance_0(), jm_getBackgroundBasicColor_0(l_allBinaryGameLayerManager), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(jm_getHighScoresArray_0(HighScoresCanvas__uget_highScoresHelper(this))) = jr_alen(jgetf_NO_HIGH_SCORES(NoHighScoresFactory__s_getInstance_0()))) Then
        jm_setPaintable_1__hO(this, HighScoresCanvas__uget_waitPaintable(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(HighScoresCanvas__uget_logUtil(this), jr_str(jls_973450caa8287282), this, jgetf_CONSTRUCTOR(HighScoresCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateCommand_1__hO(this, HighScoresCanvas__uget_currentCommand(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPaintable_1__hO(this, jm_getHighScoresPaintable_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_runTask_1__hO__xHighScoreRunnable(SecondaryThreadPool__s_getInstance_0(), HighScoreRunnable__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvas__new_6%(p_commandListener%, p_allBinaryGameLayerManager%, p_gameInfo%, p_paintable%, p_highScoresFactoryInterface%, p_highScoresCanvasInputProcessorFactoryInterface%)
    Local this%
    HighScoresCanvas__clinit()
    this = jnew(jcid_HighScoresCanvas, jsize_HighScoresCanvas)
    HighScoresCanvas__init_6(this, p_commandListener, p_allBinaryGameLayerManager, p_gameInfo, p_paintable, p_highScoresFactoryInterface, p_highScoresCanvasInputProcessorFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoresCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCommand_1__hU(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(GameCommandsFactory__s_getInstance_0()))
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
Function HighScoresCanvas__m_open_0%(this%)
    GameCommandCanvas__m_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_open_0(HighScoresCanvas__uget_highScoresCanvasInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_close_0%(this%)
    GameCommandCanvas__m_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_close_0(HighScoresCanvas__uget_highScoresCanvasInputProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(HighScoresCanvas__uget_colorFillPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO__xGraphics(HighScoresCanvas__uget_paintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (HighScoresCanvas__uget_waitPaintable(this) <> HighScoresCanvas__uget_paintable(this)) Then
        jm_paint_1__hO__xGraphics(HighScoresCanvas__uget_highScoresCanvasInputProcessor(this), l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    GameCommandCanvas__m_paint_1__hO__xGraphics(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoresCanvas__uset_hasPainted(this, 1)
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_executeUpdate_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_fetchHighScores_2__hOO(HighScoresCanvas__uget_highScoresFactoryInterface(this), jm_getGameInfo_0(this), this)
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
        jm_put_4__hSOSU(HighScoresCanvas__uget_logUtil(this), jgetf_EXCEPTION(HighScoresCanvas__uget_commonStrings(this)), this, jgetf_UPDATE(HighScoresCanvas__uget_commonStrings(this)), l_e)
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
Function HighScoresCanvas__m_getHighScoresPaintable_0%(this%)
    Return HighScoresCanvas__uget_highScoresPaintable(this)
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_setHighScoresArray_1__pA%(this%, p_highScoresArray%)
    Local l_highScoresArray%, jt_0%, l_e%
    l_highScoresArray = p_highScoresArray
    Repeat
        If (l_highScoresArray <> 0) Then
            jm_putF_3__hSOS(HighScoresCanvas__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START(HighScoresCanvas__uget_commonStrings(this))), jr_alen(l_highScoresArray))), this, jr_str(jls_ffa7d67dc74efd76))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(HighScoresCanvas__uget_logUtil(this), jgetf_START(HighScoresCanvas__uget_commonStrings(this)), this, jr_str(jls_ffa7d67dc74efd76))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setHighScoresArray_1__hA(HighScoresCanvas__uget_highScoresHelper(this), l_highScoresArray)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateCommand_1__hO(this, HighScoresCanvas__uget_currentCommand(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPaintable_1__hO(this, jm_getHighScoresPaintable_0(this))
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
        jm_put_4__hSOSU(HighScoresCanvas__uget_logUtil(this), jgetf_EXCEPTION(HighScoresCanvas__uget_commonStrings(this)), this, jgetf_UPDATE(HighScoresCanvas__uget_commonStrings(this)), l_e)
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
Function HighScoresCanvas__m_updateCommand_1__pO%(this%, p_command%)
    Local l_command%, l_gameCommandsFactory%, l_index%, l_nextIndex%, l_highScoresArray%
    l_command = p_command
    jm_putF_3__hSOS(HighScoresCanvas__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START(HighScoresCanvas__uget_commonStrings(this))), jm_toString_1__hO__xCommand(HighScoresCanvas__uget_stringUtil(this), l_command))), this, jgetf_UPDATE(HighScoresCanvas__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameCommandsFactory = GameCommandsFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isHighScoreCommand_1__hO__xCommand(HighScoresCanvas__uget_highScoreCommandsFactory(this), l_command) <> 0) Then
        l_index = jm_getIndex_1__hO__xCommand(HighScoresCanvas__uget_highScoreCommandsFactory(this), l_command)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_nextIndex = (l_index + 1)
        l_highScoresArray = jm_getHighScoresArray_0(HighScoresCanvas__uget_highScoresHelper(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_nextIndex >= jr_alen(l_highScoresArray)) Then
            l_nextIndex = 0
        EndIf
        If (jr_alen(l_highScoresArray) > 0) Then
            jm_setHighScores_1__hO(jm_getHighScoresPaintable_0(this), jr_aget(l_highScoresArray, l_index))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_setHighScores_1__hU(jm_getHighScoresPaintable_0(this), NullHighScoresSingletonFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_index <> l_nextIndex) Then
            jm_removeAllCommands_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addCommand_1__hU(this, jgetf_CLOSE_AND_SHOW_GAME_CANVAS(l_gameCommandsFactory))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_addCommand_1__hU(this, jr_aget(jgetf_HIGH_SCORE_COMMANDS(HighScoresCanvas__uget_highScoreCommandsFactory(this)), l_nextIndex))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    HighScoresCanvas__uset_currentCommand(this, l_command)
    jm_close_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameCommandCanvas__m_initMenu_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_open_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_onChangeRepaint_1__hO(HighScoresCanvas__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_getGameInfo_0%(this%)
    Return HighScoresCanvas__uget_gameInfo(this)
    Return 0
    Return 0
End Function
Function HighScoresCanvas__m_setPaintable_1__pO%(this%, p_paintable%)
    Local l_paintable%
    l_paintable = p_paintable
    HighScoresCanvas__uset_paintable(this, l_paintable)
    jm_onChangeRepaint_1__hO(HighScoresCanvas__uget_repaintBehavior(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_973450caa8287282 "Show HighScores that are already loaded"
; jstr jls_9c613eee3c0336b8 "HighScoresCanvas"
; jstr jls_ffa7d67dc74efd76 "setHighScoresArray"

