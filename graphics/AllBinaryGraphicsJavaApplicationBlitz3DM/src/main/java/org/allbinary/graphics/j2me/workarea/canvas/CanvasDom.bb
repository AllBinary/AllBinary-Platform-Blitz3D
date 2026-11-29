; jpackage org.allbinary.graphics.j2me.workarea.canvas
; jclass CanvasDom extends Object
; jfield CanvasDom graphicsStrings graphicItemHashMap angle dimension grid
Global CanvasDom__sinit% = 0
Global CanvasDom__sv_FRAME% = 0
Function CanvasDom__sget_FRAME%()
    CanvasDom__clinit()
    Return CanvasDom__sv_FRAME
    Return 0
End Function
Function CanvasDom__sset_FRAME%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_FRAME = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_ROTATE% = 0
Function CanvasDom__sget_ROTATE%()
    CanvasDom__clinit()
    Return CanvasDom__sv_ROTATE
    Return 0
End Function
Function CanvasDom__sset_ROTATE%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_ROTATE = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_SIZE% = 0
Function CanvasDom__sget_SIZE%()
    CanvasDom__clinit()
    Return CanvasDom__sv_SIZE
    Return 0
End Function
Function CanvasDom__sset_SIZE%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_SIZE = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_X% = 0
Function CanvasDom__sget_X%()
    CanvasDom__clinit()
    Return CanvasDom__sv_X
    Return 0
End Function
Function CanvasDom__sset_X%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_X = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_Y% = 0
Function CanvasDom__sget_Y%()
    CanvasDom__clinit()
    Return CanvasDom__sv_Y
    Return 0
End Function
Function CanvasDom__sset_Y%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_Y = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_ZOOM% = 0
Function CanvasDom__sget_ZOOM%()
    CanvasDom__clinit()
    Return CanvasDom__sv_ZOOM
    Return 0
End Function
Function CanvasDom__sset_ZOOM%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_ZOOM = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_GRID% = 0
Function CanvasDom__sget_GRID%()
    CanvasDom__clinit()
    Return CanvasDom__sv_GRID
    Return 0
End Function
Function CanvasDom__sset_GRID%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_GRID = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_ENABLED% = 0
Function CanvasDom__sget_ENABLED%()
    CanvasDom__clinit()
    Return CanvasDom__sv_ENABLED
    Return 0
End Function
Function CanvasDom__sset_ENABLED%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_ENABLED = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_POSSIBLE% = 0
Function CanvasDom__sget_POSSIBLE%()
    CanvasDom__clinit()
    Return CanvasDom__sv_POSSIBLE
    Return 0
End Function
Function CanvasDom__sset_POSSIBLE%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_POSSIBLE = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_GRAPHICITEMS% = 0
Function CanvasDom__sget_GRAPHICITEMS%()
    CanvasDom__clinit()
    Return CanvasDom__sv_GRAPHICITEMS
    Return 0
End Function
Function CanvasDom__sset_GRAPHICITEMS%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_GRAPHICITEMS = v
    Return v
    Return 0
End Function
Global CanvasDom__sv_REAL_SIZE% = 0
Function CanvasDom__sget_REAL_SIZE%()
    CanvasDom__clinit()
    Return CanvasDom__sv_REAL_SIZE
    Return 0
End Function
Function CanvasDom__sset_REAL_SIZE%(v%)
    CanvasDom__clinit()
    CanvasDom__sv_REAL_SIZE = v
    Return v
    Return 0
End Function
Function CanvasDom__clinit%()
    If (CanvasDom__sinit <> 0) Then
        Return 0
    EndIf
    CanvasDom__sinit = 1
    Object__clinit()
    CanvasDom__sv_FRAME = jr_str(jls_dcf3e36ee8115282)
    CanvasDom__sv_ROTATE = jr_str(jls_6f8c8a49f740bca5)
    CanvasDom__sv_SIZE = jr_str(jls_f7bd60b75b29d79b)
    CanvasDom__sv_X = jr_str(jls_02129bb861061d1a)
    CanvasDom__sv_Y = jr_str(jls_57cec4137b614c87)
    CanvasDom__sv_ZOOM = jr_str(jls_15913c103a5238e5)
    CanvasDom__sv_GRID = jr_str(jls_ff4a008470319a22)
    CanvasDom__sv_ENABLED = jr_str(jls_a10311459433adf3)
    CanvasDom__sv_POSSIBLE = jr_str(jls_6fcc4b7d36184ba3)
    CanvasDom__sv_GRAPHICITEMS = jr_str(jls_e987de4ab176fa59)
    CanvasDom__sv_REAL_SIZE = jr_str(jls_82ee42cc87180b60)
    Return 0
    Return 0
End Function
Function CanvasDom__initFields%(this%)
    CanvasDom__uset_graphicsStrings(this, GraphicsStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDom__init_1%(this%, p_canvasNode%)
    Local l_canvasNode%, l_name%, l_angleNode%, l_angleTextNode%, l_angle%, l_sizeNode%, l_xNode%
    Local l_xTextNode%, l_x%, l_yNode%, l_yTextNode%, l_y%, l_zoomNode%, l_zoomTextNode%, l_gridNode%
    Local l_gridSizeNode%, l_gridXNode%, l_gridXTextNode%, l_gridX%, l_gridYNode%, l_gridYTextNode%
    Local l_gridY%, l_enableNode%, l_enableTextNode%, l_possibleNode%, l_possibleTextNode%, l_graphicItemNodeList%
    l_canvasNode = p_canvasNode
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__initFields(this)
    CanvasDom__uset_grid(this, Grid__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_grid(CanvasDom__uget_grid(this), jm_createXY_2__hII(PointFactory__s_getInstance_0(), 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__uset_dimension(this, IntegerDimension__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_name = jm_getNodeName_0(l_canvasNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_compareTo_1__hS(l_name, CanvasDom__sget_FRAME()) = 0) Then
        CanvasDom__uset_graphicItemHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_angleNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_ROTATE(this), jm_getChildNodes_0(l_canvasNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_angleTextNode = jm_getFirstChild_0(l_angleNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_angle = jm_doubleValue_0(Double__new_1(jm_getNodeValue_0(l_angleTextNode)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setAngle_1__hD(this, l_angle)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_sizeNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_SIZE(this), jm_getChildNodes_0(l_canvasNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_xNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_X(this), jm_getChildNodes_0(l_sizeNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_xTextNode = jm_getFirstChild_0(l_xNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_x = jm_intValue_0(Integer__new_1(jm_getNodeValue_0(l_xTextNode)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_yNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_Y(this), jm_getChildNodes_0(l_sizeNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_yTextNode = jm_getFirstChild_0(l_yNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_y = jm_intValue_0(Integer__new_1(jm_getNodeValue_0(l_yTextNode)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setWorkArea_2__hII(this, l_x, l_y)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_zoomNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_ZOOM(this), jm_getChildNodes_0(l_canvasNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_zoomTextNode = jm_getFirstChild_0(l_zoomNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setZoom_1__hI(CanvasDom__uget_grid(this), jm_intValue_0(Integer__new_1(jm_getNodeValue_0(l_zoomTextNode))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_GRID(this), jm_getChildNodes_0(l_canvasNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridSizeNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_SIZE(this), jm_getChildNodes_0(l_gridNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridXNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_X(this), jm_getChildNodes_0(l_gridSizeNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridXTextNode = jm_getFirstChild_0(l_gridXNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridX = jm_intValue_0(Integer__new_1(jm_getNodeValue_0(l_gridXTextNode)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridYNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_Y(this), jm_getChildNodes_0(l_gridSizeNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridYTextNode = jm_getFirstChild_0(l_gridYNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_gridY = jm_intValue_0(Integer__new_1(jm_getNodeValue_0(l_gridYTextNode)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGrid_2__hII(this, l_gridX, l_gridY)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_enableNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_ENABLED(this), jm_getChildNodes_0(l_gridNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_enableTextNode = jm_getFirstChild_0(l_enableNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_showGrid_1__hZ(CanvasDom__uget_grid(this), jm_booleanValue_0(Boolean__new_1(jm_getNodeValue_0(l_enableTextNode))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_possibleNode = jm_searchNodeList_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_POSSIBLE(this), jm_getChildNodes_0(l_gridNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_possibleTextNode = jm_getFirstChild_0(l_possibleNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jsetf_isGridPossible(CanvasDom__uget_grid(this), jm_booleanValue_0(Boolean__new_1(jm_getNodeValue_0(l_possibleTextNode))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_graphicItemNodeList = jm_getChildrenWithoutTextNodes_2__hSU(DomHelper__s_getInstance_0(), CanvasDom__uget_GRAPHICITEMS(this), jm_getChildNodes_0(l_canvasNode))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_graphicItemNodeList <> 0) Then
            CanvasDom__uset_graphicItemHashMap(this, jm_getInstance_1__hO(GraphicItemFactory__s_getInstance_0(), l_graphicItemNodeList))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jthrow(Exception__new_1(jr_concat(jr_str(jls_bd37629d37f7bf0d), l_name)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDom__new_1%(p_canvasNode%)
    Local this%
    CanvasDom__clinit()
    this = jnew(jcid_CanvasDom, jsize_CanvasDom)
    CanvasDom__init_1(this, p_canvasNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasDom__init_b_1%(this%, p_canvasJPanel%)
    Local l_canvasJPanel%
    l_canvasJPanel = p_canvasJPanel
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__initFields(this)
    CanvasDom__uset_angle(this, jm_getAngle_0(l_canvasJPanel))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__uset_graphicItemHashMap(this, jm_getGraphicItemHashMap_0(l_canvasJPanel))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__uset_dimension(this, jm_getCanvasDimension_0(l_canvasJPanel))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__uset_grid(this, Grid__new_1(jm_getGrid_0(l_canvasJPanel)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasDom__uset_angle(this, jm_getAngle_0(l_canvasJPanel))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDom__new_b_1%(p_canvasJPanel%)
    Local this%
    CanvasDom__clinit()
    this = jnew(jcid_CanvasDom, jsize_CanvasDom)
    CanvasDom__init_b_1(this, p_canvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasDom__m_getAngle_0%(this%)
    Return CanvasDom__uget_angle(this)
    Return 0
    Return 0
End Function
Function CanvasDom__m_getGraphicItemHashMap_0%(this%)
    Return CanvasDom__uget_graphicItemHashMap(this)
    Return 0
    Return 0
End Function
Function CanvasDom__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    CanvasDom__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function
Function CanvasDom__m_setWorkArea_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jm_setDimension_1__hO(this, IntegerDimension__new_2(l_x, l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDom__m_setGrid_2__pII%(this%, p_gridX%, p_gridY%)
    Local l_gridX%, l_gridY%
    l_gridX = p_gridX
    l_gridY = p_gridY
    jsetf_grid(CanvasDom__uget_grid(this), jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_gridX, l_gridY))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasDom__m_getPointNode_2__pOS%(this%, p_point%, p_pointName%)
    Local l_point%, l_pointName%, l_document%, l_pointNode%, l_xNode%, l_xTextNode%, l_yNode%
    Local l_yTextNode%
    l_point = p_point
    l_pointName = p_pointName
    l_document = WorkAreaJPanel__s_getDocument_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_pointNode = jm_createElement_1__hS(l_document, l_pointName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xNode = jm_createElement_1__hS(l_document, CanvasDom__uget_X(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getX_0(l_point)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_xNode, l_xTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yNode = jm_createElement_1__hS(l_document, CanvasDom__uget_Y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getY_0(l_point)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_yNode, l_yTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_pointNode, l_xNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_pointNode, l_yNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_pointNode
    Return 0
    Return 0
End Function
Function CanvasDom__m_toDom_0%(this%)
    Local l_document%, l_frameNode%, l_angleNode%, l_angleTextNode%, l_sizeNode%, l_zoomNode%
    Local l_zoomTextNode%, l_gridNode%, l_gridSizeNode%, l_enableNode%, l_enableTextNode%, l_possibleNode%
    Local l_possibleTextNode%, l_realSizeNode%, l_vectorCenterGenerator%, l_widthNode%, l_widthTextNode%
    Local l_heightNode%, l_heightTextNode%, l_graphicItemNode%, l_graphicItemArray%, l_size%
    Local l_index%, jfirst_N78430%, l_item%
    l_document = WorkAreaJPanel__s_getDocument_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_frameNode = jm_createElement_1__hS(l_document, CanvasDom__uget_FRAME(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angleNode = jm_createElement_1__hS(l_document, CanvasDom__uget_ROTATE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_angleTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(Double__new_1(jm_getAngle_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_angleNode, l_angleTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_sizeNode = jm_getPointNode_2__hUS(this, jm_createXY_2__hII(PointFactory__s_getInstance_0(), jm_getWidth_0(jm_getDimension_0(this)), jm_getHeight_0(jm_getDimension_0(this))), CanvasDom__uget_SIZE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zoomNode = jm_createElement_1__hS(l_document, CanvasDom__uget_ZOOM(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_zoomTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(Integer__new_1(jm_getZoom_0(jm_getGrid_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_zoomNode, l_zoomTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridNode = jm_createElement_1__hS(l_document, CanvasDom__uget_GRID(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridSizeNode = jm_getPointNode_2__hUS(this, jgetf_grid(jm_getGrid_0(this)), CanvasDom__uget_SIZE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_gridNode, l_gridSizeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_enableNode = jm_createElement_1__hS(l_document, CanvasDom__uget_ENABLED(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_enableTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(Boolean__new_1(jm_isGridOn_0(jm_getGrid_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_enableNode, l_enableTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_gridNode, l_enableNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_possibleNode = jm_createElement_1__hS(l_document, CanvasDom__uget_POSSIBLE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_possibleTextNode = jm_createTextNode_1__hS(l_document, jm_toString_0(Boolean__new_1(jm_isGridPossible_0(jm_getGrid_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_possibleNode, l_possibleTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_gridNode, l_possibleNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_realSizeNode = jm_createElement_1__hS(l_document, CanvasDom__uget_REAL_SIZE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vectorCenterGenerator = VectorCenterGenerator__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_calculate_1__hO(l_vectorCenterGenerator, jm_getGraphicItemHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_widthNode = jm_createElement_1__hS(l_document, jgetf_WIDTH(CanvasDom__uget_graphicsStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_widthTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getWidth_0(l_vectorCenterGenerator)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_widthNode, l_widthTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_realSizeNode, l_widthNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_heightNode = jm_createElement_1__hS(l_document, jgetf_HEIGHT(CanvasDom__uget_graphicsStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_heightTextNode = jm_createTextNode_1__hS(l_document, jr_strOfLong(jm_getHeight_0(l_vectorCenterGenerator)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_heightNode, l_heightTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_realSizeNode, l_heightNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_angleNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_sizeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_zoomNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_gridNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_realSizeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemNode = jm_createElement_1__hS(l_document, CanvasDom__uget_GRAPHICITEMS(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(jm_getGraphicItemHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N78430 = 1
    Repeat
        If (Not jfirst_N78430) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78430 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(CanvasDom__uget_graphicItemHashMap(this), jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getName_0(l_item) = LinesGraphicItem__s_getStaticName_0()) Then
            If (jm_isValid_0(l_item) <> 0) Then
                jm_appendChild_1__hU(l_graphicItemNode, jm_toDom_1__hO(l_item, this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_frameNode, l_graphicItemNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_frameNode
    Return 0
    Return 0
End Function
Function CanvasDom__m_getDimension_0%(this%)
    Return CanvasDom__uget_dimension(this)
    Return 0
    Return 0
End Function
Function CanvasDom__m_setDimension_1__pO%(this%, p_dimension%)
    Local l_dimension%
    l_dimension = p_dimension
    CanvasDom__uset_dimension(this, l_dimension)
    Return 0
    Return 0
End Function
Function CanvasDom__m_getGrid_0%(this%)
    Return CanvasDom__uget_grid(this)
    Return 0
    Return 0
End Function
; jstr jls_02129bb861061d1a "X"
; jstr jls_15913c103a5238e5 "zoom"
; jstr jls_57cec4137b614c87 "Y"
; jstr jls_6f8c8a49f740bca5 "rotate"
; jstr jls_6fcc4b7d36184ba3 "possible"
; jstr jls_82ee42cc87180b60 "realSize"
; jstr jls_a10311459433adf3 "enabled"
; jstr jls_bd37629d37f7bf0d "Frame Element Not Found but Found: "
; jstr jls_dcf3e36ee8115282 "frame"
; jstr jls_e987de4ab176fa59 "graphicItems"
; jstr jls_f7bd60b75b29d79b "size"
; jstr jls_ff4a008470319a22 "grid"

