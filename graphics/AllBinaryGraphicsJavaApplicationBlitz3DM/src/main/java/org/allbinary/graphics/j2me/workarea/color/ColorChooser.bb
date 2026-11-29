; jpackage org.allbinary.graphics.j2me.workarea.color
; jclass ColorChooser extends JPanel
; jfield ColorChooser jColorChooser1
Global ColorChooser__sinit% = 0
Function ColorChooser__clinit%()
    If (ColorChooser__sinit <> 0) Then
        Return 0
    EndIf
    ColorChooser__sinit = 1
    JPanel__clinit()
    Return 0
    Return 0
End Function
Function ColorChooser__initFields%(this%)
    Return 0
    Return 0
End Function
Function ColorChooser__init_0%(this%)
    JPanel__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorChooser__initFields(this)
    jm_initComponents_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ColorChooser__new_0%()
    Local this%
    ColorChooser__clinit()
    this = jnew(jcid_ColorChooser, jsize_ColorChooser)
    ColorChooser__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ColorChooser__m_initComponents_0%(this%)
    ColorChooser__uset_jColorChooser1(this, JColorChooser__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorChooser__u_setLayout_1__hO(this, BorderLayout__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ColorChooser__u_add_2__hOU(this, ColorChooser__uget_jColorChooser1(this), BorderLayout__sget_CENTER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

