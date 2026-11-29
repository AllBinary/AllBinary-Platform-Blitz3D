; jpackage org.allbinary.graphics.j2me.dialog
; jclass RotateJDialog extends JDialog
; jfield RotateJDialog logUtil hashMap angleIncrementJTextField jButton1 jLabel1 jLabel2 jPanel1 totalRotationJTextField
Global RotateJDialog__sinit% = 0
Function RotateJDialog__clinit%()
    If (RotateJDialog__sinit <> 0) Then
        Return 0
    EndIf
    RotateJDialog__sinit = 1
    JDialog__clinit()
    Return 0
    Return 0
End Function
Function RotateJDialog__initFields%(this%)
    RotateJDialog__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_hashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotateJDialog__init_2%(this%, p_parent%, p_modal%)
    Local l_parent%, l_modal%
    l_parent = p_parent
    l_modal = p_modal
    JDialog__init_2(this, l_parent, l_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotateJDialog__new_2%(p_parent%, p_modal%)
    Local this%
    RotateJDialog__clinit()
    this = jnew(jcid_RotateJDialog, jsize_RotateJDialog)
    RotateJDialog__init_2(this, p_parent, p_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotateJDialog__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, l_layout%
    RotateJDialog__uset_angleIncrementJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_totalRotationJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__uset_jButton1(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__u_setDefaultCloseOperation_1__hU(this, WindowConstants__sget_DISPOSE_ON_CLOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotateJDialog__uget_angleIncrementJTextField(this), jr_str(jls_19ca14e7ea6328a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotateJDialog__uget_jLabel1(this), jr_str(jls_40235058fd9ecec3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotateJDialog__uget_totalRotationJTextField(this), jr_str(jls_e7b24b112a44fdd9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotateJDialog__uget_jLabel2(this), jr_str(jls_0ad8e92847860b10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotateJDialog__uget_jButton1(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RotateJDialog__uget_jButton1(this), RotateJDialog_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(RotateJDialog__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotateJDialog__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_jPanel1Layout), 62, 62, 62), RotateJDialog__uget_jButton1(this)), 62, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), RotateJDialog__uget_jButton1(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(RotateJDialog__u_getContentPane_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotateJDialog__u_getContentPane_0(this), l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_addComponent_5__hOUUUI(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_TRAILING(GroupLayout__sget_Alignment())), RotateJDialog__uget_jLabel1(this)), RotateJDialog__uget_jLabel2(this))), jgetf_UNRELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_5__hOUUIU(jm_addComponent_5__hOUUII(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), RotateJDialog__uget_totalRotationJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 31, Short__sget_MAX_VALUE()), RotateJDialog__uget_angleIncrementJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_PREFERRED_SIZE(), 31, GroupLayout__sget_PREFERRED_SIZE())))), RotateJDialog__uget_jPanel1(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addComponent_4__hOUUU(jm_addPreferredGap_3__hUII(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), RotateJDialog__uget_angleIncrementJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), RotateJDialog__uget_jLabel1(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), RotateJDialog__uget_totalRotationJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), RotateJDialog__uget_jLabel2(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 16, Short__sget_MAX_VALUE()), RotateJDialog__uget_jPanel1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotateJDialog__m_jButton1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%, l_commonStrings%
    l_evt = p_evt
    Repeat
        jm_put_2__hUU(RotateJDialog__uget_hashMap(this), Integer__s_valueOf_1__hI(0), Integer__s_valueOfString_1(jm_getText_0(RotateJDialog__uget_angleIncrementJTextField(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hUU(RotateJDialog__uget_hashMap(this), Integer__s_valueOf_1__hI(1), Integer__s_valueOfString_1(jm_getText_0(RotateJDialog__uget_totalRotationJTextField(this))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_onHashMap_1__hO((jm_getParent_0(this)), RotateJDialog__uget_hashMap(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(this, 0)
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
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(RotateJDialog__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_4a4621e9147be57f))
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
Function RotateJDialog__s_main_1__pA%(p_args%)
    Local l_args%
    RotateJDialog__clinit()
    l_args = p_args
    EventQueue__s_invokeLater_1__hO(RotateJDialog_2__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotateJDialog_1 extends ActionListener
; jfield RotateJDialog_1 jouter
; jouter RotateJDialog_1 RotateJDialog
Function RotateJDialog_1__clinit%()
    Return 0
    Return 0
End Function
Function RotateJDialog_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotateJDialog_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotateJDialog_1, jsize_RotateJDialog_1)
    RotateJDialog_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotateJDialog_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RotateJDialog_1__u_jButton1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotateJDialog_2 extends ARunnable
; jfield RotateJDialog_2 jouter
; jouter RotateJDialog_2 RotateJDialog
Function RotateJDialog_2__clinit%()
    Return 0
    Return 0
End Function
Function RotateJDialog_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotateJDialog_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotateJDialog_2, jsize_RotateJDialog_2)
    RotateJDialog_2__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotateJDialog_2__m_run_0%(this%)
    Local l_dialog%
    l_dialog = RotateJDialog__new_2(JFrame__new_0(), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addWindowListener_1__hO(l_dialog, RotateJDialog_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVisible_1__hZ(l_dialog, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotateJDialog_3 extends WindowAdapter
; jfield RotateJDialog_3 jouter
; jouter RotateJDialog_3 RotateJDialog_2
Function RotateJDialog_3__clinit%()
    Return 0
    Return 0
End Function
Function RotateJDialog_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotateJDialog_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotateJDialog_3, jsize_RotateJDialog_3)
    RotateJDialog_3__uset_jouter(this, p_jouter)
    WindowAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotateJDialog_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotateJDialog_3__m_windowClosing_1__pO%(this%, p_e%)
    Local l_e%
    l_e = p_e
    System__s_exit_1__hI(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0ad8e92847860b10 "Total Angular Rotation:"
; jstr jls_19ca14e7ea6328a4 "36"
; jstr jls_40235058fd9ecec3 "Angle Increment:"
; jstr jls_4a4621e9147be57f "jButton1ActionPerformed"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_e7b24b112a44fdd9 "360"

