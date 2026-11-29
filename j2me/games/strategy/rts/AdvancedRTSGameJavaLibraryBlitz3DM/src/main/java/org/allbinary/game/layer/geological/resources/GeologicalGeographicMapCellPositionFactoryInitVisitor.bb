; jpackage org.allbinary.game.layer.geological.resources
; jclass GeologicalGeographicMapCellPositionFactoryInitVisitor extends Object implements GeographicMapCellPositionFactoryInitVisitorInterface
Global GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit% = 0
Function GeologicalGeographicMapCellPositionFactoryInitVisitor__clinit%()
    If (GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit <> 0) Then
        Return 0
    EndIf
    GeologicalGeographicMapCellPositionFactoryInitVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactoryInitVisitor__initFields%(this%)
    Return 0
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactoryInitVisitor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GeologicalGeographicMapCellPositionFactoryInitVisitor__initFields(this)
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactoryInitVisitor__new_0%()
    Local this%
    GeologicalGeographicMapCellPositionFactoryInitVisitor__clinit()
    this = jnew(jcid_GeologicalGeographicMapCellPositionFactoryInitVisitor, jsize_GeologicalGeographicMapCellPositionFactoryInitVisitor)
    GeologicalGeographicMapCellPositionFactoryInitVisitor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GeologicalGeographicMapCellPositionFactoryInitVisitor__m_visit_2__pOO%(this%, p_tiledLayer%, p_cellPosition%)
    Local l_tiledLayer%, l_cellPosition%, l_geologicalGeographicMapCellPosition%
    l_tiledLayer = p_tiledLayer
    l_cellPosition = p_cellPosition
    l_geologicalGeographicMapCellPosition = (l_cellPosition)
    jm_init_0(jm_getGeologicalResource_0(l_geologicalGeographicMapCellPosition))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

