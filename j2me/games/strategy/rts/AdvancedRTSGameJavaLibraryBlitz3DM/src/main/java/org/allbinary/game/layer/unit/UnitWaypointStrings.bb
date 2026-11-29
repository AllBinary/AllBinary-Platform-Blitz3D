; jpackage org.allbinary.game.layer.unit
; jclass UnitWaypointStrings extends Object
; jfield UnitWaypointStrings PATHING WANDERING THINKING THINKING_ABOUT_TARGET TARGET KILL STOP WAYPOINT_DESTROYED_SHORT WAYPOINT_DESTROYED ALL_VISITED_SHORT ALL_VISITED ALREADY_THERE_SHORT ALREADY_THERE NEXT_PATH_NODE _ALL_VISITED_SHORT _ALREADY_THERE_SHORT VISITED_MOST_OF_THE_PATH RETURNING_AS_WAYPOINT_PATH_LIST
Global UnitWaypointStrings__sinit% = 0
Global UnitWaypointStrings__sv_instance% = 0
Function UnitWaypointStrings__sget_instance%()
    UnitWaypointStrings__clinit()
    Return UnitWaypointStrings__sv_instance
    Return 0
End Function
Function UnitWaypointStrings__sset_instance%(v%)
    UnitWaypointStrings__clinit()
    UnitWaypointStrings__sv_instance = v
    Return v
    Return 0
End Function
Function UnitWaypointStrings__clinit%()
    If (UnitWaypointStrings__sinit <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__sinit = 1
    Object__clinit()
    UnitWaypointStrings__sv_instance = UnitWaypointStrings__new_0()
    Return 0
    Return 0
End Function
Function UnitWaypointStrings__initFields%(this%)
    UnitWaypointStrings__uset_PATHING(this, jr_str(jls_f25d53e989cc6f2b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_WANDERING(this, jr_str(jls_d5c9ad96bf3af705))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_THINKING(this, jr_str(jls_e067b6f4f09910ce))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_THINKING_ABOUT_TARGET(this, jr_str(jls_8410c099a753a87f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_TARGET(this, jr_str(jls_c41a31890959544c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_KILL(this, jr_str(jls_8d396992adb5f97f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_STOP(this, jr_str(jls_11a755d598c0c417))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_WAYPOINT_DESTROYED_SHORT(this, jr_str(jls_25d8fb5ba86fe6ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_WAYPOINT_DESTROYED(this, jr_str(jls_9bbd5beace6fd6c1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_ALL_VISITED_SHORT(this, jr_str(jls_168d3e51452f6d89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_ALL_VISITED(this, jr_str(jls_cc08dca8b45c8c75))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_ALREADY_THERE_SHORT(this, jr_str(jls_8aabdf2b652c2163))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_ALREADY_THERE(this, jr_str(jls_af92f5dfc1bcbed7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_NEXT_PATH_NODE(this, jr_concat(jgetf_NEXT(CommonLabels__s_getInstance_0()), jr_str(jls_33c829865d4d4e65)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset__ALL_VISITED_SHORT(this, jr_str(jls_0fee967358b9c24c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset__ALREADY_THERE_SHORT(this, jr_str(jls_8ee8527cd8418b69))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_VISITED_MOST_OF_THE_PATH(this, jr_str(jls_a4f954f152551786))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UnitWaypointStrings__uset_RETURNING_AS_WAYPOINT_PATH_LIST(this, jr_str(jls_e8fba28baf004b6a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UnitWaypointStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UnitWaypointStrings__initFields(this)
    Return 0
End Function
Function UnitWaypointStrings__new_0%()
    Local this%
    UnitWaypointStrings__clinit()
    this = jnew(jcid_UnitWaypointStrings, jsize_UnitWaypointStrings)
    UnitWaypointStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UnitWaypointStrings__s_getInstance_0%()
    UnitWaypointStrings__clinit()
    Return UnitWaypointStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_0fee967358b9c24c " Arrived"
; jstr jls_11a755d598c0c417 "Stop"
; jstr jls_168d3e51452f6d89 "Arrived"
; jstr jls_25d8fb5ba86fe6ef "Uh Oh"
; jstr jls_33c829865d4d4e65 " Path Node"
; jstr jls_8410c099a753a87f "Hmmm"
; jstr jls_8aabdf2b652c2163 "Again?"
; jstr jls_8d396992adb5f97f "Kill!"
; jstr jls_8ee8527cd8418b69 " Again?"
; jstr jls_9bbd5beace6fd6c1 "Waypoint Destroyed"
; jstr jls_a4f954f152551786 " visited most of the path"
; jstr jls_af92f5dfc1bcbed7 "Already There"
; jstr jls_c41a31890959544c "Target"
; jstr jls_cc08dca8b45c8c75 "All Visited"
; jstr jls_d5c9ad96bf3af705 "Order?"
; jstr jls_e067b6f4f09910ce "Thinking"
; jstr jls_e8fba28baf004b6a " returning as waypointPathsList was runningWaypointPathList"
; jstr jls_f25d53e989cc6f2b "Pathing"

