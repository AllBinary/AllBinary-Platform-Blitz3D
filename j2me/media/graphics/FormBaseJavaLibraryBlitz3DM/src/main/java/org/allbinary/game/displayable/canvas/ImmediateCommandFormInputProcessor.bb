; jpackage org.allbinary.game.displayable.canvas
; jclass ImmediateCommandFormInputProcessor extends CommandFormInputProcessor
; jfield ImmediateCommandFormInputProcessor timeHelper gameCommandCanvas
Global ImmediateCommandFormInputProcessor__sinit% = 0
Function ImmediateCommandFormInputProcessor__clinit%()
    If (ImmediateCommandFormInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    ImmediateCommandFormInputProcessor__sinit = 1
    CommandFormInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function ImmediateCommandFormInputProcessor__initFields%(this%)
    ImmediateCommandFormInputProcessor__uset_timeHelper(this, TimeDelayHelper__new_1(25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImmediateCommandFormInputProcessor__init_4%(this%, p_gameKeyEventList%, p_playerInputId%, p_gameCommandCanvas%, p_form%)
    Local l_gameKeyEventList%, l_playerInputId%, l_gameCommandCanvas%, l_form%
    l_gameKeyEventList = p_gameKeyEventList
    l_playerInputId = p_playerInputId
    l_gameCommandCanvas = p_gameCommandCanvas
    l_form = p_form
    CommandFormInputProcessor__init_4(this, l_gameKeyEventList, l_playerInputId, l_gameCommandCanvas, l_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImmediateCommandFormInputProcessor__initFields(this)
    ImmediateCommandFormInputProcessor__uset_gameCommandCanvas(this, l_gameCommandCanvas)
    Return 0
    Return 0
End Function
Function ImmediateCommandFormInputProcessor__new_4%(p_gameKeyEventList%, p_playerInputId%, p_gameCommandCanvas%, p_form%)
    Local this%
    ImmediateCommandFormInputProcessor__clinit()
    this = jnew(jcid_ImmediateCommandFormInputProcessor, jsize_ImmediateCommandFormInputProcessor)
    ImmediateCommandFormInputProcessor__init_4(this, p_gameKeyEventList, p_playerInputId, p_gameCommandCanvas, p_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImmediateCommandFormInputProcessor__m_onPressGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%, jt_0%, l_e%
    l_gameKeyEvent = p_gameKeyEvent
    Repeat
        CommandFormInputProcessor__m_onPressGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTimeTNT_0(ImmediateCommandFormInputProcessor__uget_timeHelper(this)) <> 0) Then
            jm_processInputList_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onChangeRepaint_1__hU(jgetf_repaintBehavior(ImmediateCommandFormInputProcessor__uget_gameCommandCanvas(this)), jm_getCanvas_0(this))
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
        jm_put_4__hSOSU(ImmediateCommandFormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(ImmediateCommandFormInputProcessor__uget_commonStrings(this)), this, jgetf_ON_PRESS_GAME_KEY(ImmediateCommandFormInputProcessor__uget_gameInputStrings(this)), l_e)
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
Function ImmediateCommandFormInputProcessor__m_onDownGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%, jt_0%, l_e%
    l_gameKeyEvent = p_gameKeyEvent
    Repeat
        CommandFormInputProcessor__m_onDownGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTimeTNT_0(ImmediateCommandFormInputProcessor__uget_timeHelper(this)) <> 0) Then
            jm_processInputList_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onChangeRepaint_1__hU(jgetf_repaintBehavior(ImmediateCommandFormInputProcessor__uget_gameCommandCanvas(this)), jm_getCanvas_0(this))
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
        jm_put_4__hSOSU(ImmediateCommandFormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(ImmediateCommandFormInputProcessor__uget_commonStrings(this)), this, jgetf_ON_DOWN_GAME_KEY(ImmediateCommandFormInputProcessor__uget_gameInputStrings(this)), l_e)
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
Function ImmediateCommandFormInputProcessor__m_onUpGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%, jt_0%, l_e%
    l_gameKeyEvent = p_gameKeyEvent
    Repeat
        CommandFormInputProcessor__m_onUpGameKeyEvent_1__hO__xGameKeyEvent(this, l_gameKeyEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTimeTNT_0(ImmediateCommandFormInputProcessor__uget_timeHelper(this)) <> 0) Then
            jm_processInputList_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onChangeRepaint_1__hU(jgetf_repaintBehavior(ImmediateCommandFormInputProcessor__uget_gameCommandCanvas(this)), jm_getCanvas_0(this))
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
        jm_put_4__hSOSU(ImmediateCommandFormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(ImmediateCommandFormInputProcessor__uget_commonStrings(this)), this, jgetf_ON_UP_GAME_KEY(ImmediateCommandFormInputProcessor__uget_gameInputStrings(this)), l_e)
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
Function ImmediateCommandFormInputProcessor__m_onMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%, jt_0%, l_e%
    l_motionGestureEvent = p_motionGestureEvent
    Repeat
        CommandFormInputProcessor__m_onMotionGestureEvent_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTimeTNT_0(ImmediateCommandFormInputProcessor__uget_timeHelper(this)) <> 0) Then
            jm_processInputList_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onChangeRepaint_1__hU(jgetf_repaintBehavior(ImmediateCommandFormInputProcessor__uget_gameCommandCanvas(this)), jm_getCanvas_0(this))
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
        jm_put_4__hSOSU(ImmediateCommandFormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(ImmediateCommandFormInputProcessor__uget_commonStrings(this)), this, jr_str(jls_570fff28a163312d), l_e)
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
; jstr jls_570fff28a163312d "onMotionGestureEvent"

