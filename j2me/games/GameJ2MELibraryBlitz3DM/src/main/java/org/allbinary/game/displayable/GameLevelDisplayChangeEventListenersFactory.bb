; jpackage org.allbinary.game.displayable
; jclass GameLevelDisplayChangeEventListenersFactory extends Object
; jfield GameLevelDisplayChangeEventListenersFactory list
Global GameLevelDisplayChangeEventListenersFactory__sinit% = 0
Global GameLevelDisplayChangeEventListenersFactory__sv_instance% = 0
Function GameLevelDisplayChangeEventListenersFactory__sget_instance%()
    GameLevelDisplayChangeEventListenersFactory__clinit()
    Return GameLevelDisplayChangeEventListenersFactory__sv_instance
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__sset_instance%(v%)
    GameLevelDisplayChangeEventListenersFactory__clinit()
    GameLevelDisplayChangeEventListenersFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__clinit%()
    If (GameLevelDisplayChangeEventListenersFactory__sinit <> 0) Then
        Return 0
    EndIf
    GameLevelDisplayChangeEventListenersFactory__sinit = 1
    Object__clinit()
    GameLevelDisplayChangeEventListenersFactory__sv_instance = GameLevelDisplayChangeEventListenersFactory__new_0()
    Return 0
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__initFields%(this%)
    GameLevelDisplayChangeEventListenersFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameLevelDisplayChangeEventListenersFactory__initFields(this)
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__new_0%()
    Local this%
    GameLevelDisplayChangeEventListenersFactory__clinit()
    this = jnew(jcid_GameLevelDisplayChangeEventListenersFactory, jsize_GameLevelDisplayChangeEventListenersFactory)
    GameLevelDisplayChangeEventListenersFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__s_getInstance_0%()
    GameLevelDisplayChangeEventListenersFactory__clinit()
    Return GameLevelDisplayChangeEventListenersFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__m_add_1__pO%(this%, p_displayChangeEventListener%)
    Local l_displayChangeEventListener%
    l_displayChangeEventListener = p_displayChangeEventListener
    jm_add_1__hO__xDisplayChangeEventListener(GameLevelDisplayChangeEventListenersFactory__uget_list(this), l_displayChangeEventListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO__xDisplayChangeEventListener(DisplayChangeEventHandler__s_getInstance_0(), l_displayChangeEventListener)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameLevelDisplayChangeEventListenersFactory__m_clear_0%(this%)
    Local l_displayChangeEventHandler%, l_displayChangeEventListener%, l_index%, jfirst_N67390%
    l_displayChangeEventHandler = DisplayChangeEventHandler__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_displayChangeEventListener = 0
    l_index = jm_size_0(GameLevelDisplayChangeEventListenersFactory__uget_list(this))
    jfirst_N67390 = 1
    Repeat
        jfirst_N67390 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_displayChangeEventListener = jr_aget(jgetf_objectArray(GameLevelDisplayChangeEventListenersFactory__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeListener_1__hO__xDisplayChangeEventListener(l_displayChangeEventHandler, l_displayChangeEventListener)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(GameLevelDisplayChangeEventListenersFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

