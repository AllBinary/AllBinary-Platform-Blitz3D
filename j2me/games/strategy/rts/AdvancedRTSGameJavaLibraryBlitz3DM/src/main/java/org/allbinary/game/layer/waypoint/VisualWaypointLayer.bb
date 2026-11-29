; jpackage org.allbinary.game.layer.waypoint
; jclass VisualWaypointLayer extends WaypointLayer
Global VisualWaypointLayer__sinit% = 0
Function VisualWaypointLayer__clinit%()
    If (VisualWaypointLayer__sinit <> 0) Then
        Return 0
    EndIf
    VisualWaypointLayer__sinit = 1
    WaypointLayer__clinit()
    Return 0
    Return 0
End Function
Function VisualWaypointLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function VisualWaypointLayer__init_10%(this%, p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local l_remoteInfo%, l_parentLayer%, l_groupInterface%, l_rootName%, l_name%, l_animationInterfaceFactoryInterface%
    Local l_proceduralAnimationInterfaceFactoryInterface%, l_rectangle%, l_x%, l_y%
    l_remoteInfo = p_remoteInfo
    l_parentLayer = p_parentLayer
    l_groupInterface = p_groupInterface
    l_rootName = p_rootName
    l_name = p_name
    l_animationInterfaceFactoryInterface = p_animationInterfaceFactoryInterface
    l_proceduralAnimationInterfaceFactoryInterface = p_proceduralAnimationInterfaceFactoryInterface
    l_rectangle = p_rectangle
    l_x = p_x
    l_y = p_y
    WaypointLayer__init_10(this, l_remoteInfo, l_parentLayer, l_groupInterface, l_rootName, l_name, l_animationInterfaceFactoryInterface, l_proceduralAnimationInterfaceFactoryInterface, l_rectangle, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisualWaypointLayer__initFields(this)
    Return 0
    Return 0
End Function
Function VisualWaypointLayer__new_10%(p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local this%
    VisualWaypointLayer__clinit()
    this = jnew(jcid_VisualWaypointLayer, jsize_VisualWaypointLayer)
    VisualWaypointLayer__init_10(this, p_remoteInfo, p_parentLayer, p_groupInterface, p_rootName, p_name, p_animationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VisualWaypointLayer__m_createHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = WaypointInfoHudPaintableSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(l_rtsLayerHudPaintable, jm_getForegroundBasicColor_0(VisualWaypointLayer__uget_allBinaryGameLayerManagerP(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRtsLayer_1__hO(l_rtsLayerHudPaintable, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rtsLayerHudPaintable
    Return 0
    Return 0
End Function
Function VisualWaypointLayer__m_getHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = WaypointInfoHudPaintableSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rtsLayerHudPaintable
    Return 0
    Return 0
End Function

