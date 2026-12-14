; jpackage org.allbinary.game.displayable.canvas
; jclass BasicMenuInputProcessor extends PlayerGameInput implements BaseMotionGestureEventListener
; jfield BasicMenuInputProcessor motionGestureEventList canvas
Global BasicMenuInputProcessor__sinit% = 0
Function BasicMenuInputProcessor__clinit%()
    If (BasicMenuInputProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BasicMenuInputProcessor__sinit = 1
    PlayerGameInput__clinit()
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__initFields%(this%)
    BasicMenuInputProcessor__uset_motionGestureEventList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicMenuInputProcessor__uset_canvas(this, NullCanvas__sget_NULL_CANVAS())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__init_3%(this%, p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%)
    Local l_gameKeyEventList%, l_playerInputId%, l_gameCanvas%
    l_gameKeyEventList = p_gameKeyEventList
    l_playerInputId = p_playerInputId
    l_gameCanvas = p_gameCanvas
    PlayerGameInput__init_3(this, l_gameKeyEventList, BasicArrayListD__new_0(), l_playerInputId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicMenuInputProcessor__initFields(this)
    BasicMenuInputProcessor__uset_canvas(this, l_gameCanvas)
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__new_3%(p_gameKeyEventList%, p_playerInputId%, p_gameCanvas%)
    Local this%
    BasicMenuInputProcessor__clinit()
    this = jnew(jcid_BasicMenuInputProcessor, jsize_BasicMenuInputProcessor)
    BasicMenuInputProcessor__init_3(this, p_gameKeyEventList, p_playerInputId, p_gameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicMenuInputProcessor__m_onMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    jm_add_1__hO__xMotionGestureEvent(BasicMenuInputProcessor__uget_motionGestureEventList(this), l_motionGestureEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__m_onScrolledMotionGestureEvent_1__pO%(this%, p_motionGestureEvent%)
    Local l_motionGestureEvent%
    l_motionGestureEvent = p_motionGestureEvent
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__m_setCanvas_1__pO%(this%, p_canvas%)
    Local l_canvas%
    l_canvas = p_canvas
    BasicMenuInputProcessor__uset_canvas(this, l_canvas)
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__m_getCanvas_0%(this%)
    Return BasicMenuInputProcessor__uget_canvas(this)
    Return 0
    Return 0
End Function
Function BasicMenuInputProcessor__m_processInputList_0%(this%)
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

