; jpackage org.allbinary.gui.dialog
; jclass BasicTextJDialog extends JDialog
; jfield BasicTextJDialog closeListenerInterface jButton1 textJLabel
Global BasicTextJDialog__sinit% = 0
Function BasicTextJDialog__clinit%()
    If (BasicTextJDialog__sinit <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__sinit = 1
    JDialog__clinit()
    Return 0
    Return 0
End Function
Function BasicTextJDialog__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTextJDialog__init_3%(this%, p_parent%, p_modal%, p_text%)
    Local l_parent%, l_modal%, l_text%
    l_parent = p_parent
    l_modal = p_modal
    l_text = p_text
    JDialog__init_2(this, l_parent, l_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(this, l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextJDialog__new_3%(p_parent%, p_modal%, p_text%)
    Local this%
    BasicTextJDialog__clinit()
    this = jnew(jcid_BasicTextJDialog, jsize_BasicTextJDialog)
    BasicTextJDialog__init_3(this, p_parent, p_modal, p_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextJDialog__m_setText_1__pS%(this%, p_text%)
    Local l_text%
    l_text = p_text
    jm_setText_1__hS(BasicTextJDialog__uget_textJLabel(this), l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextJDialog__m_addCloseListener_1__pO%(this%, p_closeListenerInterface%)
    Local l_closeListenerInterface%
    l_closeListenerInterface = p_closeListenerInterface
    BasicTextJDialog__uset_closeListenerInterface(this, l_closeListenerInterface)
    Return 0
    Return 0
End Function
Function BasicTextJDialog__init_1%(this%, p_text%)
    Local l_text%
    l_text = p_text
    JDialog__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(BasicTextJDialog__uget_textJLabel(this), l_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextJDialog__new_1%(p_text%)
    Local this%
    BasicTextJDialog__clinit()
    this = jnew(jcid_BasicTextJDialog, jsize_BasicTextJDialog)
    BasicTextJDialog__init_1(this, p_text)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextJDialog__m_initComponents_0%(this%)
    Local l_layout%
    BasicTextJDialog__uset_jButton1(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__uset_textJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__u_setDefaultCloseOperation_1__hU(this, WindowConstants__sget_DISPOSE_ON_CLOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(BasicTextJDialog__uget_jButton1(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(BasicTextJDialog__uget_jButton1(this), BasicTextJDialog_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(BasicTextJDialog__uget_textJLabel(this), jr_str(jls_8ded63e8df076ca8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(BasicTextJDialog__u_getContentPane_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(BasicTextJDialog__u_getContentPane_0(this), l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_layout), 80, 80, 80), BasicTextJDialog__uget_jButton1(this))), jm_addComponent_4__hOUII(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), BasicTextJDialog__uget_textJLabel(this), GroupLayout__sget_DEFAULT_SIZE(), 184, Short__sget_MAX_VALUE()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_4__hOUIU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_layout), 20, 20, 20), BasicTextJDialog__uget_textJLabel(this), GroupLayout__sget_PREFERRED_SIZE(), 20, GroupLayout__sget_PREFERRED_SIZE()), 30, 30, 30), BasicTextJDialog__uget_jButton1(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextJDialog__m_jButton1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (BasicTextJDialog__uget_closeListenerInterface(this) <> 0) Then
        jm_onClose_0(BasicTextJDialog__uget_closeListenerInterface(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicTextJDialog__s_main_1__pA%(p_args%)
    Local l_args%
    BasicTextJDialog__clinit()
    l_args = p_args
    EventQueue__s_invokeLater_1__hO(BasicTextJDialog_2__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass BasicTextJDialog_1 extends ActionListener
; jfield BasicTextJDialog_1 jouter
; jouter BasicTextJDialog_1 BasicTextJDialog
Function BasicTextJDialog_1__clinit%()
    Return 0
    Return 0
End Function
Function BasicTextJDialog_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTextJDialog_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_BasicTextJDialog_1, jsize_BasicTextJDialog_1)
    BasicTextJDialog_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextJDialog_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    BasicTextJDialog_1__u_jButton1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass BasicTextJDialog_2 extends ARunnable
; jfield BasicTextJDialog_2 jouter
; jouter BasicTextJDialog_2 BasicTextJDialog
Function BasicTextJDialog_2__clinit%()
    Return 0
    Return 0
End Function
Function BasicTextJDialog_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicTextJDialog_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_BasicTextJDialog_2, jsize_BasicTextJDialog_2)
    BasicTextJDialog_2__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTextJDialog_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTextJDialog_2__m_run_0%(this%)
    jm_setVisible_1__hZ(BasicTextJDialog__new_3(JFrame__new_0(), 1, jr_str(jls_0cbc6611f5540bd0)), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0cbc6611f5540bd0 "Test"
; jstr jls_8ded63e8df076ca8 "No Text Set"
; jstr jls_e0aa021e21dddbd6 "OK"

