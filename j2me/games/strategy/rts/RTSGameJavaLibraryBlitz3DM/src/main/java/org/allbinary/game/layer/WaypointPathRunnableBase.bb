; jpackage org.allbinary.game.layer
; jclass WaypointPathRunnableBase extends Object implements RunnableInterface PriorityRunnable
; jfield WaypointPathRunnableBase layerDistanceUtil pathFindingLayer targetPathFindingLayer priorityP runningP
Global WaypointPathRunnableBase__sinit% = 0
Function WaypointPathRunnableBase__clinit%()
    If (WaypointPathRunnableBase__sinit <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnableBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__initFields%(this%)
    WaypointPathRunnableBase__uset_layerDistanceUtil(this, LayerDistanceUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnableBase__uset_pathFindingLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnableBase__uset_targetPathFindingLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnableBase__uset_priorityP(this, Integer__sget_MAX_VALUE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointPathRunnableBase__initFields(this)
    Return 0
End Function
Function WaypointPathRunnableBase__new_0%()
    Local this%
    WaypointPathRunnableBase__clinit()
    this = jnew(jcid_WaypointPathRunnableBase, jsize_WaypointPathRunnableBase)
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointPathRunnableBase__m_isRunning_0%(this%)
    Return WaypointPathRunnableBase__uget_runningP(this)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_setRunning_1__pZ%(this%, p_isRunning%)
    Local l_isRunning%
    l_isRunning = p_isRunning
    WaypointPathRunnableBase__uset_runningP(this, l_isRunning)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_setThread_1__pO%(this%, p_thread%)
    Local l_thread%
    l_thread = p_thread
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_setTargetLayer_1__pO%(this%, p_waypointLayer%)
    Local l_waypointLayer%
    l_waypointLayer = p_waypointLayer
    WaypointPathRunnableBase__uset_targetPathFindingLayer(this, l_waypointLayer)
    jm_setPriority_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_setPriority_0%(this%)
    Local l_pathFindingLayer%, l_targetLayer%, l_distance%, l_distanceCategory%
    l_pathFindingLayer = WaypointPathRunnableBase__uget_pathFindingLayer(this)
    l_targetLayer = WaypointPathRunnableBase__uget_targetPathFindingLayer(this)
    If (l_targetLayer <> 0) Then
        l_distance = jm_getDistance_2__hOO__xAllBinaryLayer_AllBinaryLayer(WaypointPathRunnableBase__uget_layerDistanceUtil(this), l_targetLayer, l_pathFindingLayer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_distanceCategory = jidiv(l_distance, 70)
        WaypointPathRunnableBase__uset_priorityP(this, l_distanceCategory)
    EndIf
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_getTargetLayer_0%(this%)
    Return WaypointPathRunnableBase__uget_targetPathFindingLayer(this)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_setUnitLayer_1__pO%(this%, p_unitLayer%)
    Local l_unitLayer%
    l_unitLayer = p_unitLayer
    WaypointPathRunnableBase__uset_pathFindingLayer(this, l_unitLayer)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_getPriority_0%(this%)
    Return WaypointPathRunnableBase__uget_priorityP(this)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_isDone_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_run_0%(this%)
    Return 0
    Return 0
End Function
Function WaypointPathRunnableBase__m_reset_0%(this%)
    Return 0
    Return 0
End Function

