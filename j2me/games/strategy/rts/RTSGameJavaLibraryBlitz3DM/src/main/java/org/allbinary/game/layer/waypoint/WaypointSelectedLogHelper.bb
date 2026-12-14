; jpackage org.allbinary.game.layer.waypoint
; jclass WaypointSelectedLogHelper extends WaypointLogHelper
; jfield WaypointSelectedLogHelper logUtil commonSeps stringUtil
Global WaypointSelectedLogHelper__sinit% = 0
Global WaypointSelectedLogHelper__sv_instanceC% = 0
Function WaypointSelectedLogHelper__sget_instanceC%()
    WaypointSelectedLogHelper__clinit()
    Return WaypointSelectedLogHelper__sv_instanceC
    Return 0
End Function
Function WaypointSelectedLogHelper__sset_instanceC%(v%)
    WaypointSelectedLogHelper__clinit()
    WaypointSelectedLogHelper__sv_instanceC = v
    Return v
    Return 0
End Function
Function WaypointSelectedLogHelper__clinit%()
    If (WaypointSelectedLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    WaypointSelectedLogHelper__sinit = 1
    WaypointLogHelper__clinit()
    WaypointSelectedLogHelper__sv_instanceC = WaypointSelectedLogHelper__new_0()
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__initFields%(this%)
    WaypointSelectedLogHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointSelectedLogHelper__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WaypointSelectedLogHelper__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__init_0%(this%)
    WaypointLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WaypointSelectedLogHelper__initFields(this)
    Return 0
End Function
Function WaypointSelectedLogHelper__new_0%()
    Local this%
    WaypointSelectedLogHelper__clinit()
    this = jnew(jcid_WaypointSelectedLogHelper, jsize_WaypointSelectedLogHelper)
    WaypointSelectedLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WaypointSelectedLogHelper__s_getInstance_0%()
    WaypointSelectedLogHelper__clinit()
    Return WaypointSelectedLogHelper__sget_instanceC()
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_onWaypointEvent_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d809869260725e40))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_advancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getParentLayer_0(l_advancedRTSGameLayer) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_62036ef0ae702fce))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getParentLayer_0(l_advancedRTSGameLayer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_d6b9f2571977f6bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_addWaypointFromBuilding_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f8f93c3be4db206e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_advancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getParentLayer_0(l_advancedRTSGameLayer) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jr_str(jls_62036ef0ae702fce))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getParentLayer_0(l_advancedRTSGameLayer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_134ef016da05cae4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_addWaypointFromBuildingList_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_advancedRTSGameLayer%, l_list%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_advancedRTSGameLayer = p_advancedRTSGameLayer
    l_list = p_list
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_91aa998451a49cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(WaypointSelectedLogHelper__uget_stringUtil(this), l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_134ef016da05cae4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_insertWaypoint_4__pOIOS%(this%, p_associatedAdvancedRTSGameLayer%, p_index%, p_rtsLayer%, p_waypointName%)
    Local l_associatedAdvancedRTSGameLayer%, l_index%, l_rtsLayer%, l_waypointName%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    l_waypointName = p_waypointName
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(WaypointSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_waypointName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8a051f9b97bc4821))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6fd57e69bac2107e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_1f0486b45b2aa334))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_insertWaypointList_5__pOIOSO%(this%, p_associatedAdvancedRTSGameLayer%, p_index%, p_rtsLayer%, p_waypointName%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_index%, l_rtsLayer%, l_waypointName%, l_list%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_index = p_index
    l_rtsLayer = p_rtsLayer
    l_waypointName = p_waypointName
    l_list = p_list
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(WaypointSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_waypointName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8a051f9b97bc4821))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_rtsLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_91aa998451a49cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(WaypointSelectedLogHelper__uget_stringUtil(this), l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_1f0486b45b2aa334))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistoryList_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_pathsList%)
    Local l_associatedAdvancedRTSGameLayer%, l_pathsList%, l_size%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_pathsList = p_pathsList
    l_size = jm_size_0(l_pathsList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(WaypointSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f322c031ff68adb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(WaypointSelectedLogHelper__uget_stringUtil(this), l_pathsList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ba48c76d4ca79435))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_moveAwayFromBuilding_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_c79562aa605f5db2))), this, jr_str(jls_c914bcbed0ded3c9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_needToMove_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior = p_unitWaypointBehavior
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jm_getMovementLogicAsString_0(l_unitWaypointBehavior))), this, jr_str(jls_0ef30b80cb5714ae))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_setRandomGeographicMapCellHistory_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_80a80f10008fa948))), this, jr_str(jls_7cd33717f66c70a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_setCurrentPathGeographicMapCellPosition_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_existingCurrentPathGeographicMapCellPosition%, p_currentPathGeographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_existingCurrentPathGeographicMapCellPosition%
    Local l_currentPathGeographicMapCellPosition%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_existingCurrentPathGeographicMapCellPosition = p_existingCurrentPathGeographicMapCellPosition
    l_currentPathGeographicMapCellPosition = p_currentPathGeographicMapCellPosition
    If (l_existingCurrentPathGeographicMapCellPosition = 0) Then
        jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_cc1b7f5a49946e12)), jm_toString_1__hO__xGeographicMapCellPosition(WaypointSelectedLogHelper__uget_stringUtil(this), l_currentPathGeographicMapCellPosition))), this, jr_str(jls_b4e7919be24af69e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WaypointSelectedLogHelper__m_setNextUnvisitedPathGeographicMapCellPosition_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_existingNextUnvisitedPathGeographicMapCellPosition%, p_nextUnvisitedPathGeographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_existingNextUnvisitedPathGeographicMapCellPosition%
    Local l_nextUnvisitedPathGeographicMapCellPosition%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_existingNextUnvisitedPathGeographicMapCellPosition = p_existingNextUnvisitedPathGeographicMapCellPosition
    l_nextUnvisitedPathGeographicMapCellPosition = p_nextUnvisitedPathGeographicMapCellPosition
    If (l_existingNextUnvisitedPathGeographicMapCellPosition <> l_nextUnvisitedPathGeographicMapCellPosition) Then
        jm_putF_3__hSOS(WaypointSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_1e66c7260d0925c0)), jm_toString_1__hO__xGeographicMapCellPosition(WaypointSelectedLogHelper__uget_stringUtil(this), l_nextUnvisitedPathGeographicMapCellPosition))), this, jr_str(jls_f2940a85fd4416e1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0ef30b80cb5714ae "needToMove"
; jstr jls_134ef016da05cae4 "selected: onWaypointEvent"
; jstr jls_1e66c7260d0925c0 " nextUnvisitedPathGeographicMapCellPosition: "
; jstr jls_1f0486b45b2aa334 "selected: insertWaypoint"
; jstr jls_62036ef0ae702fce " With Parent: "
; jstr jls_6fd57e69bac2107e " for Waypoint: "
; jstr jls_7cd33717f66c70a3 "setRandomGeographicMapCellHistory"
; jstr jls_80a80f10008fa948 " pathsList is null"
; jstr jls_8a051f9b97bc4821 " Insert: "
; jstr jls_91aa998451a49cb2 " Waypoints: "
; jstr jls_b4e7919be24af69e "setCurrentPathGeographicMapCellPosition"
; jstr jls_ba48c76d4ca79435 "selected: setRandomGeographicMapCellHistory"
; jstr jls_c79562aa605f5db2 " Trying to move away from building"
; jstr jls_c914bcbed0ded3c9 "selected: moveAwayFromBuilding"
; jstr jls_cc1b7f5a49946e12 " currentPathGeographicMapCellPosition: "
; jstr jls_d6b9f2571977f6bf "onWaypointEvent"
; jstr jls_d809869260725e40 " onWaypointEvent: "
; jstr jls_f2940a85fd4416e1 "setNextUnvisitedPathGeographicMapCellPosition"
; jstr jls_f322c031ff68adb2 " -> "
; jstr jls_f8f93c3be4db206e " Adding Waypoint: "

