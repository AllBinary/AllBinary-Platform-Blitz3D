; jpackage org.allbinary.input.automation.actions.script.condition
; jclass TimeIntervalActionScriptConditionJPanel extends JPanel
; jfield TimeIntervalActionScriptConditionJPanel logUtil commonStrings timeIntervalActionScriptConditionInterface jLabel1 jLabel2 okJButton timeIntervalActionJButton timeIntervalActionJDialog timeIntervalJTextField titleJLabel
Global TimeIntervalActionScriptConditionJPanel__sinit% = 0
Function TimeIntervalActionScriptConditionJPanel__clinit%()
    If (TimeIntervalActionScriptConditionJPanel__sinit <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__initFields%(this%)
    TimeIntervalActionScriptConditionJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__init_1%(this%, p_timeIntervalActionScriptConditionInterface%)
    Local l_timeIntervalActionScriptConditionInterface%
    l_timeIntervalActionScriptConditionInterface = p_timeIntervalActionScriptConditionInterface
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__initFields(this)
    jm_putF_3__hSOS(TimeIntervalActionScriptConditionJPanel__uget_logUtil(this), jgetf_START(TimeIntervalActionScriptConditionJPanel__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(TimeIntervalActionScriptConditionJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionScriptConditionInterface(this, l_timeIntervalActionScriptConditionInterface)
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__new_1%(p_timeIntervalActionScriptConditionInterface%)
    Local this%
    TimeIntervalActionScriptConditionJPanel__clinit()
    this = jnew(jcid_TimeIntervalActionScriptConditionJPanel, jsize_TimeIntervalActionScriptConditionJPanel)
    TimeIntervalActionScriptConditionJPanel__init_1(this, p_timeIntervalActionScriptConditionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_set_0%(this%)
    jm_setText_1__hS(jm_getTimeIntervalJTextField_0(this), jr_strOfLong(jgetf_delay(jm_getTimeDelayHelper_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_update_0%(this%)
    jsetf_delay(jm_getTimeDelayHelper_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface(this)), Integer__s_valueOf_1__hU(jm_getText_0(jm_getTimeIntervalJTextField_0(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalJTextField_0%(this%)
    Return TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField(this)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalJTextField_1__pO%(this%, p_timeIntervalJTextField%)
    Local l_timeIntervalJTextField%
    l_timeIntervalJTextField = p_timeIntervalJTextField
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalJTextField(this, l_timeIntervalJTextField)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_getTimeIntervalActionJDialog_0%(this%)
    Return TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog(this)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_setTimeIntervalActionJDialog_1__pO%(this%, p_timeIntervalActionJDialog%)
    Local l_timeIntervalActionJDialog%
    l_timeIntervalActionJDialog = p_timeIntervalActionJDialog
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJDialog(this, l_timeIntervalActionJDialog)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_initComponents_0%(this%)
    Local l_timeIntervalActionJDialogLayout%, l_layout%
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_timeIntervalActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog(this), Dimension__new_2(250, 150))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(TimeIntervalActionScriptConditionJPanel__uget_titleJLabel(this), jr_str(jls_f558070964606414))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(TimeIntervalActionScriptConditionJPanel__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(TimeIntervalActionScriptConditionJPanel__uget_okJButton(this), TimeIntervalActionScriptConditionJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(TimeIntervalActionScriptConditionJPanel__uget_jLabel2(this), jr_str(jls_7359445a530fadf9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_timeIntervalActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJDialog(this)), l_timeIntervalActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_timeIntervalActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_timeIntervalActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_timeIntervalActionJDialogLayout), jm_addGroup_2__hUU(jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_timeIntervalActionJDialogLayout, jgetf_TRAILING(GroupLayout__sget_Alignment())), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_timeIntervalActionJDialogLayout), 82, 82, 82), TimeIntervalActionScriptConditionJPanel__uget_okJButton(this))), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addGroup_1__hU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_timeIntervalActionJDialogLayout), 32, 32, 32), jm_addComponent_1__hO(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_timeIntervalActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUII(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_timeIntervalActionJDialogLayout), TimeIntervalActionScriptConditionJPanel__uget_jLabel2(this)), 16, 16, 16), TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 85, Short__sget_MAX_VALUE())), TimeIntervalActionScriptConditionJPanel__uget_titleJLabel(this))))), 36, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_timeIntervalActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_timeIntervalActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addGroup_1__hU(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_timeIntervalActionJDialogLayout)), TimeIntervalActionScriptConditionJPanel__uget_titleJLabel(this)), 20, 20, 20), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_timeIntervalActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), TimeIntervalActionScriptConditionJPanel__uget_jLabel2(this)), TimeIntervalActionScriptConditionJPanel__uget_timeIntervalJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), 15, 15, 15), TimeIntervalActionScriptConditionJPanel__uget_okJButton(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(100, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton(this), jr_str(jls_7dce122004969d56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton(this), TimeIntervalActionScriptConditionJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(TimeIntervalActionScriptConditionJPanel__uget_jLabel1(this), jr_str(jls_eeff54064661bff3))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUUI(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), TimeIntervalActionScriptConditionJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), TimeIntervalActionScriptConditionJPanel__uget_jLabel1(this)), TimeIntervalActionScriptConditionJPanel__uget_timeIntervalActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVisible_1__hZ(jm_getTimeIntervalActionJDialog_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel__m_timeIntervalActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(jm_getTimeIntervalActionJDialog_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TimeIntervalActionScriptConditionJPanel_1 extends ActionListener
; jfield TimeIntervalActionScriptConditionJPanel_1 jouter
; jouter TimeIntervalActionScriptConditionJPanel_1 TimeIntervalActionScriptConditionJPanel
Function TimeIntervalActionScriptConditionJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_TimeIntervalActionScriptConditionJPanel_1, jsize_TimeIntervalActionScriptConditionJPanel_1)
    TimeIntervalActionScriptConditionJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    TimeIntervalActionScriptConditionJPanel_1__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass TimeIntervalActionScriptConditionJPanel_2 extends ActionListener
; jfield TimeIntervalActionScriptConditionJPanel_2 jouter
; jouter TimeIntervalActionScriptConditionJPanel_2 TimeIntervalActionScriptConditionJPanel
Function TimeIntervalActionScriptConditionJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_TimeIntervalActionScriptConditionJPanel_2, jsize_TimeIntervalActionScriptConditionJPanel_2)
    TimeIntervalActionScriptConditionJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TimeIntervalActionScriptConditionJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TimeIntervalActionScriptConditionJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    TimeIntervalActionScriptConditionJPanel_2__u_timeIntervalActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_7359445a530fadf9 "Time (ms):"
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_eeff54064661bff3 "Time Interval:"
; jstr jls_f558070964606414 "Time Interval Condition Options"

