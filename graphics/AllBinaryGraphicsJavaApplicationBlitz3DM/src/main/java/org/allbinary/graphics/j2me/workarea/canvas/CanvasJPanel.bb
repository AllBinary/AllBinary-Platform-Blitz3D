; jpackage org.allbinary.graphics.j2me.workarea.canvas
; jclass CanvasJPanel extends JPanel implements MouseListener MouseMotionListener KeyListener MyGraphicItemEventListener
; jfield CanvasJPanel logUtil guiLog gameInputStrings selectedTool graphicItemHashMap canvasDimension angle canvasTreeNode frameLabel workAreaJTreeJPanel grid
Global CanvasJPanel__sinit% = 0
Global CanvasJPanel__sv_frame% = 0
Function CanvasJPanel__sget_frame%()
    CanvasJPanel__clinit()
    Return CanvasJPanel__sv_frame
    Return 0
End Function
Function CanvasJPanel__sset_frame%(v%)
    CanvasJPanel__clinit()
    CanvasJPanel__sv_frame = v
    Return v
    Return 0
End Function
Global CanvasJPanel__sv_gridColor% = 0
Function CanvasJPanel__sget_gridColor%()
    CanvasJPanel__clinit()
    Return CanvasJPanel__sv_gridColor
    Return 0
End Function
Function CanvasJPanel__sset_gridColor%(v%)
    CanvasJPanel__clinit()
    CanvasJPanel__sv_gridColor = v
    Return v
    Return 0
End Function
Global CanvasJPanel__sv_backgroundColor% = 0
Function CanvasJPanel__sget_backgroundColor%()
    CanvasJPanel__clinit()
    Return CanvasJPanel__sv_backgroundColor
    Return 0
End Function
Function CanvasJPanel__sset_backgroundColor%(v%)
    CanvasJPanel__clinit()
    CanvasJPanel__sv_backgroundColor = v
    Return v
    Return 0
End Function
Function CanvasJPanel__clinit%()
    If (CanvasJPanel__sinit <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__sinit = 1
    JPanel__clinit()
    CanvasJPanel__sv_frame = 0
    CanvasJPanel__sv_gridColor = Color__new_1(jm_intValue_0(jgetf_WHITE(BasicColorFactory__s_getInstance_0())))
    CanvasJPanel__sv_backgroundColor = Color__new_1(jm_intValue_0(jgetf_CLEAR_COLOR(BasicColorFactory__s_getInstance_0())))
    Return 0
    Return 0
End Function
Function CanvasJPanel__initFields%(this%)
    CanvasJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_guiLog(this, GuiLog__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_gameInputStrings(this, GameInputStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_selectedTool(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_angle(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__init_4%(this%, p_workAreaJTreeJPanel%, p_dimension%, p_x%, p_y%)
    Local l_workAreaJTreeJPanel%, l_dimension%, l_x%, l_y%, jt_0%, l_e%
    l_workAreaJTreeJPanel = p_workAreaJTreeJPanel
    l_dimension = p_dimension
    l_x = p_x
    l_y = p_y
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__initFields(this)
    CanvasJPanel__uset_grid(this, Grid__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        CanvasJPanel__uset_workAreaJTreeJPanel(this, l_workAreaJTreeJPanel)
        jm_initComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initMyComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSize_1__hO(this, l_dimension)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCanvasSize_2__hII(this, l_x, l_y)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (LOGGING__s_contains_1__hU(LOGGING__sget_GRAPHICSCREATION()) <> 0) Then
            jm_put_4__hSOSU(CanvasJPanel__uget_guiLog(this), jr_str(jls_70536920d9164601), this, jr_str(jls_046b7c6695f1cd1f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__new_4%(p_workAreaJTreeJPanel%, p_dimension%, p_x%, p_y%)
    Local this%
    CanvasJPanel__clinit()
    this = jnew(jcid_CanvasJPanel, jsize_CanvasJPanel)
    CanvasJPanel__init_4(this, p_workAreaJTreeJPanel, p_dimension, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasJPanel__init_3%(this%, p_workAreaJTreeJPanel%, p_dimension%, p_canvasDom%)
    Local l_workAreaJTreeJPanel%, l_dimension%, l_canvasDom%, l_graphicItemArray%, l_size%, l_index%
    Local jfirst_N80077%, l_graphicItemTreeNode%, jt_0%, l_e%
    l_workAreaJTreeJPanel = p_workAreaJTreeJPanel
    l_dimension = p_dimension
    l_canvasDom = p_canvasDom
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__initFields(this)
    CanvasJPanel__uset_grid(this, Grid__new_1(jm_getGrid_0(l_canvasDom)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        CanvasJPanel__uset_workAreaJTreeJPanel(this, l_workAreaJTreeJPanel)
        jm_initComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initMyComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSize_1__hO(this, l_dimension)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setCanvasSize_2__hII(this, jm_getWidth_0(jm_getDimension_0(l_canvasDom)), jm_getHeight_0(jm_getDimension_0(l_canvasDom)))
        If (jexc <> 0) Then
            Exit
        EndIf
        CanvasJPanel__uset_graphicItemHashMap(this, jm_getGraphicItemHashMap_0(l_canvasDom))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_graphicItemArray = jm_toArray_0(jm_keySet_0(CanvasJPanel__uget_graphicItemHashMap(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_graphicItemArray)
        l_index = 0
        jfirst_N80077 = 1
        Repeat
            If (Not jfirst_N80077) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N80077 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_graphicItemTreeNode = jr_aget(l_graphicItemArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(CanvasJPanel__uget_canvasTreeNode(this), l_graphicItemTreeNode)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAngle_1__hU(this, jm_getAngle_0(l_canvasDom))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (LOGGING__s_contains_1__hU(LOGGING__sget_GRAPHICSCREATION()) <> 0) Then
            jm_put_4__hSOSU(CanvasJPanel__uget_guiLog(this), jr_str(jls_70536920d9164601), this, jr_str(jls_046b7c6695f1cd1f), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__new_3%(p_workAreaJTreeJPanel%, p_dimension%, p_canvasDom%)
    Local this%
    CanvasJPanel__clinit()
    this = jnew(jcid_CanvasJPanel, jsize_CanvasJPanel)
    CanvasJPanel__init_3(this, p_workAreaJTreeJPanel, p_dimension, p_canvasDom)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasJPanel__m_initMyComponents_0%(this%)
    CanvasJPanel__uset_frameLabel(this, CanvasTreeLabel__new_1(jr_concat(jr_str(jls_215265a658339f8d), jm_toString_0(Integer__new_1(CanvasJPanel__sget_frame())))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_canvasTreeNode(this, DefaultMutableTreeNode__new_1(CanvasJPanel__uget_frameLabel(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__sset_frame((CanvasJPanel__sget_frame() + 1))
    jm_add_1__hO(CanvasJPanel__uget_workAreaJTreeJPanel(this), jm_getTreeNode_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_graphicItemHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_grid(CanvasJPanel__uget_grid(this), jm_createXY_2__hII(PointFactory__s_getInstance_0(), 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setCanvasDimension_1__hO(this, IntegerDimension__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasJPanel__uset_selectedTool(this, 0)
    jm_addKeyListener_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseMotionListener_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventService__s_addListener_1__hO(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getTreeNode_0%(this%)
    Return CanvasJPanel__uget_canvasTreeNode(this)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_initComponents_0%(this%)
    CanvasJPanel__u_setLayout_1__hO(this, GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setCanvasSize_2__pII%(this%, p_x%, p_y%)
    Local l_x%, l_y%
    l_x = p_x
    l_y = p_y
    jsetf_isGridPossible(CanvasJPanel__uget_grid(this), 1)
    If (l_x <= 0) Then
        jsetf_isGridPossible(CanvasJPanel__uget_grid(this), 0)
        jthrow(GraphicsException__new_3(jr_concat(jr_str(jls_f8faf4556439806a), jr_strOfLong(l_x)), this, jr_str(jls_c1bc0ab3ffe11c50)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_y <= 0) Then
        jsetf_isGridPossible(CanvasJPanel__uget_grid(this), 0)
        jthrow(GraphicsException__new_3(jr_concat(jr_str(jls_60065f7e9ff66d98), jr_strOfLong(l_y)), this, jr_str(jls_c1bc0ab3ffe11c50)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (l_x > jm_getWidth_0(this)) Then
        jsetf_isGridPossible(CanvasJPanel__uget_grid(this), 0)
    EndIf
    If (l_y > jm_getHeight_0(this)) Then
        jsetf_isGridPossible(CanvasJPanel__uget_grid(this), 0)
    EndIf
    jm_setCanvasDimension_1__hO(this, IntegerDimension__new_2(l_x, l_y))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setGrid_1__pO%(this%, p_point%)
    Local l_point%
    l_point = p_point
    jm_setGrid_2__hII(this, jm_getX_0(l_point), jm_getY_0(l_point))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setGrid_2__pII%(this%, p_xSize%, p_ySize%)
    Local l_xSize%, l_ySize%, jt_0%, l_e%
    l_xSize = p_xSize
    l_ySize = p_ySize
    Repeat
        If ((l_xSize >= jidiv(jm_getWidth_0(CanvasJPanel__u_getCanvasDimension_0(this)), 2)) Or (l_xSize < 1)) Then
            jthrow(GraphicsException__new_3(jr_concat(jr_concat(jr_concat(jr_str(jls_f8faf4556439806a), jr_strOfLong(l_xSize)), jr_str(jls_562d8af75cdf2f2c)), jr_strOfLong(jm_getWidth_0(CanvasJPanel__u_getCanvasDimension_0(this)))), this, jr_str(jls_3d63b5a392785980)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        If ((l_ySize >= jidiv(jm_getHeight_0(CanvasJPanel__u_getCanvasDimension_0(this)), 2)) Or (l_ySize < 1)) Then
            jthrow(GraphicsException__new_3(jr_concat(jr_concat(jr_concat(jr_str(jls_80f1d45707ff5f6a), jr_strOfLong(l_ySize)), jr_str(jls_25c2708983f32da5)), jr_strOfLong(jm_getHeight_0(CanvasJPanel__u_getCanvasDimension_0(this)))), this, jr_str(jls_3d63b5a392785980)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jsetf_grid(CanvasJPanel__uget_grid(this), jm_createXY_2__hII(PointFactory__s_getInstance_0(), l_xSize, l_ySize))
        If (jexc <> 0) Then
            Exit
        EndIf
        jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setDefaultGrid_0%(this%)
    Local l_xPixelsPerWorkAreaPixel%, l_yPixelsPerWorkAreaPixel%
    l_xPixelsPerWorkAreaPixel = jidiv(jm_getWidth_0(this), jm_getWidth_0(jm_getCanvasDimension_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yPixelsPerWorkAreaPixel = jidiv(jm_getHeight_0(this), jm_getHeight_0(jm_getCanvasDimension_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGrid_2__hII(this, 1, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getAngle_0%(this%)
    Return CanvasJPanel__uget_angle(this)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    CanvasJPanel__uset_angle(this, l_angle)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_addAngle_1__pD%(this%, p_angle%)
    Local l_angle%
    l_angle = p_angle
    jm_setAngle_1__hD(this, jd((jf(CanvasJPanel__uget_angle(this)) + jf(l_angle))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_explodeAll_0%(this%)
    Local l_newPoints%, l_graphicItemArray%, l_size%, l_index%, jfirst_N82834%, l_graphicItemNode%
    Local l_graphicItem%, l_newGraphicItem%, l_pointOne%, l_pointTwo%, l_size2%, jfirst_N83527%
    l_newPoints = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(jm_getGraphicItemHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N82834 = 1
    Repeat
        If (Not jfirst_N82834) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N82834 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_graphicItemNode = jr_aget(l_graphicItemArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_graphicItem = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), l_graphicItemNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getName_0(l_graphicItem) = LinesGraphicItem__s_getStaticName_0()) Then
            While (jm_getSize_0(jm_getPointsInterface_0(l_graphicItem)) > 2)
                l_newGraphicItem = jm_getInstance_1__hO(jm_getInstance_1__hS(GraphicItemFactory__s_getInstance_0(), jm_getName_0(l_graphicItem)), this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_pointOne = GPoint__s_getInstance_1__hU(jm_removePoint_0(l_graphicItem))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_pointTwo = GPoint__s_getInstance_1__hU(jm_removePoint_0(l_graphicItem))
                If (jexc <> 0) Then
                    Exit
                EndIf
                If ((l_pointOne <> 0) And (l_pointTwo <> 0)) Then
                    jm_addPoint_1__hO(l_newGraphicItem, l_pointOne)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_addPoint_1__hO(l_newGraphicItem, l_pointTwo)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_add_1__hO(l_newPoints, l_newGraphicItem)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size2 = jm_size_0(l_newPoints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N83527 = 1
    Repeat
        If (Not jfirst_N83527) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N83527 = 0
        If (Not (l_index < l_size2)) Then
            Exit
        EndIf
        l_newGraphicItem = jm_get_1__hI(l_newPoints, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(CanvasJPanel__uget_canvasTreeNode(this), jm_getTreeNode_0(l_newGraphicItem))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUO(jm_getGraphicItemHashMap_0(this), jm_getTreeNode_0(l_newGraphicItem), l_newGraphicItem)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_explode_2__pII%(this%, p_howMuch%, p_explosionType%)
    Local l_howMuch%, l_explosionType%, l_graphicItemArray%, l_size%, l_index%, jfirst_N83973%
    Local l_item%, l_basicArrayList%, l_newPoints%, l_angleDelta%
    l_howMuch = p_howMuch
    l_explosionType = p_explosionType
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(jm_getGraphicItemHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N83973 = 1
    Repeat
        If (Not jfirst_N83973) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N83973 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicArrayList = jm_createList_3__hUIU(VectorExplosionGenerator__s_getInstance_0(), jm_getPoints_0(jm_getPointsInterface_0(l_item)), l_howMuch, jgetf_RANDOM(VectorExplosionGenerator__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPoints = Points__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPoints_1__hO(l_newPoints, l_basicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPointsInterface_1__hO(l_item, l_newPoints)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_angleDelta = jm_getNextRandomAngle_1__hI(RandomRotationFactory__s_getInstance_0(), l_howMuch)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAngle_1__hI(l_item, l_angleDelta)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mirror_0%(this%)
    Local l_width%, l_graphicItemArray%, l_size%, l_index%, jfirst_N84670%, l_item%, l_basicArrayList%
    Local l_newPoints%
    l_width = jm_getWidth_0(jm_getCanvasDimension_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(jm_getGraphicItemHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N84670 = 1
    Repeat
        If (Not jfirst_N84670) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N84670 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicArrayList = jm_getInstance_2__hUI(VectorMirrorGenerator__s_getInstance_0(), jm_getPoints_0(jm_getPointsInterface_0(l_item)), l_width)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newPoints = Points__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPoints_1__hO(l_newPoints, l_basicArrayList)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setPointsInterface_1__hO(l_item, l_newPoints)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_center_0%(this%)
    jm_transform_1__hO(VectorCenterGenerator__new_0(), jm_getGraphicItemHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setNewTool_0%(this%)
    Local l_newNode%, jt_0%, l_e%
    Repeat
        jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_e90f4cd1b73b308b))
        If (jexc <> 0) Then
            Exit
        EndIf
        CanvasJPanel__uset_selectedTool(this, jm_getInstance_1__hO(jm_getSelectedToolFactory_0(ToolFactory__s_getInstance_0()), this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newNode = jm_getTreeNode_0(CanvasJPanel__uget_selectedTool(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hOO(jm_getGraphicItemHashMap_0(this), l_newNode, CanvasJPanel__uget_selectedTool(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(CanvasJPanel__uget_canvasTreeNode(this), l_newNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getSelectedTool_0(this) = 0) Then
            jthrow(GraphicsException__new_3(jr_str(jls_7c6ba651d6dbdad6), this, jr_str(jls_dbd28f5c79f9995a)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_duplicateGraphicItem_1__pO%(this%, p_graphicItem%)
    Local l_graphicItem%, l_graphicItemClone%
    l_graphicItem = p_graphicItem
    l_graphicItemClone = jm_duplicate_0(l_graphicItem)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hUO(jm_getGraphicItemHashMap_0(this), jm_getTreeNode_0(l_graphicItemClone), l_graphicItemClone)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(CanvasJPanel__uget_canvasTreeNode(this), jm_getTreeNode_0(l_graphicItemClone))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_duplicateGraphicItemHashMap_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_mutableTreeNodeArray%, l_size%, l_index%, jfirst_N85809%, l_treeNode%
    Local l_graphicItem%
    l_hashMap = p_hashMap
    l_mutableTreeNodeArray = jm_toArray_0(jm_keySet_0(l_hashMap))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_mutableTreeNodeArray)
    l_index = 0
    jfirst_N85809 = 1
    Repeat
        If (Not jfirst_N85809) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N85809 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_treeNode = jr_aget(l_mutableTreeNodeArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_graphicItem = jm_get_1__hO(l_hashMap, l_treeNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_duplicateGraphicItem_1__hO(this, l_graphicItem)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getGraphicItemHashMap_0%(this%)
    Return CanvasJPanel__uget_graphicItemHashMap(this)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getXPixelsPerWorkAreaPixel_0%(this%)
    Local l_x%
    l_x = jidiv((jm_getX_0(jgetf_grid(jm_getGrid_0(this))) * ((jm_getWidth_0(this) - 10))), jm_getWidth_0(jm_getCanvasDimension_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getZoom_0(jm_getGrid_0(this)) = 1) Then
        Return 1
    Else
        Return l_x
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getYPixelsPerWorkAreaPixel_0%(this%)
    Local l_y%
    l_y = jidiv((jm_getY_0(jgetf_grid(jm_getGrid_0(this))) * ((jm_getHeight_0(this) - 10))), jm_getHeight_0(jm_getCanvasDimension_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getZoom_0(jm_getGrid_0(this)) = 1) Then
        Return 1
    Else
        Return l_y
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getSelectedTool_0%(this%)
    Return CanvasJPanel__uget_selectedTool(this)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_drawItems_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_angleDouble%, l_graphicItemArray%, l_size%, l_index%, jfirst_N86743%
    Local l_item%
    l_graphics = p_graphics
    l_angleDouble = Double__new_1(CanvasJPanel__uget_angle(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItemArray = jm_toArray_0(jm_keySet_0(jm_getGraphicItemHashMap_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_graphicItemArray)
    l_index = 0
    jfirst_N86743 = 1
    Repeat
        If (Not jfirst_N86743) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N86743 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_item = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), jr_aget(l_graphicItemArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_paint_5__hOOOII(l_item, l_graphics, l_angleDouble, jm_getCanvasDimension_0(this), jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_drawGrid_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_xAdjust%, l_yAdjust%, l_xLeft%, l_yUpper%, l_xRight%, l_yLower%, l_value%
    Local jfirst_N87336%, jfirst_N87496%
    l_graphics = p_graphics
    l_xAdjust = jidiv((jirem(jm_getWidth_0(this), jm_getXPixelsPerWorkAreaPixel_0(this))), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yAdjust = jidiv((jirem(jm_getHeight_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xLeft = l_xAdjust
    l_yUpper = l_yAdjust
    l_xRight = (jm_getWidth_0(this) - l_xAdjust)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_yLower = (jm_getHeight_0(this) - l_yAdjust)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColor_1__hO(l_graphics, CanvasJPanel__sget_gridColor())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = l_yAdjust
    jfirst_N87336 = 1
    Repeat
        If (Not jfirst_N87336) Then
            l_value = (l_value + jm_getYPixelsPerWorkAreaPixel_0(this))
        EndIf
        jfirst_N87336 = 0
        If (Not (l_value <= (jm_getHeight_0(this) - l_yAdjust))) Then
            Exit
        EndIf
        jm_drawLine_4__hIIII(l_graphics, l_xLeft, l_value, l_xRight, l_value)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_value = l_xAdjust
    jfirst_N87496 = 1
    Repeat
        If (Not jfirst_N87496) Then
            l_value = (l_value + jm_getYPixelsPerWorkAreaPixel_0(this))
        EndIf
        jfirst_N87496 = 0
        If (Not (l_value <= (jm_getWidth_0(this) - l_xAdjust))) Then
            Exit
        EndIf
        jm_drawLine_4__hIIII(l_graphics, l_value, l_yUpper, l_value, l_yLower)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%, jt_0%, jt_1%, jt_2%, l_e%
    l_graphics = p_graphics
    Repeat
        If (jgetf_isChanged(jm_getGrid_0(this)) <> 0) Then
            jm_setColor_1__hO(l_graphics, CanvasJPanel__sget_backgroundColor())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_fillRect_4__hIIUU(l_graphics, 0, 0, CanvasJPanel__u_getWidth_0(this), CanvasJPanel__u_getHeight_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jt_0 = (jm_getZoom_0(jm_getGrid_0(this)) > 2)
            If jt_0 Then
                jt_0 = (jgetf_isGridOn(jm_getGrid_0(this)) <> 0)
            EndIf
            jt_1 = jt_0
            If jt_1 Then
                jt_1 = (jgetf_isGridPossible(jm_getGrid_0(this)) <> 0)
            EndIf
            If jt_1 Then
                jm_setDefaultGrid_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_drawGrid_1__hO(this, l_graphics)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_drawItems_1__hO(this, l_graphics)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_drawString_3__hSUU(l_graphics, jm_toString_0(Double__new_1(jm_getAngle_0(this))), (jm_getWidth_0(this) - 75), (jm_getHeight_0(this) - 15))
            If (jexc <> 0) Then
                Exit
            EndIf
            jsetf_isChanged(CanvasJPanel__uget_grid(this), 0)
        EndIf
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_Exception))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_repaint_0%(this%)
    If (CanvasJPanel__uget_grid(this) <> 0) Then
        jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    EndIf
    JPanel__m_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_toDom_0%(this%)
    Return jm_toDom_0(CanvasDom__new_1(this))
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_changed_0%(this%)
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseClicked_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, jt_0%, l_graphicItem%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jgetf_MOUSE_CLICKED_LABEL(MouseStrings__s_getInstance_0()), jr_strOf(jm_logMouseEvent_1__hO(this, l_mouseEvent))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getSelectedTool_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_isActive_0(jm_getSelectedTool_0(this)) <> 0)
    EndIf
    If jt_0 Then
        l_graphicItem = jm_getSelectedTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_mouseClicked_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setNewTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_graphicItem = jm_getSelectedTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_graphicItem <> 0) Then
            jm_mouseClicked_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseEntered_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hO(StatusFactory__s_getInstance_0(), jm_logMouseEvent_1__hO(this, l_mouseEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseExited_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hO(StatusFactory__s_getInstance_0(), jm_logMouseEvent_1__hO(this, l_mouseEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mousePressed_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, l_graphicItem%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jgetf_MOUSE_PRESSED_LABEL(MouseStrings__s_getInstance_0()), jr_strOf(jm_logMouseEvent_1__hO(this, l_mouseEvent))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getSelectedTool_0(this) <> 0) Then
        l_graphicItem = jm_getSelectedTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_mousePressed_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_requestFocus_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseReleased_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, l_graphicItem%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jgetf_MOUSE_RELEASED_LABEL(MouseStrings__s_getInstance_0()), jr_strOf(jm_logMouseEvent_1__hO(this, l_mouseEvent))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItem = jm_getSelectedTool_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItem <> 0) Then
        jm_mouseReleased_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_requestFocus_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseDragged_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, l_graphicItem%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jgetf_MOUSE_DRAGGED_LABEL(MouseStrings__s_getInstance_0()), jr_strOf(jm_logMouseEvent_1__hO(this, l_mouseEvent))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItem = jm_getSelectedTool_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItem <> 0) Then
        jm_mouseDragged_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_requestFocus_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_mouseMoved_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, jt_0%, l_graphicItem%
    l_mouseEvent = p_mouseEvent
    jm_setStatusNoLog_1__hS(StatusFactory__s_getInstance_0(), jr_concat(jgetf_MOUSE_MOVED_LABEL(MouseStrings__s_getInstance_0()), jr_strOf(jm_logMouseEvent_1__hO(this, l_mouseEvent))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_getSelectedTool_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_isActive_0(jm_getSelectedTool_0(this)) <> 0)
    EndIf
    If jt_0 Then
        l_graphicItem = jm_getSelectedTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_mouseMoved_3__hOII(l_graphicItem, l_mouseEvent, jm_getXPixelsPerWorkAreaPixel_0(this), jm_getYPixelsPerWorkAreaPixel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_requestFocus_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_logMouseEvent_1__pO%(this%, p_mouseEvent%)
    Local l_mouseEvent%, l_stringBuffer%
    l_mouseEvent = p_mouseEvent
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_X_LABEL(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jidiv(jm_getX_0(l_mouseEvent), jm_getXPixelsPerWorkAreaPixel_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_Y_LABEL(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, jidiv(jm_getY_0(l_mouseEvent), jm_getYPixelsPerWorkAreaPixel_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_keyPressed_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%, l_graphicItemArray%, l_size%, l_index%, jfirst_N90952%, l_graphicItemInterface%
    Local l_keyCode%, jt_0%, l_e%, l_commonStrings%, jt_1%, l_graphicItem%
    l_keyEvent = p_keyEvent
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_2da564183ac36556))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_graphicItemArray = jm_toArray_0(jm_keySet_0(CanvasJPanel__uget_graphicItemHashMap(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_graphicItemArray)
        l_index = 0
        jfirst_N90952 = 1
        Repeat
            If (Not jfirst_N90952) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N90952 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_graphicItemInterface = jm_get_1__hO(CanvasJPanel__uget_graphicItemHashMap(this), jr_aget(l_graphicItemArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_keyCode = jm_getKeyCode_0(l_keyEvent)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isActive_0(l_graphicItemInterface) <> 0) Then
                If (l_keyCode = jgetf_VK_UP(l_keyEvent)) Then
                    jm_translate_2__hII(l_graphicItemInterface, 0, ($FFFFFFFF))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_keyCode = jgetf_VK_DOWN(l_keyEvent)) Then
                    jm_translate_2__hII(l_graphicItemInterface, 0, 1)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_keyCode = jgetf_VK_LEFT(l_keyEvent)) Then
                    jm_translate_2__hII(l_graphicItemInterface, ($FFFFFFFF), 0)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (l_keyCode = jgetf_VK_RIGHT(l_keyEvent)) Then
                    jm_translate_2__hII(l_graphicItemInterface, 1, 0)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOUU(CanvasJPanel__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_KEY_PRESSED(CanvasJPanel__uget_gameInputStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_getSelectedTool_0(this) <> 0)
    If jt_1 Then
        jt_1 = (jm_isActive_0(jm_getSelectedTool_0(this)) <> 0)
    EndIf
    If jt_1 Then
        jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_94b3cb3b00f91af3))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_graphicItem = jm_getSelectedTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_keyPressed_1__hO(l_graphicItem, l_keyEvent)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setNewTool_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsetf_isChanged(CanvasJPanel__uget_grid(this), 1)
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_keyReleased_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_keyTyped_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_delete_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_remove_1__hU(jm_getGraphicItemHashMap_0(this), jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_deselect_1__pO%(this%, p_evt%)
    Local l_evt%, l_graphicItemInterface%
    l_evt = p_evt
    l_graphicItemInterface = jm_get_1__hU(jm_getGraphicItemHashMap_0(this), jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItemInterface <> 0) Then
        jm_setColor_1__hU(l_graphicItemInterface, Color__sget_WHITE())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_deactivate_0(l_graphicItemInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_highlight_1__pO%(this%, p_evt%)
    Local l_evt%, l_graphicItemInterface%
    l_evt = p_evt
    l_graphicItemInterface = jm_get_1__hU(jm_getGraphicItemHashMap_0(this), jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItemInterface <> 0) Then
        jm_setColor_1__hU(l_graphicItemInterface, Color__sget_YELLOW())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_activate_0(l_graphicItemInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_duplicate_0%(this%)
    Local l_newCanvasJPanel%
    l_newCanvasJPanel = CanvasJPanel__new_4(CanvasJPanel__uget_workAreaJTreeJPanel(this), jm_getSize_0(this), jm_getWidth_0(jm_getCanvasDimension_0(this)), jm_getHeight_0(jm_getCanvasDimension_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGrid_1__hU(l_newCanvasJPanel, jm_getGrid_0(jm_getGrid_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAngle_1__hD(l_newCanvasJPanel, jm_getAngle_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_duplicateGraphicItemHashMap_1__hO(l_newCanvasJPanel, jm_getGraphicItemHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_newCanvasJPanel
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_duplicate_1__pO%(this%, p_event%)
    Local l_event%, l_treeNode%, l_graphicItem%
    l_event = p_event
    l_treeNode = jm_getTreeNode_0(l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItem = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), l_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItem <> 0) Then
        jm_duplicateGraphicItem_1__hO(this, l_graphicItem)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateTree_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_expand_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_repaint_0(CanvasJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_rotate_1__pO%(this%, p_event%)
    Local l_event%, l_treeNode%, l_graphicItem%
    l_event = p_event
    l_treeNode = jm_getTreeNode_0(l_event)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicItem = jm_get_1__hO(jm_getGraphicItemHashMap_0(this), l_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_graphicItem <> 0) Then
        jm_addAngle_1__hU(l_graphicItem, jm_getAngle_0(l_event))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getCanvasDimension_0%(this%)
    Return CanvasJPanel__uget_canvasDimension(this)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_setCanvasDimension_1__pO%(this%, p_canvasDimension%)
    Local l_canvasDimension%
    l_canvasDimension = p_canvasDimension
    CanvasJPanel__uset_canvasDimension(this, l_canvasDimension)
    Return 0
    Return 0
End Function
Function CanvasJPanel__m_getGrid_0%(this%)
    Return CanvasJPanel__uget_grid(this)
    Return 0
    Return 0
End Function
; jstr jls_046b7c6695f1cd1f "contructor"
; jstr jls_215265a658339f8d "FrameLabel"
; jstr jls_25c2708983f32da5 " WorkArea Y: "
; jstr jls_2da564183ac36556 "Key Pressed"
; jstr jls_3d63b5a392785980 "setGrid"
; jstr jls_562d8af75cdf2f2c " WorkArea X: "
; jstr jls_60065f7e9ff66d98 "Y Size Error: "
; jstr jls_70536920d9164601 "Constructor Error"
; jstr jls_7c6ba651d6dbdad6 "No Tool Selected"
; jstr jls_80f1d45707ff5f6a "Y Size Error"
; jstr jls_94b3cb3b00f91af3 "Key Pressed for Tool"
; jstr jls_c1bc0ab3ffe11c50 "setWorkAreaSize"
; jstr jls_dbd28f5c79f9995a "setSelectedTool"
; jstr jls_e90f4cd1b73b308b "Tool Selected"
; jstr jls_f8faf4556439806a "X Size Error: "

