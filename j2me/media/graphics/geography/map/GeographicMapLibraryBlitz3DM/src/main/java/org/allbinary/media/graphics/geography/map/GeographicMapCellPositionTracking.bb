; jpackage org.allbinary.media.graphics.geography.map
; jclass GeographicMapCellPositionTracking extends Object
; jfield GeographicMapCellPositionTracking currentGeographicMapCellPosition previousGeographicMapCellPosition newGeographicMapCellPosition currentCellType
Global GeographicMapCellPositionTracking__sinit% = 0
Function GeographicMapCellPositionTracking__clinit%()
    If (GeographicMapCellPositionTracking__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionTracking__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__initFields%(this%)
    GeographicMapCellPositionTracking__uset_currentGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionTracking__uset_previousGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionTracking__uset_newGeographicMapCellPosition(this, SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionTracking__uset_currentCellType(this, GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionTracking__initFields(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__new_0%()
    Local this%
    GeographicMapCellPositionTracking__clinit()
    this = jnew(jcid_GeographicMapCellPositionTracking, jsize_GeographicMapCellPositionTracking)
    GeographicMapCellPositionTracking__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionTracking__m_getCurrentOverCellType_1__pO%(this%, p_geographicMap%)
    Local l_geographicMap%, l_geographicMapCellPosition%
    l_geographicMap = p_geographicMap
    l_geographicMapCellPosition = GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition(this)
    If (l_geographicMapCellPosition <> GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition(this)) Then
        GeographicMapCellPositionTracking__uset_currentCellType(this, jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(l_geographicMap, l_geographicMapCellPosition))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GeographicMapCellPositionTracking__uget_currentCellType(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__m_updateStart_2__pOO%(this%, p_gameCanvasInterface%, p_layer%)
    Local l_gameCanvasInterface%, l_layer%, l_geographicMapCompositeInterface%, l_geographicMapInterface%
    l_gameCanvasInterface = p_gameCanvasInterface
    l_layer = p_layer
    If (l_gameCanvasInterface <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        l_geographicMapCompositeInterface = jm_getLayerManager_0(l_gameCanvasInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_geographicMapInterface = jr_aget(jm_getGeographicMapInterface_0(l_geographicMapCompositeInterface), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        GeographicMapCellPositionTracking__uset_newGeographicMapCellPosition(this, jm_getCellPositionAtXY_2__hII(l_geographicMapInterface, (jm_getXP_0(l_layer) + jm_getHalfWidth_0(l_layer)), (jm_getYP_0(l_layer) + jm_getHalfHeight_0(l_layer))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (GeographicMapCellPositionTracking__uget_newGeographicMapCellPosition(this) <> GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition(this)) Then
            GeographicMapCellPositionTracking__uset_currentGeographicMapCellPosition(this, GeographicMapCellPositionTracking__uget_newGeographicMapCellPosition(this))
            Return 1
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__m_updateEnd_0%(this%)
    If (GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition(this) <> GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition(this)) Then
        GeographicMapCellPositionTracking__uset_previousGeographicMapCellPosition(this, GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition(this))
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__m_getPreviousGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPositionTracking__uget_previousGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionTracking__m_getCurrentGeographicMapCellPosition_0%(this%)
    Return GeographicMapCellPositionTracking__uget_currentGeographicMapCellPosition(this)
    Return 0
    Return 0
End Function

