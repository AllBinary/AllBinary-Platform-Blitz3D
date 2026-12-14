; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointLayer extends AdvancedRTSGameLayer
Global WaypointLayer__sinit% = 0
Function WaypointLayer__clinit%()
    If (WaypointLayer__sinit <> 0) Then
        Return 0
    EndIf
    WaypointLayer__sinit = 1
    AdvancedRTSGameLayer__clinit()
    Return 0
    Return 0
End Function
Function WaypointLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointLayer__init_10%(this%, p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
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
    AdvancedRTSGameLayer__init_18(this, l_remoteInfo, l_parentLayer, AdvancedRTSProperties__s_createProperties_0(), l_groupInterface, l_rootName, l_name, Health__new_1(1000), NullRTSFormInputFactory__s_getInstance_0(), l_animationInterfaceFactoryInterface, l_animationInterfaceFactoryInterface, l_animationInterfaceFactoryInterface, l_animationInterfaceFactoryInterface, l_animationInterfaceFactoryInterface, l_proceduralAnimationInterfaceFactoryInterface, l_rectangle, l_x, l_y, TileLayerPositionIntoViewPosition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointLayer__initFields(this)
    jm_setCollidableInferface_1__hO__xCollidableWaypointBehavior(this, CollidableWaypointBehavior__new_1(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWaypoint_1__hO__xWaypoint(jm_getWaypointBehavior_0(this), Waypoint__new_2(this, AttackSound__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hU(this, WaypointLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointLayer__new_10%(p_remoteInfo%, p_parentLayer%, p_groupInterface%, p_rootName%, p_name%, p_animationInterfaceFactoryInterface%, p_proceduralAnimationInterfaceFactoryInterface%, p_rectangle%, p_x%, p_y%)
    Local this%
    WaypointLayer__clinit()
    this = jnew(jcid_WaypointLayer, jsize_WaypointLayer)
    WaypointLayer__init_10(this, p_remoteInfo, p_parentLayer, p_groupInterface, p_rootName, p_name, p_animationInterfaceFactoryInterface, p_proceduralAnimationInterfaceFactoryInterface, p_rectangle, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointLayer__m_construct_1__pO%(this%, p_rtsPlayerLayerInterface%)
    Local l_rtsPlayerLayerInterface%
    l_rtsPlayerLayerInterface = p_rtsPlayerLayerInterface
    WaypointLayer__uset_percentCompleteP(this, 100)
    jm_initVisibility_1__hO__xRTSPlayerLayerInterface(this, l_rtsPlayerLayerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointLayer__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (jm_isVisible_0(this) <> 0) Then
        AdvancedRTSGameLayer__m_paint_1__hO__xGraphics(this, l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WaypointLayer__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%, jt_0%, l_e%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Repeat
        jm_nextFrame_0(WaypointLayer__uget_indexedButShouldBeRotationAnimationInterface(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(WaypointLayer__uget_logUtil(this), jgetf_EXCEPTION(WaypointLayer__uget_commonStrings(this)), this, jr_str(jls_8bc7c5d6680eb3a0), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointLayer__m_damage_2__pII%(this%, p_damage%, p_damageType%)
    Local l_damage%, l_damageType%
    l_damage = p_damage
    l_damageType = p_damageType
    Return 0
    Return 0
End Function
Function WaypointLayer__m_getDamage_1__pI%(this%, p_damageType%)
    Local l_damageType%
    l_damageType = p_damageType
    Return 0
    Return 0
    Return 0
End Function
Function WaypointLayer__m_setDestroyed_1__pZ%(this%, p_destroyed%)
    Local l_destroyed%
    l_destroyed = p_destroyed
    AdvancedRTSGameLayer__m_setDestroyed_1__hZ(this, l_destroyed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDestroyed_0(this) <> 0) Then
        jm_removeLayer_1__hO(WaypointCellPositionHistory__s_getInstance_0(), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WaypointLayer__m_getType_0%(this%)
    Return WaypointLayer__s_getStaticType_0()
    Return 0
    Return 0
End Function
Function WaypointLayer__s_getStaticType_0%()
    WaypointLayer__clinit()
    Return 4
    Return 0
    Return 0
End Function
Function WaypointLayer__m_isSelfUpgradeable_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_8bc7c5d6680eb3a0 "processTick"

