; jpackage org.allbinary.game.layer.unit
; jclass CollidableUnitBehavior extends CollidableRTSBehavior
; jfield CollidableUnitBehavior layerPartialCellPositionsUtil simpleSteeringVisitor
Global CollidableUnitBehavior__sinit% = 0
Function CollidableUnitBehavior__clinit%()
    If (CollidableUnitBehavior__sinit <> 0) Then
        Return 0
    EndIf
    CollidableUnitBehavior__sinit = 1
    CollidableRTSBehavior__clinit()
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__initFields%(this%)
    CollidableUnitBehavior__uset_layerPartialCellPositionsUtil(this, LayerPartialCellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableUnitBehavior__uset_simpleSteeringVisitor(this, SimpleSteeringVisitor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__init_1%(this%, p_collidable%)
    Local l_collidable%
    l_collidable = p_collidable
    CollidableRTSBehavior__init_1(this, l_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CollidableUnitBehavior__initFields(this)
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__new_1%(p_collidable%)
    Local this%
    CollidableUnitBehavior__clinit()
    this = jnew(jcid_CollidableUnitBehavior, jsize_CollidableUnitBehavior)
    CollidableUnitBehavior__init_1(this, p_collidable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CollidableUnitBehavior__m_collideNone_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_rtsLayer%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    jm_chase_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(this, l_ownerLayer, l_collidableInterfaceCompositeInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rtsLayer = l_collidableInterfaceCompositeInterface
    If (jm_getType_0(l_rtsLayer) = UnitLayer__s_getStaticType_0()) Then
        jm_collideUnit_2__hOO__xCollidableCompositeLayer_UnitLayer(this, l_ownerLayer, l_rtsLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__m_steer_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_ownerUnitLayer%, l_unitLayer%
    Local l_angleInfo2%, l_angleInfo%, l_angle%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_ownerUnitLayer = l_ownerLayer
    l_unitLayer = l_collidableInterfaceCompositeInterface
    l_angleInfo2 = jm_getAngleInfoP_0(jm_getRotationAnimationInterface_0(l_unitLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angleInfo = jm_getAngleInfoP_0(jm_getRotationAnimationInterface_0(l_ownerUnitLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angle = (jm_getAngle_0(l_angleInfo) - jm_getAngle_0(l_angleInfo2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((l_angle < 90) Or (l_angle > 270)) Then
        Return 1
    ElseIf ((l_angle >= 90) Or (l_angle <= 270)) Then
        jm_add_1__hU(jm_getGameKeyEventList_0(l_ownerUnitLayer), jm_getInstanceForKey_2__hOU(GameKeyEventFactory__s_getInstance_0(), l_ownerUnitLayer, Canvas__sget_RIGHT()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jthrow(Exception__new_1(jr_str(jls_902b0d55fddef6f8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__m_chase_2__pOO%(this%, p_ownerLayer%, p_collidableInterfaceCompositeInterface%)
    Local l_ownerLayer%, l_collidableInterfaceCompositeInterface%, l_rtsLayer%, l_ownerUnitLayer%
    Local l_list%
    l_ownerLayer = p_ownerLayer
    l_collidableInterfaceCompositeInterface = p_collidableInterfaceCompositeInterface
    l_rtsLayer = l_collidableInterfaceCompositeInterface
    If (jm_getType_0(l_rtsLayer) = UnitLayer__s_getStaticType_0()) Then
        If (jm_contains_1__hO__xCollidableCompositeLayer(jm_getList_0(CollidableUnitBehavior__uget_simpleSteeringVisitor(this)), l_collidableInterfaceCompositeInterface) = 0) Then
            jm_add_1__hO__xCollidableCompositeLayer(jm_getList_0(CollidableUnitBehavior__uget_simpleSteeringVisitor(this)), l_collidableInterfaceCompositeInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        l_ownerUnitLayer = l_ownerLayer
        l_list = jm_getSteeringVisitorList_0(jm_getUnitWaypointBehavior_0(l_ownerUnitLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hO(l_list, CollidableUnitBehavior__uget_simpleSteeringVisitor(this)) = 0) Then
            jm_add_1__hO(l_list, CollidableUnitBehavior__uget_simpleSteeringVisitor(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CollidableUnitBehavior__m_collideUnit_2__pOO%(this%, p_ownerLayer%, p_unitLayer%)
    Local l_ownerLayer%, l_unitLayer%, l_ownerUnitLayer%, l_partialPositionList%, l_geographicMapCompositeInterface%
    Local l_geographicMapInterface%, l_basicGeographicMap%, l_dropCellPositionHistory%, l_tiledLayerUtil%
    Local l_tiledLayer%, jt_0%, l_diff%, l_x%, l_y%, jt_1%
    l_ownerLayer = p_ownerLayer
    l_unitLayer = p_unitLayer
    l_ownerUnitLayer = l_ownerLayer
    l_partialPositionList = UnitLayer__s_getPartialpositionlist_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_geographicMapCompositeInterface = jgetf_allBinaryGameLayerManagerP(l_ownerUnitLayer)
    l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_basicGeographicMap = l_geographicMapInterface
    l_dropCellPositionHistory = DropCellPositionHistory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayerUtil = TiledLayerUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_basicGeographicMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getXP_0(l_ownerLayer) < jm_getXP_0(l_unitLayer))
    If jt_0 Then
        jt_0 = (jm_getX2_0(l_ownerLayer) > jm_getXP_0(l_unitLayer))
    EndIf
    If jt_0 Then
        l_diff = (jm_getWidth_0(l_ownerLayer) + 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_CollidableCompositeLayer_int_int_BasicArrayList(CollidableUnitBehavior__uget_layerPartialCellPositionsUtil(this), l_basicGeographicMap, l_ownerLayer, (0 - l_diff), 0, l_partialPositionList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(l_dropCellPositionHistory, l_partialPositionList) = 0) Then
            l_x = (jm_getXP_0(l_unitLayer) - l_diff)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_getYP_0(l_ownerLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_x = jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_x, jm_getWidth_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_y, jm_getHeight_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPosition_3__hIII(l_ownerLayer, l_x, l_y, jm_getZP_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_UnitLayer_int_int_BasicArrayList(CollidableUnitBehavior__uget_layerPartialCellPositionsUtil(this), l_basicGeographicMap, l_unitLayer, l_diff, 0, l_partialPositionList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(l_dropCellPositionHistory, l_partialPositionList) = 0) Then
            l_x = (jm_getXP_0(l_unitLayer) + l_diff)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_getYP_0(l_unitLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_x = jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_x, jm_getWidth_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_y, jm_getHeight_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPosition_3__hIII(l_unitLayer, l_x, l_y, jm_getZP_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jt_1 = (jm_getYP_0(l_ownerLayer) < jm_getYP_0(l_unitLayer))
    If jt_1 Then
        jt_1 = (jm_getY2_0(l_ownerLayer) > jm_getYP_0(l_unitLayer))
    EndIf
    If jt_1 Then
        l_diff = (jm_getHeight_0(l_ownerLayer) + 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_CollidableCompositeLayer_int_int_BasicArrayList(CollidableUnitBehavior__uget_layerPartialCellPositionsUtil(this), l_basicGeographicMap, l_ownerLayer, 0, (0 - l_diff), l_partialPositionList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(l_dropCellPositionHistory, l_partialPositionList) = 0) Then
            l_x = jm_getXP_0(l_ownerLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = (jm_getYP_0(l_unitLayer) - l_diff)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_x = jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_x, jm_getWidth_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_y, jm_getHeight_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPosition_3__hIII(l_ownerLayer, l_x, l_y, jm_getZP_0(l_ownerLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_getAllDXY_5__hOOIIO__xBasicGeographicMap_UnitLayer_int_int_BasicArrayList(CollidableUnitBehavior__uget_layerPartialCellPositionsUtil(this), l_basicGeographicMap, l_unitLayer, 0, l_diff, l_partialPositionList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_anyCellPositionWithDrop_1__hO__xBasicArrayList(l_dropCellPositionHistory, l_partialPositionList) = 0) Then
            l_x = jm_getXP_0(l_unitLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = (jm_getYP_0(l_unitLayer) + l_diff)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_x = jm_keepOnMapX_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_x, jm_getWidth_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_y = jm_keepOnMapY_3__hOII__xAllBinaryTiledLayer_int_int(l_tiledLayerUtil, l_tiledLayer, l_y, jm_getHeight_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setPosition_3__hIII(l_unitLayer, l_x, l_y, jm_getZP_0(l_unitLayer))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass SimpleSteeringVisitor extends SteeringVisitor
; jfield SimpleSteeringVisitor jouter
; jouter SimpleSteeringVisitor CollidableUnitBehavior
Global SimpleSteeringVisitor__sinit% = 0
Function SimpleSteeringVisitor__clinit%()
    If (SimpleSteeringVisitor__sinit <> 0) Then
        Return 0
    EndIf
    SimpleSteeringVisitor__sinit = 1
    SteeringVisitor__clinit()
    Return 0
    Return 0
End Function
Function SimpleSteeringVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimpleSteeringVisitor__init_1%(this%, p_jouter%)
    SimpleSteeringVisitor__uset_jouter(this, p_jouter)
    SteeringVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SimpleSteeringVisitor__initFields(this)
    Return 0
End Function
Function SimpleSteeringVisitor__new_1%(p_jouter%)
    Local this%
    SimpleSteeringVisitor__clinit()
    this = jnew(jcid_SimpleSteeringVisitor, jsize_SimpleSteeringVisitor)
    SimpleSteeringVisitor__init_1(this, p_jouter)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimpleSteeringVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%, l_logUtil%, l_ownerLayer%, l_allbinaryLayer%, l_clear%, jt_0%, l_e%, l_commonStrings%
    l_anyType = p_anyType
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_ownerLayer = l_anyType
        If (jm_size_0(jm_getList_0(this)) > 0) Then
            l_allbinaryLayer = jm_get_1__hI(jm_getList_0(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_clear = jm_steer_2__hOO__xCollidableCompositeLayer_CollidableCompositeLayer(SimpleSteeringVisitor__uget_jouter(this), l_ownerLayer, l_allbinaryLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_clear <> 0) Then
                jm_clear_0(jm_getList_0(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
            EndIf
            Return jgetf_TRUE(BooleanFactory__s_getInstance_0())
        EndIf
        Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_9de70f6546b2452f), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_902b0d55fddef6f8 "Error"
; jstr jls_9de70f6546b2452f "visit"

