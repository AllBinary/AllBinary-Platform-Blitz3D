; jpackage org.allbinary.input.automation.module.configuration
; jclass BlankModuleConfigurationJPanel extends JPanel
; jfield BlankModuleConfigurationJPanel jLabel1
Global BlankModuleConfigurationJPanel__sinit% = 0
Function BlankModuleConfigurationJPanel__clinit%()
    If (BlankModuleConfigurationJPanel__sinit <> 0) Then
        Return 0
    EndIf
    BlankModuleConfigurationJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function BlankModuleConfigurationJPanel__initFields%(this%)
    Return 0
    Return 0
End Function
Function BlankModuleConfigurationJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BlankModuleConfigurationJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BlankModuleConfigurationJPanel__new_0%()
    Local this%
    BlankModuleConfigurationJPanel__clinit()
    this = jnew(jcid_BlankModuleConfigurationJPanel, jsize_BlankModuleConfigurationJPanel)
    BlankModuleConfigurationJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BlankModuleConfigurationJPanel__m_initComponents_0%(this%)
    Local l_layout%
    BlankModuleConfigurationJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(BlankModuleConfigurationJPanel__uget_jLabel1(this), jr_str(jls_b6d8893dd4e670b0))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addContainerGap_2__hII(jm_createSequentialGroup_0(l_layout), 231, Short__sget_MAX_VALUE()), BlankModuleConfigurationJPanel__uget_jLabel1(this)), 225, 225, 225)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), BlankModuleConfigurationJPanel__uget_jLabel1(this)), 362, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_b6d8893dd4e670b0 "No Configuration Available"

