; jpackage org.allbinary.media.graphics.geography.map.drop
; jclass BaseDropCellPositionGenerator extends Object implements DropCellPositionGeneratorInterface
Global BaseDropCellPositionGenerator__sinit% = 0
Function BaseDropCellPositionGenerator__clinit%()
    If (BaseDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    BaseDropCellPositionGenerator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseDropCellPositionGenerator__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseDropCellPositionGenerator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseDropCellPositionGenerator__initFields(this)
    Return 0
End Function
Function BaseDropCellPositionGenerator__new_0%()
    Local this%
    BaseDropCellPositionGenerator__clinit()
    this = jnew(jcid_BaseDropCellPositionGenerator, jsize_BaseDropCellPositionGenerator)
    BaseDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseDropCellPositionGenerator__m_getName_0%(this%)
    Return jr_classNameOf(this)
    Return 0
    Return 0
End Function
Function BaseDropCellPositionGenerator__m_update_2__pOO%(this%, p_allBinaryGameLayerManager%, p_geographicMapInterface%)
    Local l_allBinaryGameLayerManager%, l_geographicMapInterface%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapInterface = p_geographicMapInterface
    Return 0
    Return 0
End Function
Function BaseDropCellPositionGenerator__m_isDropAllowedAt_1__pO%(this%, p_geographicMapCellPosition%)
    Local l_geographicMapCellPosition%
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return 1
    Return 0
    Return 0
End Function
Function BaseDropCellPositionGenerator__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function

