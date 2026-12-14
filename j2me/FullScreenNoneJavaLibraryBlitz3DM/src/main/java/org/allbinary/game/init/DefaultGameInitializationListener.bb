; jpackage org.allbinary.game.init
; jclass DefaultGameInitializationListener extends Object implements GameInitializedListenerInterface
; jfield DefaultGameInitializationListener logUtil swtJOGLProcessor firstTime
Global DefaultGameInitializationListener__sinit% = 0
Function DefaultGameInitializationListener__clinit%()
    If (DefaultGameInitializationListener__sinit <> 0) Then
        Return 0
    EndIf
    DefaultGameInitializationListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DefaultGameInitializationListener__initFields%(this%)
    DefaultGameInitializationListener__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DefaultGameInitializationListener__uset_swtJOGLProcessor(this, SWTJOGLProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DefaultGameInitializationListener__uset_firstTime(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultGameInitializationListener__init_0%(this%)
    Local l_gameInitializedEventHandler%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DefaultGameInitializationListener__initFields(this)
    l_gameInitializedEventHandler = GameInitializedEventHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAllListeners_0(l_gameInitializedEventHandler)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO__xGameInitializedListenerInterface(l_gameInitializedEventHandler, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultGameInitializationListener__new_0%()
    Local this%
    DefaultGameInitializationListener__clinit()
    this = jnew(jcid_DefaultGameInitializationListener, jsize_DefaultGameInitializationListener)
    DefaultGameInitializationListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DefaultGameInitializationListener__m_onEvent_1__pO%(this%, p_eventObject%)
    Local l_eventObject%
    l_eventObject = p_eventObject
    ForcedLogUtil__s_log_2__hSO(jgetf_PERFORMANCE_MESSAGE(EventStrings__s_getInstance_0()), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultGameInitializationListener__m_onGameInitialized_1__pO%(this%, p_gameInitializedEvent%)
    Local l_gameInitializedEvent%, l_ON_GAME_INITIALIZED%, l_commonStrings%, jt_0%, l_e%
    l_gameInitializedEvent = p_gameInitializedEvent
    l_ON_GAME_INITIALIZED = jr_str(jls_5c69d90127290c53)
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_putF_3__hSOS(DefaultGameInitializationListener__uget_logUtil(this), jgetf_START(l_commonStrings), this, l_ON_GAME_INITIALIZED)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_isHolderCreated_0(DefaultGameInitializationListener__uget_swtJOGLProcessor(this)) = 0)
            jm_putF_3__hSOS(DefaultGameInitializationListener__uget_logUtil(this), jgetf_UPDATE(l_commonStrings), this, l_ON_GAME_INITIALIZED)
            If (jexc <> 0) Then
                Exit
            EndIf
            Thread__s_sleep_1__hI(20)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_1__hI(FeatureResourceInitializationUtil__s_getInstance_0(), jm_getLevel_0(l_gameInitializedEvent))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (DefaultGameInitializationListener__uget_firstTime(this) <> 0) Then
            DefaultGameInitializationListener__uset_firstTime(this, 0)
        Else
            jm_onSurfaceChanged_0(DefaultGameInitializationListener__uget_swtJOGLProcessor(this))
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
        jm_put_4__hSOSU(DefaultGameInitializationListener__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, l_ON_GAME_INITIALIZED, l_e)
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
; jstr jls_5c69d90127290c53 "onGameInitialized"

