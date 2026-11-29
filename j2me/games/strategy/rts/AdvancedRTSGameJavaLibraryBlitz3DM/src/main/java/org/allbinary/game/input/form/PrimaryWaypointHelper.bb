; jpackage org.allbinary.game.input.form
; jclass PrimaryWaypointHelper extends Object
; jfield PrimaryWaypointHelper waypointLayer
Global PrimaryWaypointHelper__sinit% = 0
Global PrimaryWaypointHelper__sv_instance% = 0
Function PrimaryWaypointHelper__sget_instance%()
    PrimaryWaypointHelper__clinit()
    Return PrimaryWaypointHelper__sv_instance
    Return 0
End Function
Function PrimaryWaypointHelper__sset_instance%(v%)
    PrimaryWaypointHelper__clinit()
    PrimaryWaypointHelper__sv_instance = v
    Return v
    Return 0
End Function
Function PrimaryWaypointHelper__clinit%()
    If (PrimaryWaypointHelper__sinit <> 0) Then
        Return 0
    EndIf
    PrimaryWaypointHelper__sinit = 1
    Object__clinit()
    PrimaryWaypointHelper__sv_instance = PrimaryWaypointHelper__new_0()
    Return 0
    Return 0
End Function
Function PrimaryWaypointHelper__initFields%(this%)
    PrimaryWaypointHelper__uset_waypointLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PrimaryWaypointHelper__s_getInstance_0%()
    PrimaryWaypointHelper__clinit()
    Return PrimaryWaypointHelper__sget_instance()
    Return 0
    Return 0
End Function
Function PrimaryWaypointHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrimaryWaypointHelper__initFields(this)
    Return 0
    Return 0
End Function
Function PrimaryWaypointHelper__new_0%()
    Local this%
    PrimaryWaypointHelper__clinit()
    this = jnew(jcid_PrimaryWaypointHelper, jsize_PrimaryWaypointHelper)
    PrimaryWaypointHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrimaryWaypointHelper__m_getWaypointLayer_0%(this%)
    Return PrimaryWaypointHelper__uget_waypointLayer(this)
    Return 0
    Return 0
End Function
Function PrimaryWaypointHelper__m_setWaypointLayer_1__pO%(this%, p_waypointLayer%)
    Local l_waypointLayer%
    l_waypointLayer = p_waypointLayer
    PrimaryWaypointHelper__uset_waypointLayer(this, l_waypointLayer)
    Return 0
    Return 0
End Function

