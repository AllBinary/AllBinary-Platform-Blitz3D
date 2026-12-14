; jpackage org.allbinary.game.behavior.topview
; jclass PlayerTopViewCharacterBehavior extends TopViewCharacterBehavior
; jfield PlayerTopViewCharacterBehavior logUtil
Global PlayerTopViewCharacterBehavior__sinit% = 0
Function PlayerTopViewCharacterBehavior__clinit%()
    If (PlayerTopViewCharacterBehavior__sinit <> 0) Then
        Return 0
    EndIf
    PlayerTopViewCharacterBehavior__sinit = 1
    TopViewCharacterBehavior__clinit()
    Return 0
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__initFields%(this%)
    PlayerTopViewCharacterBehavior__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__init_0%(this%)
    TopViewCharacterBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PlayerTopViewCharacterBehavior__initFields(this)
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__new_0%()
    Local this%
    PlayerTopViewCharacterBehavior__clinit()
    this = jnew(jcid_PlayerTopViewCharacterBehavior, jsize_PlayerTopViewCharacterBehavior)
    PlayerTopViewCharacterBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO%(this%, p_layer%, p_direction%, p_x%, p_y%, p_geographicMapInterfaceArray%, p_geographicMapCellPosition%)
    Local l_layer%, l_direction%, l_x%, l_y%, l_geographicMapInterfaceArray%, l_geographicMapCellPosition%
    l_layer = p_layer
    l_direction = p_direction
    l_x = p_x
    l_y = p_y
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jm_fireEvent_1__hU(TrackingEventHandler__s_getInstance_0(), jm_getNextInstance_1__hO__xAllBinaryLayer(TrackingEventCircularStaticPool__s_getInstance_0(), l_layer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__m_terrainMove_4__pOAII%(this%, p_layer%, p_geographicMapInterfaceArray%, p_x%, p_y%)
    Local l_layer%, l_geographicMapInterfaceArray%, l_x%, l_y%, l_basicGeographicMapUtil%
    l_layer = p_layer
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_x = p_x
    l_y = p_y
    l_basicGeographicMapUtil = BasicGeographicMapUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPosition_3__hAII(l_basicGeographicMapUtil, l_geographicMapInterfaceArray, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__m_moveIfOnScreen_3__pOII%(this%, p_layer%, p_ax%, p_ay%)
    Local l_layer%, l_ax%, l_ay%
    l_layer = p_layer
    l_ax = p_ax
    l_ay = p_ay
    Return 0
    Return 0
End Function
Function PlayerTopViewCharacterBehavior__m_isTiledLayerMoveable_3__pOII%(this%, p_terrainTiledLayer%, p_x%, p_y%)
    Local l_terrainTiledLayer%, l_x%, l_y%, jt_0%
    l_terrainTiledLayer = p_terrainTiledLayer
    l_x = p_x
    l_y = p_y
    jt_0 = ((((jm_getXP_0(l_terrainTiledLayer) + jm_getLastWidth_0(DisplayInfoSingleton__s_getInstance_0())) < jm_getWidth_0(l_terrainTiledLayer)) Or (l_x < 0)))
    If jt_0 Then
        jt_0 = (((jm_getXP_0(l_terrainTiledLayer) > 0) Or (l_x > 0)))
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function

