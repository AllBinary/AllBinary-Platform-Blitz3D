; jpackage org.allbinary.media.graphics.geography.pathfinding
; jclass GeographicMapCellPathHistoryInfo extends Object
; jfield GeographicMapCellPathHistoryInfo previousGeographicMapCellPosition previousOnPathGeographicMapCellPosition nextUnvisitedOnPathGeographicMapCellPosition nextOnPathGeographicMapCellPosition nextChosenOnPathGeographicMapCellPosition
Global GeographicMapCellPathHistoryInfo__sinit% = 0
Function GeographicMapCellPathHistoryInfo__clinit%()
    If (GeographicMapCellPathHistoryInfo__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPathHistoryInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__initFields%(this%)
    GeographicMapCellPathHistoryInfo__uset_previousGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPathHistoryInfo__uset_previousOnPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPathHistoryInfo__uset_nextUnvisitedOnPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPathHistoryInfo__uset_nextOnPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPathHistoryInfo__uset_nextChosenOnPathGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeographicMapCellPathHistoryInfo__initFields(this)
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__new_0%()
    Local this%
    GeographicMapCellPathHistoryInfo__clinit()
    this = jnew(jcid_GeographicMapCellPathHistoryInfo, jsize_GeographicMapCellPathHistoryInfo)
    GeographicMapCellPathHistoryInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_getPreviousGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPathHistoryInfo__uget_previousGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_setPreviousGeographicMapCellPosition_1__pO%(this%, p_previousGeographicMapCellPosition%)
    Local l_previousGeographicMapCellPosition%
    l_previousGeographicMapCellPosition = p_previousGeographicMapCellPosition
    GeographicMapCellPathHistoryInfo__uset_previousGeographicMapCellPosition(this, l_previousGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_getPreviousOnPathGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPathHistoryInfo__uget_previousOnPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_setPreviousOnPathGeographicMapCellPosition_1__pO%(this%, p_previousOnPathGeographicMapCellPosition%)
    Local l_previousOnPathGeographicMapCellPosition%
    l_previousOnPathGeographicMapCellPosition = p_previousOnPathGeographicMapCellPosition
    GeographicMapCellPathHistoryInfo__uset_previousOnPathGeographicMapCellPosition(this, l_previousOnPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_getNextUnvisitedOnPathGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPathHistoryInfo__uget_nextUnvisitedOnPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_setNextUnvisitedOnPathGeographicMapCellPosition_1__pO%(this%, p_nextUnvisitedOnPathGeographicMapCellPosition%)
    Local l_nextUnvisitedOnPathGeographicMapCellPosition%
    l_nextUnvisitedOnPathGeographicMapCellPosition = p_nextUnvisitedOnPathGeographicMapCellPosition
    GeographicMapCellPathHistoryInfo__uset_nextUnvisitedOnPathGeographicMapCellPosition(this, l_nextUnvisitedOnPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_getNextOnPathGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPathHistoryInfo__uget_nextOnPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_setNextOnPathGeographicMapCellPosition_1__pO%(this%, p_nextOnPathGeographicMapCellPosition%)
    Local l_nextOnPathGeographicMapCellPosition%
    l_nextOnPathGeographicMapCellPosition = p_nextOnPathGeographicMapCellPosition
    GeographicMapCellPathHistoryInfo__uset_nextOnPathGeographicMapCellPosition(this, l_nextOnPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_getNextChosenOnPathGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPathHistoryInfo__uget_nextChosenOnPathGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPathHistoryInfo__m_setNextChosenOnPathGeographicMapCellPosition_1__pO%(this%, p_nextChosenOnPathGeographicMapCellPosition%)
    Local l_nextChosenOnPathGeographicMapCellPosition%
    l_nextChosenOnPathGeographicMapCellPosition = p_nextChosenOnPathGeographicMapCellPosition
    GeographicMapCellPathHistoryInfo__uset_nextChosenOnPathGeographicMapCellPosition(this, l_nextChosenOnPathGeographicMapCellPosition)
    Return 0
    Return 0
End Function

