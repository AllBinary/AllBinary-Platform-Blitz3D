; jpackage org.allbinary.game.displayable.canvas
; jclass NullGameCanvasRunnable extends Object implements GameCanvasRunnableInterface
; jfield NullGameCanvasRunnable gameStateFactory
Global NullGameCanvasRunnable__sinit% = 0
Global NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE% = 0
Function NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE%()
    NullGameCanvasRunnable__clinit()
    Return NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE
    Return 0
End Function
Function NullGameCanvasRunnable__sset_NULL_GAME_CANVAS_RUNNABLE%(v%)
    NullGameCanvasRunnable__clinit()
    NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE = v
    Return v
    Return 0
End Function
Function NullGameCanvasRunnable__clinit%()
    If (NullGameCanvasRunnable__sinit <> 0) Then
        Return 0
    EndIf
    NullGameCanvasRunnable__sinit = 1
    Object__clinit()
    NullGameCanvasRunnable__sv_NULL_GAME_CANVAS_RUNNABLE = NullGameCanvasRunnable__new_0()
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__initFields%(this%)
    NullGameCanvasRunnable__uset_gameStateFactory(this, GameStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullGameCanvasRunnable__initFields(this)
    Return 0
End Function
Function NullGameCanvasRunnable__new_0%()
    Local this%
    NullGameCanvasRunnable__clinit()
    this = jnew(jcid_NullGameCanvasRunnable, jsize_NullGameCanvasRunnable)
    NullGameCanvasRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullGameCanvasRunnable__m_getTitle_0%(this%)
    Return jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_isInitialized_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_isPaused_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_unPause_0%(this%)
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_pause_0%(this%)
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_isHighScoreSubmitted_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_setHighScoreSubmitted_1__pZ%(this%, p_highScoreSubmitted%)
    Local l_highScoreSubmitted%
    l_highScoreSubmitted = p_highScoreSubmitted
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_processGameOver_0%(this%)
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_isGameOver_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_getCurrentStateHashtable_0%(this%)
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_getLoadStateHashtable_0%(this%)
    Return jgetf_NULL_TABLE(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_setLoadStateHashtable_1__pO%(this%, p_hashtable%)
    Local l_hashtable%
    l_hashtable = p_hashtable
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_getType_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_setGameState_1__pO%(this%, p_gameState%)
    Local l_gameState%
    l_gameState = p_gameState
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_getGameState_0%(this%)
    Return jgetf_NO_GAME_STATE(NullGameCanvasRunnable__uget_gameStateFactory(this))
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_itemStateChanged_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_isRunning_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_setRunning_1__pZ%(this%, p_isRunning%)
    Local l_isRunning%
    l_isRunning = p_isRunning
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function NullGameCanvasRunnable__m_run_0%(this%)
    Return 0
    Return 0
End Function

