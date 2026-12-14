; jpackage org.allbinary.game.input.motion.action
; jclass GameKeyCompleteMotionGestureInputEventFactory extends Object
; jfield GameKeyCompleteMotionGestureInputEventFactory logUtil eventList
Global GameKeyCompleteMotionGestureInputEventFactory__sinit% = 0
Global GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON% = 0
Function GameKeyCompleteMotionGestureInputEventFactory__sget_SINGLETON%()
    GameKeyCompleteMotionGestureInputEventFactory__clinit()
    Return GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__sset_SINGLETON%(v%)
    GameKeyCompleteMotionGestureInputEventFactory__clinit()
    GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__clinit%()
    If (GameKeyCompleteMotionGestureInputEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyCompleteMotionGestureInputEventFactory__sinit = 1
    Object__clinit()
    GameKeyCompleteMotionGestureInputEventFactory__sv_SINGLETON = GameKeyCompleteMotionGestureInputEventFactory__new_0()
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__initFields%(this%)
    GameKeyCompleteMotionGestureInputEventFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyCompleteMotionGestureInputEventFactory__uset_eventList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameKeyCompleteMotionGestureInputEventFactory__initFields(this)
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__new_0%()
    Local this%
    GameKeyCompleteMotionGestureInputEventFactory__clinit()
    this = jnew(jcid_GameKeyCompleteMotionGestureInputEventFactory, jsize_GameKeyCompleteMotionGestureInputEventFactory)
    GameKeyCompleteMotionGestureInputEventFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__s_getInstance_0%()
    GameKeyCompleteMotionGestureInputEventFactory__clinit()
    Return GameKeyCompleteMotionGestureInputEventFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__m_add_1__pO%(this%, p_gameKeyCompleteMotionGestureInputEvent%)
    Local l_gameKeyCompleteMotionGestureInputEvent%
    l_gameKeyCompleteMotionGestureInputEvent = p_gameKeyCompleteMotionGestureInputEvent
    jm_add_1__hO__xGameKeyCompleteMotionGestureInputEvent(GameKeyCompleteMotionGestureInputEventFactory__uget_eventList(this), l_gameKeyCompleteMotionGestureInputEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyCompleteMotionGestureInputEventFactory__m_updateAll_0%(this%)
    Local l_index%, jfirst_N68532%, l_gameKeyCompleteMotionGestureInputEvent%
    jm_putF_3__hSOS(GameKeyCompleteMotionGestureInputEventFactory__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_size_0(GameKeyCompleteMotionGestureInputEventFactory__uget_eventList(this)))), this, jr_str(jls_5fc76a0915591875))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(GameKeyCompleteMotionGestureInputEventFactory__uget_eventList(this)) - 1)
    jfirst_N68532 = 1
    Repeat
        If (Not jfirst_N68532) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N68532 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_gameKeyCompleteMotionGestureInputEvent = jr_aget(jgetf_objectArray(GameKeyCompleteMotionGestureInputEventFactory__uget_eventList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_update_0(l_gameKeyCompleteMotionGestureInputEvent)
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
; jstr jls_5fc76a0915591875 "updateAll"

