; jpackage org.allbinary.image.gui
; jclass RotationImageJPanel extends JPanel implements ImageProcessedVisitor
; jfield RotationImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton jLabel1 jLabel2 jLabel3 jPanel1 jPanel2 jPanel3 totalAngleJComboBox writeOverOriginalJCheckBox
Global RotationImageJPanel__sinit% = 0
Function RotationImageJPanel__clinit%()
    If (RotationImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function RotationImageJPanel__initFields%(this%)
    RotationImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function RotationImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    RotationImageJPanel__clinit()
    this = jnew(jcid_RotationImageJPanel, jsize_RotationImageJPanel)
    RotationImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationImageJPanel__m_process_0%(this%)
    jm_start_0(RotationImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, jt_0%, jt_1%, l_jPanel2Layout%, l_jPanel3Layout%, l_layout%
    RotationImageJPanel__uset_jPanel1(this, RotationImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_jPanel2(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_generateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_totalAngleJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_writeOverOriginalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_jPanel3(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(RotationImageJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationImageJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 436, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 227, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationImageJPanel__uget_generateJButton(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RotationImageJPanel__uget_generateJButton(this), RotationImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = RotationImageJPanel__uget_totalAngleJComboBox(this)
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, jgetf_UP(RotationImageJPanel__uget_commonStrings(this)))
    jr_aput(jt_0, 1, jgetf_DOWN(RotationImageJPanel__uget_commonStrings(this)))
    jr_aput(jt_0, 2, jr_str(jls_deb8bbf2189900b8))
    jr_aput(jt_0, 3, jr_str(jls_8613985ec49eb8f7))
    jm_setModel_1__hO(jt_1, DefaultComboBoxModel__new_1(jt_0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RotationImageJPanel__uget_totalAngleJComboBox(this), RotationImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationImageJPanel__uget_jLabel3(this), jr_str(jls_60e77ce6a74ce728))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationImageJPanel__uget_writeOverOriginalJCheckBox(this), jr_str(jls_edfdcfb471316b14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel2Layout = GroupLayout__new_1(RotationImageJPanel__uget_jPanel2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationImageJPanel__uget_jPanel2(this), l_jPanel2Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hUI(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_add_3__hIII(jm_createSequentialGroup_0(l_jPanel2Layout), 8, 8, 8), RotationImageJPanel__uget_jLabel1(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jLabel3(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_totalAngleJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_writeOverOriginalJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_generateJButton(this)), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hO(jm_add_1__hO(jm_add_4__hOUUU(jm_add_1__hO(jm_add_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jLabel1(this)), RotationImageJPanel__uget_generateJButton(this)), RotationImageJPanel__uget_totalAngleJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jLabel3(this)), RotationImageJPanel__uget_writeOverOriginalJCheckBox(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationImageJPanel__uget_jLabel2(this), jr_str(jls_25bd6551aff1d8ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel3Layout = GroupLayout__new_1(RotationImageJPanel__uget_jPanel3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationImageJPanel__uget_jPanel3(this), l_jPanel3Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel3Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hII(jm_add_1__hO(jm_createSequentialGroup_0(l_jPanel3Layout), RotationImageJPanel__uget_jLabel2(this)), 377, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel3Layout, jm_add_1__hO(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jLabel2(this)))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_add_4__hOUUI(jm_add_1__hU(jm_add_5__hUOUUI(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), RotationImageJPanel__uget_jPanel2(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), jm_addContainerGap_0(jm_add_4__hOUUI(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), RotationImageJPanel__uget_jPanel3(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))), RotationImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_4__hOUUI(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_createSequentialGroup_0(l_layout), RotationImageJPanel__uget_jPanel2(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_UNRELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jPanel3(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_generateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_getImageProcessorInput_0%(this%)
    Return RotationImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    RotationImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function RotationImageJPanel__m_visit_3__pOSI%(this%, p_generatedBufferedImage%, p_name%, p_index%)
    Local l_generatedBufferedImage%, l_name%, l_index%, l_file%, l_filePath%, l_extensionIndex%
    Local l_isWritten%
    l_generatedBufferedImage = p_generatedBufferedImage
    l_name = p_name
    l_index = p_index
    RotationImageJPanel__uset_result(this, l_generatedBufferedImage)
    jm_repaint_0(jm_getParent_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = jr_aget(jm_getFiles_0(RotationImageJPanel__uget_imageProcessorInput(this)), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSelected_0(RotationImageJPanel__uget_writeOverOriginalJCheckBox(this)) = 0) Then
        l_filePath = jm_getAbsolutePath_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(RotationImageJPanel__uget_imageStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_filePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_substring_2__hII(l_filePath, 0, l_extensionIndex)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), l_name), jgetf_PNG_EXTENSION(RotationImageJPanel__uget_imageStrings(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_file = File__new_1(l_filePath)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_isWritten = ImageIO__s_write_3__hOSO(RotationImageJPanel__uget_result(this), jgetf_PNG(RotationImageJPanel__uget_imageStrings(this)), l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(RotationImageJPanel__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_0fe046c9854bf1cf), jr_strOf(l_file)), jr_str(jls_a0b6164692cd8f6c)), jr_strOfBool(l_isWritten)), this, jgetf_RUN(RotationImageJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotationImageJPanel_1 extends Thread
; jfield RotationImageJPanel_1 jouter
; jouter RotationImageJPanel_1 RotationImageJPanel
Function RotationImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function RotationImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationImageJPanel_1, jsize_RotationImageJPanel_1)
    RotationImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_angleAsString%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_angleAsString = jm_getSelectedItem_0(RotationImageJPanel_1__uget_totalAngleJComboBox(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_process_3__hUSO(ImageArrayRotationUtil__s_getInstance_0(), jm_getImageProcessorInput_0(RotationImageJPanel_1__uget_jouter(this)), l_angleAsString, RotationImageJPanel_1__uget_jouter(this))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(RotationImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(RotationImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass RotationImageJPanel_2 extends JPanel
; jfield RotationImageJPanel_2 jouter
; jouter RotationImageJPanel_2 RotationImageJPanel
Function RotationImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function RotationImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationImageJPanel_2, jsize_RotationImageJPanel_2)
    RotationImageJPanel_2__uset_jouter(this, p_jouter)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationImageJPanel_2__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (RotationImageJPanel_2__uget_result(this) <> 0) Then
        jm_drawImage_6__hUIIUUN(l_graphics, RotationImageJPanel_2__uget_result(this), 0, 0, jm_getWidth_1__hN(RotationImageJPanel_2__uget_result(this), 0), jm_getHeight_1__hN(RotationImageJPanel_2__uget_result(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass RotationImageJPanel_3 extends ActionListener
; jfield RotationImageJPanel_3 jouter
; jouter RotationImageJPanel_3 RotationImageJPanel
Function RotationImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function RotationImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationImageJPanel_3, jsize_RotationImageJPanel_3)
    RotationImageJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationImageJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RotationImageJPanel_3__u_generateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotationImageJPanel_4 extends ActionListener
; jfield RotationImageJPanel_4 jouter
; jouter RotationImageJPanel_4 RotationImageJPanel
Function RotationImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function RotationImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationImageJPanel_4, jsize_RotationImageJPanel_4)
    RotationImageJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationImageJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RotationImageJPanel_4__u_totalAngleJComboBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_25bd6551aff1d8ef "Results:"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_60e77ce6a74ce728 "Total Angle:"
; jstr jls_8613985ec49eb8f7 "90"
; jstr jls_a0b6164692cd8f6c " Wrote: "
; jstr jls_deb8bbf2189900b8 "-90"
; jstr jls_edfdcfb471316b14 "Write Over Original"

