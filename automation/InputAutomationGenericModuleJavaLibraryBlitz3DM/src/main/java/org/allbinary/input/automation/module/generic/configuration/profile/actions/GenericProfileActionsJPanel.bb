; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileActionsJPanel extends JPanel
; jfield GenericProfileActionsJPanel logUtil commonStrings genericProfileActions genericProfileActionJPanel blankGenericProfileActionJPanel deleteActionJButton genericProfileActionsJList genericProfileActionsJPanel genericProfileActionsJScrollPane newActionJButton newProfileActionJDialog newProfileActionJLabel newProfileActionJTextField okNewProfileActionJButton saveJButton
Global GenericProfileActionsJPanel__sinit% = 0
Function GenericProfileActionsJPanel__clinit%()
    If (GenericProfileActionsJPanel__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__initFields%(this%)
    GenericProfileActionsJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__new_0%()
    Local this%
    GenericProfileActionsJPanel__clinit()
    this = jnew(jcid_GenericProfileActionsJPanel, jsize_GenericProfileActionsJPanel)
    GenericProfileActionsJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel__m_initComponents_0%(this%)
    Local l_newProfileActionJDialogLayout%, l_blankGenericProfileActionJPanelLayout%, l_genericProfileActionsJPanelLayout%
    Local l_layout%
    GenericProfileActionsJPanel__uset_newProfileActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_newProfileActionJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_okNewProfileActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_newProfileActionJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_genericProfileActionsJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_genericProfileActionsJScrollPane(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_genericProfileActionsJList(this, JList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_newActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_deleteActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_saveJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel__uset_blankGenericProfileActionJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this), Dimension__new_2(250, 150))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setResizable_1__hZ(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionsJPanel__uget_newProfileActionJLabel(this), jr_str(jls_fcf8f6c8b5b6fe74))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionsJPanel__uget_okNewProfileActionJButton(this), jr_str(jls_a60852f204ed8028))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionsJPanel__uget_okNewProfileActionJButton(this), GenericProfileActionsJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newProfileActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this)), l_newProfileActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_newProfileActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_newProfileActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_newProfileActionJDialogLayout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_newProfileActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileActionJDialogLayout), 93, 93, 93), GenericProfileActionsJPanel__uget_okNewProfileActionJButton(this))), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileActionJDialogLayout), 75, 75, 75), GenericProfileActionsJPanel__uget_newProfileActionJLabel(this))), jm_addComponent_4__hOUIU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileActionJDialogLayout), 29, 29, 29), GenericProfileActionsJPanel__uget_newProfileActionJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 178, GroupLayout__sget_PREFERRED_SIZE()))), 34, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_newProfileActionJDialogLayout, jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_newProfileActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addContainerGap_0(jm_addComponent_1__hO(jm_addPreferredGap_3__hUII(jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_newProfileActionJDialogLayout)), GenericProfileActionsJPanel__uget_newProfileActionJLabel(this)), 21, 21, 21), GenericProfileActionsJPanel__uget_newProfileActionJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 20, Short__sget_MAX_VALUE()), GenericProfileActionsJPanel__uget_okNewProfileActionJButton(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreferredSize_1__hO(GenericProfileActionsJPanel__uget_genericProfileActionsJPanel(this), Dimension__new_2(10000, 10000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListSelectionListener_1__hO(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this), GenericProfileActionsJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane(this), GenericProfileActionsJPanel__uget_genericProfileActionsJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionsJPanel__uget_newActionJButton(this), jr_str(jls_03c2e7e41ffc181a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionsJPanel__uget_newActionJButton(this), GenericProfileActionsJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionsJPanel__uget_deleteActionJButton(this), jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionsJPanel__uget_deleteActionJButton(this), GenericProfileActionsJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionsJPanel__uget_saveJButton(this), jr_str(jls_c9cc8cce247e49ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionsJPanel__uget_saveJButton(this), GenericProfileActionsJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this), Dimension__new_2(500, 300))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_blankGenericProfileActionJPanelLayout = GroupLayout__new_1(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this), l_blankGenericProfileActionJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_blankGenericProfileActionJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankGenericProfileActionJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 500, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_blankGenericProfileActionJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankGenericProfileActionJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 296, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_genericProfileActionsJPanelLayout = GroupLayout__new_1(GenericProfileActionsJPanel__uget_genericProfileActionsJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericProfileActionsJPanel__uget_genericProfileActionsJPanel(this), l_genericProfileActionsJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_genericProfileActionsJPanelLayout, jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_genericProfileActionsJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUUI(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_genericProfileActionsJPanelLayout), GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane(this), GroupLayout__sget_PREFERRED_SIZE(), 95, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())), jm_addContainerGap_0(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_genericProfileActionsJPanelLayout), GenericProfileActionsJPanel__uget_newActionJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionsJPanel__uget_deleteActionJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionsJPanel__uget_saveJButton(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_genericProfileActionsJPanelLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_genericProfileActionsJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hUI(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_genericProfileActionsJPanelLayout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_genericProfileActionsJPanelLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), GenericProfileActionsJPanel__uget_newActionJButton(this)), GenericProfileActionsJPanel__uget_deleteActionJButton(this)), GenericProfileActionsJPanel__uget_saveJButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUII(jm_addComponent_4__hOIII(jm_createParallelGroup_2__hUZ(l_genericProfileActionsJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment()), 0), GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this), 0, 296, Short__sget_MAX_VALUE()), GenericProfileActionsJPanel__uget_genericProfileActionsJScrollPane(this), GroupLayout__sget_DEFAULT_SIZE(), 296, Short__sget_MAX_VALUE())), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(this, l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hUI(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_layout), GenericProfileActionsJPanel__uget_genericProfileActionsJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), 596, GroupLayout__sget_PREFERRED_SIZE()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_4__hOUIU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), GenericProfileActionsJPanel__uget_genericProfileActionsJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), 336, GroupLayout__sget_PREFERRED_SIZE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_setModel_0%(this%)
    Local l_defaultListModelHelper%
    l_defaultListModelHelper = jm_getDefaultListModelHelper_0(jm_getGenericProfileActions_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getSize_0(jm_getListModel_0(l_defaultListModelHelper)) > 0) Then
        jm_setModel_1__hU(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this), jm_getListModel_0(l_defaultListModelHelper))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_saveJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_save_0(jm_getGenericProfileActions_0(this))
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
        jm_put_4__hSOSU(GenericProfileActionsJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericProfileActionsJPanel__uget_commonStrings(this)), this, jr_str(jls_f211560ebb66fb6f), l_e)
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
Function GenericProfileActionsJPanel__m_updateProfileActionUI_1__pS%(this%, p_profileActionNameString%)
    Local l_profileActionNameString%, l_genericProfileAction%, l_layout%
    l_profileActionNameString = p_profileActionNameString
    jm_removeAll_0(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_profileActionNameString <> 0) Then
        l_genericProfileAction = jm_getAction_1__hS(jm_getGenericProfileActions_0(this), l_profileActionNameString)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGenericProfileActionJPanel_1__hO(this, GenericProfileActionJPanel__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGenericProfileAction_1__hO(jm_getGenericProfileActionJPanel_0(this), l_genericProfileAction)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateProfileActionUI_0(jm_getGenericProfileActionJPanel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_layout = jm_getLayout_0(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 395, Short__sget_MAX_VALUE()), jm_getGenericProfileActionJPanel_0(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 256, Short__sget_MAX_VALUE()), jm_getGenericProfileActionJPanel_0(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GenericProfileActionsJPanel__uget_logUtil(this), jr_str(jls_4fa0088b5ff1259d), this, jr_str(jls_d74a851bfbabbcb9))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_genericProfileActionsJListValueChanged_1__pO%(this%, p_evt%)
    Local l_evt%, l_profileActionNameString%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_profileActionNameString = jm_getSelectedValue_0(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateProfileActionUI_1__hS(this, l_profileActionNameString)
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
        jm_put_4__hSOSU(GenericProfileActionsJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericProfileActionsJPanel__uget_commonStrings(this)), this, jr_str(jls_d74a851bfbabbcb9), l_e)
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
Function GenericProfileActionsJPanel__m_okNewProfileActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_newActionName%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_newActionName = jm_getText_0(GenericProfileActionsJPanel__uget_newProfileActionJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(jm_getGenericProfileActions_0(this), l_newActionName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setModel_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSelectedValue_2__hSZ(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this), l_newActionName, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateProfileActionUI_1__hS(this, l_newActionName)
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
        jm_put_4__hSOSU(GenericProfileActionsJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericProfileActionsJPanel__uget_commonStrings(this)), this, jr_str(jls_29d73bc684d1c021), l_e)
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
Function GenericProfileActionsJPanel__m_deleteActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_anyType%, l_index%, jfirst_N75673%, l_nextSelectedValueString%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_anyType = jm_getSelectedValues_0(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N75673 = 1
        Repeat
            If (Not jfirst_N75673) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75673 = 0
            If (Not (l_index < jr_alen(l_anyType))) Then
                Exit
            EndIf
            l_nextSelectedValueString = jr_aget(l_anyType, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hS(jm_getGenericProfileActions_0(this), l_nextSelectedValueString)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_selectFirstElement_0(this)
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
        jm_put_4__hSOSU(GenericProfileActionsJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericProfileActionsJPanel__uget_commonStrings(this)), this, jr_str(jls_45aedcaefa0b3197), l_e)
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
Function GenericProfileActionsJPanel__m_selectFirstElement_0%(this%)
    jm_setModel_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getSize_0(jm_getModel_0(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this))) > 0) Then
        jm_setSelectedValue_2__hUZ(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this), jm_getElementAt_1__hI(jm_getModel_0(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this)), 0), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateProfileActionUI_1__hO(this, jm_getElementAt_1__hI(jm_getModel_0(GenericProfileActionsJPanel__uget_genericProfileActionsJList(this)), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_removeAll_0(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_repaint_0(GenericProfileActionsJPanel__uget_blankGenericProfileActionJPanel(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_getGenericProfileActionJPanel_0%(this%)
    Return GenericProfileActionsJPanel__uget_genericProfileActionJPanel(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_setGenericProfileActionJPanel_1__pO%(this%, p_genericProfileActionJPanel%)
    Local l_genericProfileActionJPanel%
    l_genericProfileActionJPanel = p_genericProfileActionJPanel
    GenericProfileActionsJPanel__uset_genericProfileActionJPanel(this, l_genericProfileActionJPanel)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_getGenericProfileActions_0%(this%)
    Return GenericProfileActionsJPanel__uget_genericProfileActions(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_setGenericProfileActions_1__pO%(this%, p_genericProfileActions%)
    Local l_genericProfileActions%
    l_genericProfileActions = p_genericProfileActions
    GenericProfileActionsJPanel__uset_genericProfileActions(this, l_genericProfileActions)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel__m_newActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(GenericProfileActionsJPanel__uget_newProfileActionJDialog(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionsJPanel_1 extends ActionListener
; jfield GenericProfileActionsJPanel_1 jouter
; jouter GenericProfileActionsJPanel_1 GenericProfileActionsJPanel
Function GenericProfileActionsJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionsJPanel_1, jsize_GenericProfileActionsJPanel_1)
    GenericProfileActionsJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionsJPanel_1__u_okNewProfileActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionsJPanel_2 extends ListSelectionListener
; jfield GenericProfileActionsJPanel_2 jouter
; jouter GenericProfileActionsJPanel_2 GenericProfileActionsJPanel
Function GenericProfileActionsJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionsJPanel_2, jsize_GenericProfileActionsJPanel_2)
    GenericProfileActionsJPanel_2__uset_jouter(this, p_jouter)
    ListSelectionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel_2__m_valueChanged_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionsJPanel_2__u_genericProfileActionsJListValueChanged_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionsJPanel_3 extends ActionListener
; jfield GenericProfileActionsJPanel_3 jouter
; jouter GenericProfileActionsJPanel_3 GenericProfileActionsJPanel
Function GenericProfileActionsJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionsJPanel_3, jsize_GenericProfileActionsJPanel_3)
    GenericProfileActionsJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionsJPanel_3__u_newActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionsJPanel_4 extends ActionListener
; jfield GenericProfileActionsJPanel_4 jouter
; jouter GenericProfileActionsJPanel_4 GenericProfileActionsJPanel
Function GenericProfileActionsJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionsJPanel_4, jsize_GenericProfileActionsJPanel_4)
    GenericProfileActionsJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionsJPanel_4__u_deleteActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionsJPanel_5 extends ActionListener
; jfield GenericProfileActionsJPanel_5 jouter
; jouter GenericProfileActionsJPanel_5 GenericProfileActionsJPanel
Function GenericProfileActionsJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionsJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionsJPanel_5, jsize_GenericProfileActionsJPanel_5)
    GenericProfileActionsJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionsJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionsJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionsJPanel_5__u_saveJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_03c2e7e41ffc181a "New"
; jstr jls_29d73bc684d1c021 "okNewProfileActionJButtonActionPerformed"
; jstr jls_45aedcaefa0b3197 "deleteActionJButtonActionPerformed"
; jstr jls_4fa0088b5ff1259d "Setting Configuration Profile Actions JPanel"
; jstr jls_a60852f204ed8028 "Ok"
; jstr jls_c9cc8cce247e49ba "Save"
; jstr jls_d74a851bfbabbcb9 "genericProfileActionsJListValueChanged"
; jstr jls_f211560ebb66fb6f "saveJButtonActionPerformed"
; jstr jls_f2a6c498fb90ee34 "Delete"
; jstr jls_fcf8f6c8b5b6fe74 "New Action Name"

