; jpackage org.allbinary.game.multiplayer.layer
; jclass MultiplayerBehavior extends Object
Global MultiplayerBehavior__sinit% = 0
Global MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR% = 0
Function MultiplayerBehavior__sget_NULL_MULTIPLAYER_BEHAVIOR%()
    MultiplayerBehavior__clinit()
    Return MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR
    Return 0
End Function
Function MultiplayerBehavior__sset_NULL_MULTIPLAYER_BEHAVIOR%(v%)
    MultiplayerBehavior__clinit()
    MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR = v
    Return v
    Return 0
End Function
Function MultiplayerBehavior__clinit%()
    If (MultiplayerBehavior__sinit <> 0) Then
        Return 0
    EndIf
    MultiplayerBehavior__sinit = 1
    Object__clinit()
    MultiplayerBehavior__sv_NULL_MULTIPLAYER_BEHAVIOR = MultiplayerBehavior__new_1(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    Return 0
    Return 0
End Function
Function MultiplayerBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultiplayerBehavior__init_1%(this%, p_username%)
    Local l_username%
    l_username = p_username
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiplayerBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function MultiplayerBehavior__new_1%(p_username%)
    Local this%
    MultiplayerBehavior__clinit()
    this = jnew(jcid_MultiplayerBehavior, jsize_MultiplayerBehavior)
    MultiplayerBehavior__init_1(this, p_username)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiplayerBehavior__m_startTick_0%(this%)
    Return 0
    Return 0
End Function
Function MultiplayerBehavior__m_endTick_0%(this%)
    Return 0
    Return 0
End Function
Function MultiplayerBehavior__m_getApproximateElapsed_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

