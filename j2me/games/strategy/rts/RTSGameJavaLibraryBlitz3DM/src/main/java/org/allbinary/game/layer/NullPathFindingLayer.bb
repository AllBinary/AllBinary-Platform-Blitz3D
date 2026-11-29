; jpackage org.allbinary.game.layer
; jclass NullPathFindingLayer extends Object implements PathFindingLayerInterface
Global NullPathFindingLayer__sinit% = 0
Global NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER% = 0
Function NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER%()
    NullPathFindingLayer__clinit()
    Return NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER
    Return 0
End Function
Function NullPathFindingLayer__sset_NULL_PATH_FINDING_LAYER%(v%)
    NullPathFindingLayer__clinit()
    NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER = v
    Return v
    Return 0
End Function
Function NullPathFindingLayer__clinit%()
    If (NullPathFindingLayer__sinit <> 0) Then
        Return 0
    EndIf
    NullPathFindingLayer__sinit = 1
    Object__clinit()
    NullPathFindingLayer__sv_NULL_PATH_FINDING_LAYER = NullPathFindingLayer__new_0()
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullPathFindingLayer__initFields(this)
    Return 0
End Function
Function NullPathFindingLayer__new_0%()
    Local this%
    NullPathFindingLayer__clinit()
    this = jnew(jcid_NullPathFindingLayer, jsize_NullPathFindingLayer)
    NullPathFindingLayer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullPathFindingLayer__m_getName_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getEndGeographicMapCellPositionList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_shouldHandleStartSameAsEnd_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getGeographicMapCellPositionArea_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getHudPaintable_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_handleCost_1__pO%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getParentLayer_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getRTSLayer2LogHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_setTarget_1__pO%(this%, p_targetGameLayer%)
    Local l_targetGameLayer%
    l_targetGameLayer = p_targetGameLayer
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_init_2__pOO%(this%, p_geographicMapCellHistory%, p_geographicMapCellPositionBasicArrayList%)
    Local l_geographicMapCellHistory%, l_geographicMapCellPositionBasicArrayList%
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_geographicMapCellPositionBasicArrayList = p_geographicMapCellPositionBasicArrayList
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getMoveOutOfBuildAreaPath_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_setClosestGeographicMapCellHistory_1__pO%(this%, p_pathsList%)
    Local l_pathsList%
    l_pathsList = p_pathsList
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_teleportTo_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_setLoad_1__pI%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getSurroundingGeographicMapCellPositionList_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_isSelected_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_shouldAddWaypointFromBuilding_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_isShowMoreCaptionStates_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_trackTo_1__pS%(this%, p_reason%)
    Local l_reason%
    l_reason = p_reason
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_trackToDXY_2__pII%(this%, p_dx%, p_dy%)
    Local l_dx%, l_dy%
    l_dx = p_dx
    l_dy = p_dy
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_buildingChase_2__pOO%(this%, p_allbinaryLayer%, p_cellPosition%)
    Local l_allbinaryLayer%, l_cellPosition%
    l_allbinaryLayer = p_allbinaryLayer
    l_cellPosition = p_cellPosition
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getTrackingEvent_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_allStop_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_isWaypointListEmptyOrOnlyTargets_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getCurrentGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getTopLeftGeographicMapCellPosition_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getCaptionAnimationHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getWaypointBehavior_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getWaypointLogHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getWaypoint2LogHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getWaypointRunnableLogHelper_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getGroupInterface_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_isDestroyed_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullPathFindingLayer__m_getSourceId_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

