; jpackage org.allbinary.input.automation.module.generic.configuration.profile.actions.script
; jclass RemoveActionScriptItemJPanel extends Panel
; jfield RemoveActionScriptItemJPanel logUtil genericProfileActionJPanel profileActionScriptConditionInterface removeJButton
Global RemoveActionScriptItemJPanel__sinit% = 0
Function RemoveActionScriptItemJPanel__clinit%()
    If (RemoveActionScriptItemJPanel__sinit <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel__sinit = 1
    Panel__clinit()
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel__initFields%(this%)
    RemoveActionScriptItemJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel__init_2%(this%, p_genericProfileActionJPanel%, p_profileActionScriptConditionInterface%)
    Local l_genericProfileActionJPanel%, l_profileActionScriptConditionInterface%
    l_genericProfileActionJPanel = p_genericProfileActionJPanel
    l_profileActionScriptConditionInterface = p_profileActionScriptConditionInterface
    Panel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel__uset_genericProfileActionJPanel(this, l_genericProfileActionJPanel)
    RemoveActionScriptItemJPanel__uset_profileActionScriptConditionInterface(this, l_profileActionScriptConditionInterface)
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel__new_2%(p_genericProfileActionJPanel%, p_profileActionScriptConditionInterface%)
    Local this%
    RemoveActionScriptItemJPanel__clinit()
    this = jnew(jcid_RemoveActionScriptItemJPanel, jsize_RemoveActionScriptItemJPanel)
    RemoveActionScriptItemJPanel__init_2(this, p_genericProfileActionJPanel, p_profileActionScriptConditionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoveActionScriptItemJPanel__m_initComponents_0%(this%)
    RemoveActionScriptItemJPanel__uset_removeJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel__u_setLayout_1__hO(this, GridLayout__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RemoveActionScriptItemJPanel__uget_removeJButton(this), jr_str(jls_1063e38cb53d94d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RemoveActionScriptItemJPanel__uget_removeJButton(this), RemoveActionScriptItemJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel__u_add_1__hO(this, RemoveActionScriptItemJPanel__uget_removeJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel__m_removeJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_genericProfileAction%
    l_evt = p_evt
    l_genericProfileAction = jm_getGenericProfileAction_0(RemoveActionScriptItemJPanel__uget_genericProfileActionJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_genericProfileAction = 0) Then
        jm_putF_3__hSOS(RemoveActionScriptItemJPanel__uget_logUtil(this), jr_str(jls_53a7a02455a35ed6), this, jr_str(jls_facd7d81dfd79caa))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    jm_removeCondition_1__hO(jm_getGenericProfileActionScript_0(l_genericProfileAction), RemoveActionScriptItemJPanel__uget_profileActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateProfileActionUI_0(RemoveActionScriptItemJPanel__uget_genericProfileActionJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RemoveActionScriptItemJPanel_1 extends ActionListener
; jfield RemoveActionScriptItemJPanel_1 jouter
; jouter RemoveActionScriptItemJPanel_1 RemoveActionScriptItemJPanel
Function RemoveActionScriptItemJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function RemoveActionScriptItemJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RemoveActionScriptItemJPanel_1, jsize_RemoveActionScriptItemJPanel_1)
    RemoveActionScriptItemJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RemoveActionScriptItemJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RemoveActionScriptItemJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RemoveActionScriptItemJPanel_1__u_removeJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1063e38cb53d94d3 "Remove"
; jstr jls_53a7a02455a35ed6 "GenericProfileAction was null"
; jstr jls_facd7d81dfd79caa "removeJButtonActionPerformed"

