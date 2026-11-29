; jpackage org.allbinary.game.input.event
; jclass GameKeyEventFactory extends Object
; jfield GameKeyEventFactory logUtil TOUCH_BUTTON_SOURCE_ID MOTION_GESTURE_SOURCE_ID MAX_SOURCES ARRAY
Global GameKeyEventFactory__sinit% = 0
Global GameKeyEventFactory__sv_instance% = 0
Function GameKeyEventFactory__sget_instance%()
    GameKeyEventFactory__clinit()
    Return GameKeyEventFactory__sv_instance
    Return 0
End Function
Function GameKeyEventFactory__sset_instance%(v%)
    GameKeyEventFactory__clinit()
    GameKeyEventFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameKeyEventFactory__clinit%()
    If (GameKeyEventFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__sinit = 1
    Object__clinit()
    GameKeyEventFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameKeyEventFactory__initFields%(this%)
    GameKeyEventFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__uset_TOUCH_BUTTON_SOURCE_ID(this, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__uset_MOTION_GESTURE_SOURCE_ID(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__uset_MAX_SOURCES(this, 4)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__uset_ARRAY(this, jr_newArray2(GameKeyEventFactory__uget_MAX_SOURCES(this), jgetf_MAX(InputFactory__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameKeyEventFactory__s_getInstance_0%()
    GameKeyEventFactory__clinit()
    If (GameKeyEventFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameKeyEventFactory__sset_instance(GameKeyEventFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameKeyEventFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameKeyEventFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameKeyEventFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GameKeyEventFactory__new_0%()
    Local this%
    GameKeyEventFactory__clinit()
    this = jnew(jcid_GameKeyEventFactory, jsize_GameKeyEventFactory)
    GameKeyEventFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameKeyEventFactory__m_init_0%(this%)
    Local l_nullUtil%, l_size%, l_index%, jfirst_N68434%, l_index2%, jfirst_N68442%
    l_nullUtil = NullUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jgetf_MAX(InputFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = GameKeyEventFactory__uget_MAX_SOURCES(this)
    jfirst_N68434 = 1
    Repeat
        jfirst_N68434 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_index2 = l_size
        jfirst_N68442 = 1
        Repeat
            jfirst_N68442 = 0
            l_index2 = l_index2 - 1
            If (Not (l_index2 >= 0)) Then
                Exit
            EndIf
            jr_aset(jr_aget(GameKeyEventFactory__uget_ARRAY(this), l_index), l_index2, GameKeyEvent__s_createEvent_3__hUII(jgetf_NULL_OBJECT(l_nullUtil), l_index, l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function GameKeyEventFactory__m_getInstanceForKey_2__pOI%(this%, p_anyType%, p_key%)
    Local l_anyType%, l_key%, l_gameKeyEvent%
    l_anyType = p_anyType
    l_key = p_key
    l_gameKeyEvent = jr_aget(jr_aget(GameKeyEventFactory__uget_ARRAY(this), jm_getSourceId_0(l_anyType)), l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_gameKeyEvent
    Return 0
    Return 0
End Function
Function GameKeyEventFactory__m_getInstanceForInput_2__pOO%(this%, p_anyType%, p_input%)
    Local l_anyType%, l_input%, l_gameKeyEvent%
    l_anyType = p_anyType
    l_input = p_input
    l_gameKeyEvent = jr_aget(jr_aget(GameKeyEventFactory__uget_ARRAY(this), jm_getSourceId_0(l_anyType)), jm_getId_0(l_input))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_gameKeyEvent
    Return 0
    Return 0
End Function

