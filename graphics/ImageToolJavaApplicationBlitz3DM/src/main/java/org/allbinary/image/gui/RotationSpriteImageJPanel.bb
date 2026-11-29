; jpackage org.allbinary.image.gui
; jclass RotationSpriteImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield RotationSpriteImageJPanel logUtil commonStrings imageStrings imageProcessorInput result generateJButton jLabel1 jLabel2 jLabel3 jPanel1 jPanel2 jPanel3 totalAngleJComboBox totalFramesJComboBox writeOverOriginalJCheckBox
Global RotationSpriteImageJPanel__sinit% = 0
Function RotationSpriteImageJPanel__clinit%()
    If (RotationSpriteImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__initFields%(this%)
    RotationSpriteImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    RotationSpriteImageJPanel__clinit()
    this = jnew(jcid_RotationSpriteImageJPanel, jsize_RotationSpriteImageJPanel)
    RotationSpriteImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationSpriteImageJPanel__m_process_0%(this%)
    jm_start_0(RotationSpriteImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, jt_0%, jt_1%, jt_2%, jt_3%, l_jPanel2Layout%, l_jPanel3Layout%, l_layout%
    RotationSpriteImageJPanel__uset_jPanel1(this, RotationSpriteImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_jPanel2(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_totalFramesJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_generateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_totalAngleJComboBox(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_writeOverOriginalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_jPanel3(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(RotationSpriteImageJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationSpriteImageJPanel__uget_jPanel1(this), l_jPanel1Layout)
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
    jt_1 = RotationSpriteImageJPanel__uget_totalFramesJComboBox(this)
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, jgetf_FOUR(CommonPhoneStrings__s_getInstance_0()))
    jr_aput(jt_0, 1, jgetf_NINE(CommonPhoneStrings__s_getInstance_0()))
    jr_aput(jt_0, 2, jr_str(jls_6f4922f45568161a))
    jr_aput(jt_0, 3, jr_str(jls_98f13708210194c4))
    jr_aput(jt_0, 4, jr_str(jls_19ca14e7ea6328a4))
    jm_setModel_1__hO(jt_1, DefaultComboBoxModel__new_1(jt_0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationSpriteImageJPanel__uget_jLabel1(this), jr_str(jls_0cdd79b18de84d8d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationSpriteImageJPanel__uget_generateJButton(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RotationSpriteImageJPanel__uget_generateJButton(this), RotationSpriteImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_3 = RotationSpriteImageJPanel__uget_totalAngleJComboBox(this)
    jt_2 = jr_newArray(2)
    jr_aput(jt_2, 0, jr_str(jls_e7b24b112a44fdd9))
    jr_aput(jt_2, 1, jr_str(jls_8613985ec49eb8f7))
    jm_setModel_1__hO(jt_3, DefaultComboBoxModel__new_1(jt_2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(RotationSpriteImageJPanel__uget_totalAngleJComboBox(this), RotationSpriteImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationSpriteImageJPanel__uget_jLabel3(this), jr_str(jls_60e77ce6a74ce728))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this), jr_str(jls_edfdcfb471316b14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel2Layout = GroupLayout__new_1(RotationSpriteImageJPanel__uget_jPanel2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationSpriteImageJPanel__uget_jPanel2(this), l_jPanel2Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hUI(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_add_3__hIII(jm_createSequentialGroup_0(l_jPanel2Layout), 8, 8, 8), RotationSpriteImageJPanel__uget_jLabel1(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_totalFramesJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jLabel3(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_totalAngleJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_generateJButton(this)), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel2Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hO(jm_add_1__hO(jm_add_4__hOUUU(jm_add_1__hO(jm_add_4__hOUUU(jm_add_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jLabel1(this)), RotationSpriteImageJPanel__uget_totalFramesJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_generateJButton(this)), RotationSpriteImageJPanel__uget_totalAngleJComboBox(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jLabel3(this)), RotationSpriteImageJPanel__uget_writeOverOriginalJCheckBox(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(RotationSpriteImageJPanel__uget_jLabel2(this), jr_str(jls_25bd6551aff1d8ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel3Layout = GroupLayout__new_1(RotationSpriteImageJPanel__uget_jPanel3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(RotationSpriteImageJPanel__uget_jPanel3(this), l_jPanel3Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel3Layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hII(jm_add_1__hO(jm_createSequentialGroup_0(l_jPanel3Layout), RotationSpriteImageJPanel__uget_jLabel2(this)), 377, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel3Layout, jm_add_1__hO(jm_createParallelGroup_1__hU(l_jPanel3Layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jLabel2(this)))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_add_4__hOUUI(jm_add_1__hU(jm_add_5__hUOUUI(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), RotationSpriteImageJPanel__uget_jPanel2(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()), jm_addContainerGap_0(jm_add_4__hOUUI(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), RotationSpriteImageJPanel__uget_jPanel3(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))), RotationSpriteImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_4__hOUUI(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_addPreferredGap_1__hU(jm_add_4__hOUUU(jm_createSequentialGroup_0(l_layout), RotationSpriteImageJPanel__uget_jPanel2(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_UNRELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jPanel3(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), RotationSpriteImageJPanel__uget_jPanel1(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__m_generateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__m_totalAngleJComboBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__m_getImageProcessorInput_0%(this%)
    Return RotationSpriteImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    RotationSpriteImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
; jclass RotationSpriteImageJPanel_1 extends Thread
; jfield RotationSpriteImageJPanel_1 jouter
; jouter RotationSpriteImageJPanel_1 RotationSpriteImageJPanel
Function RotationSpriteImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationSpriteImageJPanel_1, jsize_RotationSpriteImageJPanel_1)
    RotationSpriteImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationSpriteImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_generatedBufferedImageArray%, l_imageProcessorInput%, l_bufferedImageArray%
    Local l_index%, jfirst_N71768%, l_totalFrames%, l_totalAngle%, l_file%, l_filePath%, l_extensionIndex%
    Local l_isWritten%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_generatedBufferedImageArray = 0
        l_imageProcessorInput = jm_getImageProcessorInput_0(RotationSpriteImageJPanel_1__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N71768 = 1
        Repeat
            If (Not jfirst_N71768) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71768 = 0
            If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
                Exit
            EndIf
            l_totalFrames = Integer__s_valueOf_1__hO(jm_getSelectedItem_0(RotationSpriteImageJPanel_1__uget_totalFramesJComboBox(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_totalAngle = Integer__s_valueOf_1__hO(jm_getSelectedItem_0(RotationSpriteImageJPanel_1__uget_totalAngleJComboBox(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_generatedBufferedImageArray = jm_getRotatedImages_3__hOOO(ImageJ2SERotationUtil__s_getInstance_0(), jr_aget(l_bufferedImageArray, l_index), l_totalFrames, l_totalAngle)
            If (jexc <> 0) Then
                Exit
            EndIf
            RotationSpriteImageJPanel_1__uset_result(this, jm_createSpriteImage_1__hA(ImageJ2SERotationUtil__s_getInstance_0(), l_generatedBufferedImageArray))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_repaint_0(jm_getParent_0(RotationSpriteImageJPanel_1__uget_jouter(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_file = jr_aget(jm_getFiles_0(l_imageProcessorInput), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isSelected_0(RotationSpriteImageJPanel_1__uget_writeOverOriginalJCheckBox(this)) = 0) Then
                l_filePath = jm_getAbsolutePath_0(l_file)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(RotationSpriteImageJPanel_1__uget_imageStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_filePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_substring_2__hII(l_filePath, 0, l_extensionIndex)), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), jr_str(jls_b8641287bcaf704e)), jgetf_PNG_EXTENSION(RotationSpriteImageJPanel_1__uget_imageStrings(this))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(l_logUtil, jr_concat(jr_str(jls_35e072fb4db86bc6), l_filePath), this, jgetf_RUN(RotationSpriteImageJPanel_1__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_file = File__new_1(l_filePath)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_isWritten = ImageIO__s_write_3__hOSO(RotationSpriteImageJPanel_1__uget_result(this), jgetf_PNG(RotationSpriteImageJPanel_1__uget_imageStrings(this)), l_file)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(l_logUtil, jr_concat(jr_concat(jr_concat(jr_str(jls_0fe046c9854bf1cf), jr_strOf(l_file)), jr_str(jls_a0b6164692cd8f6c)), jr_strOfBool(l_isWritten)), this, jgetf_RUN(RotationSpriteImageJPanel_1__uget_commonStrings(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(RotationSpriteImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(RotationSpriteImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass RotationSpriteImageJPanel_2 extends JPanel
; jfield RotationSpriteImageJPanel_2 jouter
; jouter RotationSpriteImageJPanel_2 RotationSpriteImageJPanel
Function RotationSpriteImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationSpriteImageJPanel_2, jsize_RotationSpriteImageJPanel_2)
    RotationSpriteImageJPanel_2__uset_jouter(this, p_jouter)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationSpriteImageJPanel_2__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (RotationSpriteImageJPanel_2__uget_result(this) <> 0) Then
        jm_drawImage_6__hUIIUUN(l_graphics, RotationSpriteImageJPanel_2__uget_result(this), 0, 0, jm_getWidth_1__hN(RotationSpriteImageJPanel_2__uget_result(this), 0), jm_getHeight_1__hN(RotationSpriteImageJPanel_2__uget_result(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass RotationSpriteImageJPanel_3 extends ActionListener
; jfield RotationSpriteImageJPanel_3 jouter
; jouter RotationSpriteImageJPanel_3 RotationSpriteImageJPanel
Function RotationSpriteImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationSpriteImageJPanel_3, jsize_RotationSpriteImageJPanel_3)
    RotationSpriteImageJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationSpriteImageJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RotationSpriteImageJPanel_3__u_generateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass RotationSpriteImageJPanel_4 extends ActionListener
; jfield RotationSpriteImageJPanel_4 jouter
; jouter RotationSpriteImageJPanel_4 RotationSpriteImageJPanel
Function RotationSpriteImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function RotationSpriteImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_RotationSpriteImageJPanel_4, jsize_RotationSpriteImageJPanel_4)
    RotationSpriteImageJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RotationSpriteImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RotationSpriteImageJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    RotationSpriteImageJPanel_4__u_totalAngleJComboBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0cdd79b18de84d8d "Total Frames:"
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_19ca14e7ea6328a4 "36"
; jstr jls_25bd6551aff1d8ef "Results:"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_35e072fb4db86bc6 "New File Path: "
; jstr jls_60e77ce6a74ce728 "Total Angle:"
; jstr jls_6f4922f45568161a "18"
; jstr jls_8613985ec49eb8f7 "90"
; jstr jls_98f13708210194c4 "20"
; jstr jls_a0b6164692cd8f6c " Wrote: "
; jstr jls_b8641287bcaf704e "sprite"
; jstr jls_e7b24b112a44fdd9 "360"
; jstr jls_edfdcfb471316b14 "Write Over Original"

