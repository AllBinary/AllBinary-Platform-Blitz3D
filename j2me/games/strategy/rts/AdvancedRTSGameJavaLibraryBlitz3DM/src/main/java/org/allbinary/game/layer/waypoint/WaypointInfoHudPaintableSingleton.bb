; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointInfoHudPaintableSingleton extends Object
Global WaypointInfoHudPaintableSingleton__sinit% = 0
Global WaypointInfoHudPaintableSingleton__sv_instance% = 0
Function WaypointInfoHudPaintableSingleton__sget_instance%()
    WaypointInfoHudPaintableSingleton__clinit()
    Return WaypointInfoHudPaintableSingleton__sv_instance
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__sset_instance%(v%)
    WaypointInfoHudPaintableSingleton__clinit()
    WaypointInfoHudPaintableSingleton__sv_instance = v
    Return v
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__clinit%()
    If (WaypointInfoHudPaintableSingleton__sinit <> 0) Then
        Return 0
    EndIf
    WaypointInfoHudPaintableSingleton__sinit = 1
    Object__clinit()
    WaypointInfoHudPaintableSingleton__sv_instance = WaypointInfoHudPaintable__new_0()
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__initFields%(this%)
    Return 0
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointInfoHudPaintableSingleton__initFields(this)
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__new_0%()
    Local this%
    WaypointInfoHudPaintableSingleton__clinit()
    this = jnew(jcid_WaypointInfoHudPaintableSingleton, jsize_WaypointInfoHudPaintableSingleton)
    WaypointInfoHudPaintableSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointInfoHudPaintableSingleton__s_getInstance_0%()
    WaypointInfoHudPaintableSingleton__clinit()
    Return WaypointInfoHudPaintableSingleton__sget_instance()
    Return 0
    Return 0
End Function

