; jpackage org.allbinary.game.layer
; jclass RTSGameStrings extends Object
; jfield RTSGameStrings DRAG_TO_SPOT NOT_YOURS NEW_UNIT NEW_WAYPOINT BUILDING UPGRADE DOWNGRADE NO_MONEY SPOT_TAKEN BUILDING_COLLISION STRUCTURE_TO_CLOSE MAP_EDGE ROAD_COLLISION SELECT_BUILD_SPOT BUILD_ON_PATH DRAGGABLE
Global RTSGameStrings__sinit% = 0
Global RTSGameStrings__sv_instance% = 0
Function RTSGameStrings__sget_instance%()
    RTSGameStrings__clinit()
    Return RTSGameStrings__sv_instance
    Return 0
End Function
Function RTSGameStrings__sset_instance%(v%)
    RTSGameStrings__clinit()
    RTSGameStrings__sv_instance = v
    Return v
    Return 0
End Function
Function RTSGameStrings__clinit%()
    If (RTSGameStrings__sinit <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__sinit = 1
    Object__clinit()
    RTSGameStrings__sv_instance = RTSGameStrings__new_0()
    Return 0
    Return 0
End Function
Function RTSGameStrings__initFields%(this%)
    RTSGameStrings__uset_DRAG_TO_SPOT(this, jr_str(jls_5b4c4b6b220a5699))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_NOT_YOURS(this, jr_str(jls_dc52d46e8e7712c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_NEW_UNIT(this, jr_str(jls_12c9d8502e28f0aa))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_NEW_WAYPOINT(this, jr_str(jls_6c2f7630cf8ae26e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_BUILDING(this, jr_str(jls_c39b56d4489fb250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_UPGRADE(this, jr_str(jls_edcc6d64ff09289f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_DOWNGRADE(this, jr_str(jls_be2356db983a3987))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_NO_MONEY(this, jr_str(jls_e01822afb5a65e29))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_SPOT_TAKEN(this, jr_str(jls_6d7d71f752c4efe7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_BUILDING_COLLISION(this, jr_str(jls_93e78cf4da3f7d13))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_STRUCTURE_TO_CLOSE(this, jr_str(jls_ac1774cfaac134f7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_MAP_EDGE(this, jr_str(jls_d59d9ef87db1d884))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_ROAD_COLLISION(this, jr_str(jls_ee5430911307d9ff))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_SELECT_BUILD_SPOT(this, jr_str(jls_9f14e608f3cf5bcf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_BUILD_ON_PATH(this, jr_str(jls_c2e05932c1b4214e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSGameStrings__uset_DRAGGABLE(this, jr_str(jls_235a2f24c89c28b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSGameStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSGameStrings__initFields(this)
    Return 0
End Function
Function RTSGameStrings__new_0%()
    Local this%
    RTSGameStrings__clinit()
    this = jnew(jcid_RTSGameStrings, jsize_RTSGameStrings)
    RTSGameStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSGameStrings__s_getInstance_0%()
    RTSGameStrings__clinit()
    Return RTSGameStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_12c9d8502e28f0aa "New Unit"
; jstr jls_235a2f24c89c28b3 "Draggable"
; jstr jls_5b4c4b6b220a5699 "Please Drag"
; jstr jls_6c2f7630cf8ae26e "New Waypoint"
; jstr jls_6d7d71f752c4efe7 "Spot Taken"
; jstr jls_93e78cf4da3f7d13 "Building Collision"
; jstr jls_9f14e608f3cf5bcf "Select Build Spot"
; jstr jls_ac1774cfaac134f7 "Building To Close"
; jstr jls_be2356db983a3987 "Downgrading"
; jstr jls_c2e05932c1b4214e "Not On Path"
; jstr jls_c39b56d4489fb250 "Building"
; jstr jls_d59d9ef87db1d884 "Map Edge"
; jstr jls_dc52d46e8e7712c0 "Not Yours"
; jstr jls_e01822afb5a65e29 "Not Enough Money"
; jstr jls_edcc6d64ff09289f "Upgrading"
; jstr jls_ee5430911307d9ff "Road Collision"

