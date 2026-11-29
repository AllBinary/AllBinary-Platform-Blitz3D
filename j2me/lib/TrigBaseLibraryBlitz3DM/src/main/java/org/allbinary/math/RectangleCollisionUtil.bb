; jpackage org.allbinary.math
; jclass RectangleCollisionUtil extends Object
Global RectangleCollisionUtil__sinit% = 0
Global RectangleCollisionUtil__sv_instance% = 0
Function RectangleCollisionUtil__sget_instance%()
    RectangleCollisionUtil__clinit()
    Return RectangleCollisionUtil__sv_instance
    Return 0
End Function
Function RectangleCollisionUtil__sset_instance%(v%)
    RectangleCollisionUtil__clinit()
    RectangleCollisionUtil__sv_instance = v
    Return v
    Return 0
End Function
Function RectangleCollisionUtil__clinit%()
    If (RectangleCollisionUtil__sinit <> 0) Then
        Return 0
    EndIf
    RectangleCollisionUtil__sinit = 1
    Object__clinit()
    RectangleCollisionUtil__sv_instance = RectangleCollisionUtil__new_0()
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__s_getInstance_0%()
    RectangleCollisionUtil__clinit()
    Return RectangleCollisionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RectangleCollisionUtil__initFields(this)
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__new_0%()
    Local this%
    RectangleCollisionUtil__clinit()
    this = jnew(jcid_RectangleCollisionUtil, jsize_RectangleCollisionUtil)
    RectangleCollisionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RectangleCollisionUtil__m_isCollision_8__pIIIIIIII%(this%, p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_rect2X1%, p_rect2Y1%, p_rect2X2%, p_rect2Y2%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_rect2X1%, l_rect2Y1%, l_rect2X2%, l_rect2Y2%
    l_rectX1 = p_rectX1
    l_rectY1 = p_rectY1
    l_rectX2 = p_rectX2
    l_rectY2 = p_rectY2
    l_rect2X1 = p_rect2X1
    l_rect2Y1 = p_rect2Y1
    l_rect2X2 = p_rect2X2
    l_rect2Y2 = p_rect2Y2
    If ((((l_rect2X1 >= l_rectX2) Or (l_rect2Y1 >= l_rectY2)) Or (l_rect2X2 <= l_rectX1)) Or (l_rect2Y2 <= l_rectY1)) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__m_isInside_6__pIIIIII%(this%, p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_x%, p_y%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_x%, l_y%
    l_rectX1 = p_rectX1
    l_rectY1 = p_rectY1
    l_rectX2 = p_rectX2
    l_rectY2 = p_rectY2
    l_x = p_x
    l_y = p_y
    If ((((l_x >= l_rectX2) Or (l_y >= l_rectY2)) Or (l_x <= l_rectX1)) Or (l_y <= l_rectY1)) Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function

