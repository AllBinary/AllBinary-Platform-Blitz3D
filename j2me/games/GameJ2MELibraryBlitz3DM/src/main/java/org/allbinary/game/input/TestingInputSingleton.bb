; jpackage org.allbinary.game.input
; jclass TestingInputSingleton extends AllBinaryGameLayer implements GameInputInterface
; jfield TestingInputSingleton inputProcessorArray testInputPaintable
Global TestingInputSingleton__sinit% = 0
Global TestingInputSingleton__sv_instance% = 0
Function TestingInputSingleton__sget_instance%()
    TestingInputSingleton__clinit()
    Return TestingInputSingleton__sv_instance
    Return 0
End Function
Function TestingInputSingleton__sset_instance%(v%)
    TestingInputSingleton__clinit()
    TestingInputSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function TestingInputSingleton__clinit%()
    If (TestingInputSingleton__sinit <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton__sinit = 1
    AllBinaryGameLayer__clinit()
    TestingInputSingleton__sv_instance = TestingInputSingleton__new_0()
    Return 0
    Return 0
End Function
Function TestingInputSingleton__initFields%(this%)
    TestingInputSingleton__uset_inputProcessorArray(this, jr_newArray(jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton__uset_testInputPaintable(this, NullPaintable__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestingInputSingleton__s_getInstance_0%()
    TestingInputSingleton__clinit()
    Return TestingInputSingleton__sget_instance()
    Return 0
    Return 0
End Function
Function TestingInputSingleton__init_0%(this%)
    AllBinaryGameLayer__init_3(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), RectangleFactory__sget_SINGLETON(), ViewPosition__s_getInstanceD_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton__initFields(this)
    GameInputProcessorUtil__s_init_1__hA(TestingInputSingleton__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestingInputSingleton__new_0%()
    Local this%
    TestingInputSingleton__clinit()
    this = jnew(jcid_TestingInputSingleton, jsize_TestingInputSingleton)
    TestingInputSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton__m_initInputProcessors_0%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton__m_initInputProcessorsForTestInput_1__pO%(this%, p_aTestInputInterface%)
    Local l_aTestInputInterface%, l_testInputInterface%
    l_aTestInputInterface = p_aTestInputInterface
    l_testInputInterface = l_aTestInputInterface
    TestingInputSingleton__uset_testInputPaintable(this, l_testInputInterface)
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_UP(), TestingInputSingleton_1__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_DOWN(), TestingInputSingleton_2__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_LEFT(), TestingInputSingleton_3__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_RIGHT(), TestingInputSingleton_4__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM7(), TestingInputSingleton_5__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(TestingInputSingleton__uget_inputProcessorArray(this), Canvas__sget_KEY_NUM9(), TestingInputSingleton_6__new_2(this, l_testInputInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameInputProcessorUtil__s_init_1__hA(TestingInputSingleton__uget_inputProcessorArray(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestingInputSingleton__m_processInputList_2__pOO%(this%, p_allbinaryLayerManager%, p_list%)
    Local l_allbinaryLayerManager%, l_list%, l_key%, l_gameKeyEvent%, l_size%, l_index%, jfirst_N79235%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_list = p_list
    l_key = 0
    l_gameKeyEvent = 0
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79235 = 1
    Repeat
        If (Not jfirst_N79235) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79235 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameKeyEvent = (jr_aget(jgetf_objectArray(l_list), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = jm_getKey_0(l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_processEvent_2__hOU(jr_aget(TestingInputSingleton__uget_inputProcessorArray(this), l_key), l_allbinaryLayerManager, GameKeyEvent__sget_NONE())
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
Function TestingInputSingleton__m_processInput_1__pO%(this%, p_allbinaryLayerManager%)
    Local l_allbinaryLayerManager%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    jm_processInputList_2__hOU(this, l_allbinaryLayerManager, jm_getGameKeyEventList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(jm_getGameKeyEventList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestingInputSingleton__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(TestingInputSingleton__uget_testInputPaintable(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestingInputSingleton__m_implmentsGameInputInterface_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_1 extends GameInputProcessor
; jfield TestingInputSingleton_1 jouter c_testInputInterface
; jouter TestingInputSingleton_1 TestingInputSingleton
Function TestingInputSingleton_1__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_1__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_1, jsize_TestingInputSingleton_1)
    TestingInputSingleton_1__uset_jouter(this, p_jouter)
    TestingInputSingleton_1__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_1__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_up_0(TestingInputSingleton_1__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_2 extends GameInputProcessor
; jfield TestingInputSingleton_2 jouter c_testInputInterface
; jouter TestingInputSingleton_2 TestingInputSingleton
Function TestingInputSingleton_2__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_2__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_2, jsize_TestingInputSingleton_2)
    TestingInputSingleton_2__uset_jouter(this, p_jouter)
    TestingInputSingleton_2__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_2__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_down_0(TestingInputSingleton_2__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_3 extends GameInputProcessor
; jfield TestingInputSingleton_3 jouter c_testInputInterface
; jouter TestingInputSingleton_3 TestingInputSingleton
Function TestingInputSingleton_3__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_3__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_3, jsize_TestingInputSingleton_3)
    TestingInputSingleton_3__uset_jouter(this, p_jouter)
    TestingInputSingleton_3__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_3__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_left_0(TestingInputSingleton_3__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_4 extends GameInputProcessor
; jfield TestingInputSingleton_4 jouter c_testInputInterface
; jouter TestingInputSingleton_4 TestingInputSingleton
Function TestingInputSingleton_4__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_4__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_4, jsize_TestingInputSingleton_4)
    TestingInputSingleton_4__uset_jouter(this, p_jouter)
    TestingInputSingleton_4__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_4__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_right_0(TestingInputSingleton_4__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_5 extends GameInputProcessor
; jfield TestingInputSingleton_5 jouter c_testInputInterface
; jouter TestingInputSingleton_5 TestingInputSingleton
Function TestingInputSingleton_5__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_5__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_5, jsize_TestingInputSingleton_5)
    TestingInputSingleton_5__uset_jouter(this, p_jouter)
    TestingInputSingleton_5__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_5__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_strafeLeft_0(TestingInputSingleton_5__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TestingInputSingleton_6 extends GameInputProcessor
; jfield TestingInputSingleton_6 jouter c_testInputInterface
; jouter TestingInputSingleton_6 TestingInputSingleton
Function TestingInputSingleton_6__clinit%()
    Return 0
    Return 0
End Function
Function TestingInputSingleton_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestingInputSingleton_6__new_2%(p_jouter%, p_c_testInputInterface%)
    Local this%
    this = jnew(jcid_TestingInputSingleton_6, jsize_TestingInputSingleton_6)
    TestingInputSingleton_6__uset_jouter(this, p_jouter)
    TestingInputSingleton_6__uset_c_testInputInterface(this, p_c_testInputInterface)
    GameInputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestingInputSingleton_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TestingInputSingleton_6__m_processEvent_2__pOO%(this%, p_allbinaryLayerManager%, p_gameKeyEvent%)
    Local l_allbinaryLayerManager%, l_gameKeyEvent%
    l_allbinaryLayerManager = p_allbinaryLayerManager
    l_gameKeyEvent = p_gameKeyEvent
    jm_strafeRight_0(TestingInputSingleton_6__uget_c_testInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

