; jpackage org.allbinary.image.gui
; jclass ResizeImageJPanel extends JPanel implements ImageProcessorInputCompositeInterface
; jfield ResizeImageJPanel logUtil commonStrings imageProcessorInput aboveJButton adjustFor16AboveJButton adjustFor16BelowJButton floatPercentJTextField jComboBox1 jLabel1 jLabel2 jLabel3 jTextField1 jTextField2 updateJButton
Global ResizeImageJPanel__sinit% = 0
Function ResizeImageJPanel__clinit%()
    If (ResizeImageJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__initFields%(this%)
    ResizeImageJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__init_1%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%, l_numberStringArray%, l_index%, jfirst_N72797%, l_araster%
    l_imageProcessorInput = p_imageProcessorInput
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__initFields(this)
    ResizeImageJPanel__u_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    l_numberStringArray = jr_newArray(101)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_aset(l_numberStringArray, 0, jr_strOfLong(($FFFFFFFF)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N72797 = 1
    Repeat
        If (Not jfirst_N72797) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72797 = 0
        If (Not (l_index < 100)) Then
            Exit
        EndIf
        jr_aset(l_numberStringArray, l_index, jr_strOfLong(l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(ResizeImageJPanel__uget_jComboBox1(this), DefaultComboBoxModel__new_1(l_numberStringArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_araster = jm_getAlphaRaster_0(jr_aget(jm_getBufferedImageArray_0(ResizeImageJPanel__uget_imageProcessorInput(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_araster = 0) Then
        jr_println(jr_str(jls_9037eb67f340ba28))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jr_println(jr_str(jls_b984de531d3a3e6e))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__new_1%(p_imageProcessorInput%)
    Local this%
    ResizeImageJPanel__clinit()
    this = jnew(jcid_ResizeImageJPanel, jsize_ResizeImageJPanel)
    ResizeImageJPanel__init_1(this, p_imageProcessorInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel__m_process_0%(this%)
    jm_start_0(ResizeImageJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_update_0%(this%)
    jm_start_0(ResizeImageJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_updateFor16Above_0%(this%)
    jm_start_0(ResizeImageJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_updateFor16Below_0%(this%)
    jm_start_0(ResizeImageJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_getImageProcessorInput_0%(this%)
    Return ResizeImageJPanel__uget_imageProcessorInput(this)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_setImageProcessorInput_1__pO%(this%, p_imageProcessorInput%)
    Local l_imageProcessorInput%
    l_imageProcessorInput = p_imageProcessorInput
    ResizeImageJPanel__uset_imageProcessorInput(this, l_imageProcessorInput)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_initComponents_0%(this%)
    Local jt_0%, jt_1%, l_layout%
    ResizeImageJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_jComboBox1(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_aboveJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_jTextField1(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_jTextField2(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_updateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_floatPercentJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_adjustFor16AboveJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel__uset_adjustFor16BelowJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_jLabel1(this), jr_str(jls_af9a04b78e1f3c42))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = ResizeImageJPanel__uget_jComboBox1(this)
    jt_0 = jr_newArray(4)
    jr_aput(jt_0, 0, jr_str(jls_f59e6f3afd2a3b47))
    jr_aput(jt_0, 1, jr_str(jls_9eda28f01813fcf6))
    jr_aput(jt_0, 2, jr_str(jls_db485602173cbb30))
    jr_aput(jt_0, 3, jr_str(jls_7b900cd4899cc8d2))
    jm_setModel_1__hO(jt_1, DefaultComboBoxModel__new_1(jt_0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_aboveJButton(this), jr_str(jls_b6ec7abeb6ae29cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ResizeImageJPanel__uget_aboveJButton(this), ResizeImageJPanel_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_jLabel2(this), jr_str(jls_48ccf48dcf2218a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_jLabel3(this), jr_str(jls_e933dc24fb245d86))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_updateJButton(this), jr_str(jls_06933067aafd4842))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ResizeImageJPanel__uget_updateJButton(this), ResizeImageJPanel_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_floatPercentJTextField(this), jr_str(jls_d3e6f49e27b9de20))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ResizeImageJPanel__uget_floatPercentJTextField(this), Dimension__new_2(120, 22))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_adjustFor16AboveJButton(this), jr_str(jls_d70a0df8685f2b97))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ResizeImageJPanel__uget_adjustFor16AboveJButton(this), ResizeImageJPanel_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ResizeImageJPanel__uget_adjustFor16BelowJButton(this), jr_str(jls_136ad854cf690249))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ResizeImageJPanel__uget_adjustFor16BelowJButton(this), ResizeImageJPanel_8__new_1(this))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hUI(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_jLabel1(this)), ResizeImageJPanel__uget_jLabel2(this)), ResizeImageJPanel__uget_jLabel3(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_4__hOIUI(jm_createParallelGroup_2__hUZ(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment()), 0), ResizeImageJPanel__uget_jComboBox1(this), 0, GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), ResizeImageJPanel__uget_jTextField1(this)), ResizeImageJPanel__uget_jTextField2(this))), jgetf_UNRELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_floatPercentJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ResizeImageJPanel__uget_adjustFor16AboveJButton(this)), ResizeImageJPanel__uget_adjustFor16BelowJButton(this))), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE())), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), ResizeImageJPanel__uget_updateJButton(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ResizeImageJPanel__uget_aboveJButton(this)), 0, 250, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_addGap_3__hIII(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), jm_addComponent_4__hOUUU(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_jLabel1(this)), ResizeImageJPanel__uget_jComboBox1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ResizeImageJPanel__uget_floatPercentJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_jTextField1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ResizeImageJPanel__uget_jLabel2(this)), ResizeImageJPanel__uget_adjustFor16AboveJButton(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_jLabel3(this)), ResizeImageJPanel__uget_jTextField2(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ResizeImageJPanel__uget_adjustFor16BelowJButton(this))), 18, 18, 18), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ResizeImageJPanel__uget_aboveJButton(this)), ResizeImageJPanel__uget_updateJButton(this))), 175, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_aboveJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_process_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_updateJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_adjustFor16AboveJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateFor16Above_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ResizeImageJPanel__m_adjustFor16BelowJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateFor16Below_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ResizeImageJPanel_1 extends Thread
; jfield ResizeImageJPanel_1 jouter
; jouter ResizeImageJPanel_1 ResizeImageJPanel
Function ResizeImageJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_1, jsize_ResizeImageJPanel_1)
    ResizeImageJPanel_1__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_1__m_run_0%(this%)
    Local l_logUtil%, l_imageUtil%, l_percent%, l_percentAsFloat%, l_imageProcessorInput%, l_files%
    Local l_generatedBufferedImageArray%, l_width%, l_height%, l_araster%, l_imagePersistanceUtil%
    Local l_index%, jfirst_N74331%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageUtil = ImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_percent = Integer__s_valueOf_1__hO(jm_getSelectedItem_0(ResizeImageJPanel_1__uget_jComboBox1(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_percentAsFloat = Float__s_parseFloat_1__hU(jm_getText_0(ResizeImageJPanel_1__uget_floatPercentJTextField(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageProcessorInput = jm_getImageProcessorInput_0(ResizeImageJPanel_1__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_files = jm_getFiles_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_generatedBufferedImageArray = 0
        If (jm_intValue_0(l_percentAsFloat) <> ($FFFFFFFF)) Then
            l_generatedBufferedImageArray = jm_createBufferedImage2_3__hUOZ(l_imageUtil, jm_getBufferedImageArray_0(l_imageProcessorInput), l_percentAsFloat, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_intValue_0(l_percent) <> ($FFFFFFFF)) Then
            l_generatedBufferedImageArray = jm_createBufferedImageForResize_3__hUOZ(l_imageUtil, jm_getBufferedImageArray_0(l_imageProcessorInput), l_percent, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            l_width = Integer__s_valueOf_1__hO(jm_getText_0(ResizeImageJPanel_1__uget_jTextField1(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_height = Integer__s_valueOf_1__hO(jm_getText_0(ResizeImageJPanel_1__uget_jTextField2(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_generatedBufferedImageArray = jm_createBufferedImage3_4__hUOOZ(l_imageUtil, jm_getBufferedImageArray_0(l_imageProcessorInput), l_width, l_height, 1)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_araster = jm_getAlphaRaster_0(jr_aget(l_generatedBufferedImageArray, 0))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_araster = 0) Then
            jr_println(jr_str(jls_da9913064cb19872))
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jr_println(jr_str(jls_177c42824c6de5db))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_imagePersistanceUtil = ImagePersistanceUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N74331 = 1
        Repeat
            If (Not jfirst_N74331) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74331 = 0
            If (Not (l_index < jr_alen(l_generatedBufferedImageArray))) Then
                Exit
            EndIf
            jm_saveWithBatik_2__hUO(l_imagePersistanceUtil, FileWrapperUtil__s_wrapFile_1__hO(jr_aget(l_files, l_index)), jr_aget(l_generatedBufferedImageArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(jm_getParent_0(ResizeImageJPanel_1__uget_jouter(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(ResizeImageJPanel_1__uget_commonStrings(this)), this, jgetf_RUN(ResizeImageJPanel_1__uget_commonStrings(this)), l_e)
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
; jclass ResizeImageJPanel_2 extends Thread
; jfield ResizeImageJPanel_2 jouter
; jouter ResizeImageJPanel_2 ResizeImageJPanel
Function ResizeImageJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_2, jsize_ResizeImageJPanel_2)
    ResizeImageJPanel_2__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_2__m_run_0%(this%)
    Local l_logUtil%, l_imageProcessorInput%, l_size%, l_bufferedImageArray%, l_bufferedImage%
    Local l_index%, jfirst_N74955%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageProcessorInput = jm_getImageProcessorInput_0(ResizeImageJPanel_2__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(jm_getBufferedImageArray_0(l_imageProcessorInput))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImage = 0
        l_index = 0
        jfirst_N74955 = 1
        Repeat
            If (Not jfirst_N74955) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74955 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_bufferedImage = jr_aget(l_bufferedImageArray, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_2__uget_jTextField1(this), jr_strOfLong(jm_getWidth_0(l_bufferedImage)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_2__uget_jTextField2(this), jr_strOfLong(jm_getHeight_0(l_bufferedImage)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(jm_getParent_0(ResizeImageJPanel_2__uget_jouter(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(ResizeImageJPanel_2__uget_commonStrings(this)), this, jgetf_RUN(ResizeImageJPanel_2__uget_commonStrings(this)), l_e)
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
; jclass ResizeImageJPanel_3 extends Thread
; jfield ResizeImageJPanel_3 jouter
; jouter ResizeImageJPanel_3 ResizeImageJPanel
Function ResizeImageJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_3, jsize_ResizeImageJPanel_3)
    ResizeImageJPanel_3__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_3__m_run_0%(this%)
    Local l_logUtil%, l_imageProcessorInput%, l_size%, l_bufferedImageArray%, l_bufferedImage%
    Local l_index%, jfirst_N75654%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageProcessorInput = jm_getImageProcessorInput_0(ResizeImageJPanel_3__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(jm_getBufferedImageArray_0(l_imageProcessorInput))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImage = 0
        l_index = 0
        jfirst_N75654 = 1
        Repeat
            If (Not jfirst_N75654) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N75654 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_bufferedImage = jr_aget(l_bufferedImageArray, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_3__uget_jTextField1(this), jr_strOfLong((jidiv(jm_getWidth_0(l_bufferedImage), 16) * 16)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_3__uget_jTextField2(this), jr_strOfLong((jidiv(jm_getHeight_0(l_bufferedImage), 16) * 16)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(jm_getParent_0(ResizeImageJPanel_3__uget_jouter(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(ResizeImageJPanel_3__uget_commonStrings(this)), this, jgetf_RUN(ResizeImageJPanel_3__uget_commonStrings(this)), l_e)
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
; jclass ResizeImageJPanel_4 extends Thread
; jfield ResizeImageJPanel_4 jouter
; jouter ResizeImageJPanel_4 ResizeImageJPanel
Function ResizeImageJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_4, jsize_ResizeImageJPanel_4)
    ResizeImageJPanel_4__uset_jouter(this, p_jouter)
    Thread__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_4__m_run_0%(this%)
    Local l_logUtil%, l_imageProcessorInput%, l_size%, l_bufferedImageArray%, l_bufferedImage%
    Local l_index%, jfirst_N76389%, jt_0%, l_e%
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_imageProcessorInput = jm_getImageProcessorInput_0(ResizeImageJPanel_4__uget_jouter(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(jm_getBufferedImageArray_0(l_imageProcessorInput))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jm_getBufferedImageArray_0(l_imageProcessorInput)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImage = 0
        l_index = 0
        jfirst_N76389 = 1
        Repeat
            If (Not jfirst_N76389) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76389 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_bufferedImage = jr_aget(l_bufferedImageArray, 0)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_4__uget_jTextField1(this), jr_strOfLong(((((jidiv(jm_getWidth_0(l_bufferedImage), 16)) + 1)) * 16)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setText_1__hS(ResizeImageJPanel_4__uget_jTextField2(this), jr_strOfLong(((((jidiv(jm_getHeight_0(l_bufferedImage), 16)) + 1)) * 16)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_repaint_0(jm_getParent_0(ResizeImageJPanel_4__uget_jouter(this)))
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
        jm_put_4__hSOSU(l_logUtil, jgetf_EXCEPTION(ResizeImageJPanel_4__uget_commonStrings(this)), this, jgetf_RUN(ResizeImageJPanel_4__uget_commonStrings(this)), l_e)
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
; jclass ResizeImageJPanel_5 extends ActionListener
; jfield ResizeImageJPanel_5 jouter
; jouter ResizeImageJPanel_5 ResizeImageJPanel
Function ResizeImageJPanel_5__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_5, jsize_ResizeImageJPanel_5)
    ResizeImageJPanel_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ResizeImageJPanel_5__u_aboveJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ResizeImageJPanel_6 extends ActionListener
; jfield ResizeImageJPanel_6 jouter
; jouter ResizeImageJPanel_6 ResizeImageJPanel
Function ResizeImageJPanel_6__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_6, jsize_ResizeImageJPanel_6)
    ResizeImageJPanel_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ResizeImageJPanel_6__u_updateJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ResizeImageJPanel_7 extends ActionListener
; jfield ResizeImageJPanel_7 jouter
; jouter ResizeImageJPanel_7 ResizeImageJPanel
Function ResizeImageJPanel_7__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_7, jsize_ResizeImageJPanel_7)
    ResizeImageJPanel_7__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_7__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ResizeImageJPanel_7__u_adjustFor16AboveJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ResizeImageJPanel_8 extends ActionListener
; jfield ResizeImageJPanel_8 jouter
; jouter ResizeImageJPanel_8 ResizeImageJPanel
Function ResizeImageJPanel_8__clinit%()
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizeImageJPanel_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ResizeImageJPanel_8, jsize_ResizeImageJPanel_8)
    ResizeImageJPanel_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ResizeImageJPanel_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizeImageJPanel_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ResizeImageJPanel_8__u_adjustFor16BelowJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_06933067aafd4842 "Update"
; jstr jls_136ad854cf690249 "Adjust for 16 Below"
; jstr jls_177c42824c6de5db "Found Alpha Channel In Result"
; jstr jls_48ccf48dcf2218a4 "Width:"
; jstr jls_7b900cd4899cc8d2 "Item 4"
; jstr jls_9037eb67f340ba28 "there is no Alpha channel!!!!!!!!!"
; jstr jls_9eda28f01813fcf6 "Item 2"
; jstr jls_af9a04b78e1f3c42 "Percent:"
; jstr jls_b6ec7abeb6ae29cc "Process"
; jstr jls_b984de531d3a3e6e "Alpha channel found !"
; jstr jls_d3e6f49e27b9de20 "-1.000000"
; jstr jls_d70a0df8685f2b97 "Adjust for 16 Above"
; jstr jls_da9913064cb19872 "No Alpha Channel In Result"
; jstr jls_db485602173cbb30 "Item 3"
; jstr jls_e933dc24fb245d86 "Height:"
; jstr jls_f59e6f3afd2a3b47 "Item 1"

