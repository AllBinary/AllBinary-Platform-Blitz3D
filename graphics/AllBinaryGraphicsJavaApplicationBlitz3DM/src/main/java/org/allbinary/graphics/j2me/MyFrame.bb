; jpackage org.allbinary.graphics.j2me
; jclass MyFrame extends JFrame implements FileJDialogListenerInterface HashMapJDialogListenerInterface KeyListener
; jfield MyFrame logUtil commonStrings guiLog xslHelper JAVA_TEMPLATE SAVEEXTENSION JAVAEXTENSION fileJDialog rotateJDialog animateJButton autoDamageJMenuItem autoExplodeJMenuItem autoGrowJMenuItem autoRotateGenerationJMenuItem autoSheildMenuItem autoShrinkJMenuItem centerJMenuItem copyJMenuItem1 exitJMenuItem explodeAllJMenuItem exportJMenuItem1 fileJMenu frameJMenu generateJMenu insertAfterJMenuItem insertBeforeJMenuItem jButton1 jButton2 jButton3 jButton4 jButton41 jButton5 jMenu1 jMenuItem1 jPanel1 jTabbedPane jToolBar1 mainJPanel menuJMenuBar newJMenuItem nextFrameJMenuItem objectJMenu openJButton openJMenuItem playJButton previousFrameJMenuItem removeJMenuItem saveAsJMenuItem saveJButton saveJMenuItem statusJPanel stopJjButton viewJMenu zoomInJMenuItem zoomOutJMenuItem
Global MyFrame__sinit% = 0
Global MyFrame__sv_MAXWORKAREAS% = 0
Function MyFrame__sget_MAXWORKAREAS%()
    MyFrame__clinit()
    Return MyFrame__sv_MAXWORKAREAS
    Return 0
End Function
Function MyFrame__sset_MAXWORKAREAS%(v%)
    MyFrame__clinit()
    MyFrame__sv_MAXWORKAREAS = v
    Return v
    Return 0
End Function
Global MyFrame__sv_numberOfWorkAreas% = 0
Function MyFrame__sget_numberOfWorkAreas%()
    MyFrame__clinit()
    Return MyFrame__sv_numberOfWorkAreas
    Return 0
End Function
Function MyFrame__sset_numberOfWorkAreas%(v%)
    MyFrame__clinit()
    MyFrame__sv_numberOfWorkAreas = v
    Return v
    Return 0
End Function
Global MyFrame__sv_PATH% = 0
Function MyFrame__sget_PATH%()
    MyFrame__clinit()
    Return MyFrame__sv_PATH
    Return 0
End Function
Function MyFrame__sset_PATH%(v%)
    MyFrame__clinit()
    MyFrame__sv_PATH = v
    Return v
    Return 0
End Function
Global MyFrame__sv_SAVE_PATH% = 0
Function MyFrame__sget_SAVE_PATH%()
    MyFrame__clinit()
    Return MyFrame__sv_SAVE_PATH
    Return 0
End Function
Function MyFrame__sset_SAVE_PATH%(v%)
    MyFrame__clinit()
    MyFrame__sv_SAVE_PATH = v
    Return v
    Return 0
End Function
Global MyFrame__sv_TEMPLATE_EXPORT_PATH% = 0
Function MyFrame__sget_TEMPLATE_EXPORT_PATH%()
    MyFrame__clinit()
    Return MyFrame__sv_TEMPLATE_EXPORT_PATH
    Return 0
End Function
Function MyFrame__sset_TEMPLATE_EXPORT_PATH%(v%)
    MyFrame__clinit()
    MyFrame__sv_TEMPLATE_EXPORT_PATH = v
    Return v
    Return 0
End Function
Global MyFrame__sv_statusJLabel% = 0
Function MyFrame__sget_statusJLabel%()
    MyFrame__clinit()
    Return MyFrame__sv_statusJLabel
    Return 0
End Function
Function MyFrame__sset_statusJLabel%(v%)
    MyFrame__clinit()
    MyFrame__sv_statusJLabel = v
    Return v
    Return 0
End Function
Function MyFrame__clinit%()
    If (MyFrame__sinit <> 0) Then
        Return 0
    EndIf
    MyFrame__sinit = 1
    JFrame__clinit()
    MyFrame__sv_MAXWORKAREAS = 10
    MyFrame__sv_numberOfWorkAreas = 0
    MyFrame__sv_PATH = jr_str(jls_a3cf812346c0ad3d)
    MyFrame__sv_SAVE_PATH = jr_concat(MyFrame__sget_PATH(), jr_str(jls_6d44151efbd42583))
    MyFrame__sv_TEMPLATE_EXPORT_PATH = jr_concat(MyFrame__sget_PATH(), jr_str(jls_5bd0473140a81a43))
    Return 0
    Return 0
End Function
Function MyFrame__initFields%(this%)
    MyFrame__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_guiLog(this, GuiLog__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_xslHelper(this, XslHelper__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_JAVA_TEMPLATE(this, jr_str(jls_09385843c03a3cbd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_SAVEEXTENSION(this, jr_str(jls_99509e3e672c7a09))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_JAVAEXTENSION(this, jr_str(jls_19250aa62a7ea683))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__init_0%(this%)
    JFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hO(this, Dimension__new_2(550, 400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hO(MyFrame__uget_mainJPanel(this), Dimension__new_2(550, 400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSize_1__hO(MyFrame__uget_jTabbedPane(this), Dimension__new_2(550, 400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_fileJDialog(this, FileJDialog__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addFinishedListener_1__hO(MyFrame__uget_fileJDialog(this), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_rotateJDialog(this, RotateJDialog__new_2(this, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__new_0%()
    Local this%
    MyFrame__clinit()
    this = jnew(jcid_MyFrame, jsize_MyFrame)
    MyFrame__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame__m_initComponents_0%(this%)
    MyFrame__uset_jToolBar1(this, JToolBar__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton2(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_saveJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton1(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_openJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton3(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton4(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton41(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jButton5(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_animateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_playJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_stopJjButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jPanel1(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_mainJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jTabbedPane(this, JTabbedPane__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_statusJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__sset_statusJLabel(JLabel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_menuJMenuBar(this, JMenuBar__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_fileJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_newJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_openJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_saveJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_saveAsJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_exportJMenuItem1(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_exitJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_viewJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_zoomInJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_zoomOutJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_objectJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_explodeAllJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_frameJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_previousFrameJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_nextFrameJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_removeJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_copyJMenuItem1(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_insertAfterJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_insertBeforeJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_generateJMenu(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_centerJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoDamageJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoExplodeJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoGrowJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jMenuItem1(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoRotateGenerationJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoSheildMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_autoShrinkJMenuItem(this, JMenuItem__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__uset_jMenu1(this, JMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__u_addWindowListener_1__hO(this, MyFrame_1__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton2(this), jr_str(jls_03c2e7e41ffc181a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_jButton2(this), MyFrame_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton2(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_saveJButton(this), jr_str(jls_c9cc8cce247e49ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_saveJButton(this), MyFrame_3__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_saveJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton1(this), jr_str(jls_0095a9fa74d1713e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_jButton1(this), MyFrame_4__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_openJButton(this), jr_str(jls_c3bf447eabe63272))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_openJButton(this), MyFrame_5__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_openJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton3(this), jr_str(jls_5fb63579fc981698))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton3(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton4(this), jr_str(jls_c63c027a47e01807))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton4(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton41(this), jr_str(jls_090627e8fb8e4b25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton41(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jButton5(this), jr_str(jls_f2a6c498fb90ee34))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_jButton5(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_animateJButton(this), jr_str(jls_77419c4bf848d494))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_animateJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_playJButton(this), jr_str(jls_de3c731be5633838))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_playJButton(this), MyFrame_6__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_playJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_stopJjButton(this), jr_str(jls_11a755d598c0c417))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_stopJjButton(this), MyFrame_7__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jToolBar1(this), MyFrame__uget_stopJjButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hOU(MyFrame__u_getContentPane_0(this), MyFrame__uget_jToolBar1(this), BorderLayout__sget_NORTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MyFrame__uget_jPanel1(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MyFrame__uget_mainJPanel(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinimumSize_1__hO(MyFrame__uget_jTabbedPane(this), Dimension__new_2(550, 400))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addChangeListener_1__hO(MyFrame__uget_jTabbedPane(this), MyFrame_8__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_mainJPanel(this), MyFrame__uget_jTabbedPane(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_jPanel1(this), MyFrame__uget_mainJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hOU(MyFrame__u_getContentPane_0(this), MyFrame__uget_jPanel1(this), BorderLayout__sget_CENTER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(MyFrame__uget_statusJPanel(this), GridLayout__new_2(1, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__sget_statusJLabel(), jr_str(jls_778c6a49e2943ae1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_statusJPanel(this), MyFrame__sget_statusJLabel())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_2__hOU(MyFrame__u_getContentPane_0(this), MyFrame__uget_statusJPanel(this), BorderLayout__sget_SOUTH())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_fileJMenu(this), jr_str(jls_0b27918290ff5323))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_fileJMenu(this), MyFrame_9__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_newJMenuItem(this), jr_str(jls_03c2e7e41ffc181a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_newJMenuItem(this), MyFrame_10__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_newJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_openJMenuItem(this), jr_str(jls_c3bf447eabe63272))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_openJMenuItem(this), MyFrame_11__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_openJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_saveJMenuItem(this), jr_str(jls_c9cc8cce247e49ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_saveJMenuItem(this), MyFrame_12__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_saveJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_saveAsJMenuItem(this), jr_str(jls_3b9b4779908311c4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_saveAsJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_exportJMenuItem1(this), jr_str(jls_0095a9fa74d1713e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_exportJMenuItem1(this), MyFrame_13__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_exportJMenuItem1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_exitJMenuItem(this), jr_str(jls_fef46e5063ce3dc7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_exitJMenuItem(this), MyFrame_14__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_fileJMenu(this), MyFrame__uget_exitJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_fileJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_viewJMenu(this), jr_str(jls_4351cfebe4b61d8a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_zoomInJMenuItem(this), jr_str(jls_f5ca4abce85e2ddd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_zoomInJMenuItem(this), MyFrame_15__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_viewJMenu(this), MyFrame__uget_zoomInJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_zoomOutJMenuItem(this), jr_str(jls_30850b501f98539b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_zoomOutJMenuItem(this), MyFrame_16__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_viewJMenu(this), MyFrame__uget_zoomOutJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_viewJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_objectJMenu(this), jr_str(jls_c8308b1eba7ba926))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_explodeAllJMenuItem(this), jr_str(jls_bc192a565fd7c919))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_explodeAllJMenuItem(this), MyFrame_17__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_objectJMenu(this), MyFrame__uget_explodeAllJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_objectJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_frameJMenu(this), jr_str(jls_3bb3e8c8a24891ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_frameJMenu(this), MyFrame_18__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_previousFrameJMenuItem(this), jr_str(jls_dd1f775e443ff3b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_previousFrameJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_nextFrameJMenuItem(this), jgetf_NEXT(CommonLabels__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_nextFrameJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_removeJMenuItem(this), jr_str(jls_1063e38cb53d94d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_removeJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_copyJMenuItem1(this), jr_str(jls_5fb63579fc981698))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_copyJMenuItem1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_insertAfterJMenuItem(this), jr_str(jls_c2dd06606531fa04))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_insertAfterJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_insertBeforeJMenuItem(this), jr_str(jls_e7b207c41e1dfdb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_frameJMenu(this), MyFrame__uget_insertBeforeJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_frameJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_generateJMenu(this), jr_str(jls_32b919d18cfaca89))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_centerJMenuItem(this), jr_str(jls_4f1f6016fc9f3f23))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_centerJMenuItem(this), MyFrame_19__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_centerJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoDamageJMenuItem(this), jr_str(jls_b9f24e8353132620))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoDamageJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoExplodeJMenuItem(this), jr_str(jls_dbaa996612e29808))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_autoExplodeJMenuItem(this), MyFrame_20__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoExplodeJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoGrowJMenuItem(this), jr_str(jls_8c9660e13feab227))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoGrowJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jMenuItem1(this), jr_str(jls_2403def5083f0210))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(MyFrame__uget_jMenuItem1(this), MyFrame_21__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_jMenuItem1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoRotateGenerationJMenuItem(this), jr_str(jls_8d2de5368588552f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addMouseListener_1__hO(MyFrame__uget_autoRotateGenerationJMenuItem(this), MyFrame_22__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoRotateGenerationJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoSheildMenuItem(this), jr_str(jls_970da5f1f2e32aeb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoSheildMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_autoShrinkJMenuItem(this), jr_str(jls_1bb54971ab41a5a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_generateJMenu(this), MyFrame__uget_autoShrinkJMenuItem(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_generateJMenu(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(MyFrame__uget_jMenu1(this), jr_str(jls_6a26f548831e6a8c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(MyFrame__uget_menuJMenuBar(this), MyFrame__uget_jMenu1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__u_setJMenuBar_1__hO(this, MyFrame__uget_menuJMenuBar(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_explodeAllJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_EXPLODE(), 0)))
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
        jm_put_4__hSOSU(MyFrame__uget_logUtil(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_553a676bbe9b7419), l_e)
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
Function MyFrame__m_autoExplodeJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_AUTOEXPLODE(), 0)))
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
        jm_put_4__hSOSU(MyFrame__uget_logUtil(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_20a21db15c434512), l_e)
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
Function MyFrame__m_stopJjButtonMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_stop_0(jm_getSelectedWorkArea_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_playJButtonMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_play_0(jm_getSelectedWorkArea_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_autoRotateGenerationJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_setVisible_1__hZ(MyFrame__uget_rotateJDialog(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_zoomOutJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_changeZoom_1__hI(jm_getSelectedWorkArea_0(this), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_zoomInJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_changeZoom_1__hI(jm_getSelectedWorkArea_0(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_openJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_openGraphics_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_exportJMenuItem1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_export_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_saveJMenuItemMousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_save_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_jTabbedPaneStateChanged_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_updateSelectedWorkArea_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_frameJMenuActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function MyFrame__m_exitJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    System__s_exit_1__hI(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_newJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_newGraphics_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_fileJMenuActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    Return 0
    Return 0
End Function
Function MyFrame__m_exitForm_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    System__s_exit_1__hI(0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_openJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_openGraphics_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_jButton2ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_newGraphics_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_centerJMenuItemActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        MyCanvasEventService__s_fire_1__hO(MyCanvasEvent__new_1(MyCanvasEventSource__new_2(MyCanvasEventService__sget_CENTER(), 0)))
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
        jm_put_4__hSOSU(MyFrame__uget_logUtil(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_6c8b073ecb1d9528), l_e)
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
Function MyFrame__m_saveJButtonActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_save_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_jButton1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    jm_export_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_jMenuItem1ActionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        jm_autoMirror_0(jm_getSelectedWorkArea_0(this))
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
        jm_put_4__hSOSU(MyFrame__uget_logUtil(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_6c8b073ecb1d9528), l_e)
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
Function MyFrame__m_onFiles_1__pA%(this%, p_files%)
    Local l_files%, l_index%, jfirst_N92139%, l_document%, l_workAreaJPanel%, jt_0%, l_e%
    l_files = p_files
    Repeat
        jm_putF_3__hSOS(MyFrame__uget_logUtil(this), jr_concat(jr_str(jls_484690e97d96c0b3), jr_strOf(l_files)), this, jr_str(jls_e48a6e75a07eae4a))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N92139 = 1
        Repeat
            If (Not jfirst_N92139) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N92139 = 0
            If (Not (l_index < jr_alen(l_files))) Then
                Exit
            EndIf
            l_document = jm_createDocument_1__hO(DomHelper__s_getInstance_0(), jr_aget(l_files, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_workAreaJPanel = WorkAreaJPanel__new_2(WorkAreaDom__new_1(l_document), jm_getSize_0(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_setLayout_1__hO(l_workAreaJPanel, GridLayout__new_2(1, 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(this, l_workAreaJPanel)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(MyFrame__uget_fileJDialog(this), 0)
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
        jm_put_4__hSOSU(MyFrame__uget_logUtil(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_e48a6e75a07eae4a), l_e)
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
Function MyFrame__m_newGraphics_0%(this%)
    Local l_newName%, l_dim%, l_newDialog%, jt_0%, l_e%
    Repeat
        l_newName = jr_concat(jr_str(jls_b99da6afb822d916), jr_strOfLong(MyFrame__sget_numberOfWorkAreas()))
        l_dim = jm_getSize_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newDialog = NewWorkAreaJDialog__new_4(this, 0, l_dim, l_newName)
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_MENUEVENT()) <> 0) Then
            jm_put_4__hSOSU(MyFrame__uget_guiLog(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_62768c3b697f55c2), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_openGraphics_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_putF_3__hSOS(MyFrame__uget_logUtil(this), jr_str(jls_c2efe4bbd13e6cb0), this, jr_str(jls_3314d1641f266d38))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setVisible_1__hZ(MyFrame__uget_fileJDialog(this), 1)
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_MENUEVENT()) <> 0) Then
            jm_put_4__hSOSU(MyFrame__uget_guiLog(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_7cef8a734855777c), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_export_0%(this%)
    Local l_workAreaJPanel%, l_file%, l_document%, jt_0%, l_e%
    Repeat
        l_workAreaJPanel = jm_getSelectedComponent_0(MyFrame__uget_jTabbedPane(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = File__new_1(jr_concat(jr_concat(jr_concat(MyFrame__uget_SAVE_PATH(this), jr_str(jls_6666cd76f9695646)), jm_getName_0(l_workAreaJPanel)), MyFrame__uget_JAVAEXTENSION(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_document = jm_toDocument_0(l_workAreaJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(MyFrame__uget_logUtil(this), jr_concat(jr_str(jls_74ffc44884f730ed), jm_toString_1__hO(DomHelper__s_getInstance_0(), l_document)), this, jr_str(jls_fb9c63055a0a395d))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_export_3__hOSO(MyFrame__uget_xslHelper(this), l_file, jr_concat(jr_concat(MyFrame__sget_TEMPLATE_EXPORT_PATH(), jr_str(jls_6666cd76f9695646)), MyFrame__uget_JAVA_TEMPLATE(this)), l_document)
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_MENUEVENT()) <> 0) Then
            jm_put_4__hSOSU(MyFrame__uget_guiLog(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_b2507468f9515635), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_save_0%(this%)
    Local l_workAreaJPanel%, jt_0%, l_e%
    Repeat
        l_workAreaJPanel = jm_getSelectedComponent_0(MyFrame__uget_jTabbedPane(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_save_2__hOU(DomHelper__s_getInstance_0(), File__new_1(jr_concat(jr_concat(jr_concat(MyFrame__uget_SAVE_PATH(this), jr_str(jls_6666cd76f9695646)), jm_getName_0(l_workAreaJPanel)), MyFrame__uget_SAVEEXTENSION(this))), jm_toDocument_0(l_workAreaJPanel))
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_MENUEVENT()) <> 0) Then
            jm_put_4__hSOSU(MyFrame__uget_guiLog(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jgetf_SAVE(MyFrame__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_onHashMap_1__pO%(this%, p_hashMap%)
    Local l_hashMap%, l_angleIncrementInteger%, l_totalRotationInteger%
    l_hashMap = p_hashMap
    l_angleIncrementInteger = jm_get_1__hU(l_hashMap, Integer__s_valueOf_1__hI(0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalRotationInteger = jm_get_1__hU(l_hashMap, Integer__s_valueOf_1__hI(1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_autoRotate_2__hII(jm_getSelectedWorkArea_0(this), jm_intValue_0(l_angleIncrementInteger), jm_intValue_0(l_totalRotationInteger))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_getSelectedWorkArea_0%(this%)
    Return jm_getSelectedComponent_0(MyFrame__uget_jTabbedPane(this))
    Return 0
    Return 0
End Function
Function MyFrame__m_updateSelectedWorkArea_0%(this%)
    Local l_numberOfTabs%, l_index%, jfirst_N94482%, l_workAreaJPanel%
    l_numberOfTabs = jm_getTabCount_0(MyFrame__uget_jTabbedPane(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N94482 = 1
    Repeat
        If (Not jfirst_N94482) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N94482 = 0
        If (Not (l_index < l_numberOfTabs)) Then
            Exit
        EndIf
        l_workAreaJPanel = jm_getComponentAt_1__hI(MyFrame__uget_jTabbedPane(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deselect_0(l_workAreaJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_workAreaJPanel = jm_getSelectedComponent_0(MyFrame__uget_jTabbedPane(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_workAreaJPanel <> 0) Then
        jm_select_0(l_workAreaJPanel)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_add_1__pO%(this%, p_newCanvasInterface%)
    Local l_newCanvasInterface%, l_animationThread%, jt_0%, l_e%
    l_newCanvasInterface = p_newCanvasInterface
    Repeat
        MyFrame__uset_numberOfWorkAreas(this, (MyFrame__uget_numberOfWorkAreas(this) + 1))
        If (MyFrame__uget_numberOfWorkAreas(this) = MyFrame__sget_MAXWORKAREAS()) Then
            jthrow(Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_addTab_2__hSO(MyFrame__uget_jTabbedPane(this), jm_getName_0(l_newCanvasInterface), l_newCanvasInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSelectedComponent_1__hO(MyFrame__uget_jTabbedPane(this), l_newCanvasInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_animationThread = Thread__new_1(l_newCanvasInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_start_0(l_animationThread)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_updateSelectedWorkArea_0(this)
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
        If (LOGGING__s_contains_1__hU(LOGGING__sget_GRAPHICSCREATION()) <> 0) Then
            jm_put_4__hSOSU(MyFrame__uget_guiLog(this), jgetf_EXCEPTION(MyFrame__uget_commonStrings(this)), this, jr_str(jls_2dbb5676581296a3), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_keyPressed_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    jm_keyPressed_1__hO(jm_getSelectedWorkArea_0(this), l_keyEvent)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MyFrame__m_keyReleased_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function MyFrame__m_keyTyped_1__pO%(this%, p_keyEvent%)
    Local l_keyEvent%
    l_keyEvent = p_keyEvent
    Return 0
    Return 0
End Function
Function MyFrame__s_main_1__pA%(p_args%)
    Local l_args%, jt_0%, l_e%, l_logUtil%
    MyFrame__clinit()
    l_args = p_args
    Repeat
        AngleFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_init_0(SmallIntegerSingletonFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_show_0(MyFrame__new_0())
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
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSNSU(l_logUtil, jgetf_EXCEPTION(CommonStrings__s_getInstance_0()), 0, jr_str(jls_fad58de7366495db), l_e)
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
; jclass MyFrame_1 extends WindowAdapter
; jfield MyFrame_1 jouter
; jouter MyFrame_1 MyFrame
Function MyFrame_1__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_1, jsize_MyFrame_1)
    MyFrame_1__uset_jouter(this, p_jouter)
    WindowAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_1__m_windowClosing_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_1__u_exitForm_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_2 extends ActionListener
; jfield MyFrame_2 jouter
; jouter MyFrame_2 MyFrame
Function MyFrame_2__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_2, jsize_MyFrame_2)
    MyFrame_2__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_2__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_2__u_jButton2ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_3 extends ActionListener
; jfield MyFrame_3 jouter
; jouter MyFrame_3 MyFrame
Function MyFrame_3__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_3__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_3__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_3, jsize_MyFrame_3)
    MyFrame_3__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_3__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_3__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_3__u_saveJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_4 extends ActionListener
; jfield MyFrame_4 jouter
; jouter MyFrame_4 MyFrame
Function MyFrame_4__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_4__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_4__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_4, jsize_MyFrame_4)
    MyFrame_4__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_4__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_4__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_4__u_jButton1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_5 extends ActionListener
; jfield MyFrame_5 jouter
; jouter MyFrame_5 MyFrame
Function MyFrame_5__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_5__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_5__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_5, jsize_MyFrame_5)
    MyFrame_5__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_5__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_5__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_5__u_openJButtonActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_6 extends MouseAdapter
; jfield MyFrame_6 jouter
; jouter MyFrame_6 MyFrame
Function MyFrame_6__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_6__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_6__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_6, jsize_MyFrame_6)
    MyFrame_6__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_6__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_6__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_6__u_playJButtonMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_7 extends MouseAdapter
; jfield MyFrame_7 jouter
; jouter MyFrame_7 MyFrame
Function MyFrame_7__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_7__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_7__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_7, jsize_MyFrame_7)
    MyFrame_7__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_7__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_7__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_7__u_stopJjButtonMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_8 extends ChangeListener
; jfield MyFrame_8 jouter
; jouter MyFrame_8 MyFrame
Function MyFrame_8__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_8__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_8__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_8, jsize_MyFrame_8)
    MyFrame_8__uset_jouter(this, p_jouter)
    ChangeListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_8__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_8__m_stateChanged_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_8__u_jTabbedPaneStateChanged_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_9 extends ActionListener
; jfield MyFrame_9 jouter
; jouter MyFrame_9 MyFrame
Function MyFrame_9__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_9__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_9__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_9, jsize_MyFrame_9)
    MyFrame_9__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_9__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_9__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_9__u_fileJMenuActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_10 extends ActionListener
; jfield MyFrame_10 jouter
; jouter MyFrame_10 MyFrame
Function MyFrame_10__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_10__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_10__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_10, jsize_MyFrame_10)
    MyFrame_10__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_10__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_10__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_10__u_newJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_11 extends ActionListener
; jfield MyFrame_11 jouter
; jouter MyFrame_11 MyFrame
Function MyFrame_11__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_11__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_11__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_11, jsize_MyFrame_11)
    MyFrame_11__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_11__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_11__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_11__u_openJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_12 extends MouseAdapter
; jfield MyFrame_12 jouter
; jouter MyFrame_12 MyFrame
Function MyFrame_12__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_12__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_12__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_12, jsize_MyFrame_12)
    MyFrame_12__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_12__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_12__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_12__u_saveJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_13 extends ActionListener
; jfield MyFrame_13 jouter
; jouter MyFrame_13 MyFrame
Function MyFrame_13__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_13__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_13__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_13, jsize_MyFrame_13)
    MyFrame_13__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_13__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_13__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_13__u_exportJMenuItem1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_14 extends ActionListener
; jfield MyFrame_14 jouter
; jouter MyFrame_14 MyFrame
Function MyFrame_14__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_14__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_14__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_14, jsize_MyFrame_14)
    MyFrame_14__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_14__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_14__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_14__u_exitJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_15 extends MouseAdapter
; jfield MyFrame_15 jouter
; jouter MyFrame_15 MyFrame
Function MyFrame_15__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_15__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_15__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_15, jsize_MyFrame_15)
    MyFrame_15__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_15__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_15__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_15__u_zoomInJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_16 extends MouseAdapter
; jfield MyFrame_16 jouter
; jouter MyFrame_16 MyFrame
Function MyFrame_16__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_16__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_16__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_16, jsize_MyFrame_16)
    MyFrame_16__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_16__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_16__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_16__u_zoomOutJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_17 extends MouseAdapter
; jfield MyFrame_17 jouter
; jouter MyFrame_17 MyFrame
Function MyFrame_17__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_17__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_17__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_17, jsize_MyFrame_17)
    MyFrame_17__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_17__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_17__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_17__u_explodeAllJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_18 extends ActionListener
; jfield MyFrame_18 jouter
; jouter MyFrame_18 MyFrame
Function MyFrame_18__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_18__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_18__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_18, jsize_MyFrame_18)
    MyFrame_18__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_18__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_18__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_18__u_frameJMenuActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_19 extends ActionListener
; jfield MyFrame_19 jouter
; jouter MyFrame_19 MyFrame
Function MyFrame_19__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_19__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_19__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_19, jsize_MyFrame_19)
    MyFrame_19__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_19__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_19__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_19__u_centerJMenuItemActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_20 extends MouseAdapter
; jfield MyFrame_20 jouter
; jouter MyFrame_20 MyFrame
Function MyFrame_20__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_20__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_20__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_20, jsize_MyFrame_20)
    MyFrame_20__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_20__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_20__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_20__u_autoExplodeJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_21 extends ActionListener
; jfield MyFrame_21 jouter
; jouter MyFrame_21 MyFrame
Function MyFrame_21__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_21__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_21__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_21, jsize_MyFrame_21)
    MyFrame_21__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_21__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_21__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_21__u_jMenuItem1ActionPerformed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass MyFrame_22 extends MouseAdapter
; jfield MyFrame_22 jouter
; jouter MyFrame_22 MyFrame
Function MyFrame_22__clinit%()
    Return 0
    Return 0
End Function
Function MyFrame_22__initFields%(this%)
    Return 0
    Return 0
End Function
Function MyFrame_22__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_MyFrame_22, jsize_MyFrame_22)
    MyFrame_22__uset_jouter(this, p_jouter)
    MouseAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MyFrame_22__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MyFrame_22__m_mousePressed_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    MyFrame_22__u_autoRotateGenerationJMenuItemMousePressed_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0095a9fa74d1713e "Export"
; jstr jls_03c2e7e41ffc181a "New"
; jstr jls_090627e8fb8e4b25 "Insert After"
; jstr jls_09385843c03a3cbd "svgExport.xsl"
; jstr jls_0b27918290ff5323 "File"
; jstr jls_1063e38cb53d94d3 "Remove"
; jstr jls_11a755d598c0c417 "Stop"
; jstr jls_19250aa62a7ea683 ".javax"
; jstr jls_1bb54971ab41a5a9 "Shrink"
; jstr jls_20a21db15c434512 "autoExplodeJMenuItemMousePressed"
; jstr jls_2403def5083f0210 "Mirror"
; jstr jls_2dbb5676581296a3 "addNewCanvas"
; jstr jls_30850b501f98539b "Zoom Out"
; jstr jls_32b919d18cfaca89 "Generate"
; jstr jls_3314d1641f266d38 "openImageJMenuItemActionPerformed"
; jstr jls_3b9b4779908311c4 "SaveAs"
; jstr jls_3bb3e8c8a24891ba "Frame"
; jstr jls_4351cfebe4b61d8a "View"
; jstr jls_484690e97d96c0b3 "Reading: "
; jstr jls_4f1f6016fc9f3f23 "Center"
; jstr jls_553a676bbe9b7419 "explodeAllJMenuItemMousePressed"
; jstr jls_5bd0473140a81a43 "/templates/export"
; jstr jls_5fb63579fc981698 "Copy"
; jstr jls_62768c3b697f55c2 "newJMenuItemActionPerformed"
; jstr jls_6666cd76f9695646 "/"
; jstr jls_6a26f548831e6a8c "Help"
; jstr jls_6c8b073ecb1d9528 "centerJMenuItemActionPerformed"
; jstr jls_6d44151efbd42583 "/save"
; jstr jls_74ffc44884f730ed "Export: "
; jstr jls_77419c4bf848d494 "AnimateEdit"
; jstr jls_778c6a49e2943ae1 "Status Bar"
; jstr jls_7cef8a734855777c "open"
; jstr jls_8c9660e13feab227 "Grow"
; jstr jls_8d2de5368588552f "Rotate"
; jstr jls_970da5f1f2e32aeb "Shield"
; jstr jls_99509e3e672c7a09 ".gxml"
; jstr jls_a3cf812346c0ad3d "G:/mnt/bc/mydev/work/graphics/AllBinaryGraphicsJavaApplication"
; jstr jls_b2507468f9515635 "export"
; jstr jls_b99da6afb822d916 "graphic"
; jstr jls_b9f24e8353132620 "Damage"
; jstr jls_bc192a565fd7c919 "Explode All"
; jstr jls_c2dd06606531fa04 "Ins After"
; jstr jls_c2efe4bbd13e6cb0 "Starting"
; jstr jls_c3bf447eabe63272 "Open"
; jstr jls_c63c027a47e01807 "Insert Before"
; jstr jls_c8308b1eba7ba926 "Objects"
; jstr jls_c9cc8cce247e49ba "Save"
; jstr jls_dbaa996612e29808 "Explode"
; jstr jls_dd1f775e443ff3b9 "Previous"
; jstr jls_de3c731be5633838 "Play"
; jstr jls_e48a6e75a07eae4a "onFiles"
; jstr jls_e7b207c41e1dfdb2 "Ins Before"
; jstr jls_f2a6c498fb90ee34 "Delete"
; jstr jls_f5ca4abce85e2ddd "Zoom In"
; jstr jls_fad58de7366495db "main"
; jstr jls_fb9c63055a0a395d "exportJMenuItem1ActionPerformed"
; jstr jls_fef46e5063ce3dc7 "Exit"

