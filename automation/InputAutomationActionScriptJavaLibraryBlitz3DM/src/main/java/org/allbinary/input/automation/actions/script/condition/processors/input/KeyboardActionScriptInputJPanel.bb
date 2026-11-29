; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass KeyboardActionScriptInputJPanel extends JPanel
; jfield KeyboardActionScriptInputJPanel logUtil commonStrings keyActionScriptInputInterface addKeyJLabel delayBetweenJLabel delayJTextField holdTimeJLabel inputAutomationTypeJComboBox inputTypeJLabel jLabel1 jPanel1 keyActionJButton keyActionJDialog keyIntegerJComboBox keyNameJComboBox normalJRadioButton okJButton pressJRadioButton releaseJRadioButton sequenceJRadioButton simultaneousJRadioButton testJLabel textJTextField timeJTextField titleJLabel
Global KeyboardActionScriptInputJPanel__sinit% = 0
Function KeyboardActionScriptInputJPanel__clinit%()
    If (KeyboardActionScriptInputJPanel__sinit <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__initFields%(this%)
    KeyboardActionScriptInputJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__init_1%(this%, p_keyActionScriptInputInterface%)
    Local l_keyActionScriptInputInterface%, l_defaultComboBoxModel%
    l_keyActionScriptInputInterface = p_keyActionScriptInputInterface
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__initFields(this)
    jm_putF_3__hSOS(KeyboardActionScriptInputJPanel__uget_logUtil(this), jgetf_START(KeyboardActionScriptInputJPanel__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(KeyboardActionScriptInputJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_keyActionScriptInputInterface(this, l_keyActionScriptInputInterface)
    l_defaultComboBoxModel = DefaultComboBoxModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addElement_1__hS(l_defaultComboBoxModel, TempInputRobotNames__sget_DX_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addElement_1__hS(l_defaultComboBoxModel, InputRobot__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(KeyboardActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), l_defaultComboBoxModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hU(KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this), KeyNameDefaultComboBoxModelFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hU(KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this), KeyCharDefaultComboBoxModelFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isNormal_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this)) <> 0) Then
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isPress_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this)) <> 0) Then
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (jm_isRelease_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this)) <> 0) Then
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__new_1%(p_keyActionScriptInputInterface%)
    Local this%
    KeyboardActionScriptInputJPanel__clinit()
    this = jnew(jcid_KeyboardActionScriptInputJPanel, jsize_KeyboardActionScriptInputJPanel)
    KeyboardActionScriptInputJPanel__init_1(this, p_keyActionScriptInputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_set_0%(this%)
    Local l_inputTypeComboBoxModel%
    l_inputTypeComboBoxModel = jm_getModel_0(KeyboardActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedItem_1__hS(l_inputTypeComboBoxModel, jm_getName_0(jm_getInputRobotInterface_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_textJTextField(this), jm_getText_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_delayJTextField(this), jr_strOfLong(jm_getDelayBetweenKeys_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_timeJTextField(this), jr_strOfLong(jm_getTime_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_updateInputType_0%(this%)
    Local l_comboBoxModel%, l_selectedItem%
    l_comboBoxModel = jm_getModel_0(KeyboardActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_selectedItem = jm_getSelectedItem_0(l_comboBoxModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_selectedItem) = 0) Then
        jm_setInputRobotInterface_1__hU(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), jm_get_1__hS(InputRobotFactory__s_getInstance_0(), l_selectedItem))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_getSelectedKey_0%(this%)
    Local l_comboBoxModel%, l_selectedItem%
    l_comboBoxModel = jm_getModel_0(KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_selectedItem = jm_getSelectedItem_0(l_comboBoxModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_selectedItem) = 0) Then
        Return jm_get_1__hS(KeySingletonFactory__s_getHashtable_0(), l_selectedItem)
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_updateKeys_0%(this%)
    Local l_text%
    l_text = jm_getText_0(KeyboardActionScriptInputJPanel__uget_textJTextField(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_update_0%(this%)
    jm_updateInputType_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateKeys_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTime_1__hI(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), jm_intValue_0(Integer__s_valueOfString_1(jm_getText_0(KeyboardActionScriptInputJPanel__uget_timeJTextField(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_getKeyActionJDialog_0%(this%)
    Return KeyboardActionScriptInputJPanel__uget_keyActionJDialog(this)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_setKeyActionJDialog_1__pO%(this%, p_keyActionJDialog%)
    Local l_keyActionJDialog%
    l_keyActionJDialog = p_keyActionJDialog
    KeyboardActionScriptInputJPanel__uset_keyActionJDialog(this, l_keyActionJDialog)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_initComponents_0%(this%)
    Local l_keyActionJDialogLayout%, l_layout%
    KeyboardActionScriptInputJPanel__uset_keyActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_addKeyJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_keyNameJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_timeJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_holdTimeJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_inputAutomationTypeJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_inputTypeJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_delayJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_delayBetweenJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_testJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_textJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_pressJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_releaseJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_normalJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_simultaneousJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_sequenceJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_keyIntegerJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_keyActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(KeyboardActionScriptInputJPanel__uget_keyActionJDialog(this), Dimension__new_2(255, 280))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalAlignment_1__hU(KeyboardActionScriptInputJPanel__uget_titleJLabel(this), SwingConstants__sget_CENTER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_titleJLabel(this), jr_str(jls_218ffc769bac657c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_addKeyJLabel(this), jr_str(jls_909bd6d9f1d0706a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this), KeyboardActionScriptInputJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_timeJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_holdTimeJLabel(this), jr_str(jls_dad3deabda13e3ac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_inputTypeJLabel(this), jr_str(jls_ec9d6eb43124d3ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_delayJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_delayBetweenJLabel(this), jr_str(jls_5494f8bf57dc84f4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_testJLabel(this), jr_str(jls_ed2fc2838f7edb76))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_textJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), jr_str(jls_0610123bdd4ffc19))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), KeyboardActionScriptInputJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), jr_str(jls_b8e7b465df7c5979))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), KeyboardActionScriptInputJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), jr_str(jls_960b44c579bc2f68))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), KeyboardActionScriptInputJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), jr_str(jls_b02f37d4ce713189))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), KeyboardActionScriptInputJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this), jr_str(jls_3ff39d3acb327553))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this), KeyboardActionScriptInputJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalTextPosition_1__hU(KeyboardActionScriptInputJPanel__uget_okJButton(this), SwingConstants__sget_CENTER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_okJButton(this), KeyboardActionScriptInputJPanel_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(KeyboardActionScriptInputJPanel__uget_jPanel1(this), KeyboardActionScriptInputJPanel__uget_okJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this), KeyboardActionScriptInputJPanel_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_keyActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(KeyboardActionScriptInputJPanel__uget_keyActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(KeyboardActionScriptInputJPanel__uget_keyActionJDialog(this)), l_keyActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_keyActionJDialogLayout, jm_addComponent_4__hOUII(jm_addComponent_5__hOUUII(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_keyActionJDialogLayout)), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_2__hUU(jm_addGroup_1__hU(jm_addComponent_4__hOUIU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_keyActionJDialogLayout), jm_addComponent_4__hOUUI(jm_addComponent_4__hOUUI(jm_createParallelGroup_2__hUZ(l_keyActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment()), 0), KeyboardActionScriptInputJPanel__uget_addKeyJLabel(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), KeyboardActionScriptInputJPanel__uget_inputTypeJLabel(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addGroup_1__hU(jm_addComponent_5__hOUUII(jm_addComponent_4__hOIII(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_TRAILING(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), 0, 148, Short__sget_MAX_VALUE()), KeyboardActionScriptInputJPanel__uget_textJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 148, Short__sget_MAX_VALUE()), jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOIII(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this), 0, 101, Short__sget_MAX_VALUE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), 41, GroupLayout__sget_PREFERRED_SIZE())))), KeyboardActionScriptInputJPanel__uget_testJLabel(this), GroupLayout__sget_PREFERRED_SIZE(), 60, GroupLayout__sget_PREFERRED_SIZE()), jm_addPreferredGap_3__hUIU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 48, GroupLayout__sget_PREFERRED_SIZE())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addComponent_4__hOUII(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_holdTimeJLabel(this)), 22, 22, 22), KeyboardActionScriptInputJPanel__uget_timeJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 113, Short__sget_MAX_VALUE())), jm_addComponent_4__hOUIU(jm_addPreferredGap_3__hUII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_delayBetweenJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 15, Short__sget_MAX_VALUE()), KeyboardActionScriptInputJPanel__uget_delayJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 68, GroupLayout__sget_PREFERRED_SIZE())), jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this)))))), KeyboardActionScriptInputJPanel__uget_titleJLabel(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 229, Short__sget_MAX_VALUE()), KeyboardActionScriptInputJPanel__uget_jPanel1(this), GroupLayout__sget_DEFAULT_SIZE(), 229, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_keyActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_keyActionJDialogLayout), KeyboardActionScriptInputJPanel__uget_titleJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_inputTypeJLabel(this)), KeyboardActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_addKeyJLabel(this)), KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_testJLabel(this)), KeyboardActionScriptInputJPanel__uget_textJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this)), KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this)), KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_holdTimeJLabel(this)), KeyboardActionScriptInputJPanel__uget_timeJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_delayBetweenJLabel(this)), KeyboardActionScriptInputJPanel__uget_delayJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_keyActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this)), KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), KeyboardActionScriptInputJPanel__uget_jPanel1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(100, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_keyActionJButton(this), jr_str(jls_7dce122004969d56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(KeyboardActionScriptInputJPanel__uget_keyActionJButton(this), KeyboardActionScriptInputJPanel_9__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_jLabel1(this), jr_str(jls_efeb782bc428be5c))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), KeyboardActionScriptInputJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 49, Short__sget_MAX_VALUE()), KeyboardActionScriptInputJPanel__uget_keyActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), KeyboardActionScriptInputJPanel__uget_jLabel1(this)), KeyboardActionScriptInputJPanel__uget_keyActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_prependText_1__pO%(this%, p_integer%)
    Local l_integer%, l_newKey%
    l_integer = p_integer
    If (l_integer <> 0) Then
        l_newKey = jr_concat(jr_concat(jr_str(jls_ef80ea0861353dee), jm_toString_0(l_integer)), jr_str(jls_9eecb7db59d16c80))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_textJTextField(this), jr_concat(l_newKey, jm_getText_0(KeyboardActionScriptInputJPanel__uget_textJTextField(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_keyIntegerJComboBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_getSelectedIndex_0(KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedIndex_1__hU(KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this), jm_getSelectedIndex_0(KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_sequenceJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this)) <> 0) Then
        jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_delayJTextField(this), jgetf_ONE(CommonPhoneStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_simultaneousJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(KeyboardActionScriptInputJPanel__uget_simultaneousJRadioButton(this)) <> 0) Then
        jm_setText_1__hS(KeyboardActionScriptInputJPanel__uget_delayJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_sequenceJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_keyNameJComboBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_integer%
    l_evt = p_evt
    l_integer = jm_getSelectedKey_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_prependText_1__hO(this, l_integer)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedIndex_1__hU(KeyboardActionScriptInputJPanel__uget_keyIntegerJComboBox(this), jm_getSelectedIndex_0(KeyboardActionScriptInputJPanel__uget_keyNameJComboBox(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_update_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(jm_getKeyActionJDialog_0(this), 0)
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
        jm_put_4__hSOSU(KeyboardActionScriptInputJPanel__uget_logUtil(this), jgetf_EXCEPTION(KeyboardActionScriptInputJPanel__uget_commonStrings(this)), this, jr_str(jls_40b88dce310f64cf), l_e)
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
Function KeyboardActionScriptInputJPanel__m_keyActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(jm_getKeyActionJDialog_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_normalJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this)) <> 0) Then
        jm_setNormal_0(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_releaseJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this)) <> 0) Then
        jm_setRelease_1__hZ(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setPress_1__hZ(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel__m_pressJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    If (jm_isSelected_0(KeyboardActionScriptInputJPanel__uget_pressJRadioButton(this)) <> 0) Then
        jm_setPress_1__hZ(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setRelease_1__hZ(KeyboardActionScriptInputJPanel__uget_keyActionScriptInputInterface(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_releaseJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setSelected_1__hZ(KeyboardActionScriptInputJPanel__uget_normalJRadioButton(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_1 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_1 jouter
; jouter KeyboardActionScriptInputJPanel_1 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_1, jsize_KeyboardActionScriptInputJPanel_1)
    KeyboardActionScriptInputJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_1__u_keyNameJComboBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_2 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_2 jouter
; jouter KeyboardActionScriptInputJPanel_2 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_2, jsize_KeyboardActionScriptInputJPanel_2)
    KeyboardActionScriptInputJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_2__u_pressJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_3 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_3 jouter
; jouter KeyboardActionScriptInputJPanel_3 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_3, jsize_KeyboardActionScriptInputJPanel_3)
    KeyboardActionScriptInputJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_3__u_releaseJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_4 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_4 jouter
; jouter KeyboardActionScriptInputJPanel_4 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_4, jsize_KeyboardActionScriptInputJPanel_4)
    KeyboardActionScriptInputJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_4__u_normalJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_5 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_5 jouter
; jouter KeyboardActionScriptInputJPanel_5 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_5, jsize_KeyboardActionScriptInputJPanel_5)
    KeyboardActionScriptInputJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_5__u_simultaneousJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_6 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_6 jouter
; jouter KeyboardActionScriptInputJPanel_6 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_6, jsize_KeyboardActionScriptInputJPanel_6)
    KeyboardActionScriptInputJPanel_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_6__u_sequenceJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_7 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_7 jouter
; jouter KeyboardActionScriptInputJPanel_7 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_7__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_7, jsize_KeyboardActionScriptInputJPanel_7)
    KeyboardActionScriptInputJPanel_7__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_7__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_7__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_8 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_8 jouter
; jouter KeyboardActionScriptInputJPanel_8 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_8__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_8, jsize_KeyboardActionScriptInputJPanel_8)
    KeyboardActionScriptInputJPanel_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_8__u_keyIntegerJComboBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass KeyboardActionScriptInputJPanel_9 extends ActionListener
; jfield KeyboardActionScriptInputJPanel_9 jouter
; jouter KeyboardActionScriptInputJPanel_9 KeyboardActionScriptInputJPanel
Function KeyboardActionScriptInputJPanel_9__clinit%()
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_9__initFields%(this%)
    Return 0
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_9__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_KeyboardActionScriptInputJPanel_9, jsize_KeyboardActionScriptInputJPanel_9)
    KeyboardActionScriptInputJPanel_9__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyboardActionScriptInputJPanel_9__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyboardActionScriptInputJPanel_9__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    KeyboardActionScriptInputJPanel_9__u_keyActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0610123bdd4ffc19 "Press"
; jstr jls_218ffc769bac657c "Keyboard Input Options"
; jstr jls_3ff39d3acb327553 "Sequence"
; jstr jls_40b88dce310f64cf "okButtonActionPerformed"
; jstr jls_5494f8bf57dc84f4 "Delay Between Keys (ms):"
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_909bd6d9f1d0706a "Add Key:"
; jstr jls_960b44c579bc2f68 "Normal"
; jstr jls_9eecb7db59d16c80 ";"
; jstr jls_b02f37d4ce713189 "Simultaneous"
; jstr jls_b8e7b465df7c5979 "Release"
; jstr jls_dad3deabda13e3ac "Hold Time (ms):"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_ec9d6eb43124d3ed "Input Type:"
; jstr jls_ed2fc2838f7edb76 "Text:"
; jstr jls_ef80ea0861353dee "&#"
; jstr jls_efeb782bc428be5c "Key:"

