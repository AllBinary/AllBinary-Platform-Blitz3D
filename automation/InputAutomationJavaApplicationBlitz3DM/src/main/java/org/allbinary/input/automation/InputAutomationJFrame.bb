; jpackage org.allbinary.input.automation
; jclass InputAutomationJFrame extends JFrame implements InputAutomationConfigurationModuleChangeListener InputAutomationRobotChangeListener HelpSetListener
; jfield InputAutomationJFrame logUtil commonStrings inputAutomationModuleConfigurations inputAutomationModuleFactory inputAutomationModuleInterface runnableInterface thread helpSet uri aboutJMenuItem automationModuleConfigurationJPanel gameRobotJTabbedPane helpJMenuItem inputAutomationModuleJList inputAutomationModuleJPanel jScrollPane1 mainJMenuBar modulesJMenuItem noModuleSelectedJDialog noModuleSelectedJLabel optionsJMenu processingJMenu startJMenuItem stopJMenuItem stopOnFocusJCheckBoxMenuItem subscriptionJMenuItem toolsJMenu updatesJMenuItem
Global InputAutomationJFrame__sinit% = 0
Global InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME% = 0
Function InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME%()
    InputAutomationJFrame__clinit()
    Return InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME
    Return 0
End Function
Function InputAutomationJFrame__sset_INPUTAUTOMATION_JFRAME%(v%)
    InputAutomationJFrame__clinit()
    InputAutomationJFrame__sv_INPUTAUTOMATION_JFRAME = v
    Return v
    Return 0
End Function
Function InputAutomationJFrame__clinit%()
    If (InputAutomationJFrame__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__sinit = 1
    JFrame__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__initFields%(this%)
    InputAutomationJFrame__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_inputAutomationModuleConfigurations(this, InputAutomationModuleConfigurations__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_uri(this, URI__new_1(jr_str(jls_e5f85ecdbce2acfa)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__init_0%(this%)
    Local l_url%, l_imageIcon%
    JFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_url = jm_getResource_1__hS(jr_classNameOf(this), jr_str(jls_c2e442cfcf67e7fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_concat(jr_str(jls_3172a1ca58124dc0), jr_strOf(l_url)), this, jgetf_CONSTRUCTOR(InputAutomationJFrame__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_helpSet(this, jm_getHelpSet_1__hO(JavaHelpUtil__s_getInstance_0(), l_url))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_url = jm_getResource_1__hS(jr_classNameOf(this), jr_str(jls_d1c7c992ac67c36e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageIcon = ImageIcon__new_1(l_url)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setIconImage_1__hU(this, jm_getImage_0(l_imageIcon))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__new_0%()
    Local this%
    InputAutomationJFrame__clinit()
    this = jnew(jcid_InputAutomationJFrame, jsize_InputAutomationJFrame)
    InputAutomationJFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame__m_helpSetAdded_1__pO%(this%, p_helpSetEvent%)
    Local l_helpSetEvent%
    l_helpSetEvent = p_helpSetEvent
    jm_add_1__hU(InputAutomationJFrame__uget_helpSet(this), jm_getHelpSet_0(l_helpSetEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_helpSetRemoved_1__pO%(this%, p_helpSetEvent%)
    Local l_helpSetEvent%
    l_helpSetEvent = p_helpSetEvent
    jm_remove_1__hU(InputAutomationJFrame__uget_helpSet(this), jm_getHelpSet_0(l_helpSetEvent))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_init_0%(this%)
    Local l_inputAutomationConfigurationFactory%, l_inputAutomationModuleConfigurationList%
    l_inputAutomationConfigurationFactory = InputAutomationConfigurationFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hU(l_inputAutomationConfigurationFactory, InputAutomationClientInformationFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationModuleConfigurationList = jm_getInputAutomationModuleConfigurationList_0(jgetf_inputAutomationConfiguration(l_inputAutomationConfigurationFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_inputAutomationModuleConfigurationList = 0) Then
    Else
        InputAutomationJFrame__uset_inputAutomationModuleConfigurations(this, InputAutomationModuleConfigurations__new_1(l_inputAutomationModuleConfigurationList))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    InputAutomationJFrame__uset_inputAutomationModuleFactory(this, InputAutomationModuleFactoryFactory__new_2(InputAutomationJFrame__uget_inputAutomationModuleConfigurations(this), this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_execute_0((JListSwingWorker__new_2(InputAutomationJFrame__uget_inputAutomationModuleJList(this), jm_getListModel_0(InputAutomationJFrame__uget_inputAutomationModuleFactory(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabledAt_2__hIZ(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), 1, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedIndex_1__hI(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_initComponents_0%(this%)
    Local l_noModuleSelectedJDialogLayout%, l_inputAutomationModuleJPanelLayout%, l_automationModuleConfigurationJPanelLayout%
    Local l_layout%
    InputAutomationJFrame__uset_noModuleSelectedJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_noModuleSelectedJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_gameRobotJTabbedPane(this, JTabbedPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_inputAutomationModuleJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_jScrollPane1(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_inputAutomationModuleJList(this, JList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_automationModuleConfigurationJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_mainJMenuBar(this, JMenuBar__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_processingJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_startJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_stopJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_optionsJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_stopOnFocusJCheckBoxMenuItem(this, JCheckBoxMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_toolsJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_helpJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_updatesJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_subscriptionJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_modulesJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__uset_aboutJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), Dimension__new_2(200, 100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_noModuleSelectedJLabel(this), jr_str(jls_3000d7e23fe9dbe5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_noModuleSelectedJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(InputAutomationJFrame__uget_noModuleSelectedJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(InputAutomationJFrame__uget_noModuleSelectedJDialog(this)), l_noModuleSelectedJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_noModuleSelectedJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_noModuleSelectedJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hUI(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_noModuleSelectedJDialogLayout)), InputAutomationJFrame__uget_noModuleSelectedJLabel(this)), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_noModuleSelectedJDialogLayout, jm_addComponent_5__hOUUII(jm_createParallelGroup_1__hU(l_noModuleSelectedJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), InputAutomationJFrame__uget_noModuleSelectedJLabel(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 48, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_setDefaultCloseOperation_1__hU(this, WindowConstants__sget_EXIT_ON_CLOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(this, Dimension__new_2(325, 215))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_setResizable_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_addWindowFocusListener_1__hO(this, InputAutomationJFrame_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_addFocusListener_1__hO(this, InputAutomationJFrame_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), Dimension__new_2(320, 200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(InputAutomationJFrame__uget_inputAutomationModuleJList(this), Dimension__new_2(200, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListSelectionListener_1__hO(InputAutomationJFrame__uget_inputAutomationModuleJList(this), InputAutomationJFrame_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(InputAutomationJFrame__uget_jScrollPane1(this), InputAutomationJFrame__uget_inputAutomationModuleJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_inputAutomationModuleJPanelLayout = GroupLayout__new_1(InputAutomationJFrame__uget_inputAutomationModuleJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(InputAutomationJFrame__uget_inputAutomationModuleJPanel(this), l_inputAutomationModuleJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_inputAutomationModuleJPanelLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_inputAutomationModuleJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_inputAutomationModuleJPanelLayout), InputAutomationJFrame__uget_jScrollPane1(this), GroupLayout__sget_PREFERRED_SIZE(), 199, GroupLayout__sget_PREFERRED_SIZE()), 367, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_inputAutomationModuleJPanelLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_inputAutomationModuleJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hUI(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_inputAutomationModuleJPanelLayout), InputAutomationJFrame__uget_jScrollPane1(this), GroupLayout__sget_PREFERRED_SIZE(), 330, GroupLayout__sget_PREFERRED_SIZE()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addTab_2__hSO(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), jr_str(jls_bf17ac149e2e7a53), InputAutomationJFrame__uget_inputAutomationModuleJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_automationModuleConfigurationJPanelLayout = GroupLayout__new_1(InputAutomationJFrame__uget_automationModuleConfigurationJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(InputAutomationJFrame__uget_automationModuleConfigurationJPanel(this), l_automationModuleConfigurationJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_automationModuleConfigurationJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_automationModuleConfigurationJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 566, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_automationModuleConfigurationJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_automationModuleConfigurationJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 334, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addTab_2__hSO(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), jr_str(jls_254f642527b45bc2), InputAutomationJFrame__uget_automationModuleConfigurationJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_processingJMenu(this), jr_str(jls_643562a9ae7099c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setToolTipText_1__hS(InputAutomationJFrame__uget_processingJMenu(this), jr_str(jls_c343a20dbccf4f8f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_startJMenuItem(this), jgetf_START(InputAutomationJFrame__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_startJMenuItem(this), InputAutomationJFrame_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_processingJMenu(this), InputAutomationJFrame__uget_startJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_stopJMenuItem(this), jr_str(jls_11a755d598c0c417))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_stopJMenuItem(this), InputAutomationJFrame_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_processingJMenu(this), InputAutomationJFrame__uget_stopJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_mainJMenuBar(this), InputAutomationJFrame__uget_processingJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_optionsJMenu(this), jr_str(jls_dae8ace18bdcbcc6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_optionsJMenu(this), InputAutomationJFrame_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLabel_1__hS(InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this), jr_str(jls_43d5acfd9b8f6c3e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this), InputAutomationJFrame_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_optionsJMenu(this), InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_mainJMenuBar(this), InputAutomationJFrame__uget_optionsJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_toolsJMenu(this), jr_str(jls_6a26f548831e6a8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_helpJMenuItem(this), jr_str(jls_6a26f548831e6a8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_helpJMenuItem(this), InputAutomationJFrame_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_toolsJMenu(this), InputAutomationJFrame__uget_helpJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_updatesJMenuItem(this), jr_str(jls_9ac41b6a577daadd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_updatesJMenuItem(this), InputAutomationJFrame_9__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_toolsJMenu(this), InputAutomationJFrame__uget_updatesJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_subscriptionJMenuItem(this), jr_str(jls_787ad0b7a17de4ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_subscriptionJMenuItem(this), InputAutomationJFrame_10__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_toolsJMenu(this), InputAutomationJFrame__uget_subscriptionJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_modulesJMenuItem(this), jr_str(jls_5f265dfcb9ab68a1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_modulesJMenuItem(this), InputAutomationJFrame_11__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_toolsJMenu(this), InputAutomationJFrame__uget_modulesJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationJFrame__uget_aboutJMenuItem(this), jr_str(jls_8f7f4c1ce7a4f933))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(InputAutomationJFrame__uget_aboutJMenuItem(this), InputAutomationJFrame_12__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_toolsJMenu(this), InputAutomationJFrame__uget_aboutJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(InputAutomationJFrame__uget_mainJMenuBar(this), InputAutomationJFrame__uget_toolsJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_setJMenuBar_1__hO(this, InputAutomationJFrame__uget_mainJMenuBar(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(InputAutomationJFrame__u_getContentPane_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(InputAutomationJFrame__u_getContentPane_0(this), l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_5__hOUUII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), InputAutomationJFrame__uget_gameRobotJTabbedPane(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 571, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_5__hOUUII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), InputAutomationJFrame__uget_gameRobotJTabbedPane(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 359, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_subscriptionJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_browse_1__hO(Desktop__s_getDesktop_0(), InputAutomationJFrame__uget_uri(this))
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_857199fe3317983e), l_e)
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
Function InputAutomationJFrame__m_updatesJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_browse_1__hO(Desktop__s_getDesktop_0(), InputAutomationJFrame__uget_uri(this))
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_a43afebc25a7de63), l_e)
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
Function InputAutomationJFrame__m_aboutJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_textJDialog%
    l_evt = p_evt
    l_textJDialog = BasicTextJDialog__new_1(jr_str(jls_a06f106f5de178e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVisible_1__hZ(l_textJDialog, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLocationRelativeTo_1__hO(l_textJDialog, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_modulesJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_start_0(DesktopBundle__new_0())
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_264083ad05b23a38), l_e)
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
Function InputAutomationJFrame__m_helpJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_show_1__hO(JavaHelpUtil__s_getInstance_0(), InputAutomationJFrame__uget_helpSet(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_stopOnFocusJCheckBoxMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_optionsJMenuActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_formWindowLostFocus_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_f80a4ad87fee7c9f), this, jr_str(jls_435b9a0b0f99fd52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_formWindowGainedFocus_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(InputAutomationJFrame__uget_stopOnFocusJCheckBoxMenuItem(this)) <> 0) Then
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_7b7ecb39b9e110c2), this, jr_str(jls_fe2b6c03c3fdba5c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (InputAutomationJFrame__uget_runnableInterface(this) <> 0) Then
            jm_setRunning_1__hZ(InputAutomationJFrame__uget_runnableInterface(this), 0)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_formFocusLost_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_formFocusGained_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_inputAutomationModuleJListValueChanged_1__pO%(this%, p_evt%)
    Local l_evt%, l_gameAutomationRobotModuleNameString%, l_layout%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_gameAutomationRobotModuleNameString = jm_getSelectedValue_0(InputAutomationJFrame__uget_inputAutomationModuleJList(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_gameAutomationRobotModuleNameString <> 0) Then
            InputAutomationJFrame__uset_inputAutomationModuleInterface(this, jm_getInstance_1__hS(InputAutomationJFrame__uget_inputAutomationModuleFactory(this), l_gameAutomationRobotModuleNameString))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeAll_0(jm_getAutomationModuleConfigurationJPanel_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_layout = jm_getLayout_0(jm_getAutomationModuleConfigurationJPanel_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hUUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 395, Short__sget_MAX_VALUE()), jm_getConfigurationJPanel_0(InputAutomationJFrame__uget_inputAutomationModuleInterface(this)), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_4__hUUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 256, Short__sget_MAX_VALUE()), jm_getConfigurationJPanel_0(InputAutomationJFrame__uget_inputAutomationModuleInterface(this)), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setEnabledAt_2__hIZ(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), 1, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_f993a056b7ae4b17), l_gameAutomationRobotModuleNameString), jr_str(jls_40c2c5330696a1c9)), this, jr_str(jls_c76dd34366726e6c))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_97c8965de6fd6d2b), this, jr_str(jls_c76dd34366726e6c))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setEnabledAt_2__hIZ(InputAutomationJFrame__uget_gameRobotJTabbedPane(this), 1, 0)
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_c76dd34366726e6c), l_e)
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
Function InputAutomationJFrame__m_stopJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (InputAutomationJFrame__uget_runnableInterface(this) <> 0) Then
        jm_setRunning_1__hZ(InputAutomationJFrame__uget_runnableInterface(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setVisible_1__hZ(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setLocationRelativeTo_1__hO(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_startJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_6d32d59fa8d25a7b))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (InputAutomationJFrame__uget_inputAutomationModuleInterface(this) <> 0) Then
            InputAutomationJFrame__uset_runnableInterface(this, jm_getInstance_0(InputAutomationJFrame__uget_inputAutomationModuleInterface(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (InputAutomationJFrame__uget_runnableInterface(this) <> 0) Then
                InputAutomationJFrame__uset_thread(this, Thread__new_1(InputAutomationJFrame__uget_runnableInterface(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setPriority_1__hI(InputAutomationJFrame__uget_thread(this), (Thread__sget_MIN_PRIORITY() + 1))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_start_0(InputAutomationJFrame__uget_thread(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_2f8f06dc29871f45), this, jr_str(jls_6d32d59fa8d25a7b))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setVisible_1__hZ(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setLocationRelativeTo_1__hO(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), this)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Else
            jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jr_str(jls_9ec728e9ede3b131), this, jr_str(jls_6d32d59fa8d25a7b))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setVisible_1__hZ(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setLocationRelativeTo_1__hO(InputAutomationJFrame__uget_noModuleSelectedJDialog(this), this)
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_6d32d59fa8d25a7b), l_e)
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
Function InputAutomationJFrame__s_getInstance_0%()
    InputAutomationJFrame__clinit()
    Return InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__s_destroy_0%()
    InputAutomationJFrame__clinit()
    jm_setVisible_1__hZ(InputAutomationJFrame__sget_INPUTAUTOMATION_JFRAME(), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__s_create_1__pO%(p_inputAutomationBundleActivatorListenerInterface%)
    Local l_inputAutomationBundleActivatorListenerInterface%, l_appUrlGlobals%
    InputAutomationJFrame__clinit()
    l_inputAutomationBundleActivatorListenerInterface = p_inputAutomationBundleActivatorListenerInterface
    LogConfigTypeFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_appUrlGlobals = AppUrlGlobals__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setWebappPath_1__hS(l_appUrlGlobals, jr_str(jls_66cccda671e40b35))
    If (jexc <> 0) Then
        Return 0
    EndIf
    URLGLOBALS__s_init_1__hO(l_appUrlGlobals)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WebappClassLoaderInfo__s_setLoader_1__hU(jm_getClassLoader_0(jr_classNameOf(l_appUrlGlobals)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EventQueue__s_invokeLater_1__hO(InputAutomationJFrame_13__new_2(0, l_inputAutomationBundleActivatorListenerInterface))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__s_main_1__pA%(p_args%)
    Local l_args%
    InputAutomationJFrame__clinit()
    l_args = p_args
    InputAutomationJFrame__s_create_1__hN(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_getAutomationModuleConfigurationJPanel_0%(this%)
    Return InputAutomationJFrame__uget_automationModuleConfigurationJPanel(this)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_setAutomationModuleConfigurationJPanel_1__pO%(this%, p_automationModuleConfigurationJPanel%)
    Local l_automationModuleConfigurationJPanel%
    l_automationModuleConfigurationJPanel = p_automationModuleConfigurationJPanel
    InputAutomationJFrame__uset_automationModuleConfigurationJPanel(this, l_automationModuleConfigurationJPanel)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame__m_onAdd_1__pO%(this%, p_inputAutomationRobotChangeEvent%)
    Local l_inputAutomationRobotChangeEvent%, jt_0%, l_e%
    l_inputAutomationRobotChangeEvent = p_inputAutomationRobotChangeEvent
    Repeat
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jgetf_START(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_beec5ecf45bbd826))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(InputRobotFactory__s_getInstance_0(), jm_getInputRobotInterface_0(jm_getInputAutomationRobotInterfaceWrapper_0(l_inputAutomationRobotChangeEvent)))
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_beec5ecf45bbd826), l_e)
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
Function InputAutomationJFrame__m_onRemove_1__pO%(this%, p_inputAutomationRobotChangeEvent%)
    Local l_inputAutomationRobotChangeEvent%, jt_0%, l_e%
    l_inputAutomationRobotChangeEvent = p_inputAutomationRobotChangeEvent
    Repeat
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jgetf_START(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_db8b0ce338ed2858))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(InputRobotFactory__s_getInstance_0(), jm_getInputRobotInterface_0(jm_getInputAutomationRobotInterfaceWrapper_0(l_inputAutomationRobotChangeEvent)))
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_db8b0ce338ed2858), l_e)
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
Function InputAutomationJFrame__m_onAdd_1__pO%(this%, p_inputAutomationConfigurationChangeEvent%)
    Local l_inputAutomationConfigurationChangeEvent%, jt_0%, l_e%
    l_inputAutomationConfigurationChangeEvent = p_inputAutomationConfigurationChangeEvent
    Repeat
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jgetf_START(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_beec5ecf45bbd826))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hU(InputAutomationJFrame__uget_inputAutomationModuleConfigurations(this), jm_getInputAutomationModuleConfiguration_0(l_inputAutomationConfigurationChangeEvent))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_0(this)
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_beec5ecf45bbd826), l_e)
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
Function InputAutomationJFrame__m_onRemove_1__pO%(this%, p_inputAutomationConfigurationChangeEvent%)
    Local l_inputAutomationConfigurationChangeEvent%, l_inputAutomationConfiguration%, l_inputAutomationModuleConfigurationList%
    Local l_logUtil%, l_commonStrings%, l_inputAutomationModuleConfigurations%, jt_0%, l_e%
    l_inputAutomationConfigurationChangeEvent = p_inputAutomationConfigurationChangeEvent
    Repeat
        jm_putF_3__hSOS(InputAutomationJFrame__uget_logUtil(this), jgetf_START(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_db8b0ce338ed2858))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationConfiguration = jgetf_inputAutomationConfiguration(InputAutomationConfigurationFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputAutomationModuleConfigurationList = jm_getInputAutomationModuleConfigurationList_0(l_inputAutomationConfiguration)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_inputAutomationModuleConfigurationList = 0) Then
            l_logUtil = LogUtil__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(l_logUtil, jr_concat(jr_str(jls_5780211bbf7ddc26), jr_strOf(l_inputAutomationModuleConfigurationList)), this, jgetf_INIT(l_commonStrings))
            If (jexc <> 0) Then
                Exit
            EndIf
            jthrow(Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_inputAutomationModuleConfigurations = InputAutomationModuleConfigurations__new_1(jm_getInputAutomationModuleConfigurationList_0(l_inputAutomationConfiguration))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_remove_1__hU(l_inputAutomationModuleConfigurations, jm_getInputAutomationModuleConfiguration_0(l_inputAutomationConfigurationChangeEvent))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_0(this)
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
        jm_put_4__hSOSU(InputAutomationJFrame__uget_logUtil(this), jgetf_EXCEPTION(InputAutomationJFrame__uget_commonStrings(this)), this, jr_str(jls_db8b0ce338ed2858), l_e)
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
; jclass InputAutomationJFrame_1 extends WindowFocusListener
; jfield InputAutomationJFrame_1 jouter
; jouter InputAutomationJFrame_1 InputAutomationJFrame
Function InputAutomationJFrame_1__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_1, jsize_InputAutomationJFrame_1)
    InputAutomationJFrame_1__uset_jouter(this, p_jouter)
    WindowFocusListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_1__m_windowGainedFocus_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_1__u_formWindowGainedFocus_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_1__m_windowLostFocus_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_1__u_formWindowLostFocus_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_2 extends FocusAdapter
; jfield InputAutomationJFrame_2 jouter
; jouter InputAutomationJFrame_2 InputAutomationJFrame
Function InputAutomationJFrame_2__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_2, jsize_InputAutomationJFrame_2)
    InputAutomationJFrame_2__uset_jouter(this, p_jouter)
    FocusAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_2__m_focusGained_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_2__u_formFocusGained_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_2__m_focusLost_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_2__u_formFocusLost_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_3 extends ListSelectionListener
; jfield InputAutomationJFrame_3 jouter
; jouter InputAutomationJFrame_3 InputAutomationJFrame
Function InputAutomationJFrame_3__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_3, jsize_InputAutomationJFrame_3)
    InputAutomationJFrame_3__uset_jouter(this, p_jouter)
    ListSelectionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_3__m_valueChanged_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_3__u_inputAutomationModuleJListValueChanged_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_4 extends ActionListener
; jfield InputAutomationJFrame_4 jouter
; jouter InputAutomationJFrame_4 InputAutomationJFrame
Function InputAutomationJFrame_4__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_4, jsize_InputAutomationJFrame_4)
    InputAutomationJFrame_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_4__u_startJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_5 extends ActionListener
; jfield InputAutomationJFrame_5 jouter
; jouter InputAutomationJFrame_5 InputAutomationJFrame
Function InputAutomationJFrame_5__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_5, jsize_InputAutomationJFrame_5)
    InputAutomationJFrame_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_5__u_stopJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_6 extends ActionListener
; jfield InputAutomationJFrame_6 jouter
; jouter InputAutomationJFrame_6 InputAutomationJFrame
Function InputAutomationJFrame_6__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_6, jsize_InputAutomationJFrame_6)
    InputAutomationJFrame_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_6__u_optionsJMenuActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_7 extends ActionListener
; jfield InputAutomationJFrame_7 jouter
; jouter InputAutomationJFrame_7 InputAutomationJFrame
Function InputAutomationJFrame_7__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_7, jsize_InputAutomationJFrame_7)
    InputAutomationJFrame_7__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_7__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_7__u_stopOnFocusJCheckBoxMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_8 extends ActionListener
; jfield InputAutomationJFrame_8 jouter
; jouter InputAutomationJFrame_8 InputAutomationJFrame
Function InputAutomationJFrame_8__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_8, jsize_InputAutomationJFrame_8)
    InputAutomationJFrame_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_8__u_helpJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_9 extends ActionListener
; jfield InputAutomationJFrame_9 jouter
; jouter InputAutomationJFrame_9 InputAutomationJFrame
Function InputAutomationJFrame_9__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_9__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_9__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_9, jsize_InputAutomationJFrame_9)
    InputAutomationJFrame_9__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_9__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_9__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_9__u_updatesJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_10 extends ActionListener
; jfield InputAutomationJFrame_10 jouter
; jouter InputAutomationJFrame_10 InputAutomationJFrame
Function InputAutomationJFrame_10__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_10__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_10__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_10, jsize_InputAutomationJFrame_10)
    InputAutomationJFrame_10__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_10__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_10__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_10__u_subscriptionJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_11 extends ActionListener
; jfield InputAutomationJFrame_11 jouter
; jouter InputAutomationJFrame_11 InputAutomationJFrame
Function InputAutomationJFrame_11__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_11__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_11__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_11, jsize_InputAutomationJFrame_11)
    InputAutomationJFrame_11__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_11__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_11__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_11__u_modulesJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_12 extends ActionListener
; jfield InputAutomationJFrame_12 jouter
; jouter InputAutomationJFrame_12 InputAutomationJFrame
Function InputAutomationJFrame_12__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_12__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_12__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_12, jsize_InputAutomationJFrame_12)
    InputAutomationJFrame_12__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_12__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_12__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    InputAutomationJFrame_12__u_aboutJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass InputAutomationJFrame_13 extends ARunnable
; jfield InputAutomationJFrame_13 jouter c_inputAutomationBundleActivatorListenerInterface
; jouter InputAutomationJFrame_13 InputAutomationJFrame
Function InputAutomationJFrame_13__clinit%()
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_13__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationJFrame_13__new_2%(p_jouter%, p_c_inputAutomationBundleActivatorListenerInterface%)
    Local this%
    this = jnew(jcid_InputAutomationJFrame_13, jsize_InputAutomationJFrame_13)
    InputAutomationJFrame_13__uset_jouter(this, p_jouter)
    InputAutomationJFrame_13__uset_c_inputAutomationBundleActivatorListenerInterface(this, p_c_inputAutomationBundleActivatorListenerInterface)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationJFrame_13__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationJFrame_13__m_run_0%(this%)
    Local l_logUtil%, l_commonStrings%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jm_putF_3__hSOS(l_logUtil, jr_str(jls_5bda814c4aedb126), this, jgetf_RUN(l_commonStrings))
        If (jexc <> 0) Then
            Exit
        EndIf
        InputAutomationJFrame_13__uset_INPUTAUTOMATION_JFRAME(this, InputAutomationJFrame__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addListener_1__hU(InputRobotFactory__s_getInstance_0(), InputAutomationJFrame__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface(this) <> 0) Then
            jm_registerAsService_0(InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_useServices_0(InputAutomationJFrame_13__uget_c_inputAutomationBundleActivatorListenerInterface(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_setVisible_1__hZ(InputAutomationJFrame_13__uget_INPUTAUTOMATION_JFRAME(this), 1)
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), this, jgetf_RUN(l_commonStrings), l_e)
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
; jstr jls_11a755d598c0c417 "Stop"
; jstr jls_254f642527b45bc2 "Configuration"
; jstr jls_264083ad05b23a38 "modulesJMenuItemActionPerformed"
; jstr jls_2f8f06dc29871f45 "Runnnable was null"
; jstr jls_3000d7e23fe9dbe5 "Please Select A Module"
; jstr jls_3172a1ca58124dc0 "URL: "
; jstr jls_40c2c5330696a1c9 " and Configuration JPanel"
; jstr jls_435b9a0b0f99fd52 "focusLost"
; jstr jls_43d5acfd9b8f6c3e "Stop Module On Focus"
; jstr jls_5780211bbf7ddc26 "inputAutomationModuleConfigurationList: "
; jstr jls_5bda814c4aedb126 "Running"
; jstr jls_5f265dfcb9ab68a1 "Module Manager"
; jstr jls_643562a9ae7099c8 "Processing"
; jstr jls_66cccda671e40b35 "G:/mnt/bc/mydev/work_automation/automation/run/"
; jstr jls_6a26f548831e6a8c "Help"
; jstr jls_6d32d59fa8d25a7b "startJMenuItemActionPerformed"
; jstr jls_787ad0b7a17de4ad "Subscription"
; jstr jls_7b7ecb39b9e110c2 "Stopping"
; jstr jls_857199fe3317983e "subscriptionJMenuItemActionPerformed"
; jstr jls_8f7f4c1ce7a4f933 "About"
; jstr jls_97c8965de6fd6d2b "Module name was null"
; jstr jls_9ac41b6a577daadd "Updates"
; jstr jls_9ec728e9ede3b131 "InputAutomationModuleInterface was null"
; jstr jls_a06f106f5de178e6 "Copyright (c) 2002-2007 AllBinary"
; jstr jls_a43afebc25a7de63 "updatesJMenuItemActionPerformed"
; jstr jls_beec5ecf45bbd826 "onAdd"
; jstr jls_bf17ac149e2e7a53 "Modules"
; jstr jls_c2e442cfcf67e7fc "/help/Help.hs"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_c343a20dbccf4f8f "Set module processing state"
; jstr jls_c76dd34366726e6c "gameAutomationRobotModuleJListValueChanged"
; jstr jls_d1c7c992ac67c36e "/resources/allbinaryicon8bit.jpg"
; jstr jls_dae8ace18bdcbcc6 "Options"
; jstr jls_db8b0ce338ed2858 "onRemove"
; jstr jls_e5f85ecdbce2acfa "http://geocities.com/allbinary/"
; jstr jls_f80a4ad87fee7c9f "Nothing"
; jstr jls_f993a056b7ae4b17 "Setting Module: "
; jstr jls_fe2b6c03c3fdba5c "focusGained"

