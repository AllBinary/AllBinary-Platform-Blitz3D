; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
; jclass GenericProfileActionScriptJPanel extends JPanel implements JTreeInterface
; jfield GenericProfileActionScriptJPanel logUtil commonStrings defaultMutableTreeNode genericProfileActionScript actionScriptJTree jScrollPane1
Global GenericProfileActionScriptJPanel__sinit% = 0
Function GenericProfileActionScriptJPanel__clinit%()
    If (GenericProfileActionScriptJPanel__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__initFields%(this%)
    GenericProfileActionScriptJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__uset_defaultMutableTreeNode(this, DefaultMutableTreeNode__new_1(jr_str(jls_fa03eb688ad8aa1d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__initFields(this)
    jm_putF_3__hSOS(GenericProfileActionScriptJPanel__uget_logUtil(this), jgetf_START(GenericProfileActionScriptJPanel__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(GenericProfileActionScriptJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__new_0%()
    Local this%
    GenericProfileActionScriptJPanel__clinit()
    this = jnew(jcid_GenericProfileActionScriptJPanel, jsize_GenericProfileActionScriptJPanel)
    GenericProfileActionScriptJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_updateJTree_0%(this%)
    Local l_defaultTreeModel%
    l_defaultTreeModel = DefaultTreeModel__new_1(jm_getGenericProfileActionScript_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(jm_getActionScriptJTree_0(this), l_defaultTreeModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActionScriptJPanel__uget_logUtil(this), jr_str(jls_f7e0134715fe2618), this, jr_str(jls_18668ac44a61f288))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_getGenericProfileActionScript_0%(this%)
    Return GenericProfileActionScriptJPanel__uget_genericProfileActionScript(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_setGenericProfileActionScript_1__pO%(this%, p_genericProfileActionScript%)
    Local l_genericProfileActionScript%
    l_genericProfileActionScript = p_genericProfileActionScript
    GenericProfileActionScriptJPanel__uset_genericProfileActionScript(this, l_genericProfileActionScript)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_getActionScriptJTree_0%(this%)
    Return GenericProfileActionScriptJPanel__uget_actionScriptJTree(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_setActionScriptJTree_1__pO%(this%, p_actionScriptJTree%)
    Local l_actionScriptJTree%
    l_actionScriptJTree = p_actionScriptJTree
    GenericProfileActionScriptJPanel__uset_actionScriptJTree(this, l_actionScriptJTree)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_initComponents_0%(this%)
    GenericProfileActionScriptJPanel__uset_jScrollPane1(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__uset_actionScriptJTree(this, JTree__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__u_setLayout_1__hO(this, GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreferredSize_1__hO(GenericProfileActionScriptJPanel__uget_actionScriptJTree(this), Dimension__new_2(500, 500))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(GenericProfileActionScriptJPanel__uget_actionScriptJTree(this), GenericProfileActionScriptJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(GenericProfileActionScriptJPanel__uget_jScrollPane1(this), GenericProfileActionScriptJPanel__uget_actionScriptJTree(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel__u_add_1__hO(this, GenericProfileActionScriptJPanel__uget_jScrollPane1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseReleased_1__pO%(this%, p_evt%)
    Local l_evt%, l_button%, l_treePath%, l_anyType%, l_customTreeNodeInterface%, l_jPopupMenu%
    l_evt = p_evt
    l_button = jm_getButton_0(l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_button = MouseEvent__sget_BUTTON3()) Then
        l_treePath = jm_getSelectionPath_0(jm_getActionScriptJTree_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_treePath <> 0) Then
            l_anyType = jm_getLastPathComponent_0(l_treePath)
            If (jexc <> 0) Then
                Return 0
            EndIf
            If jisa(jclass(l_anyType), jcid_CustomTreeNodeInterface) Then
                l_customTreeNodeInterface = l_anyType
                l_jPopupMenu = jm_getJPopupMenu_0(l_customTreeNodeInterface)
                If (jexc <> 0) Then
                    Return 0
                EndIf
                jm_show_3__hOUU(l_jPopupMenu, jm_getSource_0(l_evt), jm_getX_0(l_evt), jm_getY_0(l_evt))
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel__m_actionScriptJTreeMouseClicked_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
; jclass GenericProfileActionScriptJPanel_1 extends MouseAdapter
; jfield GenericProfileActionScriptJPanel_1 jouter
; jouter GenericProfileActionScriptJPanel_1 GenericProfileActionScriptJPanel
Function GenericProfileActionScriptJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionScriptJPanel_1, jsize_GenericProfileActionScriptJPanel_1)
    GenericProfileActionScriptJPanel_1__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionScriptJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionScriptJPanel_1__m_mouseClicked_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionScriptJPanel_1__u_actionScriptJTreeMouseClicked_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionScriptJPanel_1__m_mouseReleased_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionScriptJPanel_1__u_actionScriptJTreeMouseReleased_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_18668ac44a61f288 "updateJTree"
; jstr jls_f7e0134715fe2618 "Updated UI"
; jstr jls_fa03eb688ad8aa1d "Root"

