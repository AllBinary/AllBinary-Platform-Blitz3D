; jpackage org.allbinary.game.multiplayer.layer
; jclass RemoteInfo extends Object
Global RemoteInfo__sinit% = 0
Global RemoteInfo__sv_NEW_PLAYER_ID% = 0
Function RemoteInfo__sget_NEW_PLAYER_ID%()
    RemoteInfo__clinit()
    Return RemoteInfo__sv_NEW_PLAYER_ID
    Return 0
End Function
Function RemoteInfo__sset_NEW_PLAYER_ID%(v%)
    RemoteInfo__clinit()
    RemoteInfo__sv_NEW_PLAYER_ID = v
    Return v
    Return 0
End Function
Global RemoteInfo__sv_REMOTE_INFO% = 0
Function RemoteInfo__sget_REMOTE_INFO%()
    RemoteInfo__clinit()
    Return RemoteInfo__sv_REMOTE_INFO
    Return 0
End Function
Function RemoteInfo__sset_REMOTE_INFO%(v%)
    RemoteInfo__clinit()
    RemoteInfo__sv_REMOTE_INFO = v
    Return v
    Return 0
End Function
Function RemoteInfo__clinit%()
    If (RemoteInfo__sinit <> 0) Then
        Return 0
    EndIf
    RemoteInfo__sinit = 1
    Object__clinit()
    RemoteInfo__sv_NEW_PLAYER_ID = 0
    RemoteInfo__sv_REMOTE_INFO = RemoteInfo__new_4(jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()), ($FFFFFFFF), ($FFFFFFFF), RemoteInfo__sget_NEW_PLAYER_ID())
    Return 0
    Return 0
End Function
Function RemoteInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function RemoteInfo__init_4%(this%, p_username%, p_actorSessionId%, p_playerInputId%, p_id%)
    Local l_username%, l_actorSessionId%, l_playerInputId%, l_id%
    l_username = p_username
    l_actorSessionId = p_actorSessionId
    l_playerInputId = p_playerInputId
    l_id = p_id
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoteInfo__initFields(this)
    Return 0
    Return 0
End Function
Function RemoteInfo__new_4%(p_username%, p_actorSessionId%, p_playerInputId%, p_id%)
    Local this%
    RemoteInfo__clinit()
    this = jnew(jcid_RemoteInfo, jsize_RemoteInfo)
    RemoteInfo__init_4(this, p_username, p_actorSessionId, p_playerInputId, p_id)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

