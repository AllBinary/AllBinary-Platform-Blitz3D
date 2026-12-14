; jpackage org.allbinary.media.graphics.geography.map
; jclass MultiGeographicMapBehavior extends Object
Global MultiGeographicMapBehavior__sinit% = 0
Function MultiGeographicMapBehavior__clinit%()
    If (MultiGeographicMapBehavior__sinit <> 0) Then
        Return 0
    EndIf
    MultiGeographicMapBehavior__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function MultiGeographicMapBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultiGeographicMapBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MultiGeographicMapBehavior__initFields(this)
    Return 0
End Function
Function MultiGeographicMapBehavior__new_0%()
    Local this%
    MultiGeographicMapBehavior__clinit()
    this = jnew(jcid_MultiGeographicMapBehavior, jsize_MultiGeographicMapBehavior)
    MultiGeographicMapBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultiGeographicMapBehavior__m_getCellTypeAt_3__pAAO%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%, p_geographicMapCellPosition%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_geographicMapCellPosition%
    Local l_size%, l_cellType%, l_index%, jfirst_N68073%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_cellType = GeographicMapCellType__sget_NULL_GEOGRAPHIC_MAP_CELL_TYPE()
    l_index = l_size
    jfirst_N68073 = 1
    Repeat
        jfirst_N68073 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_cellType = jm_getCellTypeAt_1__hO__xGeographicMapCellPosition(jr_aget(l_geographicMapInterfaceArray, l_index), l_geographicMapCellPosition)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_geographicMapCellTypeArray, l_index, l_cellType)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_geographicMapCellTypeArray
    Return 0
    Return 0
End Function

