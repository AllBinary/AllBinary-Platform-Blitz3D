; jpackage org.allbinary.game.displayable.canvas
; jclass PopupCommandFormInputProcessor extends CommandFormInputProcessor
Global PopupCommandFormInputProcessor__sinit% = 0
Function PopupCommandFormInputProcessor__clinit%()
    If (PopupCommandFormInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    PopupCommandFormInputProcessor__sinit = 1
    CommandFormInputProcessor__clinit()
    Return 0
    Return 0
End Function
Function PopupCommandFormInputProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function PopupCommandFormInputProcessor__init_5%(this%, p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_form%, p_popupMenuInputProcessor%)
    Local l_gameKeyEventList%, l_playerInputId%, l_gameCanvas%, l_form%, l_popupMenuInputProcessor%
    l_gameKeyEventList = p_gameKeyEventList
    l_playerInputId = p_playerInputId
    l_gameCanvas = p_gameCanvas
    l_form = p_form
    l_popupMenuInputProcessor = p_popupMenuInputProcessor
    CommandFormInputProcessor__init_4(this, l_gameKeyEventList, l_playerInputId, l_gameCanvas, l_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PopupCommandFormInputProcessor__initFields(this)
    Return 0
    Return 0
End Function
Function PopupCommandFormInputProcessor__new_5%(p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%, p_form%, p_popupMenuInputProcessor%)
    Local this%
    PopupCommandFormInputProcessor__clinit()
    this = jnew(jcid_PopupCommandFormInputProcessor, jsize_PopupCommandFormInputProcessor)
    PopupCommandFormInputProcessor__init_5(this, p_gameKeyEventList, p_playerInputId, p_gameCanvas, p_form, p_popupMenuInputProcessor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PopupCommandFormInputProcessor__m_processInput_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    Return CommandFormInputProcessor__m_processInput_1__hI(this, l_key)
    Return 0
    Return 0
End Function
Function PopupCommandFormInputProcessor__m_processMotionInput_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    CommandFormInputProcessor__m_processMotionInput_1__hO__xMotionGestureEvent(this, l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

