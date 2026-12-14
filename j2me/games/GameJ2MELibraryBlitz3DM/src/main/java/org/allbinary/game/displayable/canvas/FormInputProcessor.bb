; jpackage org.allbinary.game.displayable.canvas
; jclass FormInputProcessor extends InputProcessor
; jfield FormInputProcessor logUtil commonStrings gameKeyEventFactory downKeyEventHandler upGameKeyEventHandler inputFactory platformKeyFactory allBinaryGameCanvas
Global FormInputProcessor__sinit% = 0
Function FormInputProcessor__clinit%()
    If (FormInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__sinit = 1
    InputProcessor__clinit()
    Return 0
    Return 0
End Function
Function FormInputProcessor__initFields%(this%)
    FormInputProcessor__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_gameKeyEventFactory(this, GameKeyEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_downKeyEventHandler(this, DownKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_upGameKeyEventHandler(this, UpGameKeyEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_inputFactory(this, InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__uset_platformKeyFactory(this, PlatformKeyFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FormInputProcessor__init_1%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    InputProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormInputProcessor__initFields(this)
    FormInputProcessor__uset_allBinaryGameCanvas(this, l_allBinaryGameCanvas)
    Return 0
    Return 0
End Function
Function FormInputProcessor__new_1%(p_allBinaryGameCanvas%)
    Local this%
    FormInputProcessor__clinit()
    this = jnew(jcid_FormInputProcessor, jsize_FormInputProcessor)
    FormInputProcessor__init_1(this, p_allBinaryGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormInputProcessor__m_keyPressedByDevice_2__pII%(this%, p_keyCode%, p_deviceId%)
    Local l_keyCode%, l_deviceId%, l_input%, l_gameKeyEvent%, jt_0%, l_e%
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Repeat
        PreLogUtil__s_put_3__hSOU(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_KEY_CODE_LABEL(FormInputProcessor__uget_inputFactory(this))), l_keyCode), jgetf_SPACE(CommonSeps__s_getInstance_0())), jgetf_DEVICE_ID_LABEL(FormInputProcessor__uget_inputFactory(this))), l_deviceId)), this, jgetf_KEY_PRESSED(FormInputProcessor__uget_gameInputStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_input = jm_getInstanceById_1__hI(FormInputProcessor__uget_inputFactory(this), l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_gameKeyEvent = jm_getInstanceForInput_2__hOO(FormInputProcessor__uget_gameKeyEventFactory(this), FormInputProcessor__uget_allBinaryGameCanvas(this), l_input)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_fireEventForGameKeyEvent_1__hO__xGameKeyEvent(FormInputProcessor__uget_downKeyEventHandler(this), l_gameKeyEvent)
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
        jm_put_4__hSOSU(FormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(FormInputProcessor__uget_commonStrings(this)), this, jgetf_ADD_KEY_EVENT(FormInputProcessor__uget_gameInputStrings(this)), l_e)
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
Function FormInputProcessor__m_keyReleasedByDevice_3__pOII%(this%, p_canvas%, p_keyCode%, p_deviceId%)
    Local l_canvas%, l_keyCode%, l_deviceId%, l_input%, l_gameKey%, l_gameKeyEventSourceInterface%
    Local l_gameKeyEvent%, jt_0%, l_e%
    l_canvas = p_canvas
    l_keyCode = p_keyCode
    l_deviceId = p_deviceId
    Repeat
        l_input = jm_getInstanceById_1__hI(FormInputProcessor__uget_inputFactory(this), l_keyCode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEnter_1__hO__xInput(FormInputProcessor__uget_platformKeyFactory(this), l_input) <> 0) Then
            PreLogUtil__s_put_3__hSOU(jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_KEY_CODE_LABEL(FormInputProcessor__uget_inputFactory(this))), l_keyCode), jgetf_SPACE(CommonSeps__s_getInstance_0())), jgetf_DEVICE_ID_LABEL(FormInputProcessor__uget_inputFactory(this))), l_deviceId)), this, jgetf_KEY_RELEASED(FormInputProcessor__uget_gameInputStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gameKey = jgetf_KEY_NUM0(GameKeyFactory__s_getInstance_0())
            If (jexc <> 0) Then
                Exit
            EndIf
            l_gameKeyEventSourceInterface = l_canvas
            l_gameKeyEvent = jm_getInstanceForInput_2__hOO__xGameKeyEventSourceInterface_GameKey(FormInputProcessor__uget_gameKeyEventFactory(this), l_gameKeyEventSourceInterface, l_gameKey)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(FormInputProcessor__uget_upGameKeyEventHandler(this), l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fireEvent_1__hO__xGameKeyEvent(jm_getInstanceForDevice_1__hI(FormInputProcessor__uget_upGameKeyEventHandler(this), l_deviceId), l_gameKeyEvent)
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
        jm_put_4__hSOSU(FormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(FormInputProcessor__uget_commonStrings(this)), this, jgetf_ADD_KEY_EVENT(FormInputProcessor__uget_gameInputStrings(this)), l_e)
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

