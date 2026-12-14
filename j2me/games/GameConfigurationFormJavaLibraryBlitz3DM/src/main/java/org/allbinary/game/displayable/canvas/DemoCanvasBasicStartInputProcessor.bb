; jpackage org.allbinary.game.displayable.canvas
; jclass DemoCanvasBasicStartInputProcessor extends BasicMenuInputProcessor
Global DemoCanvasBasicStartInputProcessor__sinit% = 0
Function DemoCanvasBasicStartInputProcessor__clinit%()
    If (DemoCanvasBasicStartInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    DemoCanvasBasicStartInputProcessor__sinit = 1
    BasicMenuInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function DemoCanvasBasicStartInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function DemoCanvasBasicStartInputProcessor__init_2%(this%, p_gameKeyEventList%, p_gameCanvas%)
    Local l_gameKeyEventList%, l_gameCanvas%
    l_gameKeyEventList = p_gameKeyEventList
    l_gameCanvas = p_gameCanvas
    BasicMenuInputProcessor__init_3(this, l_gameKeyEventList, ($FFFFFFFF), l_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DemoCanvasBasicStartInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function DemoCanvasBasicStartInputProcessor__new_2%(p_gameKeyEventList%, p_gameCanvas%)
    Local this%
    DemoCanvasBasicStartInputProcessor__clinit()
    this = jnew(jcid_DemoCanvasBasicStartInputProcessor, jsize_DemoCanvasBasicStartInputProcessor)
    DemoCanvasBasicStartInputProcessor__init_2(this, p_gameKeyEventList, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DemoCanvasBasicStartInputProcessor__m_processInputList_0%(this%)
    Local l_list%, l_size%, l_gameKeyEvent%, l_index%, jfirst_N76820%
    l_list = jm_getGameKeyEventList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameKeyEvent = 0
    l_index = 0
    jfirst_N76820 = 1
    Repeat
        If (Not jfirst_N76820) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76820 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameKeyEvent = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(DemoCanvasBasicStartInputProcessor__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_07b0bf628bec7002)), jm_toString_1__hO__xGameKeyEvent(StringUtil__s_getInstance_0(), l_gameKeyEvent))), this, jgetf_PROCESS_INPUT(GameInputStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_commandAction_2__hUU(jm_getCustomCommandListener_0(jm_getCanvas_0(this)), jgetf_START_COMMAND(GameCommandsFactory__s_getInstance_0()), NullCanvas__sget_NULL_CANVAS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_size
    Return 0
    Return 0
End Function
; jstr jls_07b0bf628bec7002 "Start GameKey: "

