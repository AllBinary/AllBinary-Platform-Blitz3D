; jpackage org.allbinary.game.layer
; jclass RTSLayerLogHelper extends Object
Global RTSLayerLogHelper__sinit% = 0
Global RTSLayerLogHelper__sv_instance% = 0
Function RTSLayerLogHelper__sget_instance%()
    RTSLayerLogHelper__clinit()
    Return RTSLayerLogHelper__sv_instance
    Return 0
End Function
Function RTSLayerLogHelper__sset_instance%(v%)
    RTSLayerLogHelper__clinit()
    RTSLayerLogHelper__sv_instance = v
    Return v
    Return 0
End Function
Function RTSLayerLogHelper__clinit%()
    If (RTSLayerLogHelper__sinit <> 0) Then
        Return 0
    EndIf
    RTSLayerLogHelper__sinit = 1
    Object__clinit()
    RTSLayerLogHelper__sv_instance = RTSLayerLogHelper__new_0()
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return RTSLayerLogHelper__initFields(this)
    Return 0
End Function
Function RTSLayerLogHelper__new_0%()
    Local this%
    RTSLayerLogHelper__clinit()
    this = jnew(jcid_RTSLayerLogHelper, jsize_RTSLayerLogHelper)
    RTSLayerLogHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RTSLayerLogHelper__s_getInstance_0%()
    RTSLayerLogHelper__clinit()
    Return RTSLayerLogHelper__sget_instance()
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_setClosestGeographicMapCellHistory_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_pathsList%)
    Local l_associatedAdvancedRTSGameLayer%, l_pathsList%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_pathsList = p_pathsList
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_trackTo_5__pOOIIS%(this%, p_associatedAdvancedRTSGameLayer%, p_nextUnvisitedPathGeographicMapCellPosition%, p_dx%, p_dy%, p_reason%)
    Local l_associatedAdvancedRTSGameLayer%, l_nextUnvisitedPathGeographicMapCellPosition%, l_dx%
    Local l_dy%, l_reason%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_nextUnvisitedPathGeographicMapCellPosition = p_nextUnvisitedPathGeographicMapCellPosition
    l_dx = p_dx
    l_dy = p_dy
    l_reason = p_reason
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_turnTo_8__pOIIOIOZI%(this%, p_associatedAdvancedRTSGameLayer%, p_dx%, p_dy%, p_angleInfo%, p_angle%, p_movementAngle%, p_evading%, p_targetAngle%)
    Local l_associatedAdvancedRTSGameLayer%, l_dx%, l_dy%, l_angleInfo%, l_angle%, l_movementAngle%
    Local l_evading%, l_targetAngle%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_dx = p_dx
    l_dy = p_dy
    l_angleInfo = p_angleInfo
    l_angle = p_angle
    l_movementAngle = p_movementAngle
    l_evading = p_evading
    l_targetAngle = p_targetAngle
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_doneMoving_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_closeEnough_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_movingLeft_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_movingRight_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_movingUp_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_movingDown_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_currentMoveEnded_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_evade_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_rotateLeft_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_rotateRight_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_handle_2__pOO%(this%, p_associatedAdvancedRTSGameLayer%, p_movementAngle%)
    Local l_associatedAdvancedRTSGameLayer%, l_movementAngle%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_movementAngle = p_movementAngle
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_noRotation_1__pO%(this%, p_associatedAdvancedRTSGameLayer%)
    Local l_associatedAdvancedRTSGameLayer%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    Return 0
    Return 0
End Function
Function RTSLayerLogHelper__m_notOnPath_4__pOOOO%(this%, p_associatedAdvancedRTSGameLayer%, p_geographicMapCellHistory%, p_currentGeographicMapCellPosition%, p_pathList%)
    Local l_associatedAdvancedRTSGameLayer%, l_geographicMapCellHistory%, l_currentGeographicMapCellPosition%
    Local l_pathList%
    l_associatedAdvancedRTSGameLayer = p_associatedAdvancedRTSGameLayer
    l_geographicMapCellHistory = p_geographicMapCellHistory
    l_currentGeographicMapCellPosition = p_currentGeographicMapCellPosition
    l_pathList = p_pathList
    Return 0
    Return 0
End Function

