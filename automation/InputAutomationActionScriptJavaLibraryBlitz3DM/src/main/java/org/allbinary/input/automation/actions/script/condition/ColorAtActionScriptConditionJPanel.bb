; jpackage org.allbinary.input.automation.actions.script.condition
; jclass ColorAtActionScriptConditionJPanel extends JPanel
; jfield ColorAtActionScriptConditionJPanel logUtil commonStrings colorAtActionScriptConditionInterface blueJLabel colorAtActionJButton colorAtActionJDialog colorAtXJTextField colorAtYJTextField colorRangeJLabel greenJLabel jLabel1 locationJLabel maxBlueJTextField maxGreenJTextField maxJLabel maxRedJTextField minBlueJTextField minGreenJTextField minJLabel minRedJTextField okJButton redJLabel titleJLabel xJLabel yJLabel
Global ColorAtActionScriptConditionJPanel__sinit% = 0
Function ColorAtActionScriptConditionJPanel__clinit%()
    If (ColorAtActionScriptConditionJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__initFields%(this%)
    ColorAtActionScriptConditionJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__init_1%(this%, p_colorAtActionScriptConditionInterface%)
    Local l_colorAtActionScriptConditionInterface%
    l_colorAtActionScriptConditionInterface = p_colorAtActionScriptConditionInterface
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__initFields(this)
    jm_putF_3__hSOS(ColorAtActionScriptConditionJPanel__uget_logUtil(this), jgetf_START(ColorAtActionScriptConditionJPanel__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ColorAtActionScriptConditionJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_colorAtActionScriptConditionInterface(this, l_colorAtActionScriptConditionInterface)
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__new_1%(p_colorAtActionScriptConditionInterface%)
    Local this%
    ColorAtActionScriptConditionJPanel__clinit()
    this = jnew(jcid_ColorAtActionScriptConditionJPanel, jsize_ColorAtActionScriptConditionJPanel)
    ColorAtActionScriptConditionJPanel__init_1(this, p_colorAtActionScriptConditionInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_set_0%(this%)
    Local l_colorRangeInterface%
    l_colorRangeInterface = jm_getColorRangeInterface_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinRedJTextField_0(this), jr_strOfLong(jm_getMinRed_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxRedJTextField_0(this), jr_strOfLong(jm_getMaxRed_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinGreenJTextField_0(this), jr_strOfLong(jm_getMinGreen_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxGreenJTextField_0(this), jr_strOfLong(jm_getMaxGreen_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinBlueJTextField_0(this), jr_strOfLong(jm_getMinBlue_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxBlueJTextField_0(this), jr_strOfLong(jm_getMaxBlue_0(l_colorRangeInterface)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getColorAtXJTextField_0(this), jr_strOfLong(jgetf_x(jm_getPoint_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getColorAtYJTextField_0(this), jr_strOfLong(jgetf_y(jm_getPoint_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_log_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_update_0%(this%)
    Local l_colorRangeInterface%, l_xString%, jt_0%, l_yString%, jt_1%
    l_colorRangeInterface = jm_getColorRangeInterface_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinRed_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMinRedJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxRed_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMaxRedJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinGreen_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMinGreenJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxGreen_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMaxGreenJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinBlue_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMinBlueJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxBlue_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__s_valueOf_1__hU(jm_getText_0(jm_getMaxBlueJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_xString = jm_getText_0(jm_getColorAtXJTextField_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_xString) = 0)
    If jt_0 Then
        jt_0 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), l_xString) <> 0)
    EndIf
    If jt_0 Then
        jsetf_x(jm_getPoint_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this)), Integer__s_parseInt_1__hS(l_xString))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_yString = jm_getText_0(jm_getColorAtYJTextField_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_yString) = 0)
    If jt_1 Then
        jt_1 = (jm_isNumber_1__hS(StringValidationUtil__s_getInstance_0(), l_yString) <> 0)
    EndIf
    If jt_1 Then
        jsetf_y(jm_getPoint_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this)), Integer__s_parseInt_1__hS(l_xString))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_log_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionScriptConditionInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getColorAtXJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setColorAtXJTextField_1__pO%(this%, p_colorAtXJTextField%)
    Local l_colorAtXJTextField%
    l_colorAtXJTextField = p_colorAtXJTextField
    ColorAtActionScriptConditionJPanel__uset_colorAtXJTextField(this, l_colorAtXJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getColorAtYJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setColorAtYJTextField_1__pO%(this%, p_colorAtYJTextField%)
    Local l_colorAtYJTextField%
    l_colorAtYJTextField = p_colorAtYJTextField
    ColorAtActionScriptConditionJPanel__uset_colorAtYJTextField(this, l_colorAtYJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMaxBlueJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMaxBlueJTextField_1__pO%(this%, p_maxBlueJTextField%)
    Local l_maxBlueJTextField%
    l_maxBlueJTextField = p_maxBlueJTextField
    ColorAtActionScriptConditionJPanel__uset_maxBlueJTextField(this, l_maxBlueJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMaxGreenJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMaxGreenJTextField_1__pO%(this%, p_maxGreenJTextField%)
    Local l_maxGreenJTextField%
    l_maxGreenJTextField = p_maxGreenJTextField
    ColorAtActionScriptConditionJPanel__uset_maxGreenJTextField(this, l_maxGreenJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMaxRedJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_maxRedJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMaxRedJTextField_1__pO%(this%, p_maxRedJTextField%)
    Local l_maxRedJTextField%
    l_maxRedJTextField = p_maxRedJTextField
    ColorAtActionScriptConditionJPanel__uset_maxRedJTextField(this, l_maxRedJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMinBlueJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_minBlueJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMinBlueJTextField_1__pO%(this%, p_minBlueJTextField%)
    Local l_minBlueJTextField%
    l_minBlueJTextField = p_minBlueJTextField
    ColorAtActionScriptConditionJPanel__uset_minBlueJTextField(this, l_minBlueJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMinGreenJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_minGreenJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMinGreenJTextField_1__pO%(this%, p_minGreenJTextField%)
    Local l_minGreenJTextField%
    l_minGreenJTextField = p_minGreenJTextField
    ColorAtActionScriptConditionJPanel__uset_minGreenJTextField(this, l_minGreenJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getMinRedJTextField_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_minRedJTextField(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setMinRedJTextField_1__pO%(this%, p_minRedJTextField%)
    Local l_minRedJTextField%
    l_minRedJTextField = p_minRedJTextField
    ColorAtActionScriptConditionJPanel__uset_minRedJTextField(this, l_minRedJTextField)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getYJLabel_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_yJLabel(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setYJLabel_1__pO%(this%, p_yJLabel%)
    Local l_yJLabel%
    l_yJLabel = p_yJLabel
    ColorAtActionScriptConditionJPanel__uset_yJLabel(this, l_yJLabel)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_getColorAtActionJDialog_0%(this%)
    Return ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog(this)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_setColorAtActionJDialog_1__pO%(this%, p_colorAtActionJDialog%)
    Local l_colorAtActionJDialog%
    l_colorAtActionJDialog = p_colorAtActionJDialog
    ColorAtActionScriptConditionJPanel__uset_colorAtActionJDialog(this, l_colorAtActionJDialog)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_initComponents_0%(this%)
    Local l_colorAtActionJDialogLayout%, l_layout%
    ColorAtActionScriptConditionJPanel__uset_colorAtActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_locationJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_colorAtXJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_xJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_yJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_colorAtYJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_colorRangeJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_redJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_minJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_maxJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_greenJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_blueJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_minRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_maxRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_maxGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_minBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_maxBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_minGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_colorAtActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog(this), Dimension__new_2(350, 250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_titleJLabel(this), jr_str(jls_8d16874d0c819ada))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_locationJLabel(this), jr_str(jls_be9469719aa6efa2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_xJLabel(this), jr_str(jls_c60e6a272e58e79c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_yJLabel(this), jr_str(jls_b2bc8fd7945814bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel(this), jr_str(jls_10d26ecc50487051))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_redJLabel(this), jr_str(jls_b080610d186d87b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_minJLabel(this), jr_str(jls_a1d0ec6d56f8833a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_maxJLabel(this), jr_str(jls_8321e79c278ec510))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_greenJLabel(this), jr_str(jls_7ccb875ea3b9e08e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_blueJLabel(this), jr_str(jls_ee928e5f3f8e3107))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ColorAtActionScriptConditionJPanel__uget_okJButton(this), ColorAtActionScriptConditionJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorAtActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(ColorAtActionScriptConditionJPanel__uget_colorAtActionJDialog(this)), l_colorAtActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_colorAtActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout)), jm_addGroup_2__hUU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addGap_3__hIII(jm_addGroup_1__hU(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), jm_addGroup_1__hU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_TRAILING(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_okJButton(this)), jm_addGap_3__hIII(jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), jm_addGroup_2__hUU(jm_addGroup_1__hU(jm_createParallelGroup_2__hUZ(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment()), 0), jm_addGap_3__hIII(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_blueJLabel(this)), ColorAtActionScriptConditionJPanel__uget_greenJLabel(this)), ColorAtActionScriptConditionJPanel__uget_redJLabel(this)), ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel(this))), 29, 29, 29)), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addPreferredGap_3__hUUI(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), ColorAtActionScriptConditionJPanel__uget_locationJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_xJLabel(this)), 18, 18, 18))), jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_addComponent_5__hOUUUI(jm_addComponent_4__hOUII(jm_addComponent_4__hOUII(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_minBlueJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 40, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_minGreenJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 40, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_minJLabel(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_minRedJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 40, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField(this), GroupLayout__sget_DEFAULT_SIZE(), 40, Short__sget_MAX_VALUE())), 16, 16, 16))), 6, 6, 6), ColorAtActionScriptConditionJPanel__uget_yJLabel(this)), 24, 24, 24), jm_addComponent_5__hOUUII(jm_addGroup_2__hUU(jm_addComponent_5__hOUUUI(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_TRAILING(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_maxJLabel(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), jgetf_LEADING(GroupLayout__sget_Alignment()), jm_addGroup_1__hU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), 1, 1, 1), jm_addComponent_5__hOUUIU(jm_addComponent_5__hOUUII(jm_addComponent_2__hOU(jm_createParallelGroup_2__hUZ(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment()), 0), ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_maxRedJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 43, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField(this), jgetf_TRAILING(GroupLayout__sget_Alignment()), GroupLayout__sget_PREFERRED_SIZE(), 43, GroupLayout__sget_PREFERRED_SIZE()))), ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField(this), jgetf_LEADING(GroupLayout__sget_Alignment()), GroupLayout__sget_DEFAULT_SIZE(), 44, Short__sget_MAX_VALUE())), 22, 22, 22)), jgetf_TRAILING(GroupLayout__sget_Alignment()), jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), ColorAtActionScriptConditionJPanel__uget_titleJLabel(this)), 33, 33, 33)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_colorAtActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addContainerGap_0(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout)), ColorAtActionScriptConditionJPanel__uget_titleJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUII(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addPreferredGap_1__hU(jm_addGroup_1__hU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), 15, 15, 15), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_xJLabel(this)), ColorAtActionScriptConditionJPanel__uget_locationJLabel(this)), ColorAtActionScriptConditionJPanel__uget_colorAtXJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ColorAtActionScriptConditionJPanel__uget_yJLabel(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_minJLabel(this)), ColorAtActionScriptConditionJPanel__uget_colorRangeJLabel(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_1__hO(jm_addComponent_4__hOUUU(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_minRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), ColorAtActionScriptConditionJPanel__uget_redJLabel(this))), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_greenJLabel(this)), ColorAtActionScriptConditionJPanel__uget_minGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), jm_addComponent_4__hOUUU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_colorAtActionJDialogLayout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_blueJLabel(this)), ColorAtActionScriptConditionJPanel__uget_minBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE())), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 17, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_okJButton(this))), jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUUU(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_colorAtActionJDialogLayout), 14, 14, 14), ColorAtActionScriptConditionJPanel__uget_colorAtYJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ColorAtActionScriptConditionJPanel__uget_maxJLabel(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ColorAtActionScriptConditionJPanel__uget_maxRedJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ColorAtActionScriptConditionJPanel__uget_maxGreenJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ColorAtActionScriptConditionJPanel__uget_maxBlueJTextField(this), GroupLayout__sget_PREFERRED_SIZE(), GroupLayout__sget_DEFAULT_SIZE(), GroupLayout__sget_PREFERRED_SIZE()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel__u_setPreferredSize_1__hO(this, Dimension__new_2(100, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton(this), jr_str(jls_7dce122004969d56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton(this), ColorAtActionScriptConditionJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ColorAtActionScriptConditionJPanel__uget_jLabel1(this), jr_str(jls_93ad5a2f4e4c315e))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), ColorAtActionScriptConditionJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), 15, Short__sget_MAX_VALUE()), ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ColorAtActionScriptConditionJPanel__uget_jLabel1(this)), ColorAtActionScriptConditionJPanel__uget_colorAtActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVisible_1__hZ(jm_getColorAtActionJDialog_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel__m_colorAtActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(jm_getColorAtActionJDialog_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ColorAtActionScriptConditionJPanel_1 extends ActionListener
; jfield ColorAtActionScriptConditionJPanel_1 jouter
; jouter ColorAtActionScriptConditionJPanel_1 ColorAtActionScriptConditionJPanel
Function ColorAtActionScriptConditionJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ColorAtActionScriptConditionJPanel_1, jsize_ColorAtActionScriptConditionJPanel_1)
    ColorAtActionScriptConditionJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ColorAtActionScriptConditionJPanel_1__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ColorAtActionScriptConditionJPanel_2 extends ActionListener
; jfield ColorAtActionScriptConditionJPanel_2 jouter
; jouter ColorAtActionScriptConditionJPanel_2 ColorAtActionScriptConditionJPanel
Function ColorAtActionScriptConditionJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ColorAtActionScriptConditionJPanel_2, jsize_ColorAtActionScriptConditionJPanel_2)
    ColorAtActionScriptConditionJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorAtActionScriptConditionJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorAtActionScriptConditionJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ColorAtActionScriptConditionJPanel_2__u_colorAtActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_10d26ecc50487051 "Color Range"
; jstr jls_7ccb875ea3b9e08e "Green:"
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_8321e79c278ec510 "Maximum"
; jstr jls_8d16874d0c819ada "              Color At Action Options            "
; jstr jls_93ad5a2f4e4c315e "Color At:"
; jstr jls_a1d0ec6d56f8833a "Minimum"
; jstr jls_b080610d186d87b4 "Red:"
; jstr jls_b2bc8fd7945814bd "Y:"
; jstr jls_be9469719aa6efa2 "Location:"
; jstr jls_c60e6a272e58e79c "X:"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_ee928e5f3f8e3107 "Blue:"

