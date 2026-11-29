; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass MouseActionScriptInputJPanel extends JPanel
; jfield MouseActionScriptInputJPanel logUtil commonStrings mouseActionScriptInputInterface button1JCheckBox button2JCheckBox inputAutomationTypeJComboBox inputTypeJLabel jLabel1 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 mouseActionJButton mouseActionJDialog mouseDelayJTextField mouseXJTextField mouseYJTextField okJButton titleJLabel
Global MouseActionScriptInputJPanel__sinit% = 0
Function MouseActionScriptInputJPanel__clinit%()
    If (MouseActionScriptInputJPanel__sinit <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__initFields%(this%)
    MouseActionScriptInputJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__init_1%(this%, p_mouseActionScriptInputInterface%)
    Local l_mouseActionScriptInputInterface%, l_defaultComboBoxModel%
    l_mouseActionScriptInputInterface = p_mouseActionScriptInputInterface
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__initFields(this)
    jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), jr_strOf(l_mouseActionScriptInputInterface)), this, jgetf_CONSTRUCTOR(MouseActionScriptInputJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_mouseActionScriptInputInterface(this, l_mouseActionScriptInputInterface)
    l_defaultComboBoxModel = DefaultComboBoxModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addElement_1__hS(l_defaultComboBoxModel, TempInputRobotNames__sget_LOW_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addElement_1__hS(l_defaultComboBoxModel, TempInputRobotNames__sget_SYS_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addElement_1__hS(l_defaultComboBoxModel, InputRobot__sget_NAME())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), l_defaultComboBoxModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__new_1%(p_mouseActionScriptInputInterface%)
    Local this%
    MouseActionScriptInputJPanel__clinit()
    this = jnew(jcid_MouseActionScriptInputJPanel, jsize_MouseActionScriptInputJPanel)
    MouseActionScriptInputJPanel__init_1(this, p_mouseActionScriptInputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_set_0%(this%)
    Local l_inputTypeComboBoxModel%
    l_inputTypeComboBoxModel = jm_getModel_0(MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedItem_1__hS(l_inputTypeComboBoxModel, jm_getName_0(jm_getInputRobotInterface_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON1_MASK()))) <> 0) Then
        jm_setSelected_1__hZ(MouseActionScriptInputJPanel__uget_button1JCheckBox(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSelected_1__hZ(MouseActionScriptInputJPanel__uget_button1JCheckBox(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON2_MASK()))) <> 0) Then
        jm_setSelected_1__hZ(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSelected_1__hZ(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseDelayJTextField(this), jr_strOfLong(jm_getTime_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseXJTextField(this), jr_strOfLong(jgetf_x(jm_getPoint_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseYJTextField(this), jr_strOfLong(jgetf_y(jm_getPoint_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_updateInputType_0%(this%)
    Local l_comboBoxModel%, l_selectedItem%
    l_comboBoxModel = jm_getModel_0(MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_selectedItem = jm_getSelectedItem_0(l_comboBoxModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_selectedItem) = 0) Then
        jm_setInputRobotInterface_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), jm_get_1__hS(InputRobotFactory__s_getInstance_0(), l_selectedItem))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_update_0%(this%)
    Local l_mouseXString%, jt_0%, l_mouseYString%, jt_1%
    jm_updateInputType_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTime_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), Integer__s_valueOfString_1(jm_getText_0(MouseActionScriptInputJPanel__uget_mouseDelayJTextField(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jr_str(jls_a6afb193c930494d), jr_strOfLong(jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))), this, jr_str(jls_3ac340832f29c115))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSelected_0(MouseActionScriptInputJPanel__uget_button1JCheckBox(this)) <> 0) Then
        If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON1_MASK()))) = 0) Then
            jm_setButtonClicks_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), ((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) Or InputEvent__sget_BUTTON1_MASK())))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jr_str(jls_af19f92c245843c6), jr_strOfLong(jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))), this, jr_str(jls_3ac340832f29c115))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON1_MASK()))) <> 0) Then
            jm_setButtonClicks_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), ((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) Xor InputEvent__sget_BUTTON1_MASK())))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jr_str(jls_e7af56597daef9f8), jr_strOfLong(jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))), this, jr_str(jls_3ac340832f29c115))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jm_isSelected_0(MouseActionScriptInputJPanel__uget_button2JCheckBox(this)) <> 0) Then
        If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON2_MASK()))) = 0) Then
            jm_setButtonClicks_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), ((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) Or InputEvent__sget_BUTTON2_MASK())))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jr_str(jls_5b622327faec88c9), jr_strOfLong(jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))), this, jr_str(jls_3ac340832f29c115))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        If ((((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) And InputEvent__sget_BUTTON2_MASK()))) <> 0) Then
            jm_setButtonClicks_1__hU(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this), ((jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)) Xor InputEvent__sget_BUTTON2_MASK())))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(MouseActionScriptInputJPanel__uget_logUtil(this), jr_concat(jr_str(jls_1e3ecdb2fdd7d79c), jr_strOfLong(jm_getButtonClicks_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)))), this, jr_str(jls_3ac340832f29c115))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_mouseXString = jm_getText_0(MouseActionScriptInputJPanel__uget_mouseXJTextField(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_mouseXString) = 0)
    If jt_0 Then
        jt_0 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), l_mouseXString) <> 0)
    EndIf
    If jt_0 Then
        jsetf_x(jm_getPoint_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)), Integer__s_parseInt_1__hS(l_mouseXString))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_mouseYString = jm_getText_0(MouseActionScriptInputJPanel__uget_mouseYJTextField(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_mouseYString) = 0)
    If jt_1 Then
        jt_1 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), l_mouseYString) <> 0)
    EndIf
    If jt_1 Then
        jsetf_y(jm_getPoint_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this)), Integer__s_parseInt_1__hS(l_mouseYString))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_log_0(MouseActionScriptInputJPanel__uget_mouseActionScriptInputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_getMouseActionJDialog_0%(this%)
    Return MouseActionScriptInputJPanel__uget_mouseActionJDialog(this)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_setMouseActionJDialog_1__pO%(this%, p_mouseActionJDialog%)
    Local l_mouseActionJDialog%
    l_mouseActionJDialog = p_mouseActionJDialog
    MouseActionScriptInputJPanel__uset_mouseActionJDialog(this, l_mouseActionJDialog)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_initComponents_0%(this%)
    Local l_mouseActionJDialogLayout%, l_layout%
    MouseActionScriptInputJPanel__uset_mouseActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_button1JCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_button2JCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel4(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_mouseXJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel5(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_mouseYJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_inputTypeJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_inputAutomationTypeJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel6(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_mouseDelayJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_mouseActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(MouseActionScriptInputJPanel__uget_mouseActionJDialog(this), Dimension__new_2(275, 185))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_titleJLabel(this), jr_str(jls_d3e6d6686465c602))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MouseActionScriptInputJPanel__uget_okJButton(this), MouseActionScriptInputJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel2(this), jr_str(jls_f99c63d9b51eee3b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel3(this), jr_str(jls_20f44f941353f1c3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_button1JCheckBox(this), jgetf_ONE(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(MouseActionScriptInputJPanel__uget_button1JCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(MouseActionScriptInputJPanel__uget_button1JCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), jgetf_TWO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MouseActionScriptInputJPanel__uget_button2JCheckBox(this), MouseActionScriptInputJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel4(this), jr_str(jls_89c090488479a41c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseXJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel5(this), jr_str(jls_fa15f1594c46d2d0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseYJTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_inputTypeJLabel(this), jr_str(jls_ec9d6eb43124d3ed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel6(this), jr_str(jls_b711ffd2b853f22a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseDelayJTextField(this), jr_str(jls_f899139df5e10593))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mouseActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(MouseActionScriptInputJPanel__uget_mouseActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(MouseActionScriptInputJPanel__uget_mouseActionJDialog(this)), l_mouseActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_mouseActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_mouseActionJDialogLayout)), jm_addGroup_2__hUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_inputTypeJLabel(this)), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), jm_addGroup_1__hU(jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), MouseActionScriptInputJPanel__uget_jLabel2(this)), 25, 25, 25)), jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_jLabel3(this)), MouseActionScriptInputJPanel__uget_jLabel6(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())))), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_2__hUU(jm_addGroup_1__hU(jm_addComponent_5__hOUUII(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_mouseDelayJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 154, Short__sget_MAX_VALUE()), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), MouseActionScriptInputJPanel__uget_titleJLabel(this)), 45, 45, 45)), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addComponent_4__hOIII(jm_addPreferredGap_1__hU(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), 0, 154, Short__sget_MAX_VALUE())), jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), MouseActionScriptInputJPanel__uget_button1JCheckBox(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), MouseActionScriptInputJPanel__uget_button2JCheckBox(this))), jm_addComponent_4__hOUII(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_TRAILING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), MouseActionScriptInputJPanel__uget_okJButton(this))), jm_addComponent_4__hOUIU(jm_addPreferredGap_3__hUII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), MouseActionScriptInputJPanel__uget_jLabel4(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 5, Short__sget_MAX_VALUE()), MouseActionScriptInputJPanel__uget_mouseXJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 59, GroupLayout__sget_PREFERRED_SIZE()))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), MouseActionScriptInputJPanel__uget_jLabel5(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), MouseActionScriptInputJPanel__uget_mouseYJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 62, Short__sget_MAX_VALUE()))))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_mouseActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addComponent_1__hO(jm_addPreferredGap_3__hUUI(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_mouseActionJDialogLayout), MouseActionScriptInputJPanel__uget_titleJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_inputTypeJLabel(this)), MouseActionScriptInputJPanel__uget_inputAutomationTypeJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addGroup_1__hU(jm_addComponent_4__hOUIU(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_jLabel2(this), GroupLayout__sget_PREFERRED_SIZE(), 15, GroupLayout__sget_PREFERRED_SIZE()), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_button1JCheckBox(this)), MouseActionScriptInputJPanel__uget_button2JCheckBox(this)))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_jLabel6(this)), MouseActionScriptInputJPanel__uget_mouseDelayJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_mouseActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_jLabel3(this)), MouseActionScriptInputJPanel__uget_jLabel4(this)), MouseActionScriptInputJPanel__uget_jLabel5(this)), MouseActionScriptInputJPanel__uget_mouseYJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), MouseActionScriptInputJPanel__uget_mouseXJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), MouseActionScriptInputJPanel__uget_okJButton(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(100, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_mouseActionJButton(this), jr_str(jls_7dce122004969d56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MouseActionScriptInputJPanel__uget_mouseActionJButton(this), MouseActionScriptInputJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MouseActionScriptInputJPanel__uget_jLabel1(this), jr_str(jls_c5f80deaa2261548))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), MouseActionScriptInputJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 36, Short__sget_MAX_VALUE()), MouseActionScriptInputJPanel__uget_mouseActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), MouseActionScriptInputJPanel__uget_jLabel1(this)), MouseActionScriptInputJPanel__uget_mouseActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_button2JCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_update_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(jm_getMouseActionJDialog_0(this), 0)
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
        jm_put_4__hSOSU(MouseActionScriptInputJPanel__uget_logUtil(this), jgetf_EXCEPTION(MouseActionScriptInputJPanel__uget_commonStrings(this)), this, jr_str(jls_40b88dce310f64cf), l_e)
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
Function MouseActionScriptInputJPanel__m_mouseActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(jm_getMouseActionJDialog_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MouseActionScriptInputJPanel_1 extends ActionListener
; jfield MouseActionScriptInputJPanel_1 jouter
; jouter MouseActionScriptInputJPanel_1 MouseActionScriptInputJPanel
Function MouseActionScriptInputJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MouseActionScriptInputJPanel_1, jsize_MouseActionScriptInputJPanel_1)
    MouseActionScriptInputJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInputJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MouseActionScriptInputJPanel_1__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MouseActionScriptInputJPanel_2 extends ActionListener
; jfield MouseActionScriptInputJPanel_2 jouter
; jouter MouseActionScriptInputJPanel_2 MouseActionScriptInputJPanel
Function MouseActionScriptInputJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MouseActionScriptInputJPanel_2, jsize_MouseActionScriptInputJPanel_2)
    MouseActionScriptInputJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInputJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MouseActionScriptInputJPanel_2__u_button2JCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MouseActionScriptInputJPanel_3 extends ActionListener
; jfield MouseActionScriptInputJPanel_3 jouter
; jouter MouseActionScriptInputJPanel_3 MouseActionScriptInputJPanel
Function MouseActionScriptInputJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function MouseActionScriptInputJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MouseActionScriptInputJPanel_3, jsize_MouseActionScriptInputJPanel_3)
    MouseActionScriptInputJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MouseActionScriptInputJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MouseActionScriptInputJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MouseActionScriptInputJPanel_3__u_mouseActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1e3ecdb2fdd7d79c "Button 2 Deselected: "
; jstr jls_20f44f941353f1c3 "Move To:"
; jstr jls_3ac340832f29c115 "update"
; jstr jls_40b88dce310f64cf "okButtonActionPerformed"
; jstr jls_5b622327faec88c9 "Button 2 Selected: "
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_89c090488479a41c "x:"
; jstr jls_a6afb193c930494d "Button State: "
; jstr jls_af19f92c245843c6 "Button 1 Selected: "
; jstr jls_b711ffd2b853f22a "Delay:"
; jstr jls_c5f80deaa2261548 "Mouse:"
; jstr jls_d3e6d6686465c602 "Mouse Input Options"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_e7af56597daef9f8 "Button 1 Deselected: "
; jstr jls_ec9d6eb43124d3ed "Input Type:"
; jstr jls_f899139df5e10593 "100"
; jstr jls_f99c63d9b51eee3b "Buttons:"
; jstr jls_fa15f1594c46d2d0 "y:"

