; jpackage org.allbinary.image.gui
; jclass ImageAnalysisResultsJPanel extends JPanel
; jfield ImageAnalysisResultsJPanel avgBlueJTextField avgGreenJTextField avgRedJTextField jComboBox1 jLabel1 jLabel10 jLabel11 jLabel12 jLabel13 jLabel2 jLabel3 jLabel4 jLabel5 jLabel6 jLabel7 jLabel8 jLabel9 matchingPixelsJTextField maxBlueJTextField maxGreenJTextField maxRedJTextField minBlueJTextField minGreenJTextField minRedJTextField percentMatchingJTextField totalPixelsJTextField
Global ImageAnalysisResultsJPanel__sinit% = 0
Function ImageAnalysisResultsJPanel__clinit%()
    If (ImageAnalysisResultsJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ImageAnalysisResultsJPanel__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageAnalysisResultsJPanel__init_1%(this%, p_imageAnalysisResultsArray%)
    Local l_imageAnalysisResultsArray%, l_imageAnalysisResults%
    l_imageAnalysisResultsArray = p_imageAnalysisResultsArray
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageAnalysisResults = jr_aget(l_imageAnalysisResultsArray, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_updateImageColorRangeResults_1__hO(this, l_imageAnalysisResults)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnalysisResultsJPanel__new_1%(p_imageAnalysisResultsArray%)
    Local this%
    ImageAnalysisResultsJPanel__clinit()
    this = jnew(jcid_ImageAnalysisResultsJPanel, jsize_ImageAnalysisResultsJPanel)
    ImageAnalysisResultsJPanel__init_1(this, p_imageAnalysisResultsArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageAnalysisResultsJPanel__m_initComponents_0%(this%)
    Local jt_0%, jt_1%, l_layout%
    ImageAnalysisResultsJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel2(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel3(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_percentMatchingJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_totalPixelsJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_matchingPixelsJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jComboBox1(this, JComboBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel4(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel5(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel6(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel7(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_avgRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_avgGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_avgBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_minGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel8(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel9(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel10(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_minRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_minBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel11(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel12(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_jLabel13(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_maxRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_maxGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResultsJPanel__uset_maxBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel1(this), jr_str(jls_3104364f639253ab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel2(this), jr_str(jls_702b1116e37df20c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel3(this), jr_str(jls_adc26665ee45c3eb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_percentMatchingJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_totalPixelsJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = ImageAnalysisResultsJPanel__uget_jComboBox1(this)
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, jgetf_ONE(CommonPhoneStrings__s_getInstance_0()))
    jm_setModel_1__hO(jt_1, DefaultComboBoxModel__new_1(jt_0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEnabled_1__hZ(ImageAnalysisResultsJPanel__uget_jComboBox1(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel4(this), jr_str(jls_461900b74731e073))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel5(this), jr_str(jls_eb38e731102ac5a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel6(this), jr_str(jls_a87df944efa18cfd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel7(this), jr_str(jls_3f1726f671e6515b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_avgRedJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_avgGreenJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_avgBlueJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_minGreenJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel8(this), jr_str(jls_f6d7b0e2256ec268))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel9(this), jr_str(jls_9ef4da71491923d6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel10(this), jr_str(jls_cbe6947c36f9fb48))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_minRedJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_minBlueJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel11(this), jr_str(jls_5933f10f8c6b7fbd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel12(this), jr_str(jls_a1b96b960216a7cc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_jLabel13(this), jr_str(jls_8d641e47d3736ccf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_maxRedJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_maxGreenJTextField(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setEditable_1__hZ(ImageAnalysisResultsJPanel__uget_maxBlueJTextField(this), 0)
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_2__hII(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_layout)), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel3(this)), ImageAnalysisResultsJPanel__uget_jLabel2(this)), ImageAnalysisResultsJPanel__uget_jLabel1(this)), ImageAnalysisResultsJPanel__uget_jLabel5(this)), ImageAnalysisResultsJPanel__uget_jLabel6(this)), ImageAnalysisResultsJPanel__uget_jLabel7(this)), ImageAnalysisResultsJPanel__uget_jLabel4(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_4__hOUIU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jComboBox1(this), GroupLayout__sget_PREFERRED_SIZE(), 81, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_avgBlueJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE()), ImageAnalysisResultsJPanel__uget_avgGreenJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE()), ImageAnalysisResultsJPanel__uget_avgRedJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE()), ImageAnalysisResultsJPanel__uget_totalPixelsJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE()), ImageAnalysisResultsJPanel__uget_percentMatchingJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE()), ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 81, Short__sget_MAX_VALUE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel12(this)), ImageAnalysisResultsJPanel__uget_jLabel13(this)), ImageAnalysisResultsJPanel__uget_jLabel8(this)), ImageAnalysisResultsJPanel__uget_jLabel9(this)), ImageAnalysisResultsJPanel__uget_jLabel10(this)), ImageAnalysisResultsJPanel__uget_jLabel11(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUIU(jm_addComponent_4__hOUIU(jm_addComponent_4__hOUIU(jm_addComponent_4__hOUIU(jm_addComponent_4__hOUIU(jm_addComponent_4__hOUIU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_minRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_maxGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_minGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_minBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_maxRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_maxBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), 82, GroupLayout__sget_PREFERRED_SIZE())), 18, Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_layout), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel4(this)), ImageAnalysisResultsJPanel__uget_jComboBox1(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel1(this)), ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel8(this)), ImageAnalysisResultsJPanel__uget_minRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel2(this)), ImageAnalysisResultsJPanel__uget_totalPixelsJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel9(this)), ImageAnalysisResultsJPanel__uget_minGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel3(this)), ImageAnalysisResultsJPanel__uget_percentMatchingJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel10(this)), ImageAnalysisResultsJPanel__uget_minBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel5(this)), ImageAnalysisResultsJPanel__uget_avgRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel11(this)), ImageAnalysisResultsJPanel__uget_maxRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel6(this)), ImageAnalysisResultsJPanel__uget_avgGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_maxGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel12(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageAnalysisResultsJPanel__uget_jLabel7(this)), ImageAnalysisResultsJPanel__uget_avgBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ImageAnalysisResultsJPanel__uget_jLabel13(this)), ImageAnalysisResultsJPanel__uget_maxBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnalysisResultsJPanel__m_updateImageColorRangeResults_1__pO%(this%, p_imageAnalysisResults%)
    Local l_imageAnalysisResults%, l_imageColorRangeResults%, l_imageColorResults%
    l_imageAnalysisResults = p_imageAnalysisResults
    l_imageColorRangeResults = jm_getImageColorRangeResults_0(l_imageAnalysisResults)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_matchingPixelsJTextField(this), jm_toString_0(Long__new_1(jm_getMatchingPixelsChecked_0(l_imageColorRangeResults))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_totalPixelsJTextField(this), jm_toString_0(Long__new_1(jm_getTotalPixelsChecked_0(l_imageColorRangeResults))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_percentMatchingJTextField(this), jm_toString_0(Float__new_1(jm_getPercent_0(l_imageColorRangeResults))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageColorResults = jm_getImageColorResults_0(l_imageAnalysisResults)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_avgRedJTextField(this), jm_toString_0(Float__new_1(jm_getAvgRed_0(jm_getColorAverage_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_avgGreenJTextField(this), jm_toString_0(Float__new_1(jm_getAvgGreen_0(jm_getColorAverage_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_avgBlueJTextField(this), jm_toString_0(Float__new_1(jm_getAvgBlue_0(jm_getColorAverage_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_minRedJTextField(this), jm_toString_0(Long__new_1(jm_getMinRed_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_minGreenJTextField(this), jm_toString_0(Long__new_1(jm_getMinGreen_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_minBlueJTextField(this), jm_toString_0(Long__new_1(jm_getMinBlue_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_maxRedJTextField(this), jm_toString_0(Long__new_1(jm_getMaxRed_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_maxGreenJTextField(this), jm_toString_0(Long__new_1(jm_getMaxGreen_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageAnalysisResultsJPanel__uget_maxBlueJTextField(this), jm_toString_0(Long__new_1(jm_getMaxBlue_0(jm_getColorRange_0(l_imageColorResults)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3104364f639253ab "Matching Pixels:"
; jstr jls_3f1726f671e6515b "Average Blue:"
; jstr jls_461900b74731e073 "Image:"
; jstr jls_5933f10f8c6b7fbd "Max Red:"
; jstr jls_702b1116e37df20c "Total Pixels:"
; jstr jls_8d641e47d3736ccf "Max Blue:"
; jstr jls_9ef4da71491923d6 "Min Green:"
; jstr jls_a1b96b960216a7cc "Max Green:"
; jstr jls_a87df944efa18cfd "Average Green:"
; jstr jls_adc26665ee45c3eb "Percent Matching:"
; jstr jls_cbe6947c36f9fb48 "Min Blue:"
; jstr jls_eb38e731102ac5a6 "Average Red:"
; jstr jls_f6d7b0e2256ec268 "Min Red:"

