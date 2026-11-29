; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass SelectionTool extends Object implements GraphicItemInterface
; jfield SelectionTool logUtil commonStrings canvasJPanel active controlIdDown rectColor startPoint endPoint
Global SelectionTool__sinit% = 0
Global SelectionTool__sv_NAME% = 0
Function SelectionTool__sget_NAME%()
    SelectionTool__clinit()
    Return SelectionTool__sv_NAME
    Return 0
End Function
Function SelectionTool__sset_NAME%(v%)
    SelectionTool__clinit()
    SelectionTool__sv_NAME = v
    Return v
    Return 0
End Function
Function SelectionTool__clinit%()
    If (SelectionTool__sinit <> 0) Then
        Return 0
    EndIf
    SelectionTool__sinit = 1
    Object__clinit()
    SelectionTool__sv_NAME = jr_str(jls_30266f8dbc8897dd)
    Return 0
    Return 0
End Function
Function SelectionTool__initFields%(this%)
    SelectionTool__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_active(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_rectColor(this, Color__new_1(jm_intValue_0(jgetf_RED(BasicColorFactory__s_getInstance_0()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_startPoint(this, jgetf_ZERO_ZERO(PointFactory__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_endPoint(this, SelectionTool__uget_startPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__init_1%(this%, p_canvasJPanel%)
    Local l_canvasJPanel%
    l_canvasJPanel = p_canvasJPanel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__initFields(this)
    SelectionTool__uset_canvasJPanel(this, l_canvasJPanel)
    Return 0
    Return 0
End Function
Function SelectionTool__new_1%(p_canvasJPanel%)
    Local this%
    SelectionTool__clinit()
    this = jnew(jcid_SelectionTool, jsize_SelectionTool)
    SelectionTool__init_1(this, p_canvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectionTool__m_setColor_1__pO%(this%, p_color%)
    Local l_color%
    l_color = p_color
    Return 0
    Return 0
End Function
Function SelectionTool__m_getTreeNode_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectionTool__m_getPointsInterface_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectionTool__m_setPointsInterface_1__pO%(this%, p_points%)
    Local l_points%
    l_points = p_points
    Return 0
    Return 0
End Function
Function SelectionTool__m_isValid_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
Function SelectionTool__m_isActive_0%(this%)
    Return SelectionTool__uget_active(this)
    Return 0
    Return 0
End Function
Function SelectionTool__m_deactivate_0%(this%)
    Return 0
    Return 0
End Function
Function SelectionTool__m_activate_0%(this%)
    Return 0
    Return 0
End Function
Function SelectionTool__m_setFulcrumPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    Return 0
    Return 0
End Function
Function SelectionTool__m_translate_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    Return 0
    Return 0
End Function
Function SelectionTool__m_setRotate_1__pD%(this%, p_theta%)
    Local l_theta%
    l_theta = p_theta
    Return 0
    Return 0
End Function
Function SelectionTool__m_addRotate_1__pD%(this%, p_theta%)
    Local l_theta%
    l_theta = p_theta
    Return 0
    Return 0
End Function
Function SelectionTool__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function SelectionTool__m_addAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    Return 0
    Return 0
End Function
Function SelectionTool__m_getAngle_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectionTool__m_makeSelection_0%(this%)
    Local l_xRect%, l_xRect2%, l_yRect%, l_yRect2%, l_hashMap%, l_graphicItemArray%, l_size%
    Local l_index%, jfirst_N77172%, l_item%
    l_xRect = jm_getXRect_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xRect2 = (jr_iabs((jm_getX_0(SelectionTool__uget_endPoint(this)) - jm_getX_0(SelectionTool__uget_startPoint(this)))) + l_xRect)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yRect = jm_getYRect_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yRect2 = (jr_iabs((jm_getY_0(SelectionTool__uget_endPoint(this)) - jm_getY_0(SelectionTool__uget_startPoint(this)))) + l_yRect)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashMap = jm_getGraphicItemHashMap_0(SelectionTool__uget_canvasJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N77172 = 1
    Repeat
        If (Not jfirst_N77172) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77172 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(l_hashMap, jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getName_0(l_item) = LinesGraphicItem__s_getStaticName_0()) Then
            If (RectangleCollisionPointUtil__s_allPointsInsideCell_7__hIIIIUII(l_xRect, l_yRect, l_xRect2, l_yRect2, jm_getPoints_0(jm_getPointsInterface_0(l_item)), jm_getXPixelsPerWorkAreaPixel_0(SelectionTool__uget_canvasJPanel(this)), jm_getYPixelsPerWorkAreaPixel_0(SelectionTool__uget_canvasJPanel(this))) <> 0) Then
                jm_setColor_1__hU(l_item, Color__sget_YELLOW())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_activate_0(l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (SelectionTool__uget_controlIdDown(this) = 0) Then
                jm_setColor_1__hU(l_item, Color__sget_WHITE())
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_deactivate_0(l_item)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_getXRect_0%(this%)
    Local l_xDiff%, l_xRect%
    l_xDiff = (jm_getX_0(SelectionTool__uget_endPoint(this)) - jm_getX_0(SelectionTool__uget_startPoint(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xRect = jm_getX_0(SelectionTool__uget_startPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_xDiff < 0) Then
        l_xRect = jm_getX_0(SelectionTool__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_xRect
    Return 0
    Return 0
End Function
Function SelectionTool__m_getYRect_0%(this%)
    Local l_yDiff%, l_yRect%
    l_yDiff = (jm_getY_0(SelectionTool__uget_endPoint(this)) - jm_getY_0(SelectionTool__uget_startPoint(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yRect = jm_getY_0(SelectionTool__uget_startPoint(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_yDiff < 0) Then
        l_yRect = jm_getY_0(SelectionTool__uget_endPoint(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_yRect
    Return 0
    Return 0
End Function
Function SelectionTool__m_paint_5__pOOOII%(this%, p_g%, p_canvasAngle%, p_dimension%, p_x%, p_y%)
    Local l_g%, l_canvasAngle%, l_dimension%, l_x%, l_y%, l_xRect%, l_width%, l_yRect%, l_height%
    l_g = p_g
    l_canvasAngle = p_canvasAngle
    l_dimension = p_dimension
    l_x = p_x
    l_y = p_y
    jm_setColor_1__hO(l_g, SelectionTool__uget_rectColor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xRect = jm_getXRect_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jr_iabs((jm_getX_0(SelectionTool__uget_endPoint(this)) - jm_getX_0(SelectionTool__uget_startPoint(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yRect = jm_getYRect_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jr_iabs((jm_getY_0(SelectionTool__uget_endPoint(this)) - jm_getY_0(SelectionTool__uget_startPoint(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_drawRect_4__hIIII(l_g, l_xRect, l_yRect, l_width, l_height)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_toDom_1__pO%(this%, p_canvasDom%)
    Local l_canvasDom%
    l_canvasDom = p_canvasDom
    Return 0
    Return 0
    Return 0
End Function
Function SelectionTool__m_removePoint_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function SelectionTool__m_addPoint_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    Return 0
    Return 0
End Function
Function SelectionTool__m_getName_0%(this%)
    Return SelectionTool__sget_NAME()
    Return 0
    Return 0
End Function
Function SelectionTool__s_getStaticName_0%()
    SelectionTool__clinit()
    Return SelectionTool__sget_NAME()
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseClicked_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseMoved_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseEntered_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseExited_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    Return 0
    Return 0
End Function
Function SelectionTool__m_mousePressed_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    jm_putF_3__hSOS(SelectionTool__uget_logUtil(this), jgetf_START(SelectionTool__uget_commonStrings(this)), this, jgetf_MOUSE_PRESSED(MouseStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_startPoint(this, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getX_0(l_mouseEvent), jm_getY_0(l_mouseEvent)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_endPoint(this, SelectionTool__uget_startPoint(this))
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseReleased_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    jm_putF_3__hSOS(SelectionTool__uget_logUtil(this), jgetf_START(SelectionTool__uget_commonStrings(this)), this, jgetf_MOUSE_RELEASED(MouseStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_endPoint(this, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getX_0(l_mouseEvent), jm_getY_0(l_mouseEvent)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SelectionTool__uset_active(this, 0)
    jm_makeSelection_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_mouseDragged_3__pOII%(this%, p_mouseEvent%, p_xPixelsPerCell%, p_yPixelsPerCell%)
    Local l_mouseEvent%, l_xPixelsPerCell%, l_yPixelsPerCell%
    l_mouseEvent = p_mouseEvent
    l_xPixelsPerCell = p_xPixelsPerCell
    l_yPixelsPerCell = p_yPixelsPerCell
    SelectionTool__uset_endPoint(this, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getX_0(l_mouseEvent), jm_getY_0(l_mouseEvent)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_keyPressed_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    If (jm_getKeyCode_0(l_keyEvent) = jgetf_VK_CONTROL(l_keyEvent)) Then
        SelectionTool__uset_controlIdDown(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_keyReleased_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    If (jm_getKeyCode_0(l_keyEvent) = jgetf_VK_CONTROL(l_keyEvent)) Then
        SelectionTool__uset_controlIdDown(this, 0)
    EndIf
    Return 0
    Return 0
End Function
Function SelectionTool__m_keyTyped_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function SelectionTool__m_duplicate_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_30266f8dbc8897dd "Selection Tool"

