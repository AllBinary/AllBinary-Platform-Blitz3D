; jpackage org.allbinary.game.layer.geographic.map
; jclass LayerPartialCellPositionsUtil extends Object
Global LayerPartialCellPositionsUtil__sinit% = 0
Global LayerPartialCellPositionsUtil__sv_instance% = 0
Function LayerPartialCellPositionsUtil__sget_instance%()
    LayerPartialCellPositionsUtil__clinit()
    Return LayerPartialCellPositionsUtil__sv_instance
    Return 0
End Function
Function LayerPartialCellPositionsUtil__sset_instance%(v%)
    LayerPartialCellPositionsUtil__clinit()
    LayerPartialCellPositionsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LayerPartialCellPositionsUtil__clinit%()
    If (LayerPartialCellPositionsUtil__sinit <> 0) Then
        Return 0
    EndIf
    LayerPartialCellPositionsUtil__sinit = 1
    Object__clinit()
    LayerPartialCellPositionsUtil__sv_instance = LayerPartialCellPositionsUtil__new_0()
    Return 0
    Return 0
End Function
Function LayerPartialCellPositionsUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function LayerPartialCellPositionsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerPartialCellPositionsUtil__initFields(this)
    Return 0
End Function
Function LayerPartialCellPositionsUtil__new_0%()
    Local this%
    LayerPartialCellPositionsUtil__clinit()
    this = jnew(jcid_LayerPartialCellPositionsUtil, jsize_LayerPartialCellPositionsUtil)
    LayerPartialCellPositionsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerPartialCellPositionsUtil__m_getAll_3__pOOO%(this%, p_geographicMapInterface%, p_layerInterface%, p_reusableList%)
    Local l_geographicMapInterface%, l_layerInterface%, l_reusableList%, l_topLeftGeographicMapCellPosition%
    Local l_topRightGeographicMapCellPosition%, l_bottomLeftGeographicMapCellPosition%, l_bottomRightGeographicMapCellPosition%
    Local jt_0%, jt_1%
    l_geographicMapInterface = p_geographicMapInterface
    l_layerInterface = p_layerInterface
    l_reusableList = p_reusableList
    jm_clear_0(l_reusableList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topLeftGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, jm_getXP_0(l_layerInterface), jm_getYP_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topRightGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, (jm_getXP_0(l_layerInterface) + jm_getWidth_0(l_layerInterface)), jm_getYP_0(l_layerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bottomLeftGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, jm_getXP_0(l_layerInterface), (jm_getYP_0(l_layerInterface) + jm_getHeight_0(l_layerInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bottomRightGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, (jm_getXP_0(l_layerInterface) + jm_getWidth_0(l_layerInterface)), (jm_getYP_0(l_layerInterface) + jm_getHeight_0(l_layerInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_topLeftGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_topLeftGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If ((l_topRightGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) And (l_topLeftGeographicMapCellPosition <> l_topRightGeographicMapCellPosition)) Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_topRightGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (l_bottomLeftGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If jt_0 Then
        jt_0 = (jm_contains_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomLeftGeographicMapCellPosition) = 0)
    EndIf
    If jt_0 Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomLeftGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_1 = (l_bottomRightGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If jt_1 Then
        jt_1 = (jm_contains_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomRightGeographicMapCellPosition) = 0)
    EndIf
    If jt_1 Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomRightGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_reusableList
    Return 0
    Return 0
End Function
Function LayerPartialCellPositionsUtil__m_getAllDXY_5__pOOIIO%(this%, p_geographicMapInterface%, p_layerInterface%, p_dx%, p_dy%, p_reusableList%)
    Local l_geographicMapInterface%, l_layerInterface%, l_dx%, l_dy%, l_reusableList%, l_topLeftGeographicMapCellPosition%
    Local l_topRightGeographicMapCellPosition%, l_bottomLeftGeographicMapCellPosition%, l_bottomRightGeographicMapCellPosition%
    Local jt_0%, jt_1%
    l_geographicMapInterface = p_geographicMapInterface
    l_layerInterface = p_layerInterface
    l_dx = p_dx
    l_dy = p_dy
    l_reusableList = p_reusableList
    jm_clear_0(l_reusableList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topLeftGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, (jm_getXP_0(l_layerInterface) + l_dx), (jm_getYP_0(l_layerInterface) + l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_topRightGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, ((jm_getXP_0(l_layerInterface) + jm_getWidth_0(l_layerInterface)) + l_dx), (jm_getYP_0(l_layerInterface) + l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bottomLeftGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, (jm_getXP_0(l_layerInterface) + l_dx), ((jm_getYP_0(l_layerInterface) + jm_getHeight_0(l_layerInterface)) + l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_bottomRightGeographicMapCellPosition = jm_getCellPositionAtXYNoThrow_2__hII(l_geographicMapInterface, ((jm_getXP_0(l_layerInterface) + jm_getWidth_0(l_layerInterface)) + l_dx), ((jm_getYP_0(l_layerInterface) + jm_getHeight_0(l_layerInterface)) + l_dy))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_topLeftGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_topLeftGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If ((l_topRightGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION()) And (l_topLeftGeographicMapCellPosition <> l_topRightGeographicMapCellPosition)) Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_topRightGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_0 = (l_bottomLeftGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If jt_0 Then
        jt_0 = (jm_contains_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomLeftGeographicMapCellPosition) = 0)
    EndIf
    If jt_0 Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomLeftGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_1 = (l_bottomRightGeographicMapCellPosition <> SimpleGeographicMapCellPositionFactory__sget_NULL_GEOGRAPHIC_MAP_CELL_POSITION())
    If jt_1 Then
        jt_1 = (jm_contains_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomRightGeographicMapCellPosition) = 0)
    EndIf
    If jt_1 Then
        jm_add_1__hO__xGeographicMapCellPosition(l_reusableList, l_bottomRightGeographicMapCellPosition)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_reusableList
    Return 0
    Return 0
End Function
Function LayerPartialCellPositionsUtil__s_getInstance_0%()
    LayerPartialCellPositionsUtil__clinit()
    Return LayerPartialCellPositionsUtil__sget_instance()
    Return 0
    Return 0
End Function

