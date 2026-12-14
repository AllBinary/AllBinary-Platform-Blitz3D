; jpackage org.allbinary.game.displayable.canvas
; jclass BaseGameBehavior extends DemoGameBehavior
Global BaseGameBehavior__sinit% = 0
Global BaseGameBehavior__sv_instanceC% = 0
Function BaseGameBehavior__sget_instanceC%()
    BaseGameBehavior__clinit()
    Return BaseGameBehavior__sv_instanceC
    Return 0
End Function
Function BaseGameBehavior__sset_instanceC%(v%)
    BaseGameBehavior__clinit()
    BaseGameBehavior__sv_instanceC = v
    Return v
    Return 0
End Function
Function BaseGameBehavior__clinit%()
    If (BaseGameBehavior__sinit <> 0) Then
        Return 0
    EndIf
    BaseGameBehavior__sinit = 1
    DemoGameBehavior__clinit()
    BaseGameBehavior__sv_instanceC = BaseGameBehavior__new_0()
    Return 0
    Return 0
End Function
Function BaseGameBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseGameBehavior__init_0%(this%)
    DemoGameBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseGameBehavior__initFields(this)
    Return 0
End Function
Function BaseGameBehavior__new_0%()
    Local this%
    BaseGameBehavior__clinit()
    this = jnew(jcid_BaseGameBehavior, jsize_BaseGameBehavior)
    BaseGameBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseGameBehavior__s_getInstance_0%()
    BaseGameBehavior__clinit()
    Return BaseGameBehavior__sget_instanceC()
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_init_0%(this%)
    Local l_gameAdState%
    l_gameAdState = jm_getCurrentInstance_0(GameAdStateFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_playingAdState_0(l_gameAdState)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_pause_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%, l_features%, l_currentDisplayableFactory%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(l_features, jgetf_OPENGL_AS_GAME_THREAD(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunnable_1__hU(l_currentDisplayableFactory, jgetf_gamePauseRunnable(l_allBinaryGameCanvas))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_unPause_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%, l_currentDisplayableFactory%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    If (jm_isDefault_1__hU(Features__s_getInstance_0(), jgetf_OPENGL_AS_GAME_THREAD(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        l_currentDisplayableFactory = CurrentDisplayableFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunnable_1__hU(l_currentDisplayableFactory, jgetf_gameRunnable(l_allBinaryGameCanvas))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setDisplayable_1__hO__xAllBinaryGameCanvas(l_currentDisplayableFactory, l_allBinaryGameCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_updateTouch_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_updateTouch2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_updateScreenButtonPaintable_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_updateScreenButtonPaintable2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_setGameState_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_updateGameState_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_removeAllGameKeyInputListeners_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_removeAllGameKeyInputListeners2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_updateEndGameProcessor_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_updateEndGameProcessor2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_buildGame_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_buildGame2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_run_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    jm_run2_0(l_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameBehavior__m_setHighScore_6__pOOSLZZ%(this%, p_abeClientInformation%, p_allBinaryGameCanvas%, p_name%, p_score%, p_autoSubmit%, p_isLast%)
    Local l_abeClientInformation%, l_allBinaryGameCanvas%, l_name%, l_score%, l_autoSubmit%
    Local l_isLast%
    l_abeClientInformation = p_abeClientInformation
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    l_name = p_name
    l_score = p_score
    l_autoSubmit = p_autoSubmit
    l_isLast = p_isLast
    jm_setHighScore2_5__hOSLZZ__xAbeClientInformationInterface_String_long_boolean_boolean(l_allBinaryGameCanvas, l_abeClientInformation, l_name, l_score, l_autoSubmit, l_isLast)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

