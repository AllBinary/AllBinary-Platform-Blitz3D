; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
; jclass ActionScriptItemJPanel extends JPanel
; jfield ActionScriptItemJPanel childActionScriptConditionJPanel newActionScriptConditionJPanel newActionScriptInputJPanel removeJPanel scriptItemJPanel
Global ActionScriptItemJPanel__sinit% = 0
Function ActionScriptItemJPanel__clinit%()
    If (ActionScriptItemJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__initFields%(this%)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__new_0%()
    Local this%
    ActionScriptItemJPanel__clinit()
    this = jnew(jcid_ActionScriptItemJPanel, jsize_ActionScriptItemJPanel)
    ActionScriptItemJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ActionScriptItemJPanel__m_getNewActionScriptInputJPanel_0%(this%)
    Return ActionScriptItemJPanel__uget_newActionScriptInputJPanel(this)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_setNewActionScriptInputJPanel_1__pO%(this%, p_newActionScriptInputJPanel%)
    Local l_newActionScriptInputJPanel%
    l_newActionScriptInputJPanel = p_newActionScriptInputJPanel
    ActionScriptItemJPanel__uset_newActionScriptInputJPanel(this, l_newActionScriptInputJPanel)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_getRemoveJPanel_0%(this%)
    Return ActionScriptItemJPanel__uget_removeJPanel(this)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_setRemoveJPanel_1__pO%(this%, p_removeJPanel%)
    Local l_removeJPanel%
    l_removeJPanel = p_removeJPanel
    ActionScriptItemJPanel__uset_removeJPanel(this, l_removeJPanel)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_getScriptItemJPanel_0%(this%)
    Return ActionScriptItemJPanel__uget_scriptItemJPanel(this)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_setScriptItemJPanel_1__pO%(this%, p_scriptItemJPanel%)
    Local l_scriptItemJPanel%
    l_scriptItemJPanel = p_scriptItemJPanel
    ActionScriptItemJPanel__uset_scriptItemJPanel(this, l_scriptItemJPanel)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_getNewActionScriptConditionJPanel_0%(this%)
    Return ActionScriptItemJPanel__uget_newActionScriptConditionJPanel(this)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_setNewActionScriptConditionJPanel_1__pO%(this%, p_newActionScriptConditionJPanel%)
    Local l_newActionScriptConditionJPanel%
    l_newActionScriptConditionJPanel = p_newActionScriptConditionJPanel
    ActionScriptItemJPanel__uset_newActionScriptConditionJPanel(this, l_newActionScriptConditionJPanel)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_getChildActionScriptConditionJPanel_0%(this%)
    Return ActionScriptItemJPanel__uget_childActionScriptConditionJPanel(this)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_setChildActionScriptConditionJPanel_1__pO%(this%, p_childActionScriptConditionJPanel%)
    Local l_childActionScriptConditionJPanel%
    l_childActionScriptConditionJPanel = p_childActionScriptConditionJPanel
    ActionScriptItemJPanel__uset_childActionScriptConditionJPanel(this, l_childActionScriptConditionJPanel)
    Return 0
    Return 0
End Function
Function ActionScriptItemJPanel__m_initComponents_0%(this%)
    Local l_childActionScriptConditionJPanelLayout%, l_layout%
    ActionScriptItemJPanel__uset_newActionScriptInputJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__uset_childActionScriptConditionJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__uset_newActionScriptConditionJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__uset_scriptItemJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ActionScriptItemJPanel__uset_removeJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ActionScriptItemJPanel__uget_newActionScriptInputJPanel(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_childActionScriptConditionJPanelLayout = GroupLayout__new_1(ActionScriptItemJPanel__uget_childActionScriptConditionJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ActionScriptItemJPanel__uget_childActionScriptConditionJPanel(this), l_childActionScriptConditionJPanelLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_childActionScriptConditionJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_childActionScriptConditionJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 229, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_childActionScriptConditionJPanelLayout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_childActionScriptConditionJPanelLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 8, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ActionScriptItemJPanel__uget_newActionScriptConditionJPanel(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ActionScriptItemJPanel__uget_scriptItemJPanel(this), GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ActionScriptItemJPanel__uget_removeJPanel(this), GridLayout__new_2(1, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ActionScriptItemJPanel__uget_removeJPanel(this), Dimension__new_2(30, 20))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_4__hOUUI(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUII(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_createSequentialGroup_0(l_layout), ActionScriptItemJPanel__uget_scriptItemJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), 167, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ActionScriptItemJPanel__uget_removeJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), 56, Short__sget_MAX_VALUE())), ActionScriptItemJPanel__uget_newActionScriptInputJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), 229, Short__sget_MAX_VALUE()), ActionScriptItemJPanel__uget_newActionScriptConditionJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), 229, Short__sget_MAX_VALUE()), ActionScriptItemJPanel__uget_childActionScriptConditionJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addComponent_5__hOUUII(jm_addComponent_4__hOUII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ActionScriptItemJPanel__uget_scriptItemJPanel(this), GroupLayout__sget_DEFAULT_SIZE(), 31, Short__sget_MAX_VALUE()), ActionScriptItemJPanel__uget_removeJPanel(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 31, Short__sget_MAX_VALUE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ActionScriptItemJPanel__uget_childActionScriptConditionJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ActionScriptItemJPanel__uget_newActionScriptConditionJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), 28, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ActionScriptItemJPanel__uget_newActionScriptInputJPanel(this), GroupLayout__sget_PREFERRED_SIZE(), 30, GroupLayout__sget_PREFERRED_SIZE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

