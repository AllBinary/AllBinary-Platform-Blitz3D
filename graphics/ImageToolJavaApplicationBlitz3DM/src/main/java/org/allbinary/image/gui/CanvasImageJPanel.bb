; jpackage org.allbinary.image.gui
; jclass CanvasImageJPanel extends JPanel implements ImageProcessedVisitor
; jfield CanvasImageJPanel logUtil commonStrings commonSeps imageStrings imageProcessorInput result generateJButton heightReductionTextField heightReductionTextField1 jLabel4 jLabel5 jLabel6 jLabel7 jLabel8 jPanel1 jPanel2 widthReductionTextField widthReductionTextField1 writeOverOriginalJCheckBox
Global CanvasImageJPanel__sinit% = 0
Function CanvasImageJPanel__clinit%()
    If (CanvasImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__initFields%(this%)
    CanvasImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_commonSeps(this, CommonSeps__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_imageStrings(this, ImageStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__initFields(this)
    CanvasImageJPanel__u_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    CanvasImageJPanel__clinit()
    this = jnew(jcid_CanvasImageJPanel, jsize_CanvasImageJPanel)
    CanvasImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel__m_process_0%(this%)
    jm_start_0(CanvasImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_initComponents_0%(this%)
    Local l_jPanel1Layout%, l_jPanel2Layout%, l_layout%
    CanvasImageJPanel__uset_writeOverOriginalJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jPanel1(this, CanvasImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_generateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jLabel4(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jPanel2(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jLabel5(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_widthReductionTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jLabel6(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_heightReductionTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_widthReductionTextField1(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jLabel7(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_jLabel8(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_heightReductionTextField1(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelected_1__hZ(CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this), jr_str(jls_edfdcfb471316b14))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this), CanvasImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel1Layout = GroupLayout__new_1(CanvasImageJPanel__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(CanvasImageJPanel__uget_jPanel1(this), l_jPanel1Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel1Layout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 0, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel1Layout, jm_addGap_3__hIII(jm_createParallelGroup_1__hU(l_jPanel1Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), 0, 196, Short__sget_MAX_VALUE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_generateJButton(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(CanvasImageJPanel__uget_generateJButton(this), CanvasImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_jLabel4(this), jr_str(jls_25bd6551aff1d8ef))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_jLabel5(this), jr_str(jls_d618d617b42ae63f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_widthReductionTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(CanvasImageJPanel__uget_widthReductionTextField(this), CanvasImageJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_jLabel6(this), jr_str(jls_2ad9d63b69c4a10a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_heightReductionTextField(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_widthReductionTextField1(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(CanvasImageJPanel__uget_widthReductionTextField1(this), CanvasImageJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_jLabel7(this), jr_str(jls_a4ffdcf0dc1f31b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_jLabel8(this), jr_str(jls_52c9a1be3c0e025b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(CanvasImageJPanel__uget_heightReductionTextField1(this), jgetf_ZERO(CommonPhoneStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jPanel2Layout = GroupLayout__new_1(CanvasImageJPanel__uget_jPanel2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(CanvasImageJPanel__uget_jPanel2(this), l_jPanel2Layout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_jPanel2Layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUIU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_jPanel2Layout)), CanvasImageJPanel__uget_jLabel8(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_widthReductionTextField1(this), GroupLayout__sget_PREFERRED_SIZE(), 41, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_jLabel5(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_widthReductionTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 41, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_jLabel7(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_heightReductionTextField1(this), GroupLayout__sget_PREFERRED_SIZE(), 46, GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_jLabel6(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_heightReductionTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 46, GroupLayout__sget_PREFERRED_SIZE()), 140, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_jPanel2Layout, jm_addGroup_2__hUU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGroup_1__hU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_jPanel2Layout), 0, 16, Short__sget_MAX_VALUE()), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_jPanel2Layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), CanvasImageJPanel__uget_jLabel6(this)), CanvasImageJPanel__uget_heightReductionTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUIU(jm_addComponent_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), CanvasImageJPanel__uget_jLabel8(this)), CanvasImageJPanel__uget_widthReductionTextField1(this), GroupLayout__sget_PREFERRED_SIZE(), 22, GroupLayout__sget_PREFERRED_SIZE()), CanvasImageJPanel__uget_jLabel7(this)), CanvasImageJPanel__uget_heightReductionTextField1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jm_addComponent_4__hOUIU(jm_addComponent_1__hO(jm_createParallelGroup_1__hI(l_jPanel2Layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), CanvasImageJPanel__uget_jLabel5(this)), CanvasImageJPanel__uget_widthReductionTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 22, GroupLayout__sget_PREFERRED_SIZE())))))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGap_3__hIII(jm_addComponent_4__hOUUI(jm_createSequentialGroup_0(l_layout), CanvasImageJPanel__uget_jPanel2(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), 78, 78, 78)), jm_addContainerGap_0(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUUI(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), CanvasImageJPanel__uget_jPanel1(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())), jm_addGap_3__hIII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addGroup_1__hU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), CanvasImageJPanel__uget_jLabel4(this)), jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_generateJButton(this)))), 0, 0, Short__sget_MAX_VALUE()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_4__hOUUI(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_createSequentialGroup_0(l_layout), CanvasImageJPanel__uget_jPanel2(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), CanvasImageJPanel__uget_generateJButton(this)), CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_jLabel4(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), CanvasImageJPanel__uget_jPanel1(this), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_writeOverOriginalJCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_generateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_widthReductionTextFieldActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_widthReductionTextField1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_getImageProcessorInput_0%(this%)
    Return CanvasImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    CanvasImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel__m_visit_3__pOSI%(this%, p_generatedBufferedImage%, p_name%, p_index%)
    Local l_generatedBufferedImage%, l_name%, l_index%, l_file%, l_filePath%, l_extensionIndex%
    Local l_isWritten%
    l_generatedBufferedImage = p_generatedBufferedImage
    l_name = p_name
    l_index = p_index
    jm_putF_3__hSOS(CanvasImageJPanel__uget_logUtil(this), jgetf_VISIT(CanvasImageJPanel__uget_commonStrings(this)), this, jgetf_VISIT(CanvasImageJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel__uset_result(this, l_generatedBufferedImage)
    jm_repaint_0(jm_getParent_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_file = jr_aget(jm_getFiles_0(CanvasImageJPanel__uget_imageProcessorInput(this)), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSelected_0(CanvasImageJPanel__uget_writeOverOriginalJCheckBox(this)) = 0) Then
        l_filePath = jm_getAbsolutePath_0(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_extensionIndex = jm_indexOf_1__hS(l_filePath, jgetf_PNG_EXTENSION(CanvasImageJPanel__uget_imageStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_filePath = jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jm_substring_2__hII(l_filePath, 0, l_extensionIndex)), jgetf_UNDERSCORE(CanvasImageJPanel__uget_commonSeps(this))), l_name), jgetf_PNG_EXTENSION(CanvasImageJPanel__uget_imageStrings(this))))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_file = File__new_1(l_filePath)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_isWritten = ImageIO__s_write_3__hOSO(CanvasImageJPanel__uget_result(this), jgetf_PNG(CanvasImageJPanel__uget_imageStrings(this)), l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(CanvasImageJPanel__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_0fe046c9854bf1cf)), jm_toString_1__hO(StringUtil__s_getInstance_0(), l_file)), jr_str(jls_a0b6164692cd8f6c)), l_isWritten)), this, jgetf_RUN(CanvasImageJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass CanvasImageJPanel_1 extends Thread
; jfield CanvasImageJPanel_1 jouter
; jouter CanvasImageJPanel_1 CanvasImageJPanel
Function CanvasImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_1, jsize_CanvasImageJPanel_1)
    CanvasImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_canvasTrimUtil%, l_canvasExpandUtil%, l_leftReduction%, l_topReduction%
    Local l_widthReduction%, l_heightReduction%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_canvasTrimUtil = CanvasTrimUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_canvasExpandUtil = CanvasExpandUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_leftReduction = Integer__s_valueOf_1__hU(jm_getText_0(CanvasImageJPanel_1__uget_widthReductionTextField1(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_topReduction = Integer__s_valueOf_1__hU(jm_getText_0(CanvasImageJPanel_1__uget_heightReductionTextField1(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_widthReduction = Integer__s_valueOf_1__hU(jm_getText_0(CanvasImageJPanel_1__uget_widthReductionTextField(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_heightReduction = Integer__s_valueOf_1__hU(jm_getText_0(CanvasImageJPanel_1__uget_heightReductionTextField(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((((l_leftReduction <= 0) Or (l_topReduction <= 0)) Or (l_widthReduction <= 0)) Or (l_heightReduction <= 0)) Then
            jm_process_6__hUIIIIO(l_canvasTrimUtil, jm_getImageProcessorInput_0(CanvasImageJPanel_1__uget_jouter(this)), (0 - l_leftReduction), (0 - l_topReduction), (0 - l_widthReduction), (0 - l_heightReduction), CanvasImageJPanel_1__uget_jouter(this))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jm_process_4__hUIIO(l_canvasExpandUtil, jm_getImageProcessorInput_0(CanvasImageJPanel_1__uget_jouter(this)), l_leftReduction, l_topReduction, CanvasImageJPanel_1__uget_jouter(this))
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(CanvasImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(CanvasImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass CanvasImageJPanel_2 extends JPanel
; jfield CanvasImageJPanel_2 jouter
; jouter CanvasImageJPanel_2 CanvasImageJPanel
Function CanvasImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_2, jsize_CanvasImageJPanel_2)
    CanvasImageJPanel_2__uset_jouter(this, p_jouter)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_2__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    If (CanvasImageJPanel_2__uget_result(this) <> 0) Then
        jm_drawImage_6__hUIIUUN(l_graphics, CanvasImageJPanel_2__uget_result(this), 0, 0, jm_getWidth_1__hN(CanvasImageJPanel_2__uget_result(this), 0), jm_getHeight_1__hN(CanvasImageJPanel_2__uget_result(this), 0), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jclass CanvasImageJPanel_3 extends ActionListener
; jfield CanvasImageJPanel_3 jouter
; jouter CanvasImageJPanel_3 CanvasImageJPanel
Function CanvasImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_3, jsize_CanvasImageJPanel_3)
    CanvasImageJPanel_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    CanvasImageJPanel_3__u_writeOverOriginalJCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass CanvasImageJPanel_4 extends ActionListener
; jfield CanvasImageJPanel_4 jouter
; jouter CanvasImageJPanel_4 CanvasImageJPanel
Function CanvasImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_4, jsize_CanvasImageJPanel_4)
    CanvasImageJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    CanvasImageJPanel_4__u_generateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass CanvasImageJPanel_5 extends ActionListener
; jfield CanvasImageJPanel_5 jouter
; jouter CanvasImageJPanel_5 CanvasImageJPanel
Function CanvasImageJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_5, jsize_CanvasImageJPanel_5)
    CanvasImageJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    CanvasImageJPanel_5__u_widthReductionTextFieldActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass CanvasImageJPanel_6 extends ActionListener
; jfield CanvasImageJPanel_6 jouter
; jouter CanvasImageJPanel_6 CanvasImageJPanel
Function CanvasImageJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasImageJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_CanvasImageJPanel_6, jsize_CanvasImageJPanel_6)
    CanvasImageJPanel_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasImageJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasImageJPanel_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    CanvasImageJPanel_6__u_widthReductionTextField1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0fe046c9854bf1cf "File: "
; jstr jls_25bd6551aff1d8ef "Results:"
; jstr jls_2ad9d63b69c4a10a "Bottom"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_52c9a1be3c0e025b "Left:"
; jstr jls_a0b6164692cd8f6c " Wrote: "
; jstr jls_a4ffdcf0dc1f31b9 "Top"
; jstr jls_d618d617b42ae63f "Right:"
; jstr jls_edfdcfb471316b14 "Write Over Original"

