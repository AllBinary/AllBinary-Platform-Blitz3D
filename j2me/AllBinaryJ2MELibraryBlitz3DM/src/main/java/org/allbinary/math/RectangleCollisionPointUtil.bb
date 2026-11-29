; jpackage org.allbinary.math
; jclass RectangleCollisionPointUtil extends Object
Global RectangleCollisionPointUtil__sinit% = 0
Function RectangleCollisionPointUtil__clinit%()
    If (RectangleCollisionPointUtil__sinit <> 0) Then
        Return 0
    EndIf
    RectangleCollisionPointUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RectangleCollisionPointUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleCollisionPointUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleCollisionPointUtil__initFields(this)
    Return 0
    Return 0
End Function
Function RectangleCollisionPointUtil__new_0%()
    Local this%
    RectangleCollisionPointUtil__clinit()
    this = jnew(jcid_RectangleCollisionPointUtil, jsize_RectangleCollisionPointUtil)
    RectangleCollisionPointUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleCollisionPointUtil__s_allPointsInside_5__pIIIIO%(p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_list%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_list%, l_rectangleCollisionUtil%, l_point%
    Local l_index%, jfirst_N66480%
    RectangleCollisionPointUtil__clinit()
    l_rectX1 = p_rectX1
    l_rectY1 = p_rectY1
    l_rectX2 = p_rectX2
    l_rectY2 = p_rectY2
    l_list = p_list
    l_rectangleCollisionUtil = RectangleCollisionUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = 0
    l_index = jm_size_0(l_list)
    jfirst_N66480 = 1
    Repeat
        jfirst_N66480 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_point = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInside_6__hIIIIII(l_rectangleCollisionUtil, l_rectX1, l_rectY1, l_rectX2, l_rectY2, jm_getX_0(l_point), jm_getY_0(l_point)) = 0) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function RectangleCollisionPointUtil__s_allPointsInsideCell_7__pIIIIOII%(p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_list%, p_xCellSize%, p_yCellSize%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_list%, l_xCellSize%, l_yCellSize%, l_rectangleCollisionUtil%
    Local l_point%, l_index%, jfirst_N66902%
    RectangleCollisionPointUtil__clinit()
    l_rectX1 = p_rectX1
    l_rectY1 = p_rectY1
    l_rectX2 = p_rectX2
    l_rectY2 = p_rectY2
    l_list = p_list
    l_xCellSize = p_xCellSize
    l_yCellSize = p_yCellSize
    l_rectangleCollisionUtil = RectangleCollisionUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_point = 0
    l_index = jm_size_0(l_list)
    jfirst_N66902 = 1
    Repeat
        jfirst_N66902 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_point = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isInside_6__hIIIIII(l_rectangleCollisionUtil, l_rectX1, l_rectY1, l_rectX2, l_rectY2, (jm_getX_0(l_point) * l_xCellSize), (jm_getY_0(l_point) * l_yCellSize)) = 0) Then
            Return 0
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function

