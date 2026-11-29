; jpackage org.allbinary.image.gui
; jclass MirrorImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield MirrorImageJPanel logUtil commonStrings imageStrings imageProcessorInput result buttonGroup generateJButton horizontalJCheckBox jLabel2 jLayeredPane1 jPanel1 jPanel2 jPanel3 renameJRadioButton verticleJCheckBox writeOverOriginalJRadioButton
Global MirrorImageJPanel__sinit% = 0
Function MirrorImageJPanel__clinit%()
    If (MirrorImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__initFields%(this%)
    MirrorImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__initFields(this)
    jm_putF_3__hSOS(MirrorImageJPanel__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jgetf_CONSTRUCTOR(MirrorImageJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    MirrorImageJPanel__clinit()
    this = jnew(jcid_MirrorImageJPanel, jsize_MirrorImageJPanel)
    MirrorImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageJPanel__m_process_0%(this%)
    jm_start_0(MirrorImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, l_jPanel2Layout%, l_jPanel3Layout%, l_layout%
    MirrorImageJPanel__uset_jLayeredPane1(this, JLayeredPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_buttonGroup(this, ButtonGroup__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_jPanel1(this, MirrorImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_jPanel2(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_horizontalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_verticleJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_generateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_renameJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_writeOverOriginalJRadioButton(this, JRadioButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_jPanel3(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(MirrorImageJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorImageJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 522, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 230, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(MirrorImageJPanel__uget_horizontalJCheckBox(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_horizontalJCheckBox(this), jr_str(jls_c1b5fa03ecdb95d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(MirrorImageJPanel__uget_horizontalJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_verticleJCheckBox(this), jr_str(jls_2b2d0400e5d67972))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(MirrorImageJPanel__uget_verticleJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_generateJButton(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MirrorImageJPanel__uget_generateJButton(this), MirrorImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_renameJRadioButton(this), jr_str(jls_04f354c64676e3e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MirrorImageJPanel__uget_renameJRadioButton(this), MirrorImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_writeOverOriginalJRadioButton(this), jr_str(jls_edfdcfb471316b14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel2Layout = GroupLayout__new_1(MirrorImageJPanel__uget_jPanel2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorImageJPanel__uget_jPanel2(this), l_jPanel2Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_3__hIII(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addContainerGap_2__hUI(jm_createSequentialGroup_0(l_jPanel2Layout), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), MirrorImageJPanel__uget_verticleJCheckBox(this)), jgetf_UNRELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_horizontalJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_writeOverOriginalJRadioButton(this)), jgetf_UNRELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_renameJRadioButton(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_generateJButton(this)), 37, 37, 37)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_0(jm_add_1__hU(jm_createSequentialGroup_0(l_jPanel2Layout), jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_horizontalJCheckBox(this)), MirrorImageJPanel__uget_verticleJCheckBox(this)), MirrorImageJPanel__uget_writeOverOriginalJRadioButton(this)), MirrorImageJPanel__uget_renameJRadioButton(this)), MirrorImageJPanel__uget_generateJButton(this))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorImageJPanel__uget_jLabel2(this), jr_str(jls_25bd6551aff1d8ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel3Layout = GroupLayout__new_1(MirrorImageJPanel__uget_jPanel3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorImageJPanel__uget_jPanel3(this), l_jPanel3Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel3Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hII(jm_add_1__hO(jm_createSequentialGroup_0(l_jPanel3Layout), MirrorImageJPanel__uget_jLabel2(this)), 433, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel3Layout, jm_add_1__hO(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_jLabel2(this)))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_add_1__hU(jm_add_4__hOUUI(jm_add_2__hUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_addContainerGap_0(jm_add_4__hOUUI(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), MirrorImageJPanel__uget_jPanel3(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))), MirrorImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), jm_addContainerGap_2__hUI(jm_add_4__hOUUI(jm_createSequentialGroup_0(l_layout), MirrorImageJPanel__uget_jPanel2(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_4__hOUUI(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_4__hOUIU(jm_createSequentialGroup_0(l_layout), MirrorImageJPanel__uget_jPanel2(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 25, jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_jPanel3(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__m_generateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__m_renameJRadioButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__m_getImageProcessorInput_0%(this%)
    Return MirrorImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    MirrorImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
; jclass MirrorImageJPanel_1 extends Thread
; jfield MirrorImageJPanel_1 jouter
; jouter MirrorImageJPanel_1 MirrorImageJPanel
Function MirrorImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorImageJPanel_1, jsize_MirrorImageJPanel_1)
    MirrorImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_imageProcessorInput%, l_bufferedImageArray%, l_index%, jfirst_N71588%
    Local l_file%, l_filePath%, l_extensionIndex%, l_isWritten%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageProcessorInput = jm_getImageProcessorInput_0(MirrorImageJPanel_1__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71588 = 1
        Repeat
            If (Not jfirst_N71588) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71588 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            MirrorImageJPanel_1__uset_result(this, jm_getImage_3__hOUU(MirrorImageUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, l_index), jm_isSelected_0(MirrorImageJPanel_1__uget_verticleJCheckBox(this)), jm_isSelected_0(MirrorImageJPanel_1__uget_horizontalJCheckBox(this))))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_file = jr_aget(jm_getFiles_0(l_imageProcessorInput), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isSelected_0(MirrorImageJPanel_1__uget_writeOverOriginalJRadioButton(this)) <> 0) Then
            ElseIf (jm_isSelected_0(MirrorImageJPanel_1__uget_renameJRadioButton(this)) <> 0) Then
                l_filePath = jm_getAbsolutePath_0(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(MirrorImageJPanel_1__uget_imageStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_filePath = jr_concat(jr_concat(jm_substring_2__hII(l_filePath, 0, l_extensionIndex), jr_str(jls_a93a5fe2073725f8)), jgetf_PNG_EXTENSION(MirrorImageJPanel_1__uget_imageStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(l_logUtil, jr_concat(jr_str(jls_81fc4ab5c73098f9), l_filePath), this, jgetf_RUN(MirrorImageJPanel_1__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_file = File__new_1(l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_isWritten = ImageIO__s_write_3__hOSO(MirrorImageJPanel_1__uget_result(this), jgetf_PNG(MirrorImageJPanel_1__uget_imageStrings(this)), l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(l_logUtil, jr_concat(jr_concat(jr_concat(jr_str(jls_0fe046c9854bf1cf), jr_strOf(l_file)), jr_str(jls_a0b6164692cd8f6c)), jr_strOfBool(l_isWritten)), this, jgetf_RUN(MirrorImageJPanel_1__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_repaint_0(jm_getParent_0(MirrorImageJPanel_1__uget_jouter(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(MirrorImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(MirrorImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass MirrorImageJPanel_2 extends JPanel
; jfield MirrorImageJPanel_2 jouter
; jouter MirrorImageJPanel_2 MirrorImageJPanel
Function MirrorImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorImageJPanel_2, jsize_MirrorImageJPanel_2)
    MirrorImageJPanel_2__uset_jouter(this, p_jouter)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageJPanel_2__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (MirrorImageJPanel_2__uget_result(this) <> 0) Then
        jm_drawImage_6__hUIIUUN(l_graphics, MirrorImageJPanel_2__uget_result(this), 0, 0, jm_getWidth_1__hN(MirrorImageJPanel_2__uget_result(this), 0), jm_getHeight_1__hN(MirrorImageJPanel_2__uget_result(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass MirrorImageJPanel_3 extends ActionListener
; jfield MirrorImageJPanel_3 jouter
; jouter MirrorImageJPanel_3 MirrorImageJPanel
Function MirrorImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorImageJPanel_3, jsize_MirrorImageJPanel_3)
    MirrorImageJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MirrorImageJPanel_3__u_generateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MirrorImageJPanel_4 extends ActionListener
; jfield MirrorImageJPanel_4 jouter
; jouter MirrorImageJPanel_4 MirrorImageJPanel
Function MirrorImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorImageJPanel_4, jsize_MirrorImageJPanel_4)
    MirrorImageJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorImageJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MirrorImageJPanel_4__u_renameJRadioButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_04f354c64676e3e1 "Save As filename_mirror"
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_25bd6551aff1d8ef "Results:"
; jstr jls_2b2d0400e5d67972 "Verticle"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_81fc4ab5c73098f9 "Renamed File: "
; jstr jls_a0b6164692cd8f6c " Wrote: "
; jstr jls_a93a5fe2073725f8 "_mirror"
; jstr jls_c1b5fa03ecdb95d4 "Horizontal"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_edfdcfb471316b14 "Write Over Original"

