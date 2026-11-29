; jpackage org.allbinary.collision
; jclass RectangleCollisionUtil extends Object
Global RectangleCollisionUtil__sinit% = 0
Function RectangleCollisionUtil__clinit%()
    If (RectangleCollisionUtil__sinit <> 0) Then
        Return 0
    EndIf
    RectangleCollisionUtil__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__initFields%(this%)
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
Function RectangleCollisionUtil__s_isCollision_2__pOO%(p_rectangle%, p_point%)
    Local l_rectangle%, l_point%, jt_0%, jt_1%, jt_2%
    RectangleCollisionUtil__clinit()
    l_rectangle = p_rectangle
    l_point = p_point
    jt_0 = (jm_getX_0(l_point) > ((jgetf_x(l_rectangle) + jm_getWidth_0(l_rectangle))))
    If Not jt_0 Then
        jt_0 = (jm_getY_0(l_point) > ((jgetf_y(l_rectangle) + jm_getHeight_0(l_rectangle))))
    EndIf
    jt_1 = jt_0
    If Not jt_1 Then
        jt_1 = (jm_getX_0(l_point) < jgetf_x(l_rectangle))
    EndIf
    jt_2 = jt_1
    If Not jt_2 Then
        jt_2 = (jm_getY_0(l_point) < jgetf_y(l_rectangle))
    EndIf
    If jt_2 Then
        Return 0
    Else
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__s_isCollision_2__pOO%(p_rectangle1%, p_rectangle2%)
    Local l_rectangle1%, l_rectangle2%
    RectangleCollisionUtil__clinit()
    l_rectangle1 = p_rectangle1
    l_rectangle2 = p_rectangle2
    Return RectangleCollisionUtil__s_isCollision_8__hIIIIIIII(jgetf_x(l_rectangle1), jgetf_y(l_rectangle1), (jgetf_x(l_rectangle1) + jgetf_width(l_rectangle1)), (jgetf_y(l_rectangle1) + jgetf_height(l_rectangle1)), jgetf_x(l_rectangle2), jgetf_y(l_rectangle2), (jgetf_x(l_rectangle2) + jgetf_width(l_rectangle2)), (jgetf_y(l_rectangle2) + jgetf_height(l_rectangle2)))
    Return 0
    Return 0
End Function
Function RectangleCollisionUtil__s_isCollision_8__pIIIIIIII%(p_rectX1%, p_rectY1%, p_rectX2%, p_rectY2%, p_rect2X1%, p_rect2Y1%, p_rect2X2%, p_rect2Y2%)
    Local l_rectX1%, l_rectY1%, l_rectX2%, l_rectY2%, l_rect2X1%, l_rect2Y1%, l_rect2X2%, l_rect2Y2%
    RectangleCollisionUtil__clinit()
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

