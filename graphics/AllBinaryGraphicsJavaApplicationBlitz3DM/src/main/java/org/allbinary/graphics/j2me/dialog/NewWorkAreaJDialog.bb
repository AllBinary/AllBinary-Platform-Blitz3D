; jpackage org.allbinary.graphics.j2me.dialog
; jclass NewWorkAreaJDialog extends JDialog
; jfield NewWorkAreaJDialog parent dimension xSizeJTextField ySizeJTextField nameJTextField
Global NewWorkAreaJDialog__sinit% = 0
Function NewWorkAreaJDialog__clinit%()
    If (NewWorkAreaJDialog__sinit <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog__sinit = 1
    JDialog__clinit()
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog__init_4%(this%, p_parent%, p_modal%, p_dimension%, p_newName%)
    Local l_parent%, l_modal%, l_dimension%, l_newName%, l_submitButton%, jt_0%, l_e%
    l_parent = p_parent
    l_modal = p_modal
    l_dimension = p_dimension
    l_newName = p_newName
    JDialog__init_2(this, l_parent, l_modal)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog__initFields(this)
    Repeat
        jm_initComponents_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        NewWorkAreaJDialog__uset_parent(this, l_parent)
        NewWorkAreaJDialog__uset_xSizeJTextField(this, JTextField__new_1(jr_str(jls_c20ad4d76fe97759)))
        If (jexc <> 0) Then
            Exit
        EndIf
        NewWorkAreaJDialog__uset_ySizeJTextField(this, JTextField__new_1(jr_str(jls_c20ad4d76fe97759)))
        If (jexc <> 0) Then
            Exit
        EndIf
        NewWorkAreaJDialog__uset_nameJTextField(this, JTextField__new_1(l_newName))
        If (jexc <> 0) Then
            Exit
        EndIf
        NewWorkAreaJDialog__uset_dimension(this, l_dimension)
        l_submitButton = JButton__new_1(jr_str(jls_a60852f204ed8028))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addActionListener_1__hO(l_submitButton, NewWorkAreaJDialog_1__new_1(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSize_2__hII(this, 150, 100)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLayout_1__hO(jm_getContentPane_0(this), GridLayout__new_2(5, 2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), JLabel__new_1(jr_str(jls_0260f99ded1a106e)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), JLabel__new_1(jr_str(jls_d892b99642680b50)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), JLabel__new_1(jr_str(jls_4e140ba723a03baa)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), NewWorkAreaJDialog__uget_nameJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), JLabel__new_1(jr_str(jls_3093698e6f5fccab)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), NewWorkAreaJDialog__uget_xSizeJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), JLabel__new_1(jr_str(jls_014dca60ad6813bb)))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), NewWorkAreaJDialog__uget_ySizeJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(jm_getContentPane_0(this), l_submitButton)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_show_0(this)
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
        jthrow(l_e)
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
Function NewWorkAreaJDialog__new_4%(p_parent%, p_modal%, p_dimension%, p_newName%)
    Local this%
    NewWorkAreaJDialog__clinit()
    this = jnew(jcid_NewWorkAreaJDialog, jsize_NewWorkAreaJDialog)
    NewWorkAreaJDialog__init_4(this, p_parent, p_modal, p_dimension, p_newName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewWorkAreaJDialog__m_disposeNewDialog_0%(this%)
    Local l_canvasWidth%, l_canvasHeight%, l_newName%, l_workAreaJPanel%, jt_0%, l_e%
    Repeat
        l_canvasWidth = Integer__new_1(jm_getText_0(NewWorkAreaJDialog__uget_xSizeJTextField(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_canvasHeight = Integer__new_1(jm_getText_0(NewWorkAreaJDialog__uget_ySizeJTextField(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_newName = jm_getText_0(NewWorkAreaJDialog__uget_nameJTextField(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_newName = 0) Then
            jthrow(GraphicsException__new_3(jr_str(jls_4b97fd61e2077432), this, jr_str(jls_8ab5627a55d3ace3)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_workAreaJPanel = WorkAreaJPanel__new_4(l_newName, NewWorkAreaJDialog__uget_dimension(this), jm_intValue_0(l_canvasWidth), jm_intValue_0(l_canvasHeight))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLayout_1__hO(l_workAreaJPanel, GridLayout__new_2(1, 1))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(NewWorkAreaJDialog__uget_parent(this), l_workAreaJPanel)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_dispose_0(this)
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
        jthrow(l_e)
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
Function NewWorkAreaJDialog__m_initComponents_0%(this%)
    NewWorkAreaJDialog__u_addWindowListener_1__hO(this, NewWorkAreaJDialog_2__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog__u_pack_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog__m_closeDialog_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    NewWorkAreaJDialog__u_setVisible_1__hZ(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog__u_dispose_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog__s_main_1__pA%(p_args%)
    Local l_args%, jt_0%, l_e%
    NewWorkAreaJDialog__clinit()
    l_args = p_args
    Repeat
        jm_show_0(NewWorkAreaJDialog__new_4(MyFrame__new_0(), 1, Dimension__new_2(100, 100), jr_str(jls_ae2b1fca515949e5)))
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass NewWorkAreaJDialog_1 extends ActionListener
; jfield NewWorkAreaJDialog_1 jouter
; jouter NewWorkAreaJDialog_1 NewWorkAreaJDialog
Function NewWorkAreaJDialog_1__clinit%()
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog_1__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog_1__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_NewWorkAreaJDialog_1, jsize_NewWorkAreaJDialog_1)
    NewWorkAreaJDialog_1__uset_jouter(this, p_jouter)
    ActionListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog_1__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewWorkAreaJDialog_1__m_actionPerformed_1__pO%(this%, p_evt%)
    Local l_evt%, jt_0%, l_e%
    l_evt = p_evt
    Repeat
        NewWorkAreaJDialog_1__u_disposeNewDialog_0(this)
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
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jclass NewWorkAreaJDialog_2 extends WindowAdapter
; jfield NewWorkAreaJDialog_2 jouter
; jouter NewWorkAreaJDialog_2 NewWorkAreaJDialog
Function NewWorkAreaJDialog_2__clinit%()
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog_2__initFields%(this%)
    Return 0
    Return 0
End Function
Function NewWorkAreaJDialog_2__new_1%(p_jouter%)
    Local this%
    this = jnew(jcid_NewWorkAreaJDialog_2, jsize_NewWorkAreaJDialog_2)
    NewWorkAreaJDialog_2__uset_jouter(this, p_jouter)
    WindowAdapter__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NewWorkAreaJDialog_2__initFields(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NewWorkAreaJDialog_2__m_windowClosing_1__pO%(this%, p_evt%)
    Local l_evt%
    l_evt = p_evt
    NewWorkAreaJDialog_2__u_closeDialog_1__hU(this, l_evt)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_014dca60ad6813bb "Y: "
; jstr jls_0260f99ded1a106e "Please enter"
; jstr jls_3093698e6f5fccab "X: "
; jstr jls_4b97fd61e2077432 "No Name"
; jstr jls_4e140ba723a03baa "Name:"
; jstr jls_8ab5627a55d3ace3 "disposeNewDialog"
; jstr jls_a60852f204ed8028 "Ok"
; jstr jls_ae2b1fca515949e5 "testing"
; jstr jls_c20ad4d76fe97759 "12"
; jstr jls_d892b99642680b50 " the size."

