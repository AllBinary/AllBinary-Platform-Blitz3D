; jpackage org.allbinary.input.automation.module.generic.configuration
; jclass GenericModuleConfigurationJPanel extends JPanel implements GenericModuleConfigurationInterface
; jfield GenericModuleConfigurationJPanel logUtil stringUtil commonStrings genericProfiles selectedGenericProfile blankGenericProfileActionsJPanel buttonGroup2 captureComparisonJCheckBox captureMotionAnalysisJCheckBox deleteProfileJButton genericJTabbedPane genericProfilesJList genericProfilesJPanel genericProfilesJScrollPane jLabel1 jLabel2 jLabel3 jPanel1 newProfileJButton newProfileJDialog newProfileNameJLabel newProfileNameJTextField okNewProfileJButton savedCaptureJRadioButton screenCaptureJRadioButton
Global GenericModuleConfigurationJPanel__sinit% = 0
Function GenericModuleConfigurationJPanel__clinit%()
    If (GenericModuleConfigurationJPanel__sinit <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__initFields%(this%)
    GenericModuleConfigurationJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_stringUtil(this, StringUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGenericProfiles_1__hO(this, GenericProfiles__new_1(GenericProfiles__sget_DEFAULT_FILE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_selectFirstElement_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__new_0%()
    Local this%
    GenericModuleConfigurationJPanel__clinit()
    this = jnew(jcid_GenericModuleConfigurationJPanel, jsize_GenericModuleConfigurationJPanel)
    GenericModuleConfigurationJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_initComponents_0%(this%)
    Local l_newProfileJDialogLayout%, l_jPanel1Layout%, l_genericProfilesJPanelLayout%, l_blankGenericProfileActionsJPanelLayout%
    GenericModuleConfigurationJPanel__uset_newProfileJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_okNewProfileJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_newProfileNameJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_newProfileNameJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_buttonGroup2(this, ButtonGroup__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_genericJTabbedPane(this, JTabbedPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_genericProfilesJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_genericProfilesJScrollPane(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_genericProfilesJList(this, JList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_newProfileJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_deleteProfileJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_screenCaptureJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_savedCaptureJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_captureMotionAnalysisJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_captureComparisonJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__uset_blankGenericProfileActionsJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this), Dimension__new_2(250, 150))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setResizable_1__hZ(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_okNewProfileJButton(this), jr_str(jls_a60852f204ed8028))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_okNewProfileJButton(this), GenericModuleConfigurationJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_newProfileNameJLabel(this), jr_str(jls_7469d5179bb0add5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_newProfileJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this)), l_newProfileJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_newProfileJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_newProfileJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_newProfileJDialogLayout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_newProfileJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileJDialogLayout), 80, 80, 80), GenericModuleConfigurationJPanel__uget_newProfileNameJLabel(this))), jm_addComponent_4__hOUIU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileJDialogLayout), 30, 30, 30), GenericModuleConfigurationJPanel__uget_newProfileNameJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 180, GroupLayout__sget_PREFERRED_SIZE())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileJDialogLayout), 100, 100, 100), GenericModuleConfigurationJPanel__uget_okNewProfileJButton(this)))), 35, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_newProfileJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_newProfileJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_newProfileJDialogLayout), 10, 10, 10), GenericModuleConfigurationJPanel__uget_newProfileNameJLabel(this)), 16, 16, 16), GenericModuleConfigurationJPanel__uget_newProfileNameJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), 20, 20, 20), GenericModuleConfigurationJPanel__uget_okNewProfileJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__u_setLayout_1__hO(this, GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(400, 300))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__u_setPreferredSize_1__hO(this, Dimension__new_2(700, 700))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_genericJTabbedPane(this), jgetf_EMPTY_STRING(GenericModuleConfigurationJPanel__uget_stringUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericModuleConfigurationJPanel__uget_genericJTabbedPane(this), Dimension__new_2(800, 600))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericModuleConfigurationJPanel__uget_genericProfilesJPanel(this), Dimension__new_2(400, 300))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreferredSize_1__hO(GenericModuleConfigurationJPanel__uget_genericProfilesJPanel(this), Dimension__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListSelectionListener_1__hO(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this), GenericModuleConfigurationJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(GenericModuleConfigurationJPanel__uget_genericProfilesJScrollPane(this), GenericModuleConfigurationJPanel__uget_genericProfilesJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_newProfileJButton(this), jr_str(jls_03c2e7e41ffc181a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_newProfileJButton(this), jr_str(jls_f1adf393863d2273))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_newProfileJButton(this), GenericModuleConfigurationJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_deleteProfileJButton(this), jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_deleteProfileJButton(this), jr_str(jls_d88019f7865a25db))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_deleteProfileJButton(this), GenericModuleConfigurationJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreferredSize_1__hO(GenericModuleConfigurationJPanel__uget_jPanel1(this), Dimension__new_2(1000, 100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), jr_str(jls_9f0333e0a8b9e539))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), jr_str(jls_9d4fcd00db122881))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), GenericModuleConfigurationJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_jLabel1(this), jr_str(jls_804a7741c68e65b0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_jLabel2(this), jr_str(jls_a181096236b9bb9a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), jr_str(jls_699dc80da5515d62))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), jr_str(jls_532513cbf8aa1709))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), GenericModuleConfigurationJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), jr_str(jls_ab48238fd402271e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), jr_str(jls_11371625366feee8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), GenericModuleConfigurationJPanel_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), jr_str(jls_f6c0e3a1c3cfabd3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), jr_str(jls_26772091465e9ea3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), GenericModuleConfigurationJPanel_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericModuleConfigurationJPanel__uget_jLabel3(this), jr_str(jls_1815757706e8ff0a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(GenericModuleConfigurationJPanel__uget_jLabel3(this), jr_str(jls_ed8355b2d35757ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(GenericModuleConfigurationJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericModuleConfigurationJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_jPanel1Layout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this)), GenericModuleConfigurationJPanel__uget_jLabel1(this)), GenericModuleConfigurationJPanel__uget_jLabel2(this)), GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this)), GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this)), GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this)), GenericModuleConfigurationJPanel__uget_jLabel3(this))), 22, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_jPanel1Layout), GenericModuleConfigurationJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_jLabel2(this)), 7, 7, 7), GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_jLabel3(this)), 7, 7, 7), GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this)), 106, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_genericProfilesJPanelLayout = GroupLayout__new_1(GenericModuleConfigurationJPanel__uget_genericProfilesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericModuleConfigurationJPanel__uget_genericProfilesJPanel(this), l_genericProfilesJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_genericProfilesJPanelLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_genericProfilesJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_genericProfilesJPanelLayout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_genericProfilesJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_genericProfilesJPanelLayout), GenericModuleConfigurationJPanel__uget_newProfileJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_deleteProfileJButton(this))), jm_addComponent_4__hOUII(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_createSequentialGroup_0(l_genericProfilesJPanelLayout), GenericModuleConfigurationJPanel__uget_genericProfilesJScrollPane(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericModuleConfigurationJPanel__uget_jPanel1(this), GroupLayout__sget_DEFAULT_SIZE(), 119, Short__sget_MAX_VALUE()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_genericProfilesJPanelLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_genericProfilesJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_genericProfilesJPanelLayout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_genericProfilesJPanelLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), GenericModuleConfigurationJPanel__uget_newProfileJButton(this)), GenericModuleConfigurationJPanel__uget_deleteProfileJButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_createParallelGroup_1__hU(l_genericProfilesJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), GenericModuleConfigurationJPanel__uget_jPanel1(this), GroupLayout__sget_DEFAULT_SIZE(), 246, Short__sget_MAX_VALUE()), GenericModuleConfigurationJPanel__uget_genericProfilesJScrollPane(this), GroupLayout__sget_DEFAULT_SIZE(), 246, Short__sget_MAX_VALUE()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addTab_2__hSO(GenericModuleConfigurationJPanel__uget_genericJTabbedPane(this), jr_str(jls_d0f25115288c1532), GenericModuleConfigurationJPanel__uget_genericProfilesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_blankGenericProfileActionsJPanelLayout = GroupLayout__new_1(GenericModuleConfigurationJPanel__uget_blankGenericProfileActionsJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericModuleConfigurationJPanel__uget_blankGenericProfileActionsJPanel(this), l_blankGenericProfileActionsJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_blankGenericProfileActionsJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankGenericProfileActionsJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 395, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_blankGenericProfileActionsJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankGenericProfileActionsJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 275, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addTab_2__hSO(GenericModuleConfigurationJPanel__uget_genericJTabbedPane(this), jr_str(jls_06df33001c1d7187), GenericModuleConfigurationJPanel__uget_blankGenericProfileActionsJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel__u_add_1__hO(this, GenericModuleConfigurationJPanel__uget_genericJTabbedPane(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_savedCaptureJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        If (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this)) <> 0) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_91b442d385b54e14), this, jr_str(jls_59e34a109e331828))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_SAVED_CAPTURE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_SCREEN_CAPTURE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_save_0(jm_getGenericProfiles_0(this))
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_59e34a109e331828), l_e)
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
Function GenericModuleConfigurationJPanel__m_screenCaptureJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        If (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this)) <> 0) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_91b442d385b54e14), this, jr_str(jls_385afdbb6ec2d4b9))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_SCREEN_CAPTURE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_SAVED_CAPTURE())
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_save_0(jm_getGenericProfiles_0(this))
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_385afdbb6ec2d4b9), l_e)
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
Function GenericModuleConfigurationJPanel__m_captureMotionAnalysisJCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        If (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this)) <> 0) Then
            jm_add_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_MOTION())
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_remove_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_MOTION())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_save_0(jm_getGenericProfiles_0(this))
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_1bf3958d3cd244ae), l_e)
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
Function GenericModuleConfigurationJPanel__m_captureComparisonJCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        If (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this)) <> 0) Then
            jm_add_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_COMPARISON())
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_remove_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_COMPARISON())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_save_0(jm_getGenericProfiles_0(this))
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_1bf3958d3cd244ae), l_e)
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
Function GenericModuleConfigurationJPanel__m_updateProfileUI_1__pS%(this%, p_profileNameString%)
    Local l_profileNameString%, l_genericProfileActionsJPanel%, l_layout%
    l_profileNameString = p_profileNameString
    jm_removeAll_0(jm_getBlankGenericProfileActionsJPanel_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_profileNameString <> 0) Then
        l_genericProfileActionsJPanel = GenericProfileActionsJPanel__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelectedGenericProfile_1__hU(this, jm_get_1__hS(jm_getGenericProfiles_0(this), l_profileNameString))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGenericProfileActions_1__hO(jm_getSelectedGenericProfile_0(this), GenericProfileActions__new_2(l_genericProfileActionsJPanel, l_profileNameString))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setGenericProfileActions_1__hU(l_genericProfileActionsJPanel, jm_getGenericProfileActions_0(jm_getSelectedGenericProfile_0(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_selectFirstElement_0(l_genericProfileActionsJPanel)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_layout = jm_getLayout_0(jm_getBlankGenericProfileActionsJPanel_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 395, Short__sget_MAX_VALUE()), l_genericProfileActionsJPanel, GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 256, Short__sget_MAX_VALUE()), l_genericProfileActionsJPanel, GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateProfileOptions_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_b131df976204cca8), this, jr_str(jls_bc56cb3218c4bad2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_adaa558fa0bdd9b7), this, jr_str(jls_bc56cb3218c4bad2))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_selectFirstElement_0%(this%)
    jm_setModel_1__hU(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this), jm_getListModel_0(jm_getDefaultListModelHelper_0(jm_getGenericProfiles_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getSize_0(jm_getModel_0(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this))) > 0) Then
        jm_setSelectedValue_2__hUZ(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this), jm_getElementAt_1__hI(jm_getModel_0(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this)), 0), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_updateProfileUI_1__hO(this, jm_getElementAt_1__hI(jm_getModel_0(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this)), 0))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_updateProfileOptions_0%(this%)
    Local l_genericProfile%, l_vector%, l_size%, l_index%, jfirst_N80495%, l_genericProfileDataWorkerType%
    Local jt_0%
    jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_START(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_b5d8bbc3bef9796b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_genericProfile = jm_getSelectedGenericProfile_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getGenericProfileDataWorkerTypeVector_0(l_genericProfile)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N80495 = 1
    Repeat
        If (Not jfirst_N80495) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N80495 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_genericProfileDataWorkerType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_concat(jr_concat(jm_getName_0(l_genericProfile), jr_str(jls_b9671996bd941408)), jm_toString_0(l_genericProfileDataWorkerType)), this, jr_str(jls_b5d8bbc3bef9796b))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_SCREEN_CAPTURE()) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_ecfc970e3d0b3e75), this, jr_str(jls_b5d8bbc3bef9796b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_SAVED_CAPTURE()) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_676561f03dff58b3), this, jr_str(jls_b5d8bbc3bef9796b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_COMPARISON()) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_9b3c7f7a4d38c926), this, jr_str(jls_b5d8bbc3bef9796b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_captureComparisonJCheckBox(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (l_genericProfileDataWorkerType = GenericProfileDataWorkerType__sget_MOTION()) Then
            jm_putF_3__hSOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jr_str(jls_d78763c4dce47948), this, jr_str(jls_b5d8bbc3bef9796b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_captureMotionAnalysisJCheckBox(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this)) = 0)
    If jt_0 Then
        jt_0 = (jm_isSelected_0(GenericModuleConfigurationJPanel__uget_savedCaptureJRadioButton(this)) = 0)
    EndIf
    If jt_0 Then
        jm_setSelected_1__hZ(GenericModuleConfigurationJPanel__uget_screenCaptureJRadioButton(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_add_1__hU(jm_getSelectedGenericProfile_0(this), GenericProfileDataWorkerType__sget_SCREEN_CAPTURE())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_putF_3__hUOS(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_END(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_b5d8bbc3bef9796b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_getBlankGenericProfileActionsJPanel_0%(this%)
    Return GenericModuleConfigurationJPanel__uget_blankGenericProfileActionsJPanel(this)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_setBlankGenericProfileActionsJPanel_1__pO%(this%, p_blankGenericProfileActionsJPanel%)
    Local l_blankGenericProfileActionsJPanel%
    l_blankGenericProfileActionsJPanel = p_blankGenericProfileActionsJPanel
    GenericModuleConfigurationJPanel__uset_blankGenericProfileActionsJPanel(this, l_blankGenericProfileActionsJPanel)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_getGenericProfiles_0%(this%)
    Return GenericModuleConfigurationJPanel__uget_genericProfiles(this)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_setGenericProfiles_1__pO%(this%, p_genericProfiles%)
    Local l_genericProfiles%
    l_genericProfiles = p_genericProfiles
    GenericModuleConfigurationJPanel__uset_genericProfiles(this, l_genericProfiles)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_getSelectedGenericProfile_0%(this%)
    Return GenericModuleConfigurationJPanel__uget_selectedGenericProfile(this)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_setSelectedGenericProfile_1__pO%(this%, p_selectedGenericProfile%)
    Local l_selectedGenericProfile%
    l_selectedGenericProfile = p_selectedGenericProfile
    GenericModuleConfigurationJPanel__uset_selectedGenericProfile(this, l_selectedGenericProfile)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel__m_genericProfilesJListValueChanged_1__pO%(this%, p_evt%)
    Local l_evt%, l_profileNameString%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_profileNameString = jm_getSelectedValue_0(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateProfileUI_1__hS(this, l_profileNameString)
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_d74e8259301e0144), l_e)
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
Function GenericModuleConfigurationJPanel__m_deleteProfileJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_anyType%, l_index%, jfirst_N82028%, l_nextSelectedValueString%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_anyType = jm_getSelectedValues_0(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N82028 = 1
        Repeat
            If (Not jfirst_N82028) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82028 = 0
            If (Not (l_index < jr_alen(l_anyType))) Then
                Exit
            EndIf
            l_nextSelectedValueString = jr_aget(l_anyType, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_remove_1__hS(jm_getGenericProfiles_0(this), l_nextSelectedValueString)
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_70aa8c3639fabb3b), l_e)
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
Function GenericModuleConfigurationJPanel__m_okNewProfileJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_newProfileName%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_newProfileName = jm_getText_0(GenericModuleConfigurationJPanel__uget_newProfileNameJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hS(jm_getGenericProfiles_0(this), l_newProfileName)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setModel_1__hU(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this), jm_getListModel_0(jm_getDefaultListModelHelper_0(jm_getGenericProfiles_0(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSelectedValue_2__hSZ(GenericModuleConfigurationJPanel__uget_genericProfilesJList(this), l_newProfileName, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateProfileUI_1__hS(this, l_newProfileName)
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
        jm_put_4__hSOSU(GenericModuleConfigurationJPanel__uget_logUtil(this), jgetf_EXCEPTION(GenericModuleConfigurationJPanel__uget_commonStrings(this)), this, jr_str(jls_86e93ce9b14c7571), l_e)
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
Function GenericModuleConfigurationJPanel__m_newProfileJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(GenericModuleConfigurationJPanel__uget_newProfileJDialog(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_1 extends ActionListener
; jfield GenericModuleConfigurationJPanel_1 jouter
; jouter GenericModuleConfigurationJPanel_1 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_1, jsize_GenericModuleConfigurationJPanel_1)
    GenericModuleConfigurationJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_1__u_okNewProfileJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_2 extends ListSelectionListener
; jfield GenericModuleConfigurationJPanel_2 jouter
; jouter GenericModuleConfigurationJPanel_2 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_2, jsize_GenericModuleConfigurationJPanel_2)
    GenericModuleConfigurationJPanel_2__uset_jouter(this, p_jouter)
    ListSelectionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_2__m_valueChanged_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_2__u_genericProfilesJListValueChanged_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_3 extends ActionListener
; jfield GenericModuleConfigurationJPanel_3 jouter
; jouter GenericModuleConfigurationJPanel_3 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_3, jsize_GenericModuleConfigurationJPanel_3)
    GenericModuleConfigurationJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_3__u_newProfileJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_4 extends ActionListener
; jfield GenericModuleConfigurationJPanel_4 jouter
; jouter GenericModuleConfigurationJPanel_4 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_4, jsize_GenericModuleConfigurationJPanel_4)
    GenericModuleConfigurationJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_4__u_deleteProfileJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_5 extends ActionListener
; jfield GenericModuleConfigurationJPanel_5 jouter
; jouter GenericModuleConfigurationJPanel_5 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_5, jsize_GenericModuleConfigurationJPanel_5)
    GenericModuleConfigurationJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_5__u_screenCaptureJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_6 extends ActionListener
; jfield GenericModuleConfigurationJPanel_6 jouter
; jouter GenericModuleConfigurationJPanel_6 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_6, jsize_GenericModuleConfigurationJPanel_6)
    GenericModuleConfigurationJPanel_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_6__u_savedCaptureJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_7 extends ActionListener
; jfield GenericModuleConfigurationJPanel_7 jouter
; jouter GenericModuleConfigurationJPanel_7 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_7__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_7, jsize_GenericModuleConfigurationJPanel_7)
    GenericModuleConfigurationJPanel_7__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_7__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_7__u_captureMotionAnalysisJCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericModuleConfigurationJPanel_8 extends ActionListener
; jfield GenericModuleConfigurationJPanel_8 jouter
; jouter GenericModuleConfigurationJPanel_8 GenericModuleConfigurationJPanel
Function GenericModuleConfigurationJPanel_8__clinit%()
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericModuleConfigurationJPanel_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericModuleConfigurationJPanel_8, jsize_GenericModuleConfigurationJPanel_8)
    GenericModuleConfigurationJPanel_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericModuleConfigurationJPanel_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericModuleConfigurationJPanel_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericModuleConfigurationJPanel_8__u_captureComparisonJCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_03c2e7e41ffc181a "New"
; jstr jls_06df33001c1d7187 "Actions"
; jstr jls_11371625366feee8 "Uses image comparison and contraints to locate moving objects"
; jstr jls_1815757706e8ff0a "Image Processing:"
; jstr jls_1bf3958d3cd244ae "captureComparisonJCheckBoxActionPerformed"
; jstr jls_26772091465e9ea3 "Compares the last two input images for multi image logic"
; jstr jls_385afdbb6ec2d4b9 "screenCaptureJRadioButtonActionPerformed"
; jstr jls_532513cbf8aa1709 "Loads images from files for logical processing.  Usually for debugging your profile actions"
; jstr jls_59e34a109e331828 "savedCaptureJRadioButtonActionPerformed"
; jstr jls_676561f03dff58b3 "Saved Capture Selected"
; jstr jls_699dc80da5515d62 "Saved Images"
; jstr jls_70aa8c3639fabb3b "deleteProfileJButtonActionPerformed"
; jstr jls_7469d5179bb0add5 "New Profile Name"
; jstr jls_804a7741c68e65b0 "Profile Options"
; jstr jls_86e93ce9b14c7571 "okNewProfileJButtonActionPerformed"
; jstr jls_91b442d385b54e14 "Selected"
; jstr jls_9b3c7f7a4d38c926 "Checking Comparison Box"
; jstr jls_9d4fcd00db122881 "Records the screen into memory for logical processing"
; jstr jls_9f0333e0a8b9e539 "Screen Captures"
; jstr jls_a181096236b9bb9a "Process From:"
; jstr jls_a60852f204ed8028 "Ok"
; jstr jls_ab48238fd402271e "Motion Analysis"
; jstr jls_adaa558fa0bdd9b7 "Null Configuration Profile"
; jstr jls_b131df976204cca8 "Setting Configuration Profile JPanel"
; jstr jls_b5d8bbc3bef9796b "updateProfileOptions"
; jstr jls_b9671996bd941408 " has GenericProfileDataWorkerType: "
; jstr jls_bc56cb3218c4bad2 "updateProfileUI"
; jstr jls_d0f25115288c1532 "Profiles"
; jstr jls_d74e8259301e0144 "genericProfilesJListValueChanged"
; jstr jls_d78763c4dce47948 "Checking Motion Box"
; jstr jls_d88019f7865a25db "Deletes the selected profile"
; jstr jls_ecfc970e3d0b3e75 "Screen Capture Selected"
; jstr jls_ed8355b2d35757ee "Turns on/off various extended image processing"
; jstr jls_f1adf393863d2273 "Creates a new profile"
; jstr jls_f2a6c498fb90ee34 "Delete"
; jstr jls_f6c0e3a1c3cfabd3 "Comparison"

