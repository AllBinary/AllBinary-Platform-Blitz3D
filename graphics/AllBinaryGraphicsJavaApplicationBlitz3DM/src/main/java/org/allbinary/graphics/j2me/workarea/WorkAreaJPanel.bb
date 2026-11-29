; jpackage org.allbinary.graphics.j2me.workarea
; jclass WorkAreaJPanel extends JPanel implements WorkAreaJPanelInterface MyCanvasEventListener EventListener Runnable
; jfield WorkAreaJPanel logUtil canvasJPanelList canvasHolderJPanel name selectedFrame propertiesJPanel workAreaJTreeJPanel isPlaying innerJPanel
Global WorkAreaJPanel__sinit% = 0
Global WorkAreaJPanel__sv_document% = 0
Function WorkAreaJPanel__sget_document%()
    WorkAreaJPanel__clinit()
    Return WorkAreaJPanel__sv_document
    Return 0
End Function
Function WorkAreaJPanel__sset_document%(v%)
    WorkAreaJPanel__clinit()
    WorkAreaJPanel__sv_document = v
    Return v
    Return 0
End Function
Function WorkAreaJPanel__clinit%()
    If (WorkAreaJPanel__sinit <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__initFields%(this%)
    WorkAreaJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__uset_isPlaying(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__init_4%(this%, p_name%, p_dimension%, p_x%, p_y%)
    Local l_name%, l_dimension%, l_x%, l_y%, l_canvasJPanel%, jt_0%, l_e%
    l_name = p_name
    l_dimension = p_dimension
    l_x = p_x
    l_y = p_y
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__initFields(this)
    Repeat
        jm_initComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        WorkAreaJPanel__uset_name(this, l_name)
        jm_initMyComponents_1__hO(this, l_dimension)
        If (jexc <> 0) Then
            Exit
        EndIf
        WorkAreaJPanel__uset_workAreaJTreeJPanel(this, WorkAreaJTreeJPanel__new_1(WorkAreaJPanel__uget_name(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_canvasJPanel = CanvasJPanel__new_4(WorkAreaJPanel__uget_workAreaJTreeJPanel(this), jm_getSize_0(this), l_x, l_y)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(WorkAreaJPanel__uget_canvasJPanelList(this), l_canvasJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        WorkAreaJPanel__uset_selectedFrame(this, 0)
        jm_set_1__hO(WorkAreaJPanel__uget_propertiesJPanel(this), WorkAreaJPanel__uget_workAreaJTreeJPanel(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), l_canvasJPanel)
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
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__new_4%(p_name%, p_dimension%, p_x%, p_y%)
    Local this%
    WorkAreaJPanel__clinit()
    this = jnew(jcid_WorkAreaJPanel, jsize_WorkAreaJPanel)
    WorkAreaJPanel__init_4(this, p_name, p_dimension, p_x, p_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJPanel__init_2%(this%, p_workAreaDom%, p_dimension%)
    Local l_workAreaDom%, l_dimension%, l_canvasNodeList%, l_numberOfFrames%, l_index%, jfirst_N75398%
    Local l_node%, l_canvasJPanel%, jt_0%, l_e%
    l_workAreaDom = p_workAreaDom
    l_dimension = p_dimension
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__initFields(this)
    Repeat
        jm_initComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        WorkAreaJPanel__uset_name(this, jm_getName_0(l_workAreaDom))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initMyComponents_1__hO(this, l_dimension)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_canvasNodeList = jm_getCanvasNodes_0(l_workAreaDom)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_numberOfFrames = jm_size_0(l_canvasNodeList)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N75398 = 1
        Repeat
            If (Not jfirst_N75398) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75398 = 0
            If (Not (l_index < l_numberOfFrames)) Then
                Exit
            EndIf
            l_node = jm_get_1__hI(l_canvasNodeList, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_canvasJPanel = CanvasJPanel__new_3(WorkAreaJPanel__uget_workAreaJTreeJPanel(this), jm_getSize_0(this), CanvasDom__new_1(l_node))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(WorkAreaJPanel__uget_canvasJPanelList(this), l_canvasJPanel)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        WorkAreaJPanel__uset_selectedFrame(this, 0)
        jm_add_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), jm_getCurrentFrame_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_set_1__hO(WorkAreaJPanel__uget_propertiesJPanel(this), WorkAreaJPanel__uget_workAreaJTreeJPanel(this))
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_LOADINGERROR()) <> 0) Then
            jm_put_4__hSOSU(WorkAreaJPanel__uget_logUtil(this), jr_str(jls_70536920d9164601), this, jr_str(jls_6f1ec6edbb6e0333), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__new_2%(p_workAreaDom%, p_dimension%)
    Local this%
    WorkAreaJPanel__clinit()
    this = jnew(jcid_WorkAreaJPanel, jsize_WorkAreaJPanel)
    WorkAreaJPanel__init_2(this, p_workAreaDom, p_dimension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJPanel__m_initMyComponents_1__pO%(this%, p_dimension%)
    Local l_dimension%, l_gridBagLayout%, l_gridBagConstraints%, l_toolJPanel%
    l_dimension = p_dimension
    WorkAreaJPanel__uset_workAreaJTreeJPanel(this, WorkAreaJTreeJPanel__new_1(WorkAreaJPanel__uget_name(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__uset_canvasHolderJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), l_dimension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hO(this, l_dimension)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__uset_canvasJPanelList(this, LinkedList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridBagLayout = GridBagLayout__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridBagConstraints = GridBagConstraints__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(WorkAreaJPanel__uget_innerJPanel(this), l_gridBagLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_gridx(l_gridBagConstraints, 0)
    jsetf_gridy(l_gridBagConstraints, 0)
    jsetf_gridwidth(l_gridBagConstraints, 1)
    jsetf_fill(l_gridBagConstraints, GridBagConstraints__sget_BOTH())
    jsetf_weightx(l_gridBagConstraints, 1028443341)
    jsetf_weighty(l_gridBagConstraints, 1028443341)
    l_toolJPanel = ToolJPanel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setConstraints_2__hOO(l_gridBagLayout, l_toolJPanel, l_gridBagConstraints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJPanel__uget_innerJPanel(this), l_toolJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridBagConstraints = GridBagConstraints__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_gridx(l_gridBagConstraints, 1)
    jsetf_gridy(l_gridBagConstraints, 0)
    jsetf_gridwidth(l_gridBagConstraints, 6)
    jsetf_fill(l_gridBagConstraints, GridBagConstraints__sget_BOTH())
    jsetf_weightx(l_gridBagConstraints, 1)
    jsetf_weighty(l_gridBagConstraints, 1)
    jm_setConstraints_2__hOO(l_gridBagLayout, WorkAreaJPanel__uget_canvasHolderJPanel(this), l_gridBagConstraints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJPanel__uget_innerJPanel(this), WorkAreaJPanel__uget_canvasHolderJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gridBagConstraints = GridBagConstraints__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jsetf_gridx(l_gridBagConstraints, 8)
    jsetf_gridy(l_gridBagConstraints, 0)
    jsetf_gridwidth(l_gridBagConstraints, GridBagConstraints__sget_REMAINDER())
    jsetf_fill(l_gridBagConstraints, GridBagConstraints__sget_BOTH())
    jsetf_weightx(l_gridBagConstraints, 1036831949)
    jsetf_weighty(l_gridBagConstraints, 1036831949)
    WorkAreaJPanel__uset_propertiesJPanel(this, PropertiesJPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setConstraints_2__hOO(l_gridBagLayout, WorkAreaJPanel__uget_propertiesJPanel(this), l_gridBagConstraints)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJPanel__uget_innerJPanel(this), WorkAreaJPanel__uget_propertiesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyCanvasEventService__s_addListener_1__hO(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_getCanvasHashMap_0%(this%)
    Local l_canvasJPanelHashMap%, l_size%, l_index%, jfirst_N77447%, l_canvasJPanel%
    l_canvasJPanelHashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N77447 = 1
    Repeat
        If (Not jfirst_N77447) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N77447 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUO(l_canvasJPanelHashMap, jm_getTreeNode_0(l_canvasJPanel), Integer__new_1(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_canvasJPanelHashMap
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_play_0%(this%)
    WorkAreaJPanel__uset_isPlaying(this, 1)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_stop_0%(this%)
    WorkAreaJPanel__uset_isPlaying(this, 0)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_isPlaying_0%(this%)
    Return WorkAreaJPanel__uget_isPlaying(this)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_getName_0%(this%)
    Return WorkAreaJPanel__uget_name(this)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_setName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    WorkAreaJPanel__uset_name(this, l_value)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_disableCanvas_0%(this%)
    jm_removeAll_0(WorkAreaJPanel__uget_canvasHolderJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_enableCanvas_0%(this%)
    jm_add_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), jm_getCurrentFrame_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_deselect_0%(this%)
    JPanel__m_setVisible_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_select_0%(this%)
    Local l_component%
    JPanel__m_setVisible_1__hZ(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getComponentCount_0(WorkAreaJPanel__uget_canvasHolderJPanel(this)) = 1) Then
        l_component = jm_getComponent_1__hI(WorkAreaJPanel__uget_canvasHolderJPanel(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_component <> 0) Then
            jm_repaint_0(l_component)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_changeZoom_1__pI%(this%, p_factor%)
    Local l_factor%, l_size%, l_index%, jfirst_N78385%, l_canvasJPanel%
    l_factor = p_factor
    l_size = jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N78385 = 1
    Repeat
        If (Not jfirst_N78385) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N78385 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setZoom_1__hI(jm_getGrid_0(l_canvasJPanel), (jm_getZoom_0(jm_getGrid_0(l_canvasJPanel)) + l_factor))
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
Function WorkAreaJPanel__m_getCurrentFrame_0%(this%)
    Return jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), WorkAreaJPanel__uget_selectedFrame(this))
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_initDuplicate_1__pO%(this%, p_newCanvasJPanel%)
    Local l_newCanvasJPanel%
    l_newCanvasJPanel = p_newCanvasJPanel
    If (l_newCanvasJPanel <> 0) Then
        jm_add_1__hO(WorkAreaJPanel__uget_canvasJPanelList(this), l_newCanvasJPanel)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_select_1__hI(this, (jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this)) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_duplicate_1__pO%(this%, p_treeNode%)
    Local l_treeNode%, l_canvasJPanelHashMap%, l_frameInteger%, l_canvasJPanel%
    l_treeNode = p_treeNode
    l_canvasJPanelHashMap = jm_getCanvasHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_containsKey_1__hO(l_canvasJPanelHashMap, l_treeNode) <> 0) Then
        l_frameInteger = jm_get_1__hO(l_canvasJPanelHashMap, l_treeNode)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), jm_intValue_0(l_frameInteger))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_initDuplicate_1__hU(this, jm_duplicate_0(l_canvasJPanel))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_autoRotate_2__pII%(this%, p_increments%, p_totalAngle%)
    Local l_increments%, l_totalAngle%, l_incrementAngle%, l_index%, jfirst_N79237%, l_canvasJPanel%
    Local l_newCanvasJPanel%
    l_increments = p_increments
    l_totalAngle = p_totalAngle
    l_incrementAngle = (jidiv(l_totalAngle, l_increments))
    l_index = 1
    jfirst_N79237 = 1
    Repeat
        If (Not jfirst_N79237) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79237 = 0
        If (Not (l_index < l_increments)) Then
            Exit
        EndIf
        l_canvasJPanel = jm_getCurrentFrame_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newCanvasJPanel = jm_duplicate_0(l_canvasJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setAngle_1__hI(l_newCanvasJPanel, (l_incrementAngle * l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initDuplicate_1__hO(this, l_newCanvasJPanel)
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
Function WorkAreaJPanel__m_explodeAll_0%(this%)
    Local l_canvasJPanel%
    l_canvasJPanel = jm_getCurrentFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_explodeAll_0(l_canvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_autoExplode_2__pII%(this%, p_numberOfFrames%, p_explodeType%)
    Local l_numberOfFrames%, l_explodeType%, l_index%, jfirst_N79638%, l_canvasJPanel%, l_newCanvasJPanel%
    l_numberOfFrames = p_numberOfFrames
    l_explodeType = p_explodeType
    l_index = 1
    jfirst_N79638 = 1
    Repeat
        If (Not jfirst_N79638) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79638 = 0
        If (Not (l_index < l_numberOfFrames)) Then
            Exit
        EndIf
        l_canvasJPanel = jm_getCurrentFrame_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newCanvasJPanel = jm_duplicate_0(l_canvasJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_explode_2__hII(l_newCanvasJPanel, (l_index + 1), l_explodeType)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_initDuplicate_1__hO(this, l_newCanvasJPanel)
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
Function WorkAreaJPanel__m_autoMirror_0%(this%)
    Local l_canvasJPanel%, l_newCanvasJPanel%
    l_canvasJPanel = jm_getCurrentFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newCanvasJPanel = jm_duplicate_0(l_canvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_mirror_0(l_newCanvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initDuplicate_1__hO(this, l_newCanvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_select_1__pI%(this%, p_index%)
    Local l_index%, l_canvasJPanel%
    l_index = p_index
    If (l_index < jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this))) Then
        l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), l_index)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_canvasJPanel <> 0) Then
            jm_removeAll_0(WorkAreaJPanel__uget_canvasHolderJPanel(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_add_1__hO(WorkAreaJPanel__uget_canvasHolderJPanel(this), l_canvasJPanel)
            If (jexc <> 0) Then
                Return 0
            EndIf
            WorkAreaJPanel__uset_selectedFrame(this, l_index)
            jm_changed_0(l_canvasJPanel)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_repaint_0(WorkAreaJPanel__uget_canvasHolderJPanel(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_repaint_0(l_canvasJPanel)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_select_1__pO%(this%, p_treeNode%)
    Local l_treeNode%, l_canvasJPanelHashMap%, l_frameInteger%
    l_treeNode = p_treeNode
    l_canvasJPanelHashMap = jm_getCanvasHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_frameInteger = jm_get_1__hO(l_canvasJPanelHashMap, l_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_frameInteger <> 0) Then
        jm_select_1__hI(this, jm_intValue_0(l_frameInteger))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__s_getDocument_0%()
    WorkAreaJPanel__clinit()
    Return WorkAreaJPanel__sget_document()
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_toDocument_0%(this%)
    Local l_workAreaNode%, l_nameNode%, l_nameTextNode%, l_framesNode%, l_size%, l_index%, jfirst_N81123%
    Local l_canvasJPanel%
    WorkAreaJPanel__sset_document(jm_createDocument_0(DomHelper__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_workAreaNode = jm_createElement_1__hS(WorkAreaJPanel__sget_document(), WorkAreaDom__sget_WORKAREA())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameNode = jm_createElement_1__hS(WorkAreaJPanel__sget_document(), WorkAreaDom__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nameTextNode = jm_createTextNode_1__hS(WorkAreaJPanel__sget_document(), WorkAreaJPanel__uget_name(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_nameNode, l_nameTextNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_framesNode = jm_createElement_1__hS(WorkAreaJPanel__sget_document(), WorkAreaDom__sget_FRAMES())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N81123 = 1
    Repeat
        If (Not jfirst_N81123) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N81123 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_framesNode, jm_toDom_0(l_canvasJPanel))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_workAreaNode, l_nameNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(l_workAreaNode, l_framesNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendChild_1__hO(WorkAreaJPanel__sget_document(), l_workAreaNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WorkAreaJPanel__uget_document(this)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_initComponents_0%(this%)
    WorkAreaJPanel__uset_innerJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__u_setLayout_1__hO(this, GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addKeyListener_1__hO(WorkAreaJPanel__uget_innerJPanel(this), WorkAreaJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel__u_add_1__hO(this, WorkAreaJPanel__uget_innerJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_innerJPanelKeyReleased_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_6b06ce912d965f93))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_innerJPanelKeyPressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_8489f383f89b0e86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_innerJPanelKeyTyped_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_535149aeee44aca5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_keyPressed_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    jm_keyPressed_1__hO(jm_getCurrentFrame_0(this), l_keyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_keyReleased_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_keyTyped_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_delete_1__pO%(this%, p_evt%)
    Local l_evt%, l_canvasJPanelHashMap%, l_frameInt%
    l_evt = p_evt
    l_canvasJPanelHashMap = jm_getCanvasHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_containsKey_1__hU(l_canvasJPanelHashMap, jm_getTreeNode_0(l_evt)) <> 0) Then
        jm_removeAll_0(WorkAreaJPanel__uget_canvasHolderJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_frameInt = jm_get_1__hU(l_canvasJPanelHashMap, jm_getTreeNode_0(l_evt))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_removeAt_1(WorkAreaJPanel__uget_canvasJPanelList(this), jm_intValue_0(l_frameInt))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_select_1__hI(this, jm_intValue_0(l_frameInt))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_duplicate_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_duplicate_1__hU(this, jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_select_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_select_1__hU(this, jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_a2bc4fe905178dad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_rotate_1__pO%(this%, p_evt%)
    Local l_evt%, l_canvasJPanelHashMap%, l_treeNode%, l_frameInt%, l_canvasJPanel%
    l_evt = p_evt
    l_canvasJPanelHashMap = jm_getCanvasHashMap_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_treeNode = jm_getTreeNode_0(l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_frameInt = jm_get_1__hU(l_canvasJPanelHashMap, jm_getTreeNode_0(l_evt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_canvasJPanel = jm_get_1__hI(WorkAreaJPanel__uget_canvasJPanelList(this), jm_intValue_0(l_frameInt))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_canvasJPanel <> 0) Then
        jm_addAngle_1__hD(l_canvasJPanel, jm_getAngle_0(l_evt))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_select_1__hI(this, jm_intValue_0(l_frameInt))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setStatus_1__hS(StatusFactory__s_getInstance_0(), jr_str(jls_18d888939355b4b7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_explode_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_explodeAll_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_autoExplode_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_autoExplode_2__hII(this, 10, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_center_0%(this%)
    Local l_canvasJPanel%
    l_canvasJPanel = jm_getCurrentFrame_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_center_0(l_canvasJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_center_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_center_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel__m_run_0%(this%)
    Local l_size%, l_index%, jfirst_N83661%, jt_0%, l_e%
    Repeat
        While (1 <> 0)
            If (jm_isPlaying_0(this) <> 0) Then
                l_size = jm_size_0(WorkAreaJPanel__uget_canvasJPanelList(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = 0
                jfirst_N83661 = 1
                Repeat
                    If (Not jfirst_N83661) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N83661 = 0
                    If (Not (l_index < l_size)) Then
                        Exit
                    EndIf
                    If (jm_isPlaying_0(this) = 0) Then
                        Exit
                    EndIf
                    jm_select_1__hI(this, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Thread__s_sleep_1__hI(100)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                Thread__s_sleep_1__hI(500)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            Thread__s_sleep_1__hI(250)
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJPanel_1 extends KeyAdapter
; jfield WorkAreaJPanel_1 jouter
; jouter WorkAreaJPanel_1 WorkAreaJPanel
Function WorkAreaJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJPanel_1, jsize_WorkAreaJPanel_1)
    WorkAreaJPanel_1__uset_jouter(this, p_jouter)
    KeyAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJPanel_1__m_keyTyped_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJPanel_1__u_innerJPanelKeyTyped_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel_1__m_keyPressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJPanel_1__u_innerJPanelKeyPressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJPanel_1__m_keyReleased_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJPanel_1__u_innerJPanelKeyReleased_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_18d888939355b4b7 "Canvas Rotated"
; jstr jls_535149aeee44aca5 "Key Pressed3"
; jstr jls_6b06ce912d965f93 "Key Pressed1"
; jstr jls_6f1ec6edbb6e0333 "WorkAreaJPanel"
; jstr jls_70536920d9164601 "Constructor Error"
; jstr jls_8489f383f89b0e86 "Key Pressed2"
; jstr jls_a2bc4fe905178dad "Frame Selected"

