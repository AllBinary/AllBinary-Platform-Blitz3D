; jpackage org.allbinary.graphics.j2me.workarea.properties
; jclass PropertiesJPanel extends JPanel
; jfield PropertiesJPanel rotateJButton copyVerticalJButton leftJButton rotateJPanel angleJTextField workAreaPropertiesJPanel modifierJPanel upJButton jPanel8 downJButton jPanel7 rightJButton copyHorizontalJButton
Global PropertiesJPanel__sinit% = 0
Function PropertiesJPanel__clinit%()
    If (PropertiesJPanel__sinit <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function PropertiesJPanel__initFields%(this%)
    Return 0
    Return 0
End Function
Function PropertiesJPanel__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PropertiesJPanel__new_0%()
    Local this%
    PropertiesJPanel__clinit()
    this = jnew(jcid_PropertiesJPanel, jsize_PropertiesJPanel)
    PropertiesJPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PropertiesJPanel__m_set_1__pO%(this%, p_panel%)
    Local l_panel%
    l_panel = p_panel
    jm_add_1__hO(PropertiesJPanel__uget_workAreaPropertiesJPanel(this), l_panel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_repaint_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PropertiesJPanel__m_initComponents_0%(this%)
    PropertiesJPanel__uset_workAreaPropertiesJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_modifierJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_copyVerticalJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_copyHorizontalJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_rotateJPanel(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_rotateJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_angleJTextField(this, JTextField__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_jPanel7(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_upJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_downJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_jPanel8(this, JPanel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_leftJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__uset_rightJButton(this, JButton__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__u_setLayout_1__hO(this, GridLayout__new_2(2, 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(PropertiesJPanel__uget_workAreaPropertiesJPanel(this), GridLayout__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__u_add_1__hO(this, PropertiesJPanel__uget_workAreaPropertiesJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(PropertiesJPanel__uget_modifierJPanel(this), GridLayout__new_2(6, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_copyVerticalJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_copyVerticalJButton(this), jr_str(jls_282c9658181a0487))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_modifierJPanel(this), PropertiesJPanel__uget_copyVerticalJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_copyHorizontalJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_copyHorizontalJButton(this), jr_str(jls_4cf44772452eb082))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_modifierJPanel(this), PropertiesJPanel__uget_copyHorizontalJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(PropertiesJPanel__uget_rotateJPanel(this), GridLayout__new_2(1, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_rotateJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_rotateJButton(this), jr_str(jls_8d2de5368588552f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_rotateJPanel(this), PropertiesJPanel__uget_rotateJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_angleJTextField(this), jr_str(jls_45f4ce6c3306644b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_rotateJPanel(this), PropertiesJPanel__uget_angleJTextField(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_modifierJPanel(this), PropertiesJPanel__uget_rotateJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(PropertiesJPanel__uget_jPanel7(this), GridLayout__new_2(1, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_upJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_upJButton(this), jr_str(jls_258f49887ef8d14a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_jPanel7(this), PropertiesJPanel__uget_upJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_downJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_downJButton(this), jr_str(jls_08a38277b0309070))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_jPanel7(this), PropertiesJPanel__uget_downJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_modifierJPanel(this), PropertiesJPanel__uget_jPanel7(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setLayout_1__hO(PropertiesJPanel__uget_jPanel8(this), GridLayout__new_2(1, 2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_leftJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_leftJButton(this), jr_str(jls_945d5e233cf7d624))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_jPanel8(this), PropertiesJPanel__uget_leftJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setFont_1__hO(PropertiesJPanel__uget_rightJButton(this), Font__new_3(jr_str(jls_d2ab42830caa7a02), 0, 10))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setText_1__hS(PropertiesJPanel__uget_rightJButton(this), jr_str(jls_92b09c7c48c520c3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_jPanel8(this), PropertiesJPanel__uget_rightJButton(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(PropertiesJPanel__uget_modifierJPanel(this), PropertiesJPanel__uget_jPanel8(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PropertiesJPanel__u_add_1__hO(this, PropertiesJPanel__uget_modifierJPanel(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_08a38277b0309070 "Down"
; jstr jls_258f49887ef8d14a "Up"
; jstr jls_282c9658181a0487 "Copy Vertical"
; jstr jls_45f4ce6c3306644b "Angle"
; jstr jls_4cf44772452eb082 "Copy Horizontal"
; jstr jls_8d2de5368588552f "Rotate"
; jstr jls_92b09c7c48c520c3 "Right"
; jstr jls_945d5e233cf7d624 "Left"
; jstr jls_d2ab42830caa7a02 "Dialog"

