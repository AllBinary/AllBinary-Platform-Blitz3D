; jpackage org.allbinary.image.gui
; jclass MirrorSpriteImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield MirrorSpriteImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton horizontalJCheckBox imageHeightIsFrameSizeJCheckBox jLabel2 jLayeredPane1 jPanel1 jPanel2 jPanel3 verticleJCheckBox writeOverOriginalJCheckBox
Global MirrorSpriteImageJPanel__sinit% = 0
Function MirrorSpriteImageJPanel__clinit%()
    If (MirrorSpriteImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__initFields%(this%)
    MirrorSpriteImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__initFields(this)
    jm_putF_3__hSOS(MirrorSpriteImageJPanel__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jgetf_CONSTRUCTOR(MirrorSpriteImageJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    MirrorSpriteImageJPanel__clinit()
    this = jnew(jcid_MirrorSpriteImageJPanel, jsize_MirrorSpriteImageJPanel)
    MirrorSpriteImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_process_0%(this%)
    jm_start_0(MirrorSpriteImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, l_jPanel2Layout%, l_jPanel3Layout%, l_layout%
    MirrorSpriteImageJPanel__uset_jLayeredPane1(this, JLayeredPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_jPanel1(this, MirrorSpriteImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_jPanel2(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_imageHeightIsFrameSizeJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_horizontalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_verticleJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_writeOverOriginalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_generateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_jPanel3(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(MirrorSpriteImageJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorSpriteImageJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 507, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_add_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), 0, 230, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this), jr_str(jls_b8df4804514239e8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this), MirrorSpriteImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(MirrorSpriteImageJPanel__uget_horizontalJCheckBox(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_horizontalJCheckBox(this), jr_str(jls_c1b5fa03ecdb95d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(MirrorSpriteImageJPanel__uget_horizontalJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_verticleJCheckBox(this), jr_str(jls_2b2d0400e5d67972))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(MirrorSpriteImageJPanel__uget_verticleJCheckBox(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this), jr_str(jls_edfdcfb471316b14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_generateJButton(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MirrorSpriteImageJPanel__uget_generateJButton(this), MirrorSpriteImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel2Layout = GroupLayout__new_1(MirrorSpriteImageJPanel__uget_jPanel2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorSpriteImageJPanel__uget_jPanel2(this), l_jPanel2Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addContainerGap_2__hUI(jm_createSequentialGroup_0(l_jPanel2Layout), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), MirrorSpriteImageJPanel__uget_verticleJCheckBox(this)), jgetf_UNRELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_horizontalJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_generateJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_0(jm_add_1__hU(jm_createSequentialGroup_0(l_jPanel2Layout), jm_add_4__hOUIU(jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_add_4__hOUUI(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_imageHeightIsFrameSizeJCheckBox(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), MirrorSpriteImageJPanel__uget_horizontalJCheckBox(this)), MirrorSpriteImageJPanel__uget_verticleJCheckBox(this)), MirrorSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this)), MirrorSpriteImageJPanel__uget_generateJButton(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 25, jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MirrorSpriteImageJPanel__uget_jLabel2(this), jr_str(jls_25bd6551aff1d8ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel3Layout = GroupLayout__new_1(MirrorSpriteImageJPanel__uget_jPanel3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MirrorSpriteImageJPanel__uget_jPanel3(this), l_jPanel3Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel3Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hII(jm_add_1__hO(jm_createSequentialGroup_0(l_jPanel3Layout), MirrorSpriteImageJPanel__uget_jLabel2(this)), 448, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel3Layout, jm_add_1__hO(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_jLabel2(this)))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_add_1__hU(jm_add_4__hOUUI(jm_add_2__hUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_addContainerGap_0(jm_add_4__hOUUI(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), MirrorSpriteImageJPanel__uget_jPanel3(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))), MirrorSpriteImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), jm_addContainerGap_2__hUI(jm_add_4__hOUUU(jm_createSequentialGroup_0(l_layout), MirrorSpriteImageJPanel__uget_jPanel2(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_4__hOUUI(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_4__hOUIU(jm_createSequentialGroup_0(l_layout), MirrorSpriteImageJPanel__uget_jPanel2(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 25, jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_jPanel3(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), MirrorSpriteImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_imageHeightIsFrameSizeJCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_getImageProcessorInput_0%(this%)
    Return MirrorSpriteImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    MirrorSpriteImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
; jclass MirrorSpriteImageJPanel_1 extends Thread
; jfield MirrorSpriteImageJPanel_1 jouter
; jouter MirrorSpriteImageJPanel_1 MirrorSpriteImageJPanel
Function MirrorSpriteImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorSpriteImageJPanel_1, jsize_MirrorSpriteImageJPanel_1)
    MirrorSpriteImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorSpriteImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_generatedBufferedImageArray%, l_imageProcessorInput%, l_bufferedImageArray%
    Local l_index%, jfirst_N71631%, l_file%, l_filePath%, l_extensionIndex%, l_isWritten%, jt_0%
    Local l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_generatedBufferedImageArray = 0
        l_imageProcessorInput = jm_getImageProcessorInput_0(MirrorSpriteImageJPanel_1__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71631 = 1
        Repeat
            If (Not jfirst_N71631) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71631 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            l_generatedBufferedImageArray = jm_getImages_3__hOUU(MirrorImageUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, l_index), jm_isSelected_0(MirrorSpriteImageJPanel_1__uget_verticleJCheckBox(this)), jm_isSelected_0(MirrorSpriteImageJPanel_1__uget_horizontalJCheckBox(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            MirrorSpriteImageJPanel_1__uset_result(this, jm_createSpriteImage_1__hA(BufferedImageUtil2__s_getInstance_0(), l_generatedBufferedImageArray))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_repaint_0(jm_getParent_0(MirrorSpriteImageJPanel_1__uget_jouter(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_file = jr_aget(jm_getFiles_0(l_imageProcessorInput), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isSelected_0(MirrorSpriteImageJPanel_1__uget_writeOverOriginalJCheckBox(this)) = 0) Then
                l_filePath = jm_getAbsolutePath_0(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(MirrorSpriteImageJPanel_1__uget_imageStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_filePath = jr_concat(jr_concat(jm_substring_2__hII(l_filePath, 0, l_extensionIndex), jr_str(jls_a93a5fe2073725f8)), jgetf_PNG_EXTENSION(MirrorSpriteImageJPanel_1__uget_imageStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(l_logUtil, jr_concat(jr_str(jls_81fc4ab5c73098f9), l_filePath), this, jgetf_RUN(MirrorSpriteImageJPanel_1__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_file = File__new_1(l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_isWritten = ImageIO__s_write_3__hOSO(MirrorSpriteImageJPanel_1__uget_result(this), jgetf_PNG(MirrorSpriteImageJPanel_1__uget_imageStrings(this)), l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(l_logUtil, jr_concat(jr_concat(jr_concat(jr_str(jls_0fe046c9854bf1cf), jr_strOf(l_file)), jr_str(jls_a0b6164692cd8f6c)), jr_strOfBool(l_isWritten)), this, jgetf_RUN(MirrorSpriteImageJPanel_1__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(MirrorSpriteImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(MirrorSpriteImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass MirrorSpriteImageJPanel_2 extends JPanel
; jfield MirrorSpriteImageJPanel_2 jouter
; jouter MirrorSpriteImageJPanel_2 MirrorSpriteImageJPanel
Function MirrorSpriteImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorSpriteImageJPanel_2, jsize_MirrorSpriteImageJPanel_2)
    MirrorSpriteImageJPanel_2__uset_jouter(this, p_jouter)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorSpriteImageJPanel_2__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (MirrorSpriteImageJPanel_2__uget_result(this) <> 0) Then
        jm_drawImage_6__hUIIUUN(l_graphics, MirrorSpriteImageJPanel_2__uget_result(this), 0, 0, jm_getWidth_1__hN(MirrorSpriteImageJPanel_2__uget_result(this), 0), jm_getHeight_1__hN(MirrorSpriteImageJPanel_2__uget_result(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass MirrorSpriteImageJPanel_3 extends ActionListener
; jfield MirrorSpriteImageJPanel_3 jouter
; jouter MirrorSpriteImageJPanel_3 MirrorSpriteImageJPanel
Function MirrorSpriteImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorSpriteImageJPanel_3, jsize_MirrorSpriteImageJPanel_3)
    MirrorSpriteImageJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorSpriteImageJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MirrorSpriteImageJPanel_3__u_imageHeightIsFrameSizeJCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MirrorSpriteImageJPanel_4 extends ActionListener
; jfield MirrorSpriteImageJPanel_4 jouter
; jouter MirrorSpriteImageJPanel_4 MirrorSpriteImageJPanel
Function MirrorSpriteImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function MirrorSpriteImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MirrorSpriteImageJPanel_4, jsize_MirrorSpriteImageJPanel_4)
    MirrorSpriteImageJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MirrorSpriteImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MirrorSpriteImageJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MirrorSpriteImageJPanel_4__u_generateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_25bd6551aff1d8ef "Results:"
; jstr jls_2b2d0400e5d67972 "Verticle"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_81fc4ab5c73098f9 "Renamed File: "
; jstr jls_a0b6164692cd8f6c " Wrote: "
; jstr jls_a93a5fe2073725f8 "_mirror"
; jstr jls_b8df4804514239e8 "Image Height Is Frame Size"
; jstr jls_c1b5fa03ecdb95d4 "Horizontal"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_edfdcfb471316b14 "Write Over Original"

