; jpackage org.allbinary.game.input.form
; jclass AssignWaypointsUtil extends Object
; jfield AssignWaypointsUtil logUtil WAYPOINT_EVENT
Global AssignWaypointsUtil__sinit% = 0
Global AssignWaypointsUtil__sv_instance% = 0
Function AssignWaypointsUtil__sget_instance%()
    AssignWaypointsUtil__clinit()
    Return AssignWaypointsUtil__sv_instance
    Return 0
End Function
Function AssignWaypointsUtil__sset_instance%(v%)
    AssignWaypointsUtil__clinit()
    AssignWaypointsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function AssignWaypointsUtil__clinit%()
    If (AssignWaypointsUtil__sinit <> 0) Then
        Return 0
    EndIf
    AssignWaypointsUtil__sinit = 1
    Object__clinit()
    AssignWaypointsUtil__sv_instance = AssignWaypointsUtil__new_0()
    Return 0
    Return 0
End Function
Function AssignWaypointsUtil__initFields%(this%)
    AssignWaypointsUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AssignWaypointsUtil__uset_WAYPOINT_EVENT(this, RTSLayerEvent__new_1(NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AssignWaypointsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AssignWaypointsUtil__initFields(this)
    Return 0
End Function
Function AssignWaypointsUtil__new_0%()
    Local this%
    AssignWaypointsUtil__clinit()
    this = jnew(jcid_AssignWaypointsUtil, jsize_AssignWaypointsUtil)
    AssignWaypointsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AssignWaypointsUtil__s_getInstance_0%()
    AssignWaypointsUtil__clinit()
    Return AssignWaypointsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function AssignWaypointsUtil__m_set_2__pOO%(this%, p_unitLayer%, p_ownerAdvancedRTSGameLayer%)
    Local l_unitLayer%, l_ownerAdvancedRTSGameLayer%, l_list%, l_unitWaypointBehavior%, l_index%
    Local jfirst_N79158%, l_ownedWaypointLayer%, l_waypointLayer%, jt_0%, l_e%, l_commonStrings%
    l_unitLayer = p_unitLayer
    l_ownerAdvancedRTSGameLayer = p_ownerAdvancedRTSGameLayer
    Repeat
        l_list = jm_getOwnedWaypointList_0(jm_getWaypointBehavior_0(l_ownerAdvancedRTSGameLayer))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_unitWaypointBehavior = jm_getWaypointBehavior_0(l_unitLayer)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = (jm_size_0(l_list) - 1)
        jfirst_N79158 = 1
        Repeat
            If (Not jfirst_N79158) Then
                l_index = (l_index - 1)
            EndIf
            jfirst_N79158 = 0
            If (Not (l_index >= 0)) Then
                Exit
            EndIf
            l_ownedWaypointLayer = jm_get_1__hI(l_list, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setRtsLayer_1__hO__xRTSLayer(AssignWaypointsUtil__uget_WAYPOINT_EVENT(this), l_ownedWaypointLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onWaypointEvent_1__hO(l_unitWaypointBehavior, AssignWaypointsUtil__uget_WAYPOINT_EVENT(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_waypointLayer = jm_getWaypointLayer_0(PrimaryWaypointHelper__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_waypointLayer <> NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER()) Then
            jm_setRtsLayer_1__hO__xPathFindingLayerInterface(AssignWaypointsUtil__uget_WAYPOINT_EVENT(this), l_waypointLayer)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_onWaypointEvent_1__hO(l_unitWaypointBehavior, AssignWaypointsUtil__uget_WAYPOINT_EVENT(this))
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
        jm_put_4__hSOSU(AssignWaypointsUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_cdaeeeba9b4a4c5e), l_e)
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
; jstr jls_cdaeeeba9b4a4c5e "set"

