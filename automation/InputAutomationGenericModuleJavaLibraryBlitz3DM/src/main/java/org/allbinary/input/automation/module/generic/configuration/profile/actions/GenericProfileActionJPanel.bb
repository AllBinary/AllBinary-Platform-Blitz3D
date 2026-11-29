; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions
; jclass GenericProfileActionJPanel extends JPanel
; jfield GenericProfileActionJPanel logUtil genericProfileAction genericProfileActionScriptJPanel blankProfileActionScriptJPanel genericProfileActionScriptJScrollPane ifJLabel newAlwaysJButton newColorAtJButton newTimeIntervalJButton
Global GenericProfileActionJPanel__sinit% = 0
Function GenericProfileActionJPanel__clinit%()
    If (GenericProfileActionJPanel__sinit <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__initFields%(this%)
    GenericProfileActionJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__new_0%()
    Local this%
    GenericProfileActionJPanel__clinit()
    this = jnew(jcid_GenericProfileActionJPanel, jsize_GenericProfileActionJPanel)
    GenericProfileActionJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionJPanel__m_updateProfileActionUI_0%(this%)
    Local l_genericProfileActionScriptJPanel%, l_layout%
    jm_removeAll_0(GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_genericProfileActionScriptJPanel = GenericProfileActionScriptJPanel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_1__hO(JTreeInterfaceFactory__s_getInstance_0(), l_genericProfileActionScriptJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGenericProfileActionScriptJPanel_1__hO(this, l_genericProfileActionScriptJPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setGenericProfileActionScript_1__hU(jm_getGenericProfileActionScriptJPanel_0(this), jm_getGenericProfileActionScript_0(jm_getGenericProfileAction_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateJTree_0(jm_getGenericProfileActionScriptJPanel_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = jm_getLayout_0(GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 395, Short__sget_MAX_VALUE()), jm_getGenericProfileActionScriptJPanel_0(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 256, Short__sget_MAX_VALUE()), jm_getGenericProfileActionScriptJPanel_0(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(GenericProfileActionJPanel__uget_logUtil(this), jr_str(jls_f7e0134715fe2618), this, jr_str(jls_754923e60bf4f042))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_getGenericProfileAction_0%(this%)
    Return GenericProfileActionJPanel__uget_genericProfileAction(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_setGenericProfileAction_1__pO%(this%, p_genericProfileAction%)
    Local l_genericProfileAction%
    l_genericProfileAction = p_genericProfileAction
    GenericProfileActionJPanel__uset_genericProfileAction(this, l_genericProfileAction)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_getGenericProfileActionScriptJPanel_0%(this%)
    Return GenericProfileActionJPanel__uget_genericProfileActionScriptJPanel(this)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_setGenericProfileActionScriptJPanel_1__pO%(this%, p_genericProfileActionScriptJPanel%)
    Local l_genericProfileActionScriptJPanel%
    l_genericProfileActionScriptJPanel = p_genericProfileActionScriptJPanel
    GenericProfileActionJPanel__uset_genericProfileActionScriptJPanel(this, l_genericProfileActionScriptJPanel)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_initComponents_0%(this%)
    Local l_blankProfileActionScriptJPanelLayout%, l_layout%
    GenericProfileActionJPanel__uset_genericProfileActionScriptJScrollPane(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__uset_blankProfileActionScriptJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__uset_ifJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__uset_newColorAtJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__uset_newTimeIntervalJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__uset_newAlwaysJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(440, 275))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel__u_setPreferredSize_1__hO(this, Dimension__new_2(440, 275))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setPreferredSize_1__hO(GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane(this), Dimension__new_2(474, 270))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this), Dimension__new_2(400, 200))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_blankProfileActionScriptJPanelLayout = GroupLayout__new_1(GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this), l_blankProfileActionScriptJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_blankProfileActionScriptJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankProfileActionScriptJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 9996, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_blankProfileActionScriptJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_blankProfileActionScriptJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 9967, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane(this), GenericProfileActionJPanel__uget_blankProfileActionScriptJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionJPanel__uget_ifJLabel(this), jr_str(jls_e577d3aa93c35f11))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionJPanel__uget_newColorAtJButton(this), jr_str(jls_740ef616c1cc16e9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionJPanel__uget_newColorAtJButton(this), GenericProfileActionJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionJPanel__uget_newTimeIntervalJButton(this), jr_str(jls_a8d254584564dc79))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionJPanel__uget_newTimeIntervalJButton(this), GenericProfileActionJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(GenericProfileActionJPanel__uget_newAlwaysJButton(this), jr_str(jls_59491cfe70b9afa8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(GenericProfileActionJPanel__uget_newAlwaysJButton(this), GenericProfileActionJPanel_3__new_1(this))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hOUII(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), GenericProfileActionJPanel__uget_ifJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionJPanel__uget_newColorAtJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionJPanel__uget_newTimeIntervalJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionJPanel__uget_newAlwaysJButton(this)), 61, Short__sget_MAX_VALUE())), GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane(this), GroupLayout__sget_DEFAULT_SIZE(), 440, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUII(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_4__hOUIU(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), GenericProfileActionJPanel__uget_ifJLabel(this), GroupLayout__sget_PREFERRED_SIZE(), 14, GroupLayout__sget_PREFERRED_SIZE()), GenericProfileActionJPanel__uget_newColorAtJButton(this)), GenericProfileActionJPanel__uget_newTimeIntervalJButton(this)), GenericProfileActionJPanel__uget_newAlwaysJButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), GenericProfileActionJPanel__uget_genericProfileActionScriptJScrollPane(this), GroupLayout__sget_DEFAULT_SIZE(), 246, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_newTimeIntervalJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_putF_3__hSOS(GenericProfileActionJPanel__uget_logUtil(this), jr_str(jls_4b4b2149265109e8), this, jr_str(jls_aab0cbc4da253236))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCondition_1__hO(jm_getGenericProfileActionScript_0(jm_getGenericProfileAction_0(this)), TimeIntervalActionScriptCondition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateProfileActionUI_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_newAlwaysJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_putF_3__hSOS(GenericProfileActionJPanel__uget_logUtil(this), jr_str(jls_f7e994d945339df5), this, jr_str(jls_8d9d61255bc7474f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCondition_1__hO(jm_getGenericProfileActionScript_0(jm_getGenericProfileAction_0(this)), AlwaysActionScriptCondition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateProfileActionUI_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel__m_newColorAtJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_putF_3__hSOS(GenericProfileActionJPanel__uget_logUtil(this), jr_str(jls_49f64ec80abf5d08), this, jr_str(jls_915db53d48d1242d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addCondition_1__hO(jm_getGenericProfileActionScript_0(jm_getGenericProfileAction_0(this)), ColorAtActionScriptCondition__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateProfileActionUI_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionJPanel_1 extends ActionListener
; jfield GenericProfileActionJPanel_1 jouter
; jouter GenericProfileActionJPanel_1 GenericProfileActionJPanel
Function GenericProfileActionJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionJPanel_1, jsize_GenericProfileActionJPanel_1)
    GenericProfileActionJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionJPanel_1__u_newColorAtJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionJPanel_2 extends ActionListener
; jfield GenericProfileActionJPanel_2 jouter
; jouter GenericProfileActionJPanel_2 GenericProfileActionJPanel
Function GenericProfileActionJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionJPanel_2, jsize_GenericProfileActionJPanel_2)
    GenericProfileActionJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionJPanel_2__u_newTimeIntervalJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass GenericProfileActionJPanel_3 extends ActionListener
; jfield GenericProfileActionJPanel_3 jouter
; jouter GenericProfileActionJPanel_3 GenericProfileActionJPanel
Function GenericProfileActionJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function GenericProfileActionJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_GenericProfileActionJPanel_3, jsize_GenericProfileActionJPanel_3)
    GenericProfileActionJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GenericProfileActionJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GenericProfileActionJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    GenericProfileActionJPanel_3__u_newAlwaysJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_49f64ec80abf5d08 "New Color At Action Condition"
; jstr jls_4b4b2149265109e8 "New Time Interval Action Condition"
; jstr jls_59491cfe70b9afa8 "Always On/Off"
; jstr jls_740ef616c1cc16e9 "Color Range At"
; jstr jls_754923e60bf4f042 "updateUI"
; jstr jls_8d9d61255bc7474f "newEveryTimeJButtonActionPerformed"
; jstr jls_915db53d48d1242d "newColorAtJButtonActionPerformed"
; jstr jls_a8d254584564dc79 "Time Interval"
; jstr jls_aab0cbc4da253236 "newTimeIntervalJButtonActionPerformed"
; jstr jls_e577d3aa93c35f11 "Conditions:"
; jstr jls_f7e0134715fe2618 "Updated UI"
; jstr jls_f7e994d945339df5 "New EveryTime Action Condition"

