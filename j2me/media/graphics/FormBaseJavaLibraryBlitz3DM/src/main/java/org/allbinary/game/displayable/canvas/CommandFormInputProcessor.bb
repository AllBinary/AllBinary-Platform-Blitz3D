; jpackage org.allbinary.game.displayable.canvas
; jclass CommandFormInputProcessor extends BasicMenuInputProcessor
; jfield CommandFormInputProcessor MOTION_GESTURE_SOURCE_ID CLICK_DELAY clickTimeHelper DOUBLE_CLICK_DELAY doubleClickTimeHelper isSingleKeyProcessing form hasPressed PROCESS_COMMAND NAME_LABEL
Global CommandFormInputProcessor__sinit% = 0
Function CommandFormInputProcessor__clinit%()
    If (CommandFormInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__sinit = 1
    BasicMenuInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__initFields%(this%)
    CommandFormInputProcessor__uset_MOTION_GESTURE_SOURCE_ID(this, jgetf_MOTION_GESTURE_SOURCE_ID(GameKeyEventFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_CLICK_DELAY(this, 150)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_clickTimeHelper(this, TimeDelayHelper__new_1(CommandFormInputProcessor__uget_CLICK_DELAY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_DOUBLE_CLICK_DELAY(this, 1200)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_doubleClickTimeHelper(this, TimeDelayHelper__new_1(CommandFormInputProcessor__uget_DOUBLE_CLICK_DELAY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_isSingleKeyProcessing(this, jm_isSingleKeyProcessing_0(InputFeatureFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_hasPressed(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_PROCESS_COMMAND(this, jr_str(jls_cbe956c815982969))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__uset_NAME_LABEL(this, jr_str(jls_d610b9d1aa21e080))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__init_4%(this%, p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_form%)
    Local l_gameKeyEventList%, l_playerInputId%, l_gameCanvas%, l_form%
    l_gameKeyEventList = p_gameKeyEventList
    l_playerInputId = p_playerInputId
    l_gameCanvas = p_gameCanvas
    l_form = p_form
    BasicMenuInputProcessor__init_3(this, l_gameKeyEventList, l_playerInputId, l_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommandFormInputProcessor__initFields(this)
    CommandFormInputProcessor__uset_form(this, l_form)
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__new_4%(p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_form%)
    Local this%
    CommandFormInputProcessor__clinit()
    this = jnew(jcid_CommandFormInputProcessor, jsize_CommandFormInputProcessor)
    CommandFormInputProcessor__init_4(this, p_gameKeyEventList, p_playerInputId, p_gameCanvas, p_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommandFormInputProcessor__m_processInput_1__pI%(this%, p_key%)
    Local l_key%, jt_0%, jt_1%, jt_2%
    l_key = p_key
    jt_0 = (l_key = Canvas__sget_LEFT())
    If Not jt_0 Then
        jt_0 = (l_key = Canvas__sget_RIGHT())
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (l_key = Canvas__sget_UP())
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (l_key = Canvas__sget_DOWN())
    EndIf
    If jt_2 Then
        jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processInputKey_1__hI(CommandFormInputProcessor__uget_form(this), l_key)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    ElseIf (l_key = Canvas__sget_FIRE()) Then
        jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_processCommand_0(this)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__m_processCommand_0%(this%)
    Local l_commandCurrentSelectionForm%, l_command%, l_features%, l_openGLFeatureFactory%, jt_0%
    Local jt_1%
    l_commandCurrentSelectionForm = CommandFormInputProcessor__uget_form(this)
    l_command = jm_getSelectedCommand_0(l_commandCurrentSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CommandFormInputProcessor__uget_logUtil(this), jm_toString_0(l_command), this, CommandFormInputProcessor__uget_PROCESS_COMMAND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_openGLFeatureFactory = OpenGLFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (SWTUtil__sget_isSWT() <> 0)
    If jt_0 Then
        jt_0 = (jm_isFeature_1__hU(l_features, jgetf_OPENGL(l_openGLFeatureFactory)) <> 0)
    EndIf
    jt_1 = jt_0
    If jt_1 Then
        jt_1 = (l_command <> jgetf_EXIT_COMMAND(GameCommandsFactory__s_getInstance_0()))
    EndIf
    If jt_1 Then
        jm_run_0(CommandRunnable__new_2(this, l_command))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_runTask_1__hO__xCommandRunnable(PrimaryThreadPool__s_getInstance_0(), CommandRunnable__new_2(this, l_command))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_command = jgetf_QUIT_COMMAND(GameCommandsFactory__s_getInstance_0())) Then
        Return ($FFFFFFFF)
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__m_processInputList_0%(this%)
    Local l_motionInputsIndex%, l_list%, l_size%, l_key%, l_gameKeyEvent%, l_index%, jfirst_N83635%
    Local jt_0%, l_e%
    Repeat
        l_motionInputsIndex = jm_processMotionInputs_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getGameKeyEventList_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_key = 0
        l_gameKeyEvent = 0
        l_index = 0
        jfirst_N83635 = 1
        Repeat
            If (Not jfirst_N83635) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N83635 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameKeyEvent = jr_aget(jgetf_objectArray(l_list), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_key = jm_getKey_0(l_gameKeyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getSourceId_0(l_gameKeyEvent) <> CommandFormInputProcessor__uget_MOTION_GESTURE_SOURCE_ID(this)) Then
                If (jm_processInput_1__hI(this, l_key) = 1) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clear_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_size > 0) Or (l_motionInputsIndex >= 0)) Then
            Return 1
        Else
            Return ($FFFFFFFF)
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
        jm_put_4__hSOSU(CommandFormInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(CommandFormInputProcessor__uget_commonStrings(this)), this, jgetf_PROCESS_INPUT(CommandFormInputProcessor__uget_gameInputStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return ($FFFFFFFF)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__m_processMotionInputs_0%(this%)
    Local l_lastIndex%, l_motionGestureEvent%
    l_lastIndex = (jm_size_0(CommandFormInputProcessor__uget_motionGestureEventList(this)) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_lastIndex >= 0) Then
        l_motionGestureEvent = jr_aget(jgetf_objectArray(CommandFormInputProcessor__uget_motionGestureEventList(this)), l_lastIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processMotionInput_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_clear_0(CommandFormInputProcessor__uget_motionGestureEventList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_lastIndex
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__m_processMotionInput_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%, l_touchMotionGestureFactory%, l_motionGestureInput%, l_point%
    Local l_index%
    l_motionGestureEvent = p_motionGestureEvent
    l_touchMotionGestureFactory = TouchMotionGestureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_motionGestureInput = jm_getMotionGesture_0(l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_motionGestureInput = jgetf_RELEASED(l_touchMotionGestureFactory)) Then
        l_point = jm_getCurrentPoint_0(l_motionGestureEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isInForm_1__hO__xGPoint(CommandFormInputProcessor__uget_form(this), l_point) <> 0) Then
            l_index = jm_getSelectedIndexForPoint_1__hO__xGPoint(CommandFormInputProcessor__uget_form(this), l_point)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If (l_index <> ($FFFFFFFF)) Then
                jm_add_1__hU(PrimaryPlayerQueueFactory__s_getInstance_0(), SelectSound__s_getInstance_0())
                If (jexc <> 0) Then
                    Return 0
                EndIf
                If (l_index = jm_getSelectedIndex_0(CommandFormInputProcessor__uget_form(this))) Then
                    If (jm_isTimeTNT_0(CommandFormInputProcessor__uget_clickTimeHelper(this)) <> 0) Then
                        jm_processCommand_0(this)
                        If (jexc <> 0) Then
                            Return 0
                        EndIf
                    EndIf
                Else
                    jm_setSelectedIndex_1__hI(CommandFormInputProcessor__uget_form(this), l_index)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            Else
            EndIf
        EndIf
        If (CommandFormInputProcessor__uget_hasPressed(this) <> 0) Then
            If (jm_isTimeTNT_0(CommandFormInputProcessor__uget_doubleClickTimeHelper(this)) = 0) Then
                jm_putF_3__hSOS(CommandFormInputProcessor__uget_logUtil(this), jr_str(jls_005908c20eca8e8f), this, jgetf_PROCESS_MOTION_INPUT(CommandFormInputProcessor__uget_gameInputStrings(this)))
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_processCommand_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
            jsetf_delay(CommandFormInputProcessor__uget_doubleClickTimeHelper(this), CommandFormInputProcessor__uget_DOUBLE_CLICK_DELAY(this))
            jm_setStartTimeTNT_0(CommandFormInputProcessor__uget_doubleClickTimeHelper(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        CommandFormInputProcessor__uset_hasPressed(this, 0)
    ElseIf (l_motionGestureInput = jgetf_PRESSED(l_touchMotionGestureFactory)) Then
        jsetf_delay(CommandFormInputProcessor__uget_doubleClickTimeHelper(this), 0)
        CommandFormInputProcessor__uset_hasPressed(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function CommandFormInputProcessor__m_toString_0%(this%)
    Return jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), BasicMenuInputProcessor__m_toString_0(this)), CommandFormInputProcessor__uget_NAME_LABEL(this)), jm_toString_0(CommandFormInputProcessor__uget_form(this))))
    Return 0
    Return 0
End Function
; jstr jls_005908c20eca8e8f "Double Press"
; jstr jls_cbe956c815982969 "processCommand"
; jstr jls_d610b9d1aa21e080 " ScrollSelectionForm: "

