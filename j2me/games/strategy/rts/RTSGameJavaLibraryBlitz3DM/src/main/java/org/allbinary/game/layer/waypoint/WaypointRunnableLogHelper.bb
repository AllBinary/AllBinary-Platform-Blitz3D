; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointRunnableLogHelper extends Object
Global WaypointRunnableLogHelper__sinit% = 0
Global WaypointRunnableLogHelper__sv_instance% = 0
Function WaypointRunnableLogHelper__sget_instance%()
    WaypointRunnableLogHelper__clinit()
    Return WaypointRunnableLogHelper__sv_instance
    Return 0
End Function
Function WaypointRunnableLogHelper__sset_instance%(v%)
    WaypointRunnableLogHelper__clinit()
    WaypointRunnableLogHelper__sv_instance = v
    Return v
    Return 0
End Function
Function WaypointRunnableLogHelper__clinit%()
    If (WaypointRunnableLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    WaypointRunnableLogHelper__sinit = 1
    Object__clinit()
    WaypointRunnableLogHelper__sv_instance = WaypointRunnableLogHelper__new_0()
    Return 0
    Return 0
End Function
Function WaypointRunnableLogHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointRunnableLogHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointRunnableLogHelper__initFields(this)
    Return 0
End Function
Function WaypointRunnableLogHelper__new_0%()
    Local this%
    WaypointRunnableLogHelper__clinit()
    this = jnew(jcid_WaypointRunnableLogHelper, jsize_WaypointRunnableLogHelper)
    WaypointRunnableLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointRunnableLogHelper__s_getInstance_0%()
    WaypointRunnableLogHelper__clinit()
    Return WaypointRunnableLogHelper__sget_instance()
    Return 0
    Return 0
End Function
Function WaypointRunnableLogHelper__m_start_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function
Function WaypointRunnableLogHelper__m_end_1__pO%(this%, p_pathFindingLayerInterface%)
    Local l_pathFindingLayerInterface%
    l_pathFindingLayerInterface = p_pathFindingLayerInterface
    Return 0
    Return 0
End Function

