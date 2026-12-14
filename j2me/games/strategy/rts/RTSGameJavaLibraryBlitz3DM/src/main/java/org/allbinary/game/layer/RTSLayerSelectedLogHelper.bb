; jpackage org.allbinary.game.layer
; jclass RTSLayerSelectedLogHelper extends RTSLayerLogHelper
; jfield RTSLayerSelectedLogHelper logUtil commonSeps positionStrings TRACKTO_TURNTO
Global RTSLayerSelectedLogHelper__sinit% = 0
Global RTSLayerSelectedLogHelper__sv_instanceC% = 0
Function RTSLayerSelectedLogHelper__sget_instanceC%()
    RTSLayerSelectedLogHelper__clinit()
    Return RTSLayerSelectedLogHelper__sv_instanceC
    Return 0
End Function
Function RTSLayerSelectedLogHelper__sset_instanceC%(v%)
    RTSLayerSelectedLogHelper__clinit()
    RTSLayerSelectedLogHelper__sv_instanceC = v
    Return v
    Return 0
End Function
Function RTSLayerSelectedLogHelper__clinit%()
    If (RTSLayerSelectedLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerSelectedLogHelper__sinit = 1
    RTSLayerLogHelper__clinit()
    RTSLayerSelectedLogHelper__sv_instanceC = RTSLayerSelectedLogHelper__new_0()
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__initFields%(this%)
    RTSLayerSelectedLogHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerSelectedLogHelper__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerSelectedLogHelper__uset_positionStrings(this, PositionStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RTSLayerSelectedLogHelper__uset_TRACKTO_TURNTO(this, jr_str(jls_537fdd4e000109d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__init_0%(this%)
    RTSLayerLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayerSelectedLogHelper__initFields(this)
    Return 0
End Function
Function RTSLayerSelectedLogHelper__new_0%()
    Local this%
    RTSLayerSelectedLogHelper__clinit()
    this = jnew(jcid_RTSLayerSelectedLogHelper, jsize_RTSLayerSelectedLogHelper)
    RTSLayerSelectedLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerSelectedLogHelper__s_getInstance_0%()
    RTSLayerSelectedLogHelper__clinit()
    Return RTSLayerSelectedLogHelper__sget_instanceC()
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_setClosestGeographicMapCellHistory_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_pathsList%)
    Local l_associatedAdvancedRTSGameLayer%, l_pathsList%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_pathsList = p_pathsList
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_START(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_pathsList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_f322c031ff68adb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xBasicArrayList(StringUtil__s_getInstance_0(), l_pathsList))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_e58a9827fde3d3e5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_trackTo_5__pOOIIS%(this%, p_associatedAdvancedRTSGameLayer%, p_nextUnvisitedPathGeographicMapCellPosition%, p_dx%, p_dy%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_nextUnvisitedPathGeographicMapCellPosition%, l_dx%
    Local l_dy%, l_reason%, l_stringBuffer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_nextUnvisitedPathGeographicMapCellPosition = p_nextUnvisitedPathGeographicMapCellPosition
    l_dx = p_dx
    l_dy = p_dy
    l_reason = p_reason
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xGeographicMapCellPosition(StringUtil__s_getInstance_0(), l_nextUnvisitedPathGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DX_LABEL(RTSLayerSelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DY_LABEL(RTSLayerSelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, l_reason)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_32c122c59160093c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_turnTo_8__pOIIOIOZI%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%, p_angleInfo%, p_angle%, p_movementAngle%, p_evading%, p_targetAngle%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%, l_angleInfo%, l_angle%, l_movementAngle%
    Local l_evading%, l_targetAngle%, l_stringBuffer%, l_angleIncrement%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    l_angleInfo = p_angleInfo
    l_angle = p_angle
    l_movementAngle = p_movementAngle
    l_evading = p_evading
    l_targetAngle = p_targetAngle
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(l_associatedAdvancedRTSGameLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_5d700e1281b977b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DX_LABEL(RTSLayerSelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dx)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_DY_LABEL(RTSLayerSelectedLogHelper__uget_positionStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_dy)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d3e1d909799d7fd8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, l_angle)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_34c4980d92655fa7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_name(l_movementAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_FORWARD_SLASH(RTSLayerSelectedLogHelper__uget_commonSeps(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendshort_1__hI(l_stringBuffer, jm_getValue_0(l_movementAngle))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_angleInfo <> 0) Then
        l_angleIncrement = jm_getAngleIncrement_0(jm_getAngleIncrementInfo_0(l_angleInfo))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_8293ac960a0eb31e))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendshort_1__hI(l_stringBuffer, l_angleIncrement)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_3ecace96db1cc7a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, l_evading)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_doneMoving_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_9ec440f90b82ec32))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_closeEnough_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_10067c3cba78d8f0))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_movingLeft_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_ea653e4fc65c74db))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_movingRight_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_8d27552b3493206c))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_movingUp_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_b917dc4939f7a1b5))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_movingDown_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_86168881e3ec687c))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_currentMoveEnded_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_36c49c0d5463ae10))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_evade_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_df263f37b7c74b0e))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_rotateLeft_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_20c226e18d99472a))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_rotateRight_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_2b9e9f53d72e7d01))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_handle_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_movementAngle%)
    Local l_associatedAdvancedRTSGameLayer%, l_movementAngle%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_movementAngle = p_movementAngle
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_appendshort_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_5d7c145aeb531928)), jgetf_name(l_movementAngle)), jgetf_FORWARD_SLASH(RTSLayerSelectedLogHelper__uget_commonSeps(this))), jm_getValue_0(l_movementAngle))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_noRotation_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jr_str(jls_c80ae572cae8ba93))), this, RTSLayerSelectedLogHelper__uget_TRACKTO_TURNTO(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RTSLayerSelectedLogHelper__m_notOnPath_4__pOOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_geographicMapCellHistory%, p_currentGeographicMapCellPosition%, p_pathList%)
    Local l_associatedAdvancedRTSGameLayer%, l_geographicMapCellHistory%, l_currentGeographicMapCellPosition%
    Local l_pathList%, l_stringUtil%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_currentGeographicMapCellPosition = p_currentGeographicMapCellPosition
    l_pathList = p_pathList
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RTSLayerSelectedLogHelper__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_getName_0(l_associatedAdvancedRTSGameLayer)), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_getTotalVisited_0(l_geographicMapCellHistory)), jgetf_SPACE(CommonSeps__s_getInstance_0())), jm_toString_1__hO__xGeographicMapCellPosition(l_stringUtil, l_currentGeographicMapCellPosition)), jr_str(jls_940613ce9b30cca8)), jm_toString_1__hO__xBasicArrayList(l_stringUtil, l_pathList))), this, jr_str(jls_eecdda2b12958550))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_10067c3cba78d8f0 " steering - close enough"
; jstr jls_20c226e18d99472a " steering - rotating left"
; jstr jls_2b9e9f53d72e7d01 " steering - rotating right"
; jstr jls_32c122c59160093c "selected: trackTo"
; jstr jls_34c4980d92655fa7 " movementAngle: "
; jstr jls_36c49c0d5463ae10 " steering - correct angle, but movement not needed for current deltas so reseting movement angle"
; jstr jls_3ecace96db1cc7a4 " Evading: "
; jstr jls_537fdd4e000109d7 "trackTo:turnTo"
; jstr jls_5d700e1281b977b7 " steering - "
; jstr jls_5d7c145aeb531928 " steering - movementAngle: "
; jstr jls_8293ac960a0eb31e " angleIncrement: "
; jstr jls_86168881e3ec687c " steering - allow movingDown"
; jstr jls_8d27552b3493206c " steering - allow movingRight"
; jstr jls_940613ce9b30cca8 " - trying to move but not on path: "
; jstr jls_9ec440f90b82ec32 " steering - done moving 0,0"
; jstr jls_b917dc4939f7a1b5 " steering - allow movingUp"
; jstr jls_c80ae572cae8ba93 " steering - Do not rotate"
; jstr jls_d3e1d909799d7fd8 " angle: "
; jstr jls_df263f37b7c74b0e " steering - evade"
; jstr jls_e58a9827fde3d3e5 "selected: setClosestGeographicMapCellHistory"
; jstr jls_ea653e4fc65c74db " steering - allow movingLeft"
; jstr jls_eecdda2b12958550 "turnTo"
; jstr jls_f322c031ff68adb2 " -> "

