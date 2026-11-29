; jpackage org.allbinary.graphics.j2me.workarea
; jclass WorkAreaJTreeJPanel extends JPanel
; jfield WorkAreaJTreeJPanel logUtil commonStrings rootTreeNode workAreaJTree highlightedBasicArrayList copyJMenuItem deleteJMenuItem itemJPopupMenu itemJScrollPane1 rotateJMenuItem workAreaPropertiesJPanel
Global WorkAreaJTreeJPanel__sinit% = 0
Function WorkAreaJTreeJPanel__clinit%()
    If (WorkAreaJTreeJPanel__sinit <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__initFields%(this%)
    WorkAreaJTreeJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__init_1%(this%, p_workAreaName%)
    Local l_workAreaName%
    l_workAreaName = p_workAreaName
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_rootTreeNode(this, DefaultMutableTreeNode__new_1(l_workAreaName))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAll_0(WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_highlightedBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__new_1%(p_workAreaName%)
    Local this%
    WorkAreaJTreeJPanel__clinit()
    this = jnew(jcid_WorkAreaJTreeJPanel, jsize_WorkAreaJTreeJPanel)
    WorkAreaJTreeJPanel__init_1(this, p_workAreaName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_add_1__pO%(this%, p_treeNode%)
    Local l_treeNode%
    l_treeNode = p_treeNode
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_rootTreeNode(this), l_treeNode)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_updateTree_0%(this%)
    WorkAreaJTreeJPanel__uset_workAreaJTree(this, JTree__new_1(WorkAreaJTreeJPanel__uget_rootTreeNode(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(WorkAreaJTreeJPanel__uget_workAreaJTree(this), WorkAreaJTreeJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_removeAll_0(WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this), WorkAreaJTreeJPanel__uget_workAreaJTree(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_getNode_1__pA%(this%, p_treePathArray%)
    Local l_treePathArray%, l_basicArrayList%, l_index%, jfirst_N73773%
    l_treePathArray = p_treePathArray
    l_basicArrayList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_treePathArray <> 0) Then
        l_index = 0
        jfirst_N73773 = 1
        Repeat
            If (Not jfirst_N73773) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N73773 = 0
            If (Not (l_index < jr_alen(l_treePathArray))) Then
                Exit
            EndIf
            jm_add_1__hO(l_basicArrayList, jm_getNode_1__hO(this, jr_aget(l_treePathArray, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_basicArrayList
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_getNode_1__pO%(this%, p_treePath%)
    Local l_treePath%, l_obj%, l_node%
    l_treePath = p_treePath
    If (l_treePath <> 0) Then
        l_obj = jm_getPath_0(l_treePath)
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_obj <> 0) Then
            l_node = jr_aget(l_obj, (jr_alen(l_obj) - 1))
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return l_node
        EndIf
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_deselectAll_0%(this%)
    Local l_size%, l_index%, jfirst_N74321%, l_node%
    l_size = jm_size_0(WorkAreaJTreeJPanel__uget_highlightedBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(WorkAreaJTreeJPanel__uget_logUtil(this), jr_concat(jr_str(jls_53fb5491b417cdf3), jr_strOfLong(l_size)), this, jr_str(jls_e34e594e42fea254))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N74321 = 1
    Repeat
        If (Not jfirst_N74321) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N74321 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_node = jm_get_1__hI(WorkAreaJTreeJPanel__uget_highlightedBasicArrayList(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        MyGraphicItemEventService__s_fire_1__hO(MyGraphicItemEvent__new_1(MyGraphicItemEventSource__new_2(MyGraphicItemEventService__sget_DESELECT(), l_node)))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(WorkAreaJTreeJPanel__uget_highlightedBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_selectGraphicItem_1__pO%(this%, p_node%)
    Local l_node%
    l_node = p_node
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_highlightedBasicArrayList(this), l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyGraphicItemEventService__s_fire_1__hO(MyGraphicItemEvent__new_1(MyGraphicItemEventSource__new_2(MyGraphicItemEventService__sget_SELECT(), l_node)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_removeGraphicItem_1__pO%(this%, p_node%)
    Local l_node%
    l_node = p_node
    MyGraphicItemEventService__s_fire_1__hO(MyGraphicItemEvent__new_1(MyGraphicItemEventSource__new_2(MyGraphicItemEventService__sget_DELETE(), l_node)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_removeCanvas_1__pO%(this%, p_node%)
    Local l_node%
    l_node = p_node
    MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_DELETE(), l_node)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_remove_1__pO%(this%, p_treePath%)
    Local l_treePath%, l_node%, l_parent%
    l_treePath = p_treePath
    l_node = jm_getNode_1__hO(this, l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        If jisa(jclass(jm_getUserObject_0(l_node)), jcid_CanvasTreeLabel) Then
            jm_removeCanvas_1__hO(this, l_node)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jm_removeGraphicItem_1__hO(this, l_node)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_parent = jm_getParent_0(l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_remove_1__hO(l_parent, l_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_copy_0%(this%)
    Local l_treePath%
    l_treePath = jm_getSelectionPath_0(WorkAreaJTreeJPanel__uget_workAreaJTree(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_copy_1__hO(this, l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateTree_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expand_0(this)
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
Function WorkAreaJTreeJPanel__m_copy_1__pO%(this%, p_treePath%)
    Local l_treePath%, l_node%
    l_treePath = p_treePath
    l_node = jm_getNode_1__hO(this, l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        If jisa(jclass(jm_getUserObject_0(l_node)), jcid_CanvasTreeLabel) Then
            MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_DUPLICATE(), l_node)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            MyGraphicItemEventService__s_fire_1__hO(MyGraphicItemEvent__new_1(MyGraphicItemEventSource__new_2(MyGraphicItemEventService__sget_DUPLICATE(), l_node)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_rotate_2__pOD%(this%, p_treePath%, p_angle%)
    Local l_treePath%, l_angle%, l_node%
    l_treePath = p_treePath
    l_angle = p_angle
    l_node = jm_getNode_1__hO(this, l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_node <> 0) Then
        If jisa(jclass(jm_getUserObject_0(l_node)), jcid_CanvasTreeLabel) Then
            MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_3(MyCanvasEventService__sget_ROTATE(), l_angle, l_node)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            MyGraphicItemEventService__s_fire_1__hO(MyGraphicItemEvent__new_1(MyGraphicItemEventSource__new_3(MyGraphicItemEventService__sget_ROTATE(), l_angle, l_node)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_getRootTreeNode_0%(this%)
    Return WorkAreaJTreeJPanel__uget_rootTreeNode(this)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_expand_0%(this%)
    jm_expandRow_1__hI(WorkAreaJTreeJPanel__uget_workAreaJTree(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_expandRow_1__hI(WorkAreaJTreeJPanel__uget_workAreaJTree(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_expand_1__pO%(this%, p_treePath%)
    Local l_treePath%
    l_treePath = p_treePath
    jm_expandPath_1__hO(WorkAreaJTreeJPanel__uget_workAreaJTree(this), l_treePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_initComponents_0%(this%)
    WorkAreaJTreeJPanel__uset_itemJPopupMenu(this, JPopupMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_deleteJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_copyJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_rotateJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_itemJScrollPane1(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__uset_workAreaPropertiesJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPopupMenuListener_1__hO(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), WorkAreaJTreeJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(WorkAreaJTreeJPanel__uget_deleteJMenuItem(this), jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(WorkAreaJTreeJPanel__uget_deleteJMenuItem(this), WorkAreaJTreeJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), WorkAreaJTreeJPanel__uget_deleteJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(WorkAreaJTreeJPanel__uget_copyJMenuItem(this), jr_str(jls_5fb63579fc981698))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(WorkAreaJTreeJPanel__uget_copyJMenuItem(this), WorkAreaJTreeJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), WorkAreaJTreeJPanel__uget_copyJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(WorkAreaJTreeJPanel__uget_rotateJMenuItem(this), jr_str(jls_8973eac4023cfd1c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(WorkAreaJTreeJPanel__uget_rotateJMenuItem(this), WorkAreaJTreeJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), WorkAreaJTreeJPanel__uget_rotateJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__u_setLayout_1__hO(this, GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this), WorkAreaJTreeJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(WorkAreaJTreeJPanel__uget_itemJScrollPane1(this), WorkAreaJTreeJPanel__uget_workAreaPropertiesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel__u_add_1__hO(this, WorkAreaJTreeJPanel__uget_itemJScrollPane1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_rotateJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, l_treePath%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_treePath = jm_getSelectionPath_0(WorkAreaJTreeJPanel__uget_workAreaJTree(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_rotate_2__hOI(this, l_treePath, 45)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateTree_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_expand_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(this)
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
        jm_put_4__hSOSU(WorkAreaJTreeJPanel__uget_logUtil(this), jgetf_EXCEPTION(WorkAreaJTreeJPanel__uget_commonStrings(this)), this, jr_str(jls_65ba3013e65d77af), l_e)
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
Function WorkAreaJTreeJPanel__m_workAreaJTreeMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, l_selectedTreePathArray%, l_list%, l_index%, jfirst_N78221%, l_defaultMutableTreeNode%
    Local jfirst_N78625%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_selectedTreePathArray = jm_getSelectionPaths_0(WorkAreaJTreeJPanel__uget_workAreaJTree(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getNode_1__hA(this, l_selectedTreePathArray)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_size_0(l_list) > 0) Then
            If ((((jm_getModifiers_0(l_evt) And jgetf_BUTTON3_MASK(l_evt)))) = jgetf_BUTTON3_MASK(l_evt)) Then
                l_index = 0
                jfirst_N78221 = 1
                Repeat
                    If (Not jfirst_N78221) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N78221 = 0
                    If (Not (l_index < jr_alen(l_selectedTreePathArray))) Then
                        Exit
                    EndIf
                    l_defaultMutableTreeNode = jm_get_1__hI(l_list, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If jisa(jclass(jm_getUserObject_0(l_defaultMutableTreeNode)), jcid_CanvasTreeLabel) Then
                        jm_show_3__hOUU(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), this, jm_getX_0(l_evt), jm_getY_0(l_evt))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jm_show_3__hOUU(WorkAreaJTreeJPanel__uget_itemJPopupMenu(this), this, jm_getX_0(l_evt), jm_getY_0(l_evt))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If ((((jm_getModifiers_0(l_evt) And jgetf_BUTTON1_MASK(l_evt)))) = jgetf_BUTTON1_MASK(l_evt)) Then
                jm_deselectAll_0(this)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = 0
                jfirst_N78625 = 1
                Repeat
                    If (Not jfirst_N78625) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N78625 = 0
                    If (Not (l_index < jr_alen(l_selectedTreePathArray))) Then
                        Exit
                    EndIf
                    l_defaultMutableTreeNode = jm_get_1__hI(l_list, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If jisa(jclass(jm_getUserObject_0(l_defaultMutableTreeNode)), jcid_CanvasTreeLabel) Then
                        MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_SELECT(), l_defaultMutableTreeNode)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    Else
                        jm_selectGraphicItem_1__hO(this, l_defaultMutableTreeNode)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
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
        jm_put_4__hSOSU(WorkAreaJTreeJPanel__uget_logUtil(this), jgetf_EXCEPTION(WorkAreaJTreeJPanel__uget_commonStrings(this)), this, jr_str(jls_14c4c347efc668c0), l_e)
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
Function WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeInvisible_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_itemJPopupMenuPopupMenuWillBecomeVisible_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel__m_copyJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_copy_0(this)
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
        jm_put_4__hSOSU(WorkAreaJTreeJPanel__uget_logUtil(this), jgetf_EXCEPTION(WorkAreaJTreeJPanel__uget_commonStrings(this)), this, jr_str(jls_841382b475579077), l_e)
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
Function WorkAreaJTreeJPanel__m_deleteJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, l_selectedTreePathArray%, l_index%, jfirst_N79462%, l_treePath%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_selectedTreePathArray = jm_getSelectionPaths_0(WorkAreaJTreeJPanel__uget_workAreaJTree(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N79462 = 1
        Repeat
            If (Not jfirst_N79462) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N79462 = 0
            If (Not (l_index < jr_alen(l_selectedTreePathArray))) Then
                Exit
            EndIf
            l_treePath = jr_aget(l_selectedTreePathArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hO(this, l_treePath)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_updateTree_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_expand_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_repaint_0(this)
            If (jexc <> 0) Then
                Exit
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
        jm_put_4__hSOSU(WorkAreaJTreeJPanel__uget_logUtil(this), jgetf_EXCEPTION(WorkAreaJTreeJPanel__uget_commonStrings(this)), this, jr_str(jls_7a6aa798e1179d1f), l_e)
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
Function WorkAreaJTreeJPanel__m_workAreaPropertiesJPanelMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_1 extends MouseAdapter
; jfield WorkAreaJTreeJPanel_1 jouter
; jouter WorkAreaJTreeJPanel_1 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_1, jsize_WorkAreaJTreeJPanel_1)
    WorkAreaJTreeJPanel_1__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_1__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_1__u_workAreaJTreeMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_2 extends PopupMenuListener
; jfield WorkAreaJTreeJPanel_2 jouter
; jouter WorkAreaJTreeJPanel_2 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_2, jsize_WorkAreaJTreeJPanel_2)
    WorkAreaJTreeJPanel_2__uset_jouter(this, p_jouter)
    PopupMenuListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_2__m_popupMenuCanceled_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeInvisible_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_2__u_itemJPopupMenuPopupMenuWillBecomeInvisible_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_2__m_popupMenuWillBecomeVisible_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_2__u_itemJPopupMenuPopupMenuWillBecomeVisible_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_3 extends MouseAdapter
; jfield WorkAreaJTreeJPanel_3 jouter
; jouter WorkAreaJTreeJPanel_3 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_3, jsize_WorkAreaJTreeJPanel_3)
    WorkAreaJTreeJPanel_3__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_3__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_3__u_deleteJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_4 extends MouseAdapter
; jfield WorkAreaJTreeJPanel_4 jouter
; jouter WorkAreaJTreeJPanel_4 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_4, jsize_WorkAreaJTreeJPanel_4)
    WorkAreaJTreeJPanel_4__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_4__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_4__u_copyJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_5 extends MouseAdapter
; jfield WorkAreaJTreeJPanel_5 jouter
; jouter WorkAreaJTreeJPanel_5 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_5, jsize_WorkAreaJTreeJPanel_5)
    WorkAreaJTreeJPanel_5__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_5__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_5__u_rotateJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass WorkAreaJTreeJPanel_6 extends MouseAdapter
; jfield WorkAreaJTreeJPanel_6 jouter
; jouter WorkAreaJTreeJPanel_6 WorkAreaJTreeJPanel
Function WorkAreaJTreeJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function WorkAreaJTreeJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_WorkAreaJTreeJPanel_6, jsize_WorkAreaJTreeJPanel_6)
    WorkAreaJTreeJPanel_6__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WorkAreaJTreeJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WorkAreaJTreeJPanel_6__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    WorkAreaJTreeJPanel_6__u_workAreaPropertiesJPanelMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_14c4c347efc668c0 "workAreaJTreeMousePressed"
; jstr jls_53fb5491b417cdf3 "size: "
; jstr jls_5fb63579fc981698 "Copy"
; jstr jls_65ba3013e65d77af "rotateJMenuItemMousePressed"
; jstr jls_7a6aa798e1179d1f "deleteJMenuItemMousePressed"
; jstr jls_841382b475579077 "copyJMenuItemMousePressed"
; jstr jls_8973eac4023cfd1c "Rotate 45*"
; jstr jls_e34e594e42fea254 "deselectAll"
; jstr jls_f2a6c498fb90ee34 "Delete"

