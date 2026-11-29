; jpackage org.allbinary.input.automation.actions.script.condition.processors.input
; jclass InputAutomationTypeJPanel extends JPanel
; jfield InputAutomationTypeJPanel inputAutomationTypeJComboBox jLabel1
Global InputAutomationTypeJPanel__sinit% = 0
Function InputAutomationTypeJPanel__clinit%()
    If (InputAutomationTypeJPanel__sinit <> 0) Then
        Return 0
    EndIf
    InputAutomationTypeJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function InputAutomationTypeJPanel__initFields%(this%)
    Return 0
    Return 0
End Function
Function InputAutomationTypeJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationTypeJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputAutomationTypeJPanel__new_0%()
    Local this%
    InputAutomationTypeJPanel__clinit()
    this = jnew(jcid_InputAutomationTypeJPanel, jsize_InputAutomationTypeJPanel)
    InputAutomationTypeJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputAutomationTypeJPanel__m_getInputAutomationTypeJComboBox_0%(this%)
    Return InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox(this)
    Return 0
    Return 0
End Function
Function InputAutomationTypeJPanel__m_setInputAutomationTypeJComboBox_1__pO%(this%, p_inputAutomationTypeJComboBox%)
    Local l_inputAutomationTypeJComboBox%
    l_inputAutomationTypeJComboBox = p_inputAutomationTypeJComboBox
    InputAutomationTypeJPanel__uset_inputAutomationTypeJComboBox(this, l_inputAutomationTypeJComboBox)
    Return 0
    Return 0
End Function
Function InputAutomationTypeJPanel__m_initComponents_0%(this%)
    Local jt_0%, jt_1%, l_layout%
    InputAutomationTypeJPanel__uset_inputAutomationTypeJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputAutomationTypeJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox(this)
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, jr_str(jls_54ba95893e0ab4b6))
    jr_aput(jt_0, 1, jr_str(jls_077d6e00050e4c0f))
    jr_aput(jt_0, 2, jr_str(jls_6f679699dfcabe18))
    jr_aput(jt_0, 3, jr_str(jls_769a931efa71dd0c))
    jm_setModel_1__hO(jt_1, DefaultComboBoxModel__new_1(jt_0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(InputAutomationTypeJPanel__uget_jLabel1(this), jr_str(jls_ec9d6eb43124d3ed))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOIII(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), InputAutomationTypeJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox(this), 0, 98, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), InputAutomationTypeJPanel__uget_jLabel1(this)), InputAutomationTypeJPanel__uget_inputAutomationTypeJComboBox(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_077d6e00050e4c0f "DirectX 8"
; jstr jls_54ba95893e0ab4b6 "DirectX"
; jstr jls_6f679699dfcabe18 "Low Level"
; jstr jls_769a931efa71dd0c "Java Robot"
; jstr jls_ec9d6eb43124d3ed "Input Type:"

