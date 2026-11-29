; jpackage org.allbinary.gui.dialog
; jclass FileJDialog extends JDialog
; jfield FileJDialog logUtil finishedListenerInterface jFileChooser1
Global FileJDialog__sinit% = 0
Function FileJDialog__clinit%()
    If (FileJDialog__sinit <> 0) Then
        Return 0
    EndIf
    FileJDialog__sinit = 1
    JDialog__clinit()
    Return 0
    Return 0
End Function
Function FileJDialog__initFields%(this%)
    FileJDialog__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__init_0%(this%)
    JDialog__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMultiSelectionEnabled_1__hZ(jm_getJFileChooser1_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__new_0%()
    Local this%
    FileJDialog__clinit()
    this = jnew(jcid_FileJDialog, jsize_FileJDialog)
    FileJDialog__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileJDialog__init_2%(this%, p_parent%, p_modal%)
    Local l_parent%, l_modal%
    l_parent = p_parent
    l_modal = p_modal
    JDialog__init_2(this, l_parent, l_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMultiSelectionEnabled_1__hZ(jm_getJFileChooser1_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__new_2%(p_parent%, p_modal%)
    Local this%
    FileJDialog__clinit()
    this = jnew(jcid_FileJDialog, jsize_FileJDialog)
    FileJDialog__init_2(this, p_parent, p_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileJDialog__m_addFinishedListener_1__pO%(this%, p_finishedListenerInterface%)
    Local l_finishedListenerInterface%
    l_finishedListenerInterface = p_finishedListenerInterface
    FileJDialog__uset_finishedListenerInterface(this, l_finishedListenerInterface)
    Return 0
    Return 0
End Function
Function FileJDialog__m_initComponents_0%(this%)
    Local l_layout%
    FileJDialog__uset_jFileChooser1(this, JFileChooser__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog__u_setDefaultCloseOperation_1__hU(this, WindowConstants__sget_DISPOSE_ON_CLOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(FileJDialog__uget_jFileChooser1(this), FileJDialog_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layout = GroupLayout__new_1(FileJDialog__u_getContentPane_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(FileJDialog__u_getContentPane_0(this), l_layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_layout, jm_add_2__hUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_addContainerGap_0(jm_add_4__hOUUU(jm_addContainerGap_2__hUI(jm_createSequentialGroup_0(l_layout), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), FileJDialog__uget_jFileChooser1(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hUI(jm_add_4__hOUIU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), FileJDialog__uget_jFileChooser1(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 357, jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__m_jFileChooser1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_files%, jt_0%
    l_evt = p_evt
    jm_putF_3__hSOS(FileJDialog__uget_logUtil(this), jr_concat(jr_str(jls_144b2b318e197b40), jr_strOf(jm_getActionCommand_0(l_evt))), this, jr_str(jls_1152fa99b7e43c41))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_files = jm_getSelectedFiles_0(jm_getJFileChooser1_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_getActionCommand_0(l_evt) = jgetf_CANCEL_SELECTION(jm_getJFileChooser1_0(this))) Then
        jm_setVisible_1__hZ(this, 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getActionCommand_0(l_evt) = jgetf_APPROVE_SELECTION(jm_getJFileChooser1_0(this))) Then
        jt_0 = (l_files <> 0)
        If jt_0 Then
            jt_0 = (jr_alen(l_files) > 0)
        EndIf
        If jt_0 Then
            jm_onFiles_1__hA(FileJDialog__uget_finishedListenerInterface(this), l_files)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__s_main_1__pA%(p_args%)
    Local l_args%
    FileJDialog__clinit()
    l_args = p_args
    EventQueue__s_invokeLater_1__hO(FileJDialog_2__new_1(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileJDialog__m_getJFileChooser1_0%(this%)
    Return FileJDialog__uget_jFileChooser1(this)
    Return 0
    Return 0
End Function
Function FileJDialog__m_setJFileChooser1_1__pO%(this%, p_jFileChooser1%)
    Local l_jFileChooser1%
    l_jFileChooser1 = p_jFileChooser1
    FileJDialog__uset_jFileChooser1(this, l_jFileChooser1)
    Return 0
    Return 0
End Function
; jclass FileJDialog_1 extends ActionListener
; jfield FileJDialog_1 jouter
; jouter FileJDialog_1 FileJDialog
Function FileJDialog_1__clinit%()
    Return 0
    Return 0
End Function
Function FileJDialog_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileJDialog_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_FileJDialog_1, jsize_FileJDialog_1)
    FileJDialog_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileJDialog_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    FileJDialog_1__u_jFileChooser1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass FileJDialog_2 extends ARunnable
; jfield FileJDialog_2 jouter
; jouter FileJDialog_2 FileJDialog
Function FileJDialog_2__clinit%()
    Return 0
    Return 0
End Function
Function FileJDialog_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function FileJDialog_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_FileJDialog_2, jsize_FileJDialog_2)
    FileJDialog_2__uset_jouter(this, p_jouter)
    ARunnable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileJDialog_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FileJDialog_2__m_run_0%(this%)
    jm_setVisible_1__hZ(FileJDialog__new_2(JFrame__new_0(), 1), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1152fa99b7e43c41 "ActionPerformed"
; jstr jls_144b2b318e197b40 "Starting Action Command: "

