; jpackage org.allbinary.game.displayable.canvas
; jclass PopupMenuInputProcessor extends BasicMenuInputProcessor
; jfield PopupMenuInputProcessor rectangleCollisionUtil CLICK_DELAY clickTimeHelper rectangle
Global PopupMenuInputProcessor__sinit% = 0
Function PopupMenuInputProcessor__clinit%()
    If (PopupMenuInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    PopupMenuInputProcessor__sinit = 1
    BasicMenuInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__initFields%(this%)
    PopupMenuInputProcessor__uset_rectangleCollisionUtil(this, RectangleCollisionUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PopupMenuInputProcessor__uset_CLICK_DELAY(this, 120)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PopupMenuInputProcessor__uset_clickTimeHelper(this, TimeDelayHelper__new_1(PopupMenuInputProcessor__uget_CLICK_DELAY(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__init_4%(this%, p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_rectangle%)
    Local l_gameKeyEventList%, l_playerInputId%, l_gameCanvas%, l_rectangle%
    l_gameKeyEventList = p_gameKeyEventList
    l_playerInputId = p_playerInputId
    l_gameCanvas = p_gameCanvas
    l_rectangle = p_rectangle
    BasicMenuInputProcessor__init_3(this, l_gameKeyEventList, l_playerInputId, l_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PopupMenuInputProcessor__initFields(this)
    PopupMenuInputProcessor__uset_rectangle(this, l_rectangle)
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__new_4%(p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_rectangle%)
    Local this%
    PopupMenuInputProcessor__clinit()
    this = jnew(jcid_PopupMenuInputProcessor, jsize_PopupMenuInputProcessor)
    PopupMenuInputProcessor__init_4(this, p_gameKeyEventList, p_playerInputId, p_gameCanvas, p_rectangle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PopupMenuInputProcessor__m_init_1__pO%(this%, p_rectangle%)
    Local l_rectangle%
    l_rectangle = p_rectangle
    PopupMenuInputProcessor__uset_rectangle(this, l_rectangle)
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__m_processInput_1__pI%(this%, p_key%)
    Local l_key%, l_gameCanvas%
    l_key = p_key
    If (l_key = Canvas__sget_KEY_STAR()) Then
        l_gameCanvas = jm_getCanvas_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_toggleMenu_0(l_gameCanvas)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__m_processInputList_0%(this%)
    Local l_motionInputsIndex%, l_list%, l_size%, l_key%, l_gameKeyEvent%, l_index%, jfirst_N82909%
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
        jfirst_N82909 = 1
        Repeat
            If (Not jfirst_N82909) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82909 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameKeyEvent = jr_aget(jgetf_objectArray(l_list), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_gameKeyEvent <> 0) Then
                l_key = jm_getKey_0(l_gameKeyEvent)
                If (jexc <> 0) Then
                    Exit
                EndIf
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
        jm_put_4__hSOSU(PopupMenuInputProcessor__uget_logUtil(this), jgetf_EXCEPTION(PopupMenuInputProcessor__uget_commonStrings(this)), this, jgetf_PROCESS_INPUT(GameInputStrings__s_getInstance_0()), l_e)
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
Function PopupMenuInputProcessor__m_processMotionInputs_0%(this%)
    Local l_lastIndex%, l_motionGestureEvent%
    l_lastIndex = (jm_size_0(PopupMenuInputProcessor__uget_motionGestureEventList(this)) - 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_lastIndex >= 0) Then
        l_motionGestureEvent = jr_aget(jgetf_objectArray(PopupMenuInputProcessor__uget_motionGestureEventList(this)), l_lastIndex)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_processMotionInput_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_clear_0(PopupMenuInputProcessor__uget_motionGestureEventList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_lastIndex
    Return 0
    Return 0
End Function
Function PopupMenuInputProcessor__m_processMotionInput_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%, l_touchMotionGestureFactory%, l_motionGestureInput%, l_point%
    Local l_rectPoint%, l_gameCanvas%
    l_motionGestureEvent = p_motionGestureEvent
    If (l_motionGestureEvent = 0) Then
        jm_putF_3__hSOS(PopupMenuInputProcessor__uget_logUtil(this), jr_str(jls_b5dbd1c443155595), this, jgetf_PROCESS_MOTION_INPUT(PopupMenuInputProcessor__uget_gameInputStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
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
        l_rectPoint = jm_getPoint_0(PopupMenuInputProcessor__uget_rectangle(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isInside_6__hIIIIII(PopupMenuInputProcessor__uget_rectangleCollisionUtil(this), jm_getX_0(l_rectPoint), jm_getY_0(l_rectPoint), (jm_getMaxX_0(PopupMenuInputProcessor__uget_rectangle(this)) + 20), jm_getMaxY_0(PopupMenuInputProcessor__uget_rectangle(this)), jm_getX_0(l_point), jm_getY_0(l_point)) <> 0) Then
            If (jm_isTimeTNT_0(PopupMenuInputProcessor__uget_clickTimeHelper(this)) <> 0) Then
                l_gameCanvas = jm_getCanvas_0(this)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_toggleMenu_0(l_gameCanvas)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b5dbd1c443155595 "Exception: Bug"

