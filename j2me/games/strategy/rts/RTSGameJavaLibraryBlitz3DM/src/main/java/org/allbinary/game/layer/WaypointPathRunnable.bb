; jpackage org.allbinary.game.layer
; jclass WaypointPathRunnable extends WaypointPathRunnableBase
; jfield WaypointPathRunnable logUtil
Global WaypointPathRunnable__sinit% = 0
Function WaypointPathRunnable__clinit%()
    If (WaypointPathRunnable__sinit <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnable__sinit = 1
    WaypointPathRunnableBase__clinit()
    Return 0
    Return 0
End Function
Function WaypointPathRunnable__initFields%(this%)
    WaypointPathRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointPathRunnable__init_0%(this%)
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointPathRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function WaypointPathRunnable__new_0%()
    Local this%
    WaypointPathRunnable__clinit()
    this = jnew(jcid_WaypointPathRunnable, jsize_WaypointPathRunnable)
    WaypointPathRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointPathRunnable__m_run_0%(this%)
    Local l_waypointBehavior%, l_geographicMapCellPosition%, jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_start_1__hU(jm_getWaypointRunnableLogHelper_0(WaypointPathRunnable__uget_pathFindingLayer(this)), WaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_waypointBehavior = jm_getWaypointBehavior_0(WaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(WaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_geographicMapCellPosition = 0) Then
            jthrow(Exception__new_1(jr_str(jls_e2e492a3ba733437)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setWaypointPathsList_1__hU(l_waypointBehavior, jm_getPathsListRunnable_1__hO__xGeographicMapCellPosition(jm_getWaypoint_0(jm_getWaypointBehavior_0(WaypointPathRunnable__uget_targetPathFindingLayer(this))), l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_end_1__hU(jm_getWaypointRunnableLogHelper_0(WaypointPathRunnable__uget_pathFindingLayer(this)), WaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Thread__s_sleep_1__hU((15 + ((WaypointPathRunnable__uget_priorityP(this) * 2))))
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(WaypointPathRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunning_1__hZ(this, 0)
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
Function WaypointPathRunnable__m_isDone_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_e2e492a3ba733437 "Should never be running here"

