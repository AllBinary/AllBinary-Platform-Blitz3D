; jpackage org.allbinary.game.input.motion.action
; jclass GameKeyCompleteMotionGestureInputEvent extends CompleteMotionGestureInputEvent implements GameKeyEventSourceInterface
; jfield GameKeyCompleteMotionGestureInputEvent gameKey gameKeyEvent
Global GameKeyCompleteMotionGestureInputEvent__sinit% = 0
Function GameKeyCompleteMotionGestureInputEvent__clinit%()
    If (GameKeyCompleteMotionGestureInputEvent__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyCompleteMotionGestureInputEvent__sinit = 1
    CompleteMotionGestureInputEvent__clinit()
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__initFields%(this%)
    GameKeyCompleteMotionGestureInputEvent__uset_gameKey(this, GameKey__sget_NULL_GAME_KEY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyCompleteMotionGestureInputEvent__uset_gameKeyEvent(this, GameKeyEvent__sget_NONE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__init_3%(this%, p_name%, p_motionGestureInput%, p_inputToGameKeyMapping%)
    Local l_name%, l_motionGestureInput%, l_inputToGameKeyMapping%
    l_name = p_name
    l_motionGestureInput = p_motionGestureInput
    l_inputToGameKeyMapping = p_inputToGameKeyMapping
    CompleteMotionGestureInputEvent__init_2(this, l_name, l_motionGestureInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyCompleteMotionGestureInputEvent__initFields(this)
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__new_3%(p_name%, p_motionGestureInput%, p_inputToGameKeyMapping%)
    Local this%
    GameKeyCompleteMotionGestureInputEvent__clinit()
    this = jnew(jcid_GameKeyCompleteMotionGestureInputEvent, jsize_GameKeyCompleteMotionGestureInputEvent)
    GameKeyCompleteMotionGestureInputEvent__init_3(this, p_name, p_motionGestureInput, p_inputToGameKeyMapping)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_getSourceId_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_update_0%(this%)
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_setGameKeyEvent_1__pO%(this%, p_gameKeyEvent%)
    Local l_gameKeyEvent%
    l_gameKeyEvent = p_gameKeyEvent
    GameKeyCompleteMotionGestureInputEvent__uset_gameKeyEvent(this, l_gameKeyEvent)
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_getGameKeyEvent_0%(this%)
    Return GameKeyCompleteMotionGestureInputEvent__uget_gameKeyEvent(this)
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_setGameKey_1__pO%(this%, p_gameKey%)
    Local l_gameKey%
    l_gameKey = p_gameKey
    GameKeyCompleteMotionGestureInputEvent__uset_gameKey(this, l_gameKey)
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEvent__m_getGameKey_0%(this%)
    Return GameKeyCompleteMotionGestureInputEvent__uget_gameKey(this)
    Return 0
    Return 0
End Function

