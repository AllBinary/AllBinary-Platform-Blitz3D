; jpackage org.allbinary.game.layer
; jclass GeographicMapCellPositionArea extends GeographicMapCellPositionAreaBase
; jfield GeographicMapCellPositionArea cellPositionsUtil layerCoveringCellPositionsUtil reusableOccupyingGeographicMapCellPositionList reusableSurroundingGeographicMapCellPositionList surroundingCircularIndexUtil layerInterface LIST occupyingGeographicMapCellPositionList surroundingGeographicMapCellPositionList
Global GeographicMapCellPositionArea__sinit% = 0
Function GeographicMapCellPositionArea__clinit%()
    If (GeographicMapCellPositionArea__sinit <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__sinit = 1
    GeographicMapCellPositionAreaBase__clinit()
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__initFields%(this%)
    GeographicMapCellPositionArea__uset_cellPositionsUtil(this, CellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_layerCoveringCellPositionsUtil(this, LayerCoveringCellPositionsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_reusableOccupyingGeographicMapCellPositionList(this, BasicArrayListS__new_1(4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_reusableSurroundingGeographicMapCellPositionList(this, BasicArrayListS__new_1(12))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_surroundingCircularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_LIST(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_occupyingGeographicMapCellPositionList(this, GeographicMapCellPositionArea__uget_LIST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_surroundingGeographicMapCellPositionList(this, GeographicMapCellPositionArea__uget_LIST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__init_1%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    GeographicMapCellPositionAreaBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__initFields(this)
    GeographicMapCellPositionArea__uset_layerInterface(this, l_layerInterface)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__new_1%(p_layerInterface%)
    Local this%
    GeographicMapCellPositionArea__clinit()
    this = jnew(jcid_GeographicMapCellPositionArea, jsize_GeographicMapCellPositionArea)
    GeographicMapCellPositionArea__init_1(this, p_layerInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeographicMapCellPositionArea__m_update_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    GeographicMapCellPositionArea__uset_occupyingGeographicMapCellPositionList(this, jm_getAllXY_5__hOOIIO(GeographicMapCellPositionArea__uget_layerCoveringCellPositionsUtil(this), l_geographicMapInterface, GeographicMapCellPositionArea__uget_layerInterface(this), jm_getXP_0(GeographicMapCellPositionArea__uget_layerInterface(this)), jm_getYP_0(GeographicMapCellPositionArea__uget_layerInterface(this)), GeographicMapCellPositionArea__uget_reusableOccupyingGeographicMapCellPositionList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GeographicMapCellPositionArea__uset_surroundingGeographicMapCellPositionList(this, jm_getAllSurrounding_3__hOOO(GeographicMapCellPositionArea__uget_cellPositionsUtil(this), l_geographicMapInterface, GeographicMapCellPositionArea__uget_occupyingGeographicMapCellPositionList(this), GeographicMapCellPositionArea__uget_reusableSurroundingGeographicMapCellPositionList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hI(GeographicMapCellPositionArea__uget_surroundingCircularIndexUtil(this), jm_size_0(GeographicMapCellPositionArea__uget_surroundingGeographicMapCellPositionList(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__m_getOccupyingGeographicMapCellPositionList_0%(this%)
    Return GeographicMapCellPositionArea__uget_occupyingGeographicMapCellPositionList(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__m_getSurroundingGeographicMapCellPositionList_0%(this%)
    Return GeographicMapCellPositionArea__uget_surroundingGeographicMapCellPositionList(this)
    Return 0
    Return 0
End Function
Function GeographicMapCellPositionArea__m_getNextSurroundingGeographicMapCellPosition_0%(this%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = jm_get_1__hI(GeographicMapCellPositionArea__uget_surroundingGeographicMapCellPositionList(this), jm_getIndex_0(GeographicMapCellPositionArea__uget_surroundingCircularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(GeographicMapCellPositionArea__uget_surroundingCircularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellPosition
    Return 0
    Return 0
End Function

