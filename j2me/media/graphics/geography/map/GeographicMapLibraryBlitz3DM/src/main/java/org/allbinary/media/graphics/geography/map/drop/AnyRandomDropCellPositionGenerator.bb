; jpackage org.allbinary.media.graphics.geography.map.drop
; jclass AnyRandomDropCellPositionGenerator extends BaseDropCellPositionGenerator
; jfield AnyRandomDropCellPositionGenerator list geographicMapInterface
Global AnyRandomDropCellPositionGenerator__sinit% = 0
Function AnyRandomDropCellPositionGenerator__clinit%()
    If (AnyRandomDropCellPositionGenerator__sinit <> 0) Then
        Return 0
    EndIf
    AnyRandomDropCellPositionGenerator__sinit = 1
    BaseDropCellPositionGenerator__clinit()
    Return 0
    Return 0
End Function
Function AnyRandomDropCellPositionGenerator__initFields%(this%)
    AnyRandomDropCellPositionGenerator__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AnyRandomDropCellPositionGenerator__uset_geographicMapInterface(this, jgetf_NULL_OBJECT(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnyRandomDropCellPositionGenerator__init_0%(this%)
    BaseDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AnyRandomDropCellPositionGenerator__initFields(this)
    Return 0
End Function
Function AnyRandomDropCellPositionGenerator__new_0%()
    Local this%
    AnyRandomDropCellPositionGenerator__clinit()
    this = jnew(jcid_AnyRandomDropCellPositionGenerator, jsize_AnyRandomDropCellPositionGenerator)
    AnyRandomDropCellPositionGenerator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AnyRandomDropCellPositionGenerator__m_update_2__pOO%(this%, p_allBinaryGameLayerManager%, p_geographicMapInterface%)
    Local l_allBinaryGameLayerManager%, l_geographicMapInterface%, l_basicGeographicMapCellPositionFactory%
    Local l_randomFactory%, l_tiledLayer%, l_total%, l_randomColumn%, l_randomRow%, l_geographicMapCellPosition%
    Local l_index%, jfirst_N71238%
    l_allBinaryGameLayerManager = p_allBinaryGameLayerManager
    l_geographicMapInterface = p_geographicMapInterface
    AnyRandomDropCellPositionGenerator__uset_geographicMapInterface(this, l_geographicMapInterface)
    l_basicGeographicMapCellPositionFactory = jm_getGeographicMapCellPositionFactory_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomFactory = MyRandomFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_tiledLayer = jm_getAllBinaryTiledLayer_0(l_geographicMapInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_total = (jm_getColumns_0(l_tiledLayer) * jm_getRows_0(l_tiledLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_randomColumn = 0
    l_randomRow = 0
    l_geographicMapCellPosition = 0
    l_index = l_total
    jfirst_N71238 = 1
    Repeat
        jfirst_N71238 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_randomColumn = jm_getAbsoluteNextInt_1__hI(l_randomFactory, jm_getColumns_0(l_tiledLayer))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_randomRow = jm_getAbsoluteNextInt_1__hI(l_randomFactory, jm_getRows_0(l_tiledLayer))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_geographicMapCellPosition = jm_getAt_2__hII(l_basicGeographicMapCellPositionFactory, l_randomColumn, l_randomRow)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isDropAllowedAt_1__hO__xGeographicMapCellPosition(this, l_geographicMapCellPosition) <> 0) Then
            jm_add_1__hO__xGeographicMapCellPosition(AnyRandomDropCellPositionGenerator__uget_list(this), l_geographicMapCellPosition)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AnyRandomDropCellPositionGenerator__m_processTick_1__pO%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    Return 0
    Return 0
End Function

