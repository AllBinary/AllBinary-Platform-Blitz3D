; jpackage org.allbinary.game.midlet
; jclass DemoGameMidlet extends GameMidlet
Global DemoGameMidlet__sinit% = 0
Function DemoGameMidlet__clinit%()
    If (DemoGameMidlet__sinit <> 0) Then
        Return 0
    EndIf
    DemoGameMidlet__sinit = 1
    GameMidlet__clinit()
    Return 0
    Return 0
End Function
Function DemoGameMidlet__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidlet__init_1%(this%, p_clientInformationFactory%)
    Local l_clientInformationFactory%
    l_clientInformationFactory = p_clientInformationFactory
    GameMidlet__init_1(this, l_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoGameMidlet__initFields(this)
    Return 0
    Return 0
End Function
Function DemoGameMidlet__new_1%(p_clientInformationFactory%)
    Local this%
    DemoGameMidlet__clinit()
    this = jnew(jcid_DemoGameMidlet, jsize_DemoGameMidlet)
    DemoGameMidlet__init_1(this, p_clientInformationFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoGameMidlet__m_isContinue_0%(this%)
    Local l_hashtable%, jt_0%
    l_hashtable = jm_getStartStateHashtable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_hashtable <> 0)
    If jt_0 Then
        jt_0 = (jm_size_0(l_hashtable) > 0)
    EndIf
    If jt_0 Then
        Return 1
    Else
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_getHighestLevel_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_createDemoGameCanvasRunnableInterface_0%(this%)
    jm_putF_3__hSOS(DemoGameMidlet__uget_logUtil(this), jgetf_NOT_IMPLEMENTED(DemoGameMidlet__uget_commonStrings(this)), this, jgetf_CREATE(DemoGameMidlet__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullGameCanvasRunnable__sget_NULL_GAME_CANVAS_RUNNABLE()
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_createGameCanvasRunnable_1__pO%(this%, p_allBinaryGameLayerManager%)
    Local l_allBinaryGameLayerManager%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(DemoGameMidlet__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_createGameCanvasRunnableInterface_0%(this%)
    Return jm_createGameCanvasRunnable_1__hU(this, jm_createGameLayerManager_0(this))
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_demoSetup_0%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_postDemoSetup_0%(this%)
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_setDemo_0%(this%)
    Local l_progressCanvas%
    jm_putF_3__hSOS(DemoGameMidlet__uget_logUtil(this), jgetf_START(DemoGameMidlet__uget_commonStrings(this)), this, jr_str(jls_2d21b350cbffc403))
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
    jm_runTask_1__hO__xDemoRunnable(PrimaryThreadPool__s_getInstance_0(), DemoRunnable__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_createGame_0%(this%)
    Local l_CREATE_GAME%, l_progressCanvas%, l_hashtable%
    l_CREATE_GAME = jr_str(jls_47953d968ab2aed5)
    jm_putF_3__hSOS(DemoGameMidlet__uget_logUtil(this), jgetf_START(DemoGameMidlet__uget_commonStrings(this)), this, l_CREATE_GAME)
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
    l_hashtable = jm_getStartStateHashtable_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStartStateHashtable_1__hU(this, jgetf_NULL_TABLE(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_runTask_1__hO__xCreateGameRunnable(PrimaryThreadPool__s_getInstance_0(), CreateGameRunnable__new_2(this, l_hashtable))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(DemoGameMidlet__uget_logUtil(this), jgetf_END(DemoGameMidlet__uget_commonStrings(this)), this, l_CREATE_GAME)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DemoGameMidlet__m_isReady_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_2d21b350cbffc403 "setDemo"
; jstr jls_47953d968ab2aed5 "createGame"

