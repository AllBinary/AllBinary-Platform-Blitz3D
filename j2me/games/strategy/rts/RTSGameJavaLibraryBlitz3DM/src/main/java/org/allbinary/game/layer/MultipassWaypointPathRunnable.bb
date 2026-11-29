; jpackage org.allbinary.game.layer
; jclass MultipassWaypointPathRunnable extends WaypointPathRunnableBase
; jfield MultipassWaypointPathRunnable logUtil basicArrayListUtil multipassState done list pathFindingInfo FIRST_RUNNABLE SECOND_RUNNABLE END_RUNNABLE ALREADY_ENDED_RUNNABLE currentPassRunnable
Global MultipassWaypointPathRunnable__sinit% = 0
Function MultipassWaypointPathRunnable__clinit%()
    If (MultipassWaypointPathRunnable__sinit <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__sinit = 1
    WaypointPathRunnableBase__clinit()
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__initFields%(this%)
    MultipassWaypointPathRunnable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_basicArrayListUtil(this, BasicArrayListUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_multipassState(this, MultipassState__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_done(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_list(this, jm_getImmutableInstance_0(MultipassWaypointPathRunnable__uget_basicArrayListUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_pathFindingInfo(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_FIRST_RUNNABLE(this, FirstRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_SECOND_RUNNABLE(this, SecondRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_END_RUNNABLE(this, EndRunnable__new_2(this, this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_ALREADY_ENDED_RUNNABLE(this, MultipassWaypointPathRunnable_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_currentPassRunnable(this, MultipassWaypointPathRunnable__uget_FIRST_RUNNABLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__init_0%(this%)
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__initFields(this)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__new_0%()
    Local this%
    MultipassWaypointPathRunnable__clinit()
    this = jnew(jcid_MultipassWaypointPathRunnable, jsize_MultipassWaypointPathRunnable)
    MultipassWaypointPathRunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_setRunning_1__pZ%(this%, p_isRunning%)
    Local l_isRunning%
    l_isRunning = p_isRunning
    MultipassWaypointPathRunnable__uset_runningP(this, l_isRunning)
    If (MultipassWaypointPathRunnable__uget_runningP(this) <> 0) Then
        jm_reset_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        MultipassWaypointPathRunnable__uset_done(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_run_0%(this%)
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_run_0(MultipassWaypointPathRunnable__uget_currentPassRunnable(this))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
Function MultipassWaypointPathRunnable__m_reset2_0%(this%)
    jsetf_step(MultipassWaypointPathRunnable__uget_multipassState(this), 0)
    jsetf_iteration(MultipassWaypointPathRunnable__uget_multipassState(this), 0)
    jsetf_iteration2(MultipassWaypointPathRunnable__uget_multipassState(this), 0)
    MultipassWaypointPathRunnable__uset_pathFindingInfo(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_finish_0%(this%)
    jm_reset2_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_currentPassRunnable(this, MultipassWaypointPathRunnable__uget_ALREADY_ENDED_RUNNABLE(this))
    MultipassWaypointPathRunnable__uset_done(this, 1)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_isDone_0%(this%)
    Return MultipassWaypointPathRunnable__uget_done(this)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_reset_0%(this%)
    jm_reset2_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__uset_currentPassRunnable(this, MultipassWaypointPathRunnable__uget_FIRST_RUNNABLE(this))
    MultipassWaypointPathRunnable__uset_done(this, 0)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_processFirstRunnable_0%(this%)
    Local l_geographicMapCellPosition%, l_localPathFindingInfo%, jt_0%, l_e%, l_commonStrings%
    Repeat
        jm_start_1__hU(jm_getWaypointRunnableLogHelper_0(MultipassWaypointPathRunnable__uget_pathFindingLayer(this)), MultipassWaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_reset2_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(MultipassWaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_geographicMapCellPosition = 0) Then
            jthrow(Exception__new_1(jr_str(jls_e2e492a3ba733437)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        MultipassWaypointPathRunnable__uset_pathFindingInfo(this, jm_getPathFindingInfo_1__hO(jm_getWaypoint_0(jm_getWaypointBehavior_0(MultipassWaypointPathRunnable__uget_targetPathFindingLayer(this))), l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_localPathFindingInfo = MultipassWaypointPathRunnable__uget_pathFindingInfo(this)
        MultipassWaypointPathRunnable__uset_list(this, jm_getPathsList_3__hOOO(jm_getWaypoint_0(jm_getWaypointBehavior_0(MultipassWaypointPathRunnable__uget_targetPathFindingLayer(this))), l_geographicMapCellPosition, l_localPathFindingInfo, MultipassWaypointPathRunnable__uget_multipassState(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (MultipassWaypointPathRunnable__uget_list(this) <> jm_getImmutableInstance_0(MultipassWaypointPathRunnable__uget_basicArrayListUtil(this))) Then
            jm_run_0(MultipassWaypointPathRunnable__uget_END_RUNNABLE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            MultipassWaypointPathRunnable__uset_currentPassRunnable(this, MultipassWaypointPathRunnable__uget_SECOND_RUNNABLE(this))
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
        jm_put_4__hSOSU(MultipassWaypointPathRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_finish_0(this)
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
Function MultipassWaypointPathRunnable__m_processSecondRunnable_0%(this%)
    Local l_geographicMapCellPosition%, l_localPathFindingInfo%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_geographicMapCellPosition = jm_getCurrentGeographicMapCellPosition_0(MultipassWaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_localPathFindingInfo = MultipassWaypointPathRunnable__uget_pathFindingInfo(this)
        MultipassWaypointPathRunnable__uset_list(this, jm_getPathsList_3__hOOO(jm_getWaypoint_0(jm_getWaypointBehavior_0(MultipassWaypointPathRunnable__uget_targetPathFindingLayer(this))), l_geographicMapCellPosition, l_localPathFindingInfo, MultipassWaypointPathRunnable__uget_multipassState(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (MultipassWaypointPathRunnable__uget_list(this) <> jm_getImmutableInstance_0(MultipassWaypointPathRunnable__uget_basicArrayListUtil(this))) Then
            jm_run_0(MultipassWaypointPathRunnable__uget_END_RUNNABLE(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(MultipassWaypointPathRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRunning_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_finish_0(this)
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
Function MultipassWaypointPathRunnable__m_processEndRunnable_0%(this%)
    Local l_waypointBehavior%, jt_0%, l_e%, l_commonStrings%
    Repeat
        l_waypointBehavior = jm_getWaypointBehavior_0(MultipassWaypointPathRunnable__uget_pathFindingLayer(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setWaypointPathsList_1__hO(l_waypointBehavior, MultipassWaypointPathRunnable__uget_list(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_end_1__hU(jm_getWaypointRunnableLogHelper_0(MultipassWaypointPathRunnable__uget_pathFindingLayer(this)), MultipassWaypointPathRunnable__uget_pathFindingLayer(this))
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
        jm_put_4__hSOSU(MultipassWaypointPathRunnable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
    jm_finish_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass FirstRunnable extends WaypointPathRunnableBase
; jfield FirstRunnable jouter multipassWaypointPathRunnable
; jouter FirstRunnable MultipassWaypointPathRunnable
Global FirstRunnable__sinit% = 0
Function FirstRunnable__clinit%()
    If (FirstRunnable__sinit <> 0) Then
        Return 0
    EndIf
    FirstRunnable__sinit = 1
    WaypointPathRunnableBase__clinit()
    Return 0
    Return 0
End Function
Function FirstRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__init_1%(this%, p_multipassWaypointPathRunnable%)
    Local l_multipassWaypointPathRunnable%
    l_multipassWaypointPathRunnable = p_multipassWaypointPathRunnable
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__initFields(this)
    MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable(this, l_multipassWaypointPathRunnable)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__new_1%(p_multipassWaypointPathRunnable%)
    Local this%
    MultipassWaypointPathRunnable__clinit()
    this = jnew(jcid_MultipassWaypointPathRunnable, jsize_MultipassWaypointPathRunnable)
    MultipassWaypointPathRunnable__init_1(this, p_multipassWaypointPathRunnable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_run_0%(this%)
    jm_processFirstRunnable_0(MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass SecondRunnable extends WaypointPathRunnableBase
; jfield SecondRunnable jouter multipassWaypointPathRunnable
; jouter SecondRunnable MultipassWaypointPathRunnable
Global SecondRunnable__sinit% = 0
Function SecondRunnable__clinit%()
    If (SecondRunnable__sinit <> 0) Then
        Return 0
    EndIf
    SecondRunnable__sinit = 1
    WaypointPathRunnableBase__clinit()
    Return 0
    Return 0
End Function
Function SecondRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__init_1%(this%, p_multipassWaypointPathRunnable%)
    Local l_multipassWaypointPathRunnable%
    l_multipassWaypointPathRunnable = p_multipassWaypointPathRunnable
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__initFields(this)
    MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable(this, l_multipassWaypointPathRunnable)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__new_1%(p_multipassWaypointPathRunnable%)
    Local this%
    MultipassWaypointPathRunnable__clinit()
    this = jnew(jcid_MultipassWaypointPathRunnable, jsize_MultipassWaypointPathRunnable)
    MultipassWaypointPathRunnable__init_1(this, p_multipassWaypointPathRunnable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_run_0%(this%)
    jm_processSecondRunnable_0(MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass EndRunnable extends WaypointPathRunnableBase
; jfield EndRunnable jouter multipassWaypointPathRunnable
; jouter EndRunnable MultipassWaypointPathRunnable
Global EndRunnable__sinit% = 0
Function EndRunnable__clinit%()
    If (EndRunnable__sinit <> 0) Then
        Return 0
    EndIf
    EndRunnable__sinit = 1
    WaypointPathRunnableBase__clinit()
    Return 0
    Return 0
End Function
Function EndRunnable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__init_1%(this%, p_multipassWaypointPathRunnable%)
    Local l_multipassWaypointPathRunnable%
    l_multipassWaypointPathRunnable = p_multipassWaypointPathRunnable
    WaypointPathRunnableBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable__initFields(this)
    MultipassWaypointPathRunnable__uset_multipassWaypointPathRunnable(this, l_multipassWaypointPathRunnable)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable__new_1%(p_multipassWaypointPathRunnable%)
    Local this%
    MultipassWaypointPathRunnable__clinit()
    this = jnew(jcid_MultipassWaypointPathRunnable, jsize_MultipassWaypointPathRunnable)
    MultipassWaypointPathRunnable__init_1(this, p_multipassWaypointPathRunnable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassWaypointPathRunnable__m_run_0%(this%)
    jm_processEndRunnable_0(MultipassWaypointPathRunnable__uget_multipassWaypointPathRunnable(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MultipassWaypointPathRunnable_1 extends ARunnable
; jfield MultipassWaypointPathRunnable_1 jouter
; jouter MultipassWaypointPathRunnable_1 MultipassWaypointPathRunnable
Function MultipassWaypointPathRunnable_1__clinit%()
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipassWaypointPathRunnable_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MultipassWaypointPathRunnable_1, jsize_MultipassWaypointPathRunnable_1)
    MultipassWaypointPathRunnable_1__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipassWaypointPathRunnable_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipassWaypointPathRunnable_1__m_run_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_e2e492a3ba733437 "Should never be running here"

