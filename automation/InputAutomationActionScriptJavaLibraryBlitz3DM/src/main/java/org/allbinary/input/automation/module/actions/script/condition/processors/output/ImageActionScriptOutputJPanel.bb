; jpackage org.allbinary.input.automation.module.actions.script.condition.processors.output
; jclass ImageActionScriptOutputJPanel extends JPanel
; jfield ImageActionScriptOutputJPanel logUtil commonStrings capturedImageActionScriptOutputInterface capturedImageActionJButton capturedImageActionJDialog displayJCheckBox itemTypesJList jLabel1 jScrollPane1 okJButton saveJCheckBox titleJLabel
Global ImageActionScriptOutputJPanel__sinit% = 0
Function ImageActionScriptOutputJPanel__clinit%()
    If (ImageActionScriptOutputJPanel__sinit <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__initFields%(this%)
    ImageActionScriptOutputJPanel__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__init_1%(this%, p_capturedImageActionScriptOutputInterface%)
    Local l_capturedImageActionScriptOutputInterface%
    l_capturedImageActionScriptOutputInterface = p_capturedImageActionScriptOutputInterface
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__initFields(this)
    jm_putF_3__hSOS(ImageActionScriptOutputJPanel__uget_logUtil(this), jgetf_START(ImageActionScriptOutputJPanel__uget_commonStrings(this)), this, jgetf_CONSTRUCTOR(ImageActionScriptOutputJPanel__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_capturedImageActionScriptOutputInterface(this, l_capturedImageActionScriptOutputInterface)
    jm_set_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__new_1%(p_capturedImageActionScriptOutputInterface%)
    Local this%
    ImageActionScriptOutputJPanel__clinit()
    this = jnew(jcid_ImageActionScriptOutputJPanel, jsize_ImageActionScriptOutputJPanel)
    ImageActionScriptOutputJPanel__init_1(this, p_capturedImageActionScriptOutputInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_set_0%(this%)
    Local l_imageTypes%, l_vector%, l_selectedArray%, l_size%, l_index%, jfirst_N69214%, l_imageType%
    Local jt_0%, jt_1%
    jm_setImageTypeJlistModel_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageTypes = jm_getImageTypes_0(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = jm_getVector_0(l_imageTypes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_selectedArray = jr_newArray(jm_size_0(l_vector))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69214 = 1
    Repeat
        If (Not jfirst_N69214) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69214 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_imageType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = l_selectedArray
        jt_0 = l_index
        l_index = l_index + 1
        jr_aset(jt_1, jt_0, jm_getIndex_0(l_imageType))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSelectedIndices_1__hA(ImageActionScriptOutputJPanel__uget_itemTypesJList(this), l_selectedArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSaved_0(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this)) <> 0) Then
        jm_setSelected_1__hZ(ImageActionScriptOutputJPanel__uget_saveJCheckBox(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isSaved_0(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this)) <> 0) Then
        jm_setSelected_1__hZ(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_log_0(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_update_0%(this%)
    Local l_anyType%, l_imageTypes%
    l_anyType = jm_getSelectedValues_0(ImageActionScriptOutputJPanel__uget_itemTypesJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageTypes = ImageTypes__s_valueOf_1__hA(l_anyType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setImageTypes_1__hO(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this), l_imageTypes)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isSelected_0(ImageActionScriptOutputJPanel__uget_saveJCheckBox(this)) <> 0) Then
        jm_setSaved_1__hZ(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setSaved_1__hZ(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_isSelected_0(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this)) <> 0) Then
        jm_setDisplay_1__hZ(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this), 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_setDisplay_1__hZ(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this), 0)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_log_0(ImageActionScriptOutputJPanel__uget_capturedImageActionScriptOutputInterface(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_setImageTypeJlistModel_0%(this%)
    Local l_defaultListModel%, l_vector%, l_size%, l_index%, jfirst_N70115%, l_imageType%
    l_defaultListModel = DefaultListModel__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_vector = InputImageType__s_getAllAsVector_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_vector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N70115 = 1
    Repeat
        If (Not jfirst_N70115) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70115 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_imageType = jm_get_1__hI(l_vector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addElement_1__hS(l_defaultListModel, jm_getName_0(l_imageType))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(ImageActionScriptOutputJPanel__uget_itemTypesJList(this), l_defaultListModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_getCapturedImageActionJDialog_0%(this%)
    Return ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog(this)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_setCapturedImageActionJDialog_1__pO%(this%, p_capturedImageActionJDialog%)
    Local l_capturedImageActionJDialog%
    l_capturedImageActionJDialog = p_capturedImageActionJDialog
    ImageActionScriptOutputJPanel__uset_capturedImageActionJDialog(this, l_capturedImageActionJDialog)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_initComponents_0%(this%)
    Local l_capturedImageActionJDialogLayout%, l_layout%
    ImageActionScriptOutputJPanel__uset_capturedImageActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_saveJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_displayJCheckBox(this, JCheckBox__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_jScrollPane1(this, JScrollPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_itemTypesJList(this, JList__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_capturedImageActionJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__uset_jLabel1(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog(this), Dimension__new_2(250, 250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_titleJLabel(this), jr_str(jls_c2e94bdf3f3d2708))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageActionScriptOutputJPanel__uget_okJButton(this), ImageActionScriptOutputJPanel_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_saveJCheckBox(this), jr_str(jls_01e1464a8f77e1d8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(ImageActionScriptOutputJPanel__uget_saveJCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(ImageActionScriptOutputJPanel__uget_saveJCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this), jr_str(jls_b9987a246a537f4f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBorder_1__hU(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this), BorderFactory__s_createEmptyBorder_4__hIIII(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMargin_1__hO(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this), Insets__new_4(0, 0, 0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageActionScriptOutputJPanel__uget_displayJCheckBox(this), ImageActionScriptOutputJPanel_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setModel_1__hO(ImageActionScriptOutputJPanel__uget_itemTypesJList(this), ImageActionScriptOutputJPanel_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setViewportView_1__hO(ImageActionScriptOutputJPanel__uget_jScrollPane1(this), ImageActionScriptOutputJPanel__uget_itemTypesJList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_capturedImageActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(ImageActionScriptOutputJPanel__uget_capturedImageActionJDialog(this)), l_capturedImageActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_capturedImageActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_capturedImageActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addGroup_1__hU(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_capturedImageActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout), 61, 61, 61), ImageActionScriptOutputJPanel__uget_titleJLabel(this))), jm_addGroup_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout)), jm_addGroup_1__hU(jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_capturedImageActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_2__hOU(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_capturedImageActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), ImageActionScriptOutputJPanel__uget_displayJCheckBox(this)), ImageActionScriptOutputJPanel__uget_saveJCheckBox(this), jgetf_TRAILING(GroupLayout__sget_Alignment()))), jm_addComponent_1__hO(jm_addGap_3__hIII(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout), 84, 84, 84), ImageActionScriptOutputJPanel__uget_okJButton(this))))), jm_addComponent_4__hOUII(jm_addContainerGap_0(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout)), ImageActionScriptOutputJPanel__uget_jScrollPane1(this), GroupLayout__sget_DEFAULT_SIZE(), 216, Short__sget_MAX_VALUE()))))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_capturedImageActionJDialogLayout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_capturedImageActionJDialogLayout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addContainerGap_0(jm_addComponent_1__hO(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_1__hO(jm_addPreferredGap_1__hU(jm_addComponent_4__hOUII(jm_addGap_3__hIII(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_capturedImageActionJDialogLayout), ImageActionScriptOutputJPanel__uget_titleJLabel(this)), 5, 5, 5), ImageActionScriptOutputJPanel__uget_jScrollPane1(this), GroupLayout__sget_DEFAULT_SIZE(), 105, Short__sget_MAX_VALUE()), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageActionScriptOutputJPanel__uget_saveJCheckBox(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement())), ImageActionScriptOutputJPanel__uget_displayJCheckBox(this)), 9, 9, 9), ImageActionScriptOutputJPanel__uget_okJButton(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel__u_setMinimumSize_1__hO(this, Dimension__new_2(100, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_capturedImageActionJButton(this), jr_str(jls_7dce122004969d56))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageActionScriptOutputJPanel__uget_capturedImageActionJButton(this), ImageActionScriptOutputJPanel_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageActionScriptOutputJPanel__uget_jLabel1(this), jr_str(jls_5f2157751b9ded06))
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
    jm_setHorizontalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addPreferredGap_3__hUUI(jm_addComponent_1__hO(jm_createSequentialGroup_0(l_layout), ImageActionScriptOutputJPanel__uget_jLabel1(this)), jgetf_RELATED(LayoutStyle__sget_ComponentPlacement()), GroupLayout__sget_DEFAULT_SIZE(), Short__sget_MAX_VALUE()), ImageActionScriptOutputJPanel__uget_capturedImageActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_layout, jm_addGroup_1__hU(jm_createParallelGroup_1__hU(l_layout, jgetf_LEADING(GroupLayout__sget_Alignment())), jm_addComponent_1__hO(jm_addComponent_1__hO(jm_createParallelGroup_1__hU(l_layout, jgetf_BASELINE(GroupLayout__sget_Alignment())), ImageActionScriptOutputJPanel__uget_jLabel1(this)), ImageActionScriptOutputJPanel__uget_capturedImageActionJButton(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_displayJCheckBoxActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_update_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVisible_1__hZ(jm_getCapturedImageActionJDialog_0(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel__m_capturedImageActionJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(jm_getCapturedImageActionJDialog_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageActionScriptOutputJPanel_1 extends ActionListener
; jfield ImageActionScriptOutputJPanel_1 jouter
; jouter ImageActionScriptOutputJPanel_1 ImageActionScriptOutputJPanel
Function ImageActionScriptOutputJPanel_1__clinit%()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageActionScriptOutputJPanel_1, jsize_ImageActionScriptOutputJPanel_1)
    ImageActionScriptOutputJPanel_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputJPanel_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageActionScriptOutputJPanel_1__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageActionScriptOutputJPanel_2 extends ActionListener
; jfield ImageActionScriptOutputJPanel_2 jouter
; jouter ImageActionScriptOutputJPanel_2 ImageActionScriptOutputJPanel
Function ImageActionScriptOutputJPanel_2__clinit%()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageActionScriptOutputJPanel_2, jsize_ImageActionScriptOutputJPanel_2)
    ImageActionScriptOutputJPanel_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputJPanel_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageActionScriptOutputJPanel_2__u_displayJCheckBoxActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageActionScriptOutputJPanel_3 extends AbstractListModel
; jfield ImageActionScriptOutputJPanel_3 jouter strings
; jouter ImageActionScriptOutputJPanel_3 ImageActionScriptOutputJPanel
Function ImageActionScriptOutputJPanel_3__clinit%()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_3__initFields%(this%)
    Local jt_0%, jt_1%
    jt_1 = this
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, jr_str(jls_f59e6f3afd2a3b47))
    jr_aput(jt_0, 1, jr_str(jls_9eda28f01813fcf6))
    jr_aput(jt_0, 2, jr_str(jls_db485602173cbb30))
    jr_aput(jt_0, 3, jr_str(jls_7b900cd4899cc8d2))
    jr_aput(jt_0, 4, jr_str(jls_75fa2337c55b341f))
    ImageActionScriptOutputJPanel_3__uset_strings(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageActionScriptOutputJPanel_3, jsize_ImageActionScriptOutputJPanel_3)
    ImageActionScriptOutputJPanel_3__uset_jouter(this, p_jouter)
    AbstractListModel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputJPanel_3__m_getSize_0%(this%)
    Return jr_alen(l_strings)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_3__m_getElementAt_1__pI%(this%, p_i%)
    Local l_i%
    l_i = p_i
    Return jr_aget(l_strings, l_i)
    Return 0
    Return 0
End Function
; jclass ImageActionScriptOutputJPanel_4 extends ActionListener
; jfield ImageActionScriptOutputJPanel_4 jouter
; jouter ImageActionScriptOutputJPanel_4 ImageActionScriptOutputJPanel
Function ImageActionScriptOutputJPanel_4__clinit%()
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageActionScriptOutputJPanel_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageActionScriptOutputJPanel_4, jsize_ImageActionScriptOutputJPanel_4)
    ImageActionScriptOutputJPanel_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageActionScriptOutputJPanel_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageActionScriptOutputJPanel_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageActionScriptOutputJPanel_4__u_capturedImageActionJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_01e1464a8f77e1d8 "Save To File"
; jstr jls_5f2157751b9ded06 "Capture Image:"
; jstr jls_75fa2337c55b341f "Item 5"
; jstr jls_7b900cd4899cc8d2 "Item 4"
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_9eda28f01813fcf6 "Item 2"
; jstr jls_b9987a246a537f4f "Display"
; jstr jls_c2e94bdf3f3d2708 "Image Output Options"
; jstr jls_db485602173cbb30 "Item 3"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_f59e6f3afd2a3b47 "Item 1"

