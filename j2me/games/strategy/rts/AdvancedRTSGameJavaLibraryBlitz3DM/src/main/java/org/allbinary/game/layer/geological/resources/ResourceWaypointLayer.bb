; jpackage org.allbinary.game.layer.geological.resources
; jclass ResourceWaypointLayer extends WaypointLayer
Global ResourceWaypointLayer__sinit% = 0
Function ResourceWaypointLayer__clinit%()
    If (ResourceWaypointLayer__sinit <> 0) Then
        Return 0
    EndIf
    ResourceWaypointLayer__sinit = 1
    WaypointLayer__clinit()
    Return 0
    Return 0
End Function
Function ResourceWaypointLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResourceWaypointLayer__init_10%(this%, p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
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
    ResourceWaypointLayer__initFields(this)
    Return 0
    Return 0
End Function
Function ResourceWaypointLayer__new_10%(p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local this%
    ResourceWaypointLayer__clinit()
    this = jnew(jcid_ResourceWaypointLayer, jsize_ResourceWaypointLayer)
    ResourceWaypointLayer__init_10(this, p_remoteInfo, p_parentLayer, p_groupInterface, p_rootName, p_name, p_animationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResourceWaypointLayer__m_createHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = GeologicalResourceInfoHudPaintableSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hU(l_rtsLayerHudPaintable, jm_getForegroundBasicColor_0(ResourceWaypointLayer__uget_allBinaryGameLayerManagerP(this)))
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
Function ResourceWaypointLayer__m_getHudPaintable_0%(this%)
    Local l_rtsLayerHudPaintable%
    l_rtsLayerHudPaintable = GeologicalResourceInfoHudPaintableSingleton__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_rtsLayerHudPaintable
    Return 0
    Return 0
End Function

