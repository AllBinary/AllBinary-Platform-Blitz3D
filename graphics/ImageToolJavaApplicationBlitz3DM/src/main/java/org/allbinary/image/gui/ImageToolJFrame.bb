; jpackage org.allbinary.image.gui
; jclass ImageToolJFrame extends JFrame implements FileJDialogListenerInterface
; jfield ImageToolJFrame logUtil commonStrings fileJDialog imageProcessorInput analysisActionJDialog analyzeJMenuItem blueJLabel colorRangeJLabel createStripImageJMenuItem fileJMenu generateSpriteSplitterMenuItem generateRotationMenuItem generateMirrorSpriteMenuItem generateRotationSpriteJMenuItem greenJLabel jPanel1 mainJMenuBar maxBlueJTextField maxGreenJTextField maxJLabel maxRedJTextField minBlueJTextField minGreenJTextField minJLabel minRedJTextField mirrorJMenuItem okJButton openImageJMenuItem processingJMenu redJLabel scaleImagesJMenuItem canvasImagesJMenuItem createIconImagesJMenuItem titleJLabel
Global ImageToolJFrame__sinit% = 0
Global ImageToolJFrame__sv_imageProcessorInputCompositeInterface% = 0
Function ImageToolJFrame__sget_imageProcessorInputCompositeInterface%()
    ImageToolJFrame__clinit()
    Return ImageToolJFrame__sv_imageProcessorInputCompositeInterface
    Return 0
End Function
Function ImageToolJFrame__sset_imageProcessorInputCompositeInterface%(v%)
    ImageToolJFrame__clinit()
    ImageToolJFrame__sv_imageProcessorInputCompositeInterface = v
    Return v
    Return 0
End Function
Function ImageToolJFrame__clinit%()
    If (ImageToolJFrame__sinit <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__sinit = 1
    JFrame__clinit()
    Return 0
    Return 0
End Function
Function ImageToolJFrame__initFields%(this%)
    ImageToolJFrame__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageToolJFrame__init_0%(this%)
    Local l_commonPhoneStrings%
    JFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonPhoneStrings = CommonPhoneStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_2__hII(this, 640, 480)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxRedJTextField_0(this), jr_str(jls_fe131d7f5a6b38b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxGreenJTextField_0(this), jr_str(jls_fe131d7f5a6b38b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMaxBlueJTextField_0(this), jr_str(jls_fe131d7f5a6b38b2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinRedJTextField_0(this), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinGreenJTextField_0(this), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(jm_getMinBlueJTextField_0(this), jgetf_ZERO(l_commonPhoneStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_fileJDialog(this, FileJDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addFinishedListener_1__hO(ImageToolJFrame__uget_fileJDialog(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageToolJFrame__new_0%()
    Local this%
    ImageToolJFrame__clinit()
    this = jnew(jcid_ImageToolJFrame, jsize_ImageToolJFrame)
    ImageToolJFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame__m_initComponents_0%(this%)
    Local l_analysisActionJDialogLayout%
    ImageToolJFrame__uset_analysisActionJDialog(this, JDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_titleJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_colorRangeJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_redJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_minJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_maxJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_greenJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_blueJLabel(this, JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_minRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_maxRedJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_maxGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_minBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_maxBlueJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_okJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_minGreenJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_mainJMenuBar(this, JMenuBar__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_fileJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_openImageJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_processingJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_analyzeJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_generateSpriteSplitterMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_generateRotationMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_generateMirrorSpriteMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_generateRotationSpriteJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_createStripImageJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_mirrorJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_scaleImagesJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_canvasImagesJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__uset_createIconImagesJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(ImageToolJFrame__uget_analysisActionJDialog(this), Dimension__new_2(350, 250))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_titleJLabel(this), jr_str(jls_8d16874d0c819ada))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_colorRangeJLabel(this), jr_str(jls_10d26ecc50487051))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_redJLabel(this), jr_str(jls_b080610d186d87b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_minJLabel(this), jr_str(jls_a1d0ec6d56f8833a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_maxJLabel(this), jr_str(jls_8321e79c278ec510))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_greenJLabel(this), jr_str(jls_7ccb875ea3b9e08e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_blueJLabel(this), jr_str(jls_ee928e5f3f8e3107))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_okJButton(this), jr_str(jls_e0aa021e21dddbd6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_okJButton(this), ImageToolJFrame_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_analysisActionJDialogLayout = GroupLayout__new_1(jm_getContentPane_0(ImageToolJFrame__uget_analysisActionJDialog(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(jm_getContentPane_0(ImageToolJFrame__uget_analysisActionJDialog(this)), l_analysisActionJDialogLayout)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setHorizontalGroup_1__hU(l_analysisActionJDialogLayout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hU(jm_addContainerGap_0(jm_createSequentialGroup_0(l_analysisActionJDialogLayout)), jm_add_2__hUU(jm_add_1__hU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_0(jm_add_1__hU(jm_addPreferredGap_1__hU(jm_add_1__hU(jm_add_3__hIII(jm_add_1__hU(jm_createSequentialGroup_0(l_analysisActionJDialogLayout), jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_blueJLabel(this)), ImageToolJFrame__uget_greenJLabel(this)), ImageToolJFrame__uget_redJLabel(this)), ImageToolJFrame__uget_colorRangeJLabel(this))), 29, 29, 29), jm_add_1__hU(jm_add_5__hUOUII(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_minJLabel(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 58, Short__sget_MAX_VALUE()), jm_add_2__hUO(jm_add_5__hUOUII(jm_add_2__hUO(jm_add_2__hUO(jm_createParallelGroup_2__hUZ(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 0), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_minBlueJTextField(this)), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_minGreenJTextField(this)), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_minRedJTextField(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 42, Short__sget_MAX_VALUE()), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_okJButton(this)))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), jm_add_5__hUOUII(jm_add_2__hUU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_addPreferredGap_3__hUII(jm_add_1__hU(jm_createSequentialGroup_0(l_analysisActionJDialogLayout), jm_add_2__hUU(jm_add_2__hUO(jm_createParallelGroup_2__hUZ(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 0), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_maxRedJTextField(this)), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_add_1__hU(jm_add_3__hIII(jm_createSequentialGroup_0(l_analysisActionJDialogLayout), 1, 1, 1), jm_add_4__hOUIU(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_maxBlueJTextField(this)), ImageToolJFrame__uget_maxGreenJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 43, jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))))))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop()))), 17, Short__sget_MAX_VALUE())), jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), ImageToolJFrame__uget_maxJLabel(this), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), 61, Short__sget_MAX_VALUE())))), jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jm_add_3__hIII(jm_add_1__hO(jm_createSequentialGroup_0(l_analysisActionJDialogLayout), ImageToolJFrame__uget_titleJLabel(this)), 25, 25, 25)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setVerticalGroup_1__hU(l_analysisActionJDialogLayout, jm_add_1__hU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_LEADING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), jm_addContainerGap_2__hUI(jm_add_1__hO(jm_add_3__hIII(jm_add_1__hU(jm_addPreferredGap_1__hU(jm_add_1__hU(jm_addPreferredGap_1__hU(jm_add_1__hU(jm_addPreferredGap_1__hU(jm_add_1__hU(jm_addPreferredGap_1__hU(jm_add_1__hO(jm_createSequentialGroup_0(l_analysisActionJDialogLayout), ImageToolJFrame__uget_titleJLabel(this)), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hO(jm_add_1__hO(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_minJLabel(this)), ImageToolJFrame__uget_colorRangeJLabel(this)), ImageToolJFrame__uget_maxJLabel(this))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hU(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_redJLabel(this)), jm_add_4__hOUUU(jm_add_4__hOUUU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_minRedJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_maxRedJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hU(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_greenJLabel(this)), jm_add_4__hOUUU(jm_add_4__hOUUU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_minGreenJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_maxGreenJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))))), jgetf_RELATED(jgetf_LayoutStyle(jgetf_layout(org__sget_jdesktop())))), jm_add_1__hU(jm_add_1__hO(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_TRAILING(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_blueJLabel(this)), jm_add_4__hOUUU(jm_add_4__hOUUU(jm_createParallelGroup_1__hU(l_analysisActionJDialogLayout, jgetf_BASELINE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_minBlueJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))), ImageToolJFrame__uget_maxBlueJTextField(this), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), jgetf_PREFERRED_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop())))))), 16, 16, 16), ImageToolJFrame__uget_okJButton(this)), jgetf_DEFAULT_SIZE(jgetf_GroupLayout(jgetf_layout(org__sget_jdesktop()))), Short__sget_MAX_VALUE())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__u_setDefaultCloseOperation_1__hU(this, WindowConstants__sget_EXIT_ON_CLOSE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ImageToolJFrame__u_getContentPane_0(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(ImageToolJFrame__uget_jPanel1(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__u_getContentPane_0(this), ImageToolJFrame__uget_jPanel1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_fileJMenu(this), jr_str(jls_0b27918290ff5323))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_fileJMenu(this), ImageToolJFrame_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_openImageJMenuItem(this), jr_str(jls_c3bf447eabe63272))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_openImageJMenuItem(this), ImageToolJFrame_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_fileJMenu(this), ImageToolJFrame__uget_openImageJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_mainJMenuBar(this), ImageToolJFrame__uget_fileJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_processingJMenu(this), jr_str(jls_643562a9ae7099c8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_analyzeJMenuItem(this), jr_str(jls_6f7e02a1b2910663))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_analyzeJMenuItem(this), ImageToolJFrame_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_analyzeJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_generateMirrorSpriteMenuItem(this), jr_str(jls_4acce8cb9c2798da))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_generateMirrorSpriteMenuItem(this), ImageToolJFrame_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_generateMirrorSpriteMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_generateRotationSpriteJMenuItem(this), jr_str(jls_cea842744ed33819))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_generateRotationSpriteJMenuItem(this), ImageToolJFrame_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_generateRotationSpriteJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_generateSpriteSplitterMenuItem(this), jr_str(jls_d4f4d9903372be31))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_generateSpriteSplitterMenuItem(this), ImageToolJFrame_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_generateSpriteSplitterMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_generateRotationMenuItem(this), jr_str(jls_e8aa0f3c204d5935))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_generateRotationMenuItem(this), ImageToolJFrame_9__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_generateRotationMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_createStripImageJMenuItem(this), jr_str(jls_d2807293599ab18d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_createStripImageJMenuItem(this), ImageToolJFrame_10__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_createStripImageJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_mirrorJMenuItem(this), jr_str(jls_4516eb7e8534ef78))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_mirrorJMenuItem(this), ImageToolJFrame_11__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_mirrorJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_scaleImagesJMenuItem(this), jr_str(jls_f22e020b742f371b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_scaleImagesJMenuItem(this), ImageToolJFrame_12__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_scaleImagesJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_canvasImagesJMenuItem(this), jr_str(jls_d71506869345a361))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_canvasImagesJMenuItem(this), ImageToolJFrame_13__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_canvasImagesJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(ImageToolJFrame__uget_createIconImagesJMenuItem(this), jr_str(jls_48ed0abce2f93e3a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(ImageToolJFrame__uget_createIconImagesJMenuItem(this), ImageToolJFrame_14__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_processingJMenu(this), ImageToolJFrame__uget_createIconImagesJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ImageToolJFrame__uget_mainJMenuBar(this), ImageToolJFrame__uget_processingJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__u_setJMenuBar_1__hO(this, ImageToolJFrame__uget_mainJMenuBar(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_createStripImageJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_imageUnifierJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        l_imageUnifierJPanel = ImageUnifierJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_imageUnifierJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_imageUnifierJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_3fd97a2dfb59d3b3), l_e)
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
Function ImageToolJFrame__m_okJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_imageAnalysisResultsArray%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_22ffdb08aeef27b1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageAnalysisResultsArray = jm_process_2__hUO(ImageAnalysis__s_getInstance_0(), jm_getBufferedImageArray_0(ImageToolJFrame__uget_imageProcessorInput(this)), jm_getColorRangeInterface_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), ImageAnalysisResultsJPanel__new_1(l_imageAnalysisResultsArray))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(ImageToolJFrame__uget_analysisActionJDialog(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(0)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_22ffdb08aeef27b1), l_e)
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
Function ImageToolJFrame__m_processingJMenuActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_openImageJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_3314d1641f266d38))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(ImageToolJFrame__uget_fileJDialog(this), 1)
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
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_3314d1641f266d38), l_e)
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
Function ImageToolJFrame__m_onFiles_1__pA%(this%, p_files%)
    Local l_files%, l_bufferedImageArray%, l_index%, jfirst_N82111%, jt_0%, l_e%
    l_files = p_files
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_concat(jr_concat(jr_str(jls_257db57894d0f6fe), jr_strOfLong(jr_alen(l_files))), jr_str(jls_d7983e596b92e940)), this, jr_str(jls_e48a6e75a07eae4a))
        If (jexc <> 0) Then
            Exit
        EndIf
        Arrays__s_sort_2__hAO(l_files, ImageToolJFrame_15__new_1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedImageArray = jr_newArray(jr_alen(l_files))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N82111 = 1
        Repeat
            If (Not jfirst_N82111) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N82111 = 0
            If (Not (l_index < jr_alen(l_files))) Then
                Exit
            EndIf
            jr_aset(l_bufferedImageArray, l_index, ImageIO__s_read_1__hO(jr_aget(l_files, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jr_aget(l_bufferedImageArray, l_index) = 0) Then
                jthrow(Exception__new_1(jr_concat(jr_str(jls_6574928e30ad371e), jr_strOf(jm_getPath_0(jr_aget(l_files, l_index))))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__uset_imageProcessorInput(this, ImageProcessorInput__new_2(l_files, l_bufferedImageArray))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(ImageToolJFrame__uget_fileJDialog(this), 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (ImageToolJFrame__sget_imageProcessorInputCompositeInterface() <> 0) Then
            jm_setImageProcessorInput_1__hO(ImageToolJFrame__sget_imageProcessorInputCompositeInterface(), ImageToolJFrame__uget_imageProcessorInput(this))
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
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_e48a6e75a07eae4a), l_e)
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
Function ImageToolJFrame__m_fileJMenuActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_analyzeJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_38bf6a9579c1dcd6))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(ImageToolJFrame__uget_analysisActionJDialog(this), 1)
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
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_38bf6a9579c1dcd6), l_e)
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
Function ImageToolJFrame__m_generateRotationSpriteJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_spriteImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_73d03d6e1941fd8c))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_spriteImageJPanel = RotationSpriteImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_spriteImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_spriteImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_73d03d6e1941fd8c), l_e)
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
Function ImageToolJFrame__m_generateSpriteSplitterMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_imageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_73d03d6e1941fd8c))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_imageJPanel = SpriteSplitterImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_imageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_imageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_edfdf905db15002a), l_e)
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
Function ImageToolJFrame__m_generateRotationMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_rotationImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_73d03d6e1941fd8c))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_rotationImageJPanel = RotationImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_rotationImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_rotationImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_edfdf905db15002a), l_e)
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
Function ImageToolJFrame__m_scaleImagesJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_resizeImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jgetf_START(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_dfa67c72ecd753d3))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resizeImageJPanel = ResizeImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_resizeImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_resizeImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_dfa67c72ecd753d3), l_e)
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
Function ImageToolJFrame__m_createIconsJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_createIconImagesJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jgetf_START(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_4feec2ddeeb98806))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_createIconImagesJPanel = CreateIconImagesJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_createIconImagesJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_createIconImagesJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_dfa67c72ecd753d3), l_e)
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
Function ImageToolJFrame__m_canvasImagesJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_resizeImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jgetf_START(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_03d5da49c013a04d))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_resizeImageJPanel = CanvasImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_resizeImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_resizeImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_dfa67c72ecd753d3), l_e)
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
Function ImageToolJFrame__m_generateMirrorSpriteMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_spriteImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_da7e9154655a35a1))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_spriteImageJPanel = MirrorSpriteImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_spriteImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_spriteImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_da7e9154655a35a1), l_e)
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
Function ImageToolJFrame__m_mirrorJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, l_mirrorImageJPanel%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_putF_3__hSOS(ImageToolJFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_a5ce3571fc22a21a))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mirrorImageJPanel = MirrorImageJPanel__new_1(ImageToolJFrame__uget_imageProcessorInput(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_removeAll_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(ImageToolJFrame__uget_jPanel1(this), l_mirrorImageJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateUI_0(ImageToolJFrame__uget_jPanel1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        ImageToolJFrame__sset_imageProcessorInputCompositeInterface(l_mirrorImageJPanel)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(ImageToolJFrame__uget_logUtil(this), jgetf_EXCEPTION(ImageToolJFrame__uget_commonStrings(this)), this, jr_str(jls_a5ce3571fc22a21a), l_e)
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
Function ImageToolJFrame__m_getColorRangeInterface_0%(this%)
    Local l_colorRangeInterface%
    l_colorRangeInterface = ColorRange__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinRed_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMinRedJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxRed_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMaxRedJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinGreen_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMinGreenJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxGreen_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMaxGreenJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinBlue_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMinBlueJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxBlue_1__hI(l_colorRangeInterface, jm_intValue_0(Integer__new_1(jm_getText_0(jm_getMaxBlueJTextField_0(this)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_colorRangeInterface
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMaxBlueJTextField_0%(this%)
    Return ImageToolJFrame__uget_maxBlueJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMaxBlueJTextField_1__pO%(this%, p_maxBlueJTextField%)
    Local l_maxBlueJTextField%
    l_maxBlueJTextField = p_maxBlueJTextField
    ImageToolJFrame__uset_maxBlueJTextField(this, ImageToolJFrame__uget_maxBlueJTextField(this))
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMaxGreenJTextField_0%(this%)
    Return ImageToolJFrame__uget_maxGreenJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMaxGreenJTextField_1__pO%(this%, p_maxGreenJTextField%)
    Local l_maxGreenJTextField%
    l_maxGreenJTextField = p_maxGreenJTextField
    ImageToolJFrame__uset_maxGreenJTextField(this, ImageToolJFrame__uget_maxGreenJTextField(this))
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMaxRedJTextField_0%(this%)
    Return ImageToolJFrame__uget_maxRedJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMaxRedJTextField_1__pO%(this%, p_maxRedJTextField%)
    Local l_maxRedJTextField%
    l_maxRedJTextField = p_maxRedJTextField
    ImageToolJFrame__uset_maxRedJTextField(this, ImageToolJFrame__uget_maxRedJTextField(this))
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMinBlueJTextField_0%(this%)
    Return ImageToolJFrame__uget_minBlueJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMinBlueJTextField_1__pO%(this%, p_minBlueJTextField%)
    Local l_minBlueJTextField%
    l_minBlueJTextField = p_minBlueJTextField
    ImageToolJFrame__uset_minBlueJTextField(this, ImageToolJFrame__uget_minBlueJTextField(this))
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMinGreenJTextField_0%(this%)
    Return ImageToolJFrame__uget_minGreenJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMinGreenJTextField_1__pO%(this%, p_minGreenJTextField%)
    Local l_minGreenJTextField%
    l_minGreenJTextField = p_minGreenJTextField
    ImageToolJFrame__uset_minGreenJTextField(this, ImageToolJFrame__uget_minGreenJTextField(this))
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_getMinRedJTextField_0%(this%)
    Return ImageToolJFrame__uget_minRedJTextField(this)
    Return 0
    Return 0
End Function
Function ImageToolJFrame__m_setMinRedJTextField_1__pO%(this%, p_minRedJTextField%)
    Local l_minRedJTextField%
    l_minRedJTextField = p_minRedJTextField
    ImageToolJFrame__uset_minRedJTextField(this, ImageToolJFrame__uget_minRedJTextField(this))
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_1 extends ActionListener
; jfield ImageToolJFrame_1 jouter
; jouter ImageToolJFrame_1 ImageToolJFrame
Function ImageToolJFrame_1__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_1, jsize_ImageToolJFrame_1)
    ImageToolJFrame_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_1__u_okJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_2 extends ActionListener
; jfield ImageToolJFrame_2 jouter
; jouter ImageToolJFrame_2 ImageToolJFrame
Function ImageToolJFrame_2__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_2, jsize_ImageToolJFrame_2)
    ImageToolJFrame_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_2__u_fileJMenuActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_3 extends ActionListener
; jfield ImageToolJFrame_3 jouter
; jouter ImageToolJFrame_3 ImageToolJFrame
Function ImageToolJFrame_3__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_3, jsize_ImageToolJFrame_3)
    ImageToolJFrame_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_3__u_openImageJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_4 extends ActionListener
; jfield ImageToolJFrame_4 jouter
; jouter ImageToolJFrame_4 ImageToolJFrame
Function ImageToolJFrame_4__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_4, jsize_ImageToolJFrame_4)
    ImageToolJFrame_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_4__u_processingJMenuActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_5 extends ActionListener
; jfield ImageToolJFrame_5 jouter
; jouter ImageToolJFrame_5 ImageToolJFrame
Function ImageToolJFrame_5__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_5, jsize_ImageToolJFrame_5)
    ImageToolJFrame_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_5__u_analyzeJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_6 extends ActionListener
; jfield ImageToolJFrame_6 jouter
; jouter ImageToolJFrame_6 ImageToolJFrame
Function ImageToolJFrame_6__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_6, jsize_ImageToolJFrame_6)
    ImageToolJFrame_6__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_6__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_6__u_generateMirrorSpriteMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_7 extends ActionListener
; jfield ImageToolJFrame_7 jouter
; jouter ImageToolJFrame_7 ImageToolJFrame
Function ImageToolJFrame_7__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_7, jsize_ImageToolJFrame_7)
    ImageToolJFrame_7__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_7__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_7__u_generateRotationSpriteJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_8 extends ActionListener
; jfield ImageToolJFrame_8 jouter
; jouter ImageToolJFrame_8 ImageToolJFrame
Function ImageToolJFrame_8__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_8, jsize_ImageToolJFrame_8)
    ImageToolJFrame_8__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_8__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_8__u_generateSpriteSplitterMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_9 extends ActionListener
; jfield ImageToolJFrame_9 jouter
; jouter ImageToolJFrame_9 ImageToolJFrame
Function ImageToolJFrame_9__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_9__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_9__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_9, jsize_ImageToolJFrame_9)
    ImageToolJFrame_9__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_9__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_9__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_9__u_generateRotationMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_10 extends ActionListener
; jfield ImageToolJFrame_10 jouter
; jouter ImageToolJFrame_10 ImageToolJFrame
Function ImageToolJFrame_10__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_10__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_10__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_10, jsize_ImageToolJFrame_10)
    ImageToolJFrame_10__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_10__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_10__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_10__u_createStripImageJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_11 extends ActionListener
; jfield ImageToolJFrame_11 jouter
; jouter ImageToolJFrame_11 ImageToolJFrame
Function ImageToolJFrame_11__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_11__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_11__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_11, jsize_ImageToolJFrame_11)
    ImageToolJFrame_11__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_11__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_11__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_11__u_mirrorJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_12 extends ActionListener
; jfield ImageToolJFrame_12 jouter
; jouter ImageToolJFrame_12 ImageToolJFrame
Function ImageToolJFrame_12__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_12__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_12__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_12, jsize_ImageToolJFrame_12)
    ImageToolJFrame_12__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_12__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_12__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_12__u_scaleImagesJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_13 extends ActionListener
; jfield ImageToolJFrame_13 jouter
; jouter ImageToolJFrame_13 ImageToolJFrame
Function ImageToolJFrame_13__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_13__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_13__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_13, jsize_ImageToolJFrame_13)
    ImageToolJFrame_13__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_13__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_13__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_13__u_canvasImagesJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_14 extends ActionListener
; jfield ImageToolJFrame_14 jouter
; jouter ImageToolJFrame_14 ImageToolJFrame
Function ImageToolJFrame_14__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_14__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_14__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_14, jsize_ImageToolJFrame_14)
    ImageToolJFrame_14__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_14__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_14__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    ImageToolJFrame_14__u_createIconsJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass ImageToolJFrame_15 extends Comparator
; jfield ImageToolJFrame_15 jouter
; jouter ImageToolJFrame_15 ImageToolJFrame
Function ImageToolJFrame_15__clinit%()
    Return 0
    Return 0
End Function
Function ImageToolJFrame_15__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_15__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_ImageToolJFrame_15, jsize_ImageToolJFrame_15)
    ImageToolJFrame_15__uset_jouter(this, p_jouter)
    Comparator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageToolJFrame_15__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageToolJFrame_15__m_compare_2__pOO%(this%, p_file1%, p_file2%)
    Local l_file1%, l_file2%, l_fileNameIndexValue1%, l_fileNameIndexValue2%
    l_file1 = p_file1
    l_file2 = p_file2
    l_fileNameIndexValue1 = ImageToolJFrame_15__u_extractIndexNumberIfAnyFromFileName_1__hS(this, jm_getName_0(l_file1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_fileNameIndexValue2 = ImageToolJFrame_15__u_extractIndexNumberIfAnyFromFileName_1__hS(this, jm_getName_0(l_file2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return (l_fileNameIndexValue1 - l_fileNameIndexValue2)
    Return 0
    Return 0
End Function
Function ImageToolJFrame_15__m_extractIndexNumberIfAnyFromFileName_1__pS%(this%, p_name%)
    Local l_name%, l_i%, l_start%, l_end%, l_number%, jt_0%, l_e%
    l_name = p_name
    l_i = 0
    Repeat
        l_start = (String__m_lastIndexOfChar_1(l_name, 95) + 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_end = String__m_lastIndexOfChar_1(l_name, 46)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_number = jm_substring_2__hII(l_name, l_start, l_end)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_i = Integer__s_parseInt_1__hS(l_number)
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
        l_i = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_i
    Return 0
    Return 0
End Function
; jstr jls_03d5da49c013a04d "canvasImagesJMenuItemActionPerformed"
; jstr jls_0b27918290ff5323 "File"
; jstr jls_10d26ecc50487051 "Color Range"
; jstr jls_22ffdb08aeef27b1 "okJButtonActionPerformed"
; jstr jls_257db57894d0f6fe "Reading "
; jstr jls_3314d1641f266d38 "openImageJMenuItemActionPerformed"
; jstr jls_38bf6a9579c1dcd6 "analyzeJMenuItemActionPerformed"
; jstr jls_3fd97a2dfb59d3b3 "createStripImageJMenuItemActionPerformed"
; jstr jls_4516eb7e8534ef78 "Mirror Image(s)"
; jstr jls_48ed0abce2f93e3a "Create Icon Image(s)"
; jstr jls_4acce8cb9c2798da "Mirror Sprite Generator"
; jstr jls_4feec2ddeeb98806 "createIconsJMenuItemActionPerformed"
; jstr jls_643562a9ae7099c8 "Processing"
; jstr jls_6574928e30ad371e "Unable to read file: "
; jstr jls_6f7e02a1b2910663 "Image Analyze"
; jstr jls_73d03d6e1941fd8c "generateRotationSpriteJMenuItemActionPerformed"
; jstr jls_7ccb875ea3b9e08e "Green:"
; jstr jls_8321e79c278ec510 "Maximum"
; jstr jls_8d16874d0c819ada "              Color At Action Options            "
; jstr jls_a1d0ec6d56f8833a "Minimum"
; jstr jls_a5ce3571fc22a21a "generateMirrorJMenuItemActionPerformed"
; jstr jls_b080610d186d87b4 "Red:"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_c3bf447eabe63272 "Open"
; jstr jls_cea842744ed33819 "Rotation Sprite Generator"
; jstr jls_d2807293599ab18d "Multi Image Unifier"
; jstr jls_d4f4d9903372be31 "Sprite Splitter Generator"
; jstr jls_d71506869345a361 "Canvas Image(s)"
; jstr jls_d7983e596b92e940 " files."
; jstr jls_da7e9154655a35a1 "generateMirrorSpriteJMenuItemActionPerformed"
; jstr jls_dfa67c72ecd753d3 "scaleImagesJMenuItemActionPerformed"
; jstr jls_e0aa021e21dddbd6 "OK"
; jstr jls_e48a6e75a07eae4a "onFiles"
; jstr jls_e8aa0f3c204d5935 "Rotate Image Generator"
; jstr jls_edfdf905db15002a "generateRotationMenuItemActionPerformed"
; jstr jls_ee928e5f3f8e3107 "Blue:"
; jstr jls_f22e020b742f371b "Scale Image(s)"
; jstr jls_fe131d7f5a6b38b2 "255"

