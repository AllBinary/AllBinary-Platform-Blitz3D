; jpackage org.allbinary.game.layer.waypoint.event
; jclass WaypointEventHandlerFactory extends Object
Global WaypointEventHandlerFactory__sinit% = 0
Global WaypointEventHandlerFactory__sv_eventHandlerArray% = 0
Function WaypointEventHandlerFactory__sget_eventHandlerArray%()
    WaypointEventHandlerFactory__clinit()
    Return WaypointEventHandlerFactory__sv_eventHandlerArray
    Return 0
End Function
Function WaypointEventHandlerFactory__sset_eventHandlerArray%(v%)
    WaypointEventHandlerFactory__clinit()
    WaypointEventHandlerFactory__sv_eventHandlerArray = v
    Return v
    Return 0
End Function
Function WaypointEventHandlerFactory__clinit%()
    Local jt_0%
    If (WaypointEventHandlerFactory__sinit <> 0) Then
        Return 0
    EndIf
    WaypointEventHandlerFactory__sinit = 1
    Object__clinit()
    jt_0 = jr_newArray(10)
    jr_aput(jt_0, 0, WaypointEventHandler__new_0())
    jr_aput(jt_0, 1, WaypointEventHandler__new_0())
    jr_aput(jt_0, 2, WaypointEventHandler__new_0())
    jr_aput(jt_0, 3, WaypointEventHandler__new_0())
    jr_aput(jt_0, 4, WaypointEventHandler__new_0())
    jr_aput(jt_0, 5, WaypointEventHandler__new_0())
    jr_aput(jt_0, 6, WaypointEventHandler__new_0())
    jr_aput(jt_0, 7, WaypointEventHandler__new_0())
    jr_aput(jt_0, 8, WaypointEventHandler__new_0())
    jr_aput(jt_0, 9, WaypointEventHandler__new_0())
    WaypointEventHandlerFactory__sv_eventHandlerArray = jt_0
    Return 0
    Return 0
End Function
Function WaypointEventHandlerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointEventHandlerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointEventHandlerFactory__initFields(this)
    Return 0
End Function
Function WaypointEventHandlerFactory__new_0%()
    Local this%
    WaypointEventHandlerFactory__clinit()
    this = jnew(jcid_WaypointEventHandlerFactory, jsize_WaypointEventHandlerFactory)
    WaypointEventHandlerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointEventHandlerFactory__s_getInstance_1__pO%(p_groupInterface%)
    Local l_groupInterface%, l_groupId%
    WaypointEventHandlerFactory__clinit()
    l_groupInterface = p_groupInterface
    l_groupId = jm_getGroupId_0(l_groupInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jr_aget(WaypointEventHandlerFactory__sget_eventHandlerArray(), l_groupId)
    Return 0
    Return 0
End Function
Function WaypointEventHandlerFactory__s_removeAll_0%()
    Local l_index%, jfirst_N67895%
    WaypointEventHandlerFactory__clinit()
    l_index = (jr_alen(WaypointEventHandlerFactory__sget_eventHandlerArray()) - 1)
    jfirst_N67895 = 1
    Repeat
        If (Not jfirst_N67895) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N67895 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_removeAllListeners_0(jr_aget(WaypointEventHandlerFactory__sget_eventHandlerArray(), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

