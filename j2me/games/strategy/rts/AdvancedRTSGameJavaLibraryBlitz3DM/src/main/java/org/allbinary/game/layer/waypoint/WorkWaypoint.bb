; jpackage org.allbinary.game.layer.waypoint
; jclass WorkWaypoint extends Waypoint
Global WorkWaypoint__sinit% = 0
Global WorkWaypoint__sv_ID% = 0
Function WorkWaypoint__sget_ID%()
    WorkWaypoint__clinit()
    Return WorkWaypoint__sv_ID
    Return 0
End Function
Function WorkWaypoint__sset_ID%(v%)
    WorkWaypoint__clinit()
    WorkWaypoint__sv_ID = v
    Return v
    Return 0
End Function
Function WorkWaypoint__clinit%()
    If (WorkWaypoint__sinit <> 0) Then
        Return 0
    EndIf
    WorkWaypoint__sinit = 1
    Waypoint__clinit()
    WorkWaypoint__sv_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 25)
    Return 0
    Return 0
End Function
Function WorkWaypoint__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkWaypoint__init_1%(this%, p_ownerLayer%)
    Local l_ownerLayer%
    l_ownerLayer = p_ownerLayer
    Waypoint__init_2(this, l_ownerLayer, WorkSound__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkWaypoint__initFields(this)
    Return 0
    Return 0
End Function
Function WorkWaypoint__new_1%(p_ownerLayer%)
    Local this%
    WorkWaypoint__clinit()
    this = jnew(jcid_WorkWaypoint, jsize_WorkWaypoint)
    WorkWaypoint__init_1(this, p_ownerLayer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkWaypoint__m_visit_1__pO%(this%, p_unitLayer%)
    Local l_unitLayer%, l_size%, l_occupyList%, l_outOfResources%, l_geologicalGeographicMapCellPosition%
    Local l_geologicalResource%, l_index%, jfirst_N79346%, l_maxResourceLoad%, l_waypointInfoHudPaintable%
    Local l_unitWaypointBehavior%, l_rtsLayer%
    l_unitLayer = p_unitLayer
    If (jr_aget(jm_getGroupInterface_0(l_unitLayer), 0) <> jr_aget(jm_getGroupInterface_0(WorkWaypoint__uget_ownerLayer(this)), 0)) Then
        Return 0
    EndIf
    l_size = jm_size_0(jm_getConnectedWaypointList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        l_occupyList = jm_getOccupyingGeographicMapCellPositionList_0(jm_getGeographicMapCellPositionArea_0(WorkWaypoint__uget_ownerLayer(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_outOfResources = 1
        l_geologicalGeographicMapCellPosition = 0
        l_geologicalResource = 0
        l_index = jm_size_0(l_occupyList)
        jfirst_N79346 = 1
        Repeat
            jfirst_N79346 = 0
            l_index = l_index - 1
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_geologicalGeographicMapCellPosition = jm_get_1__hI(l_occupyList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_geologicalResource = jm_getGeologicalResource_0(l_geologicalGeographicMapCellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_getTotal_0(l_geologicalResource) >= 1) Then
                l_outOfResources = 0
                l_maxResourceLoad = jm_getMaxResourceLoad_0(l_unitLayer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_removeAt_1(l_geologicalResource, l_maxResourceLoad)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setLoad_1__hI(l_unitLayer, l_maxResourceLoad)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_waypointInfoHudPaintable = jm_getHudPaintable_0(WorkWaypoint__uget_ownerLayer(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (WorkWaypoint__uget_ownerLayer(this) = jm_getRtsLayer_0(l_waypointInfoHudPaintable)) Then
            jm_updateSelectionInfo_0(l_waypointInfoHudPaintable)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (l_outOfResources = 0) Then
            l_unitWaypointBehavior = jm_getWaypointBehavior_0(l_unitLayer)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_rtsLayer = 0
            While (jm_size_0(jm_getConnectedWaypointList_0(this)) > 0)
                l_rtsLayer = jm_get_1__hI(jm_getConnectedWaypointList_0(this), 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_isDestroyed_0(l_rtsLayer) <> 0) Then
                    jm_remove_1__hO__xRTSLayer(jm_getConnectedWaypointList_0(this), l_rtsLayer)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Else
                    jm_insertWaypoint_2__hIO__xint_RTSLayer(l_unitWaypointBehavior, 0, l_rtsLayer)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkWaypoint__m_getType_0%(this%)
    Return 2
    Return 0
    Return 0
End Function

