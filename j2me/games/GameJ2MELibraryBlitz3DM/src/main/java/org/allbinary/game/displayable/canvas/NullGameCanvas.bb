; jpackage org.allbinary.game.displayable.canvas
; jclass NullGameCanvas extends AllBinaryGameCanvas
; jfield NullGameCanvas runningNull
Global NullGameCanvas__sinit% = 0
Global NullGameCanvas__sv_instance% = 0
Function NullGameCanvas__sget_instance%()
    NullGameCanvas__clinit()
    Return NullGameCanvas__sv_instance
    Return 0
End Function
Function NullGameCanvas__sset_instance%(v%)
    NullGameCanvas__clinit()
    NullGameCanvas__sv_instance = v
    Return v
    Return 0
End Function
Global NullGameCanvas__sv_NO_GAME% = 0
Function NullGameCanvas__sget_NO_GAME%()
    NullGameCanvas__clinit()
    Return NullGameCanvas__sv_NO_GAME
    Return 0
End Function
Function NullGameCanvas__sset_NO_GAME%(v%)
    NullGameCanvas__clinit()
    NullGameCanvas__sv_NO_GAME = v
    Return v
    Return 0
End Function
Global NullGameCanvas__sv_TYPE% = 0
Function NullGameCanvas__sget_TYPE%()
    NullGameCanvas__clinit()
    Return NullGameCanvas__sv_TYPE
    Return 0
End Function
Function NullGameCanvas__sset_TYPE%(v%)
    NullGameCanvas__clinit()
    NullGameCanvas__sv_TYPE = v
    Return v
    Return 0
End Function
Function NullGameCanvas__clinit%()
    If (NullGameCanvas__sinit <> 0) Then
        Return 0
    EndIf
    NullGameCanvas__sinit = 1
    AllBinaryGameCanvas__clinit()
    NullGameCanvas__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    NullGameCanvas__sv_NO_GAME = jr_str(jls_87e1b63789d25a8c)
    NullGameCanvas__sv_TYPE = 1
    Return 0
    Return 0
End Function
Function NullGameCanvas__initFields%(this%)
    NullGameCanvas__uset_runningNull(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullGameCanvas__s_createNull_0%()
    Local jt_0%, l_e%
    NullGameCanvas__clinit()
    Repeat
        Return NullGameCanvas__new_1(AllBinaryGameLayerManager__s_getNullInstance_0())
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSSSU(LogUtil__s_getInstance_0(), jgetf_EXCEPTION(CommonStrings__s_getInstance_0()), jr_str(jls_fc68372d07982f07), jgetf_GET_INSTANCE(CommonStrings__s_getInstance_0()), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(RuntimeException__new_0())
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
Function NullGameCanvas__s_getInstance_0%()
    NullGameCanvas__clinit()
    If (NullGameCanvas__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        NullGameCanvas__sset_instance(NullGameCanvas__s_createNull_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return NullGameCanvas__sget_instance()
    Return 0
    Return 0
End Function
Function NullGameCanvas__s_createCanvas_1__pO%(p_gameLayerManager%)
    Local l_gameLayerManager%, l_nullGameCanvas%
    NullGameCanvas__clinit()
    l_gameLayerManager = p_gameLayerManager
    l_nullGameCanvas = NullGameCanvas__new_1(l_gameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setInitialized_1__hZ(l_nullGameCanvas, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTitle_1__hS(l_nullGameCanvas, NullGameCanvas__sget_NO_GAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_nullGameCanvas
    Return 0
    Return 0
End Function
Function NullGameCanvas__init_1%(this%, p_gameLayerManager%)
    Local l_gameLayerManager%
    l_gameLayerManager = p_gameLayerManager
    AllBinaryGameCanvas__init_5(this, NullCommandListener__sget_NULL_COMMAND_LISTENER(), l_gameLayerManager, NoHighScoresFactory__s_getInstance_0(), BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NullGameCanvas__initFields(this)
    AllBinaryGameCanvas__m_setWait_1__hI(this, 1200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullGameCanvas__new_1%(p_gameLayerManager%)
    Local this%
    NullGameCanvas__clinit()
    this = jnew(jcid_NullGameCanvas, jsize_NullGameCanvas)
    NullGameCanvas__init_1(this, p_gameLayerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullGameCanvas__m_isGameOver_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_setRunning_1__pZ%(this%, p_running%)
    Local l_running%
    l_running = p_running
    NullGameCanvas__uset_runningNull(this, l_running)
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_isRunning_0%(this%)
    Return NullGameCanvas__uget_runningNull(this)
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_pause_0%(this%)
    jm_setPaused_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_unPause_0%(this%)
    jm_setPaused_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_initCommands_1__pO%(this%, p_cmdListener%)
    Local l_cmdListener%
    l_cmdListener = p_cmdListener
    jm_removeAllCommands_0(this)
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
Function NullGameCanvas__m_buildGameInit_1__pZ%(this%, p_isProgress%)
    Local l_isProgress%
    l_isProgress = p_isProgress
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_draw_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function NullGameCanvas__m_run_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(NullGameCanvas__uget_logUtil(this), jgetf_START_RUNNABLE(NullGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(NullGameCanvas__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(NullGameCanvas__uget_logUtil(this), jgetf_END_RUNNABLE(NullGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(NullGameCanvas__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(NullGameCanvas__uget_logUtil(this), jgetf_EXCEPTION(NullGameCanvas__uget_commonStrings(this)), this, jgetf_RUN(NullGameCanvas__uget_commonStrings(this)), l_e)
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
Function NullGameCanvas__m_getType_0%(this%)
    Return NullGameCanvas__sget_TYPE()
    Return 0
    Return 0
End Function
; jstr jls_87e1b63789d25a8c "No Background Game"
; jstr jls_fc68372d07982f07 "NullGameCanvas"

