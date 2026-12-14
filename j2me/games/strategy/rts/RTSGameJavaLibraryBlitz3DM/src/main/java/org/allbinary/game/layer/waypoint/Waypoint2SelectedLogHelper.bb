; jpackage org.allbinary.game.layer.waypoint
; jclass Waypoint2SelectedLogHelper extends Waypoint2LogHelper
; jfield Waypoint2SelectedLogHelper logUtil commonSeps positionStrings stringUtil ENEMY_POSSIBLE_TARGET CLOSE_RANGE SENSOR_RANGE ONLY_TARGETS SHORTER_THAN_CURRENT_TARGET_DISTANCE CURRENT_TARGET_DESTROYED CURRENT_TARGET_NOT_AVAILABLE PROCESS_POSSIBLE_TARGET
Global Waypoint2SelectedLogHelper__sinit% = 0
Global Waypoint2SelectedLogHelper__sv_instanceC% = 0
Function Waypoint2SelectedLogHelper__sget_instanceC%()
    Waypoint2SelectedLogHelper__clinit()
    Return Waypoint2SelectedLogHelper__sv_instanceC
    Return 0
End Function
Function Waypoint2SelectedLogHelper__sset_instanceC%(v%)
    Waypoint2SelectedLogHelper__clinit()
    Waypoint2SelectedLogHelper__sv_instanceC = v
    Return v
    Return 0
End Function
Function Waypoint2SelectedLogHelper__clinit%()
    If (Waypoint2SelectedLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__sinit = 1
    Waypoint2LogHelper__clinit()
    Waypoint2SelectedLogHelper__sv_instanceC = Waypoint2SelectedLogHelper__new_0()
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__initFields%(this%)
    Waypoint2SelectedLogHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_positionStrings(this, PositionStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_ENEMY_POSSIBLE_TARGET(this, jr_str(jls_2edaa0da47d890c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_CLOSE_RANGE(this, jr_str(jls_72b6350cf5b28b11))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_SENSOR_RANGE(this, jr_str(jls_c8a5393db1dafe45))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_ONLY_TARGETS(this, jr_str(jls_90b1bfcc0a054d5f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_SHORTER_THAN_CURRENT_TARGET_DISTANCE(this, jr_str(jls_a123d95f85b47c3b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_CURRENT_TARGET_DESTROYED(this, jr_str(jls_21ec109540b5880e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_CURRENT_TARGET_NOT_AVAILABLE(this, jr_str(jls_2f6ac8d6edcceda1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Waypoint2SelectedLogHelper__uset_PROCESS_POSSIBLE_TARGET(this, jr_str(jls_cfacfab08aa06309))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__init_0%(this%)
    Waypoint2LogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Waypoint2SelectedLogHelper__initFields(this)
    Return 0
End Function
Function Waypoint2SelectedLogHelper__new_0%()
    Local this%
    Waypoint2SelectedLogHelper__clinit()
    this = jnew(jcid_Waypoint2SelectedLogHelper, jsize_Waypoint2SelectedLogHelper)
    Waypoint2SelectedLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Waypoint2SelectedLogHelper__s_getInstance_0%()
    Waypoint2SelectedLogHelper__clinit()
    Return Waypoint2SelectedLogHelper__sget_instanceC()
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_initRange_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_closeRange%, p_sensorRange%)
    Local l_associatedAdvancedRTSGameLayer%, l_closeRange%, l_sensorRange%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_closeRange = p_closeRange
    l_sensorRange = p_sensorRange
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_CLOSE_RANGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_closeRange)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_SENSOR_RANGE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_sensorRange)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_8bd0003bfd625176))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processPossibleTarget_6__pOOOIZZ%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%, p_layerInterface%, p_anotherTargetDistance%, p_isShorterThanCurrentTargetDistance%, p_isCurrentTargetDestroyed%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_layerInterface%, l_anotherTargetDistance%
    Local l_isShorterThanCurrentTargetDistance%, l_isCurrentTargetDestroyed%, jt_0%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_isShorterThanCurrentTargetDistance = p_isShorterThanCurrentTargetDistance
    l_isCurrentTargetDestroyed = p_isCurrentTargetDestroyed
    jt_0 = (jm_isWaypointListEmptyOrOnlyTargets_0(l_waypointBehaviorBase) <> 0)
    If jt_0 Then
        jt_0 = (jm_isInSensorRange_2__hOI__xCollidableDestroyableDamageableLayer_int(l_waypointBehaviorBase, l_layerInterface, l_anotherTargetDistance) <> 0)
    EndIf
    If jt_0 Then
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_ONLY_TARGETS(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, jm_isWaypointListEmptyOrOnlyTargets_0(l_waypointBehaviorBase))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_SHORTER_THAN_CURRENT_TARGET_DISTANCE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isShorterThanCurrentTargetDistance)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_CURRENT_TARGET_DESTROYED(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, l_isCurrentTargetDestroyed)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_CURRENT_TARGET_NOT_AVAILABLE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, ((jm_getCurrentTargetLayerInterface_0(l_waypointBehaviorBase) = 0)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, Waypoint2SelectedLogHelper__uget_PROCESS_POSSIBLE_TARGET(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processSetTarget_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_layerInterface%, l_anotherTargetDistance%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCurrentTargetingStateString_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_ENEMY_POSSIBLE_TARGET(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_20e9ae1d33385b8b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_e8153f37a7177f06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processPossibleTargetCloser_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_layerInterface%, l_anotherTargetDistance%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCurrentTargetingStateString_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, Waypoint2SelectedLogHelper__uget_ENEMY_POSSIBLE_TARGET(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_20e9ae1d33385b8b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_3805358562b3efb0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_setTarget_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%, p_layerInterface%, p_anotherTargetDistance%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_layerInterface%, l_anotherTargetDistance%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_layerInterface = p_layerInterface
    l_anotherTargetDistance = p_anotherTargetDistance
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_06888c211850129a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_0098181021c1f0f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_anotherTargetDistance)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8a6589063b5167ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getCurrentTargetingStateString_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_831055c6eec3da97))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_setTargetPath_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jr_str(jls_c1f8a0e2f26ced3b), this, jr_str(jls_94d088ed5db279c7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_setTargetPathIgnoreNewPath_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_df388b22fb9b23f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(jm_getCurrentTargetLayerInterface_0(l_waypointBehaviorBase)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(Waypoint2SelectedLogHelper__uget_stringUtil(this), jm_getCurrentTargetLayerInterface_0(l_waypointBehaviorBase)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_94d088ed5db279c7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processWaypoint_4__pOOOI%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%, p_targetLayer%, p_size%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_targetLayer%, l_size%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_targetLayer = p_targetLayer
    l_size = p_size
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_1b2ddb561b69a762))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_size)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_b8cd8fedea04a6db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_targetLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f01ca56f5aaad75a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(Waypoint2SelectedLogHelper__uget_stringUtil(this), jm_getCurrentTargetLayerInterface_0(l_waypointBehaviorBase)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_217e96b8cd92648a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isTrackingWaypoint_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7677ec924b79c3c7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isWaypointOverridesAttacking_0(l_waypointBehaviorBase))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_c0f197a6cc19b39f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processWaypointTracked_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_waypointBehaviorBase%)
    Local l_associatedAdvancedRTSGameLayer%, l_waypointBehaviorBase%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_waypointBehaviorBase = p_waypointBehaviorBase
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cc1b7f5a49946e12))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(Waypoint2SelectedLogHelper__uget_stringUtil(this), jm_getCurrentPathGeographicMapCellPosition_0(l_waypointBehaviorBase)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_1e66c7260d0925c0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(Waypoint2SelectedLogHelper__uget_stringUtil(this), jm_getNextUnvisitedPathGeographicMapCellPosition_0(l_waypointBehaviorBase)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_53860a6d97d06fc1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hU(Waypoint2SelectedLogHelper__uget_stringUtil(this), jm_getTracked_0(jm_getCurrentGeographicMapCellHistory_0(l_waypointBehaviorBase))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_c0f197a6cc19b39f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processWaypointTrackedVisit_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_geographicMapCellPosition%)
    Local l_associatedAdvancedRTSGameLayer%, l_geographicMapCellPosition%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9b3fd63b8f5080a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xGeographicMapCellPosition(Waypoint2SelectedLogHelper__uget_stringUtil(this), l_geographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_c0f197a6cc19b39f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processWaypointTrackedWithoutProgress_2__pOS%(this%, p_associatedAdvancedRTSGameLayer%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_reason%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_reason = p_reason
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), l_reason)), this, jr_str(jls_eecdda2b12958550))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_wander_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_getName_0(l_associatedAdvancedRTSGameLayer), this, jr_str(jls_13fa12a969227c06))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_targetDestroyed_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_12949dd5dc041c47))), this, jr_str(jls_50df51cfc9575c6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processTargeting_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DX_LABEL(Waypoint2SelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DY_LABEL(Waypoint2SelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_50df51cfc9575c6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_processTargetingNonWayPoint_3__pOII%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_65efc9e672cae55d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DX_LABEL(Waypoint2SelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DY_LABEL(Waypoint2SelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_50df51cfc9575c6c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_removeWaypoint_4__pOOOS%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_waypointLayer%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_waypointLayer%, l_reason%
    Local l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_waypointLayer = p_waypointLayer
    l_reason = p_reason
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_unitWaypointBehavior2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_79431d53dc1d1d6b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_waypointLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_4e93a0e0473ef0ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_reason)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ba9d7a292fbb40b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_removeWaypointList_3__pOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_unitWaypointBehavior2%, p_list%)
    Local l_associatedAdvancedRTSGameLayer%, l_unitWaypointBehavior2%, l_list%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_unitWaypointBehavior2 = p_unitWaypointBehavior2
    l_list = p_list
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(Waypoint2SelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_unitWaypointBehavior2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_91aa998451a49cb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(Waypoint2SelectedLogHelper__uget_stringUtil(this), l_list))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_ba9d7a292fbb40b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_removeWaypointClear_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_97ff4317d3b1be5f))), this, jr_str(jls_ba9d7a292fbb40b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_clearTarget_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_76061d686cc94002))), this, jr_str(jls_7408b028fb71e588))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_addWaypointFromUser_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_advancedRTSGameLayer%)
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
    jm_append_1__hS(l_stringBuffer, jr_str(jls_cc47d569b3f91154))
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
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_134ef016da05cae4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Waypoint2SelectedLogHelper__m_targetMovedSoRetarget_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(Waypoint2SelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_89396efb6173e97c))), this, jr_str(jls_eecdda2b12958550))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0098181021c1f0f8 " at: "
; jstr jls_06888c211850129a " targeting: "
; jstr jls_12949dd5dc041c47 " Target Destroyed"
; jstr jls_134ef016da05cae4 "selected: onWaypointEvent"
; jstr jls_13fa12a969227c06 "wander"
; jstr jls_1b2ddb561b69a762 " Size: "
; jstr jls_1e66c7260d0925c0 " nextUnvisitedPathGeographicMapCellPosition: "
; jstr jls_20e9ae1d33385b8b " anotherTargetDistance: "
; jstr jls_217e96b8cd92648a " isTrackingWaypoint: "
; jstr jls_21ec109540b5880e " isCurrentTargetDestroyed: "
; jstr jls_2edaa0da47d890c8 " Enemy Possible Target: "
; jstr jls_2f6ac8d6edcceda1 " isCurrentTargetNotAvailable: "
; jstr jls_3805358562b3efb0 "selected: processPossibleTarget3"
; jstr jls_4e93a0e0473ef0ac " because: "
; jstr jls_50df51cfc9575c6c "selected: processTargeting"
; jstr jls_53860a6d97d06fc1 " Tracked: "
; jstr jls_62036ef0ae702fce " With Parent: "
; jstr jls_65efc9e672cae55d " Targeting Non Waypoint "
; jstr jls_72b6350cf5b28b11 "closeRange: "
; jstr jls_7408b028fb71e588 "selected: clearTarget"
; jstr jls_76061d686cc94002 " Cleared Target"
; jstr jls_7677ec924b79c3c7 " WaypointOverridesAttacking: "
; jstr jls_79431d53dc1d1d6b " remove: "
; jstr jls_831055c6eec3da97 "selected: setTarget"
; jstr jls_89396efb6173e97c " - target moved so retargeting"
; jstr jls_8a6589063b5167ac " instead of: "
; jstr jls_8bd0003bfd625176 "selected: initRange"
; jstr jls_90b1bfcc0a054d5f " Only Targets: "
; jstr jls_91aa998451a49cb2 " Waypoints: "
; jstr jls_94d088ed5db279c7 "selected: setTargetPath"
; jstr jls_97ff4317d3b1be5f " Clearing removed waypoint"
; jstr jls_9b3fd63b8f5080a3 " Visited: "
; jstr jls_a123d95f85b47c3b " isShorterThanCurrentTargetDistance: "
; jstr jls_b8cd8fedea04a6db " Waypoint: "
; jstr jls_ba9d7a292fbb40b9 "selected: removeWaypoint"
; jstr jls_c0f197a6cc19b39f "selected: processWaypoint"
; jstr jls_c1f8a0e2f26ced3b "Target Destroyed"
; jstr jls_c8a5393db1dafe45 " sensorRange: "
; jstr jls_cc1b7f5a49946e12 " currentPathGeographicMapCellPosition: "
; jstr jls_cc47d569b3f91154 " Adding Waypoint to Selected: "
; jstr jls_cfacfab08aa06309 "selected: processPossibleTarget1"
; jstr jls_df388b22fb9b23f8 " Set Path To Target: "
; jstr jls_e8153f37a7177f06 "selected: processPossibleTarget2"
; jstr jls_eecdda2b12958550 "turnTo"
; jstr jls_f01ca56f5aaad75a " Target: "

