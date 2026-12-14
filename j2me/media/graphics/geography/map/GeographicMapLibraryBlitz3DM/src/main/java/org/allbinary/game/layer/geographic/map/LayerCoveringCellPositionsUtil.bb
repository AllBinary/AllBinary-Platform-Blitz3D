; jpackage org.allbinary.game.layer.geographic.map
; jclass LayerCoveringCellPositionsUtil extends Object
; jfield LayerCoveringCellPositionsUtil cellPositionsUtil
Global LayerCoveringCellPositionsUtil__sinit% = 0
Global LayerCoveringCellPositionsUtil__sv_instance% = 0
Function LayerCoveringCellPositionsUtil__sget_instance%()
    LayerCoveringCellPositionsUtil__clinit()
    Return LayerCoveringCellPositionsUtil__sv_instance
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__sset_instance%(v%)
    LayerCoveringCellPositionsUtil__clinit()
    LayerCoveringCellPositionsUtil__sv_instance = v
    Return v
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__clinit%()
    If (LayerCoveringCellPositionsUtil__sinit <> 0) Then
        Return 0
    EndIf
    LayerCoveringCellPositionsUtil__sinit = 1
    Object__clinit()
    LayerCoveringCellPositionsUtil__sv_instance = LayerCoveringCellPositionsUtil__new_0()
    Return 0
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__initFields%(this%)
    LayerCoveringCellPositionsUtil__uset_cellPositionsUtil(this, CellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerCoveringCellPositionsUtil__initFields(this)
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__new_0%()
    Local this%
    LayerCoveringCellPositionsUtil__clinit()
    this = jnew(jcid_LayerCoveringCellPositionsUtil, jsize_LayerCoveringCellPositionsUtil)
    LayerCoveringCellPositionsUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__s_getInstance_0%()
    LayerCoveringCellPositionsUtil__clinit()
    Return LayerCoveringCellPositionsUtil__sget_instance()
    Return 0
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__m_getAllXY_5__pOOIIO%(this%, p_geographicMapInterface%, p_layerInterface%, p_x%, p_y%, p_reusableList%)
    Local l_geographicMapInterface%, l_layerInterface%, l_x%, l_y%, l_reusableList%, l_topLeftGeographicMapCellPosition%
    l_geographicMapInterface = p_geographicMapInterface
    l_layerInterface = p_layerInterface
    l_x = p_x
    l_y = p_y
    l_reusableList = p_reusableList
    l_topLeftGeographicMapCellPosition = jm_getCellPositionAtXY_2__hII(l_geographicMapInterface, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getAll_4__hOOOO__xBasicGeographicMap_GeographicMapCellPosition_AllBinaryLayer_BasicArrayList(this, l_geographicMapInterface, l_topLeftGeographicMapCellPosition, l_layerInterface, l_reusableList)
    Return 0
    Return 0
End Function
Function LayerCoveringCellPositionsUtil__m_getAll_4__pOOOO%(this%, p_geographicMapInterface%, p_topLeftGeographicMapCellPosition%, p_layerInterface%, p_reusableList%)
    Local l_geographicMapInterface%, l_topLeftGeographicMapCellPosition%, l_layerInterface%
    Local l_reusableList%, l_columns%, l_rows%
    l_geographicMapInterface = p_geographicMapInterface
    l_topLeftGeographicMapCellPosition = p_topLeftGeographicMapCellPosition
    l_layerInterface = p_layerInterface
    l_reusableList = p_reusableList
    jm_clear_0(l_reusableList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_columns = jidiv(jm_getWidth_0(l_layerInterface), jm_getCellWidth_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_rows = jidiv(jm_getHeight_0(l_layerInterface), jm_getCellHeight_0(jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_columns = 0) Then
        l_columns = 1
    EndIf
    If (l_rows = 0) Then
        l_rows = 1
    EndIf
    Return jm_getAll_5__hOOIIO__xBasicGeographicMap_GeographicMapCellPosition_int_int_BasicArrayList(LayerCoveringCellPositionsUtil__uget_cellPositionsUtil(this), l_geographicMapInterface, l_topLeftGeographicMapCellPosition, l_columns, l_rows, l_reusableList)
    Return 0
    Return 0
End Function

