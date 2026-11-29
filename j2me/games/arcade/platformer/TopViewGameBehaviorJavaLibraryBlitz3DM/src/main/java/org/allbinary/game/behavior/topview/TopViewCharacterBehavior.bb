; jpackage org.allbinary.game.behavior.topview
; jclass TopViewCharacterBehavior extends Object
Global TopViewCharacterBehavior__sinit% = 0
Function TopViewCharacterBehavior__clinit%()
    If (TopViewCharacterBehavior__sinit <> 0) Then
        Return 0
    EndIf
    TopViewCharacterBehavior__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TopViewCharacterBehavior__initFields%(this%)
    Return 0
    Return 0
End Function
Function TopViewCharacterBehavior__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TopViewCharacterBehavior__initFields(this)
    Return 0
End Function
Function TopViewCharacterBehavior__new_0%()
    Local this%
    TopViewCharacterBehavior__clinit()
    this = jnew(jcid_TopViewCharacterBehavior, jsize_TopViewCharacterBehavior)
    TopViewCharacterBehavior__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TopViewCharacterBehavior__m_terrainEvent_6__pOOIIAO%(this%, p_layer%, p_direction%, p_x%, p_y%, p_geographicMapInterfaceArray%, p_geographicMapCellPosition%)
    Local l_layer%, l_direction%, l_x%, l_y%, l_geographicMapInterfaceArray%, l_geographicMapCellPosition%
    l_layer = p_layer
    l_direction = p_direction
    l_x = p_x
    l_y = p_y
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellPosition = p_geographicMapCellPosition
    Return 0
    Return 0
End Function
Function TopViewCharacterBehavior__m_terrainMove_4__pOAII%(this%, p_layer%, p_geographicMapInterfaceArray%, p_x%, p_y%)
    Local l_layer%, l_geographicMapInterfaceArray%, l_x%, l_y%
    l_layer = p_layer
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function TopViewCharacterBehavior__m_hasSolidBlock_2__pAA%(this%, p_geographicMapInterfaceArray%, p_geographicMapCellTypeArray%)
    Local l_geographicMapInterfaceArray%, l_geographicMapCellTypeArray%, l_size%, l_basicTopViewGeographicMapCellTypeFactory%
    Local l_index%, jfirst_N70375%
    l_geographicMapInterfaceArray = p_geographicMapInterfaceArray
    l_geographicMapCellTypeArray = p_geographicMapCellTypeArray
    l_size = jr_alen(l_geographicMapInterfaceArray)
    l_basicTopViewGeographicMapCellTypeFactory = 0
    l_index = 0
    jfirst_N70375 = 1
    Repeat
        If (Not jfirst_N70375) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70375 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_basicTopViewGeographicMapCellTypeFactory = jm_getGeographicMapCellTypeFactory_0(jr_aget(l_geographicMapInterfaceArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isType_1__hO(jgetf_BLOCK_CELL_TYPE(l_basicTopViewGeographicMapCellTypeFactory), jr_aget(l_geographicMapCellTypeArray, l_index)) <> 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function

