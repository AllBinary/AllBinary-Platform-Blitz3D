; jpackage org.allbinary.game.multiplayer.layer
; jclass MultiPlayerGameLayer extends CollidableDestroyableDamageableLayer implements MultiPlayerGameLayerInterface
Global MultiPlayerGameLayer__sinit% = 0
Function MultiPlayerGameLayer__clinit%()
    If (MultiPlayerGameLayer__sinit <> 0) Then
        Return 0
    EndIf
    MultiPlayerGameLayer__sinit = 1
    CollidableDestroyableDamageableLayer__clinit()
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__init_5%(this%, p_remoteInfo%, p_groupInterface%, p_name%, p_layerInfo%, p_viewPosition%)
    Local l_remoteInfo%, l_groupInterface%, l_name%, l_layerInfo%, l_viewPosition%
    l_remoteInfo = p_remoteInfo
    l_groupInterface = p_groupInterface
    l_name = p_name
    l_layerInfo = p_layerInfo
    l_viewPosition = p_viewPosition
    CollidableDestroyableDamageableLayer__init_4(this, l_groupInterface, l_name, l_layerInfo, l_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultiPlayerGameLayer__initFields(this)
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__new_5%(p_remoteInfo%, p_groupInterface%, p_name%, p_layerInfo%, p_viewPosition%)
    Local this%
    MultiPlayerGameLayer__clinit()
    this = jnew(jcid_MultiPlayerGameLayer, jsize_MultiPlayerGameLayer)
    MultiPlayerGameLayer__init_5(this, p_remoteInfo, p_groupInterface, p_name, p_layerInfo, p_viewPosition)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiPlayerGameLayer__m_getMultiplayerBehavior_0%(this%)
    Return MultiplayerBehavior__sget_NULL_MULTIPLAYER_BEHAVIOR()
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__m_setPingInfo_1__pZ%(this%, p_show%)
    Local l_show%
    l_show = p_show
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__m_setFiring_1__pI%(this%, p_firing%)
    Local l_firing%
    l_firing = p_firing
    Return 0
    Return 0
End Function
Function MultiPlayerGameLayer__m_getFiring_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

