; jpackage org.allbinary.input.automation.actions.script
; jclass ProfileActionScriptItem extends DefaultMutableTreeNode implements ProfileActionScriptItemInterface ActionListener
; jfield ProfileActionScriptItem logUtil commonStrings jPopupMenu
Global ProfileActionScriptItem__sinit% = 0
Global ProfileActionScriptItem__sv_EDIT% = 0
Function ProfileActionScriptItem__sget_EDIT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_EDIT
    Return 0
End Function
Function ProfileActionScriptItem__sset_EDIT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_EDIT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_DELETE% = 0
Function ProfileActionScriptItem__sget_DELETE%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_DELETE
    Return 0
End Function
Function ProfileActionScriptItem__sset_DELETE%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_DELETE = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_CONDITION% = 0
Function ProfileActionScriptItem__sget_NEW_CONDITION%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_CONDITION
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_CONDITION%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_CONDITION = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_INPUT% = 0
Function ProfileActionScriptItem__sget_NEW_INPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_INPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_INPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_INPUT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_OUTPUT% = 0
Function ProfileActionScriptItem__sget_NEW_OUTPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_OUTPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_OUTPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_OUTPUT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_COLOR_AT% = 0
Function ProfileActionScriptItem__sget_NEW_COLOR_AT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_COLOR_AT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_COLOR_AT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_COLOR_AT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_TIME_INTERVAL% = 0
Function ProfileActionScriptItem__sget_NEW_TIME_INTERVAL%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_TIME_INTERVAL
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_TIME_INTERVAL%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_TIME_INTERVAL = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_ALWAYS% = 0
Function ProfileActionScriptItem__sget_NEW_ALWAYS%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_ALWAYS
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_ALWAYS%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_ALWAYS = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_KEY_INPUT% = 0
Function ProfileActionScriptItem__sget_NEW_KEY_INPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_KEY_INPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_KEY_INPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_KEY_INPUT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_MOUSE_INPUT% = 0
Function ProfileActionScriptItem__sget_NEW_MOUSE_INPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_MOUSE_INPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_MOUSE_INPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_MOUSE_INPUT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_JOYSTICK_INPUT% = 0
Function ProfileActionScriptItem__sget_NEW_JOYSTICK_INPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_JOYSTICK_INPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_JOYSTICK_INPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_JOYSTICK_INPUT = v
    Return v
    Return 0
End Function
Global ProfileActionScriptItem__sv_NEW_IMAGE_OUTPUT% = 0
Function ProfileActionScriptItem__sget_NEW_IMAGE_OUTPUT%()
    ProfileActionScriptItem__clinit()
    Return ProfileActionScriptItem__sv_NEW_IMAGE_OUTPUT
    Return 0
End Function
Function ProfileActionScriptItem__sset_NEW_IMAGE_OUTPUT%(v%)
    ProfileActionScriptItem__clinit()
    ProfileActionScriptItem__sv_NEW_IMAGE_OUTPUT = v
    Return v
    Return 0
End Function
Function ProfileActionScriptItem__clinit%()
    If (ProfileActionScriptItem__sinit <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptItem__sinit = 1
    DefaultMutableTreeNode__clinit()
    ProfileActionScriptItem__sv_EDIT = jr_str(jls_7dce122004969d56)
    ProfileActionScriptItem__sv_DELETE = jr_str(jls_f2a6c498fb90ee34)
    ProfileActionScriptItem__sv_NEW_CONDITION = jr_str(jls_9bc66abb2e837ee2)
    ProfileActionScriptItem__sv_NEW_INPUT = jr_str(jls_17bd27a5dbf5f650)
    ProfileActionScriptItem__sv_NEW_OUTPUT = jr_str(jls_7d95fcd80d4d545c)
    ProfileActionScriptItem__sv_NEW_COLOR_AT = jr_str(jls_db3bc9efc6583633)
    ProfileActionScriptItem__sv_NEW_TIME_INTERVAL = jr_str(jls_a8d254584564dc79)
    ProfileActionScriptItem__sv_NEW_ALWAYS = jr_str(jls_59491cfe70b9afa8)
    ProfileActionScriptItem__sv_NEW_KEY_INPUT = jr_str(jls_897356954c2cd3d4)
    ProfileActionScriptItem__sv_NEW_MOUSE_INPUT = jr_str(jls_f2a47c6809d88e17)
    ProfileActionScriptItem__sv_NEW_JOYSTICK_INPUT = jr_str(jls_1162b85b7b993e2e)
    ProfileActionScriptItem__sv_NEW_IMAGE_OUTPUT = jr_str(jls_be53a0541a6d36f6)
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__initFields%(this%)
    ProfileActionScriptItem__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptItem__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__init_2%(this%, p_label%, p_node%)
    Local l_label%, l_node%
    l_label = p_label
    l_node = p_node
    DefaultMutableTreeNode__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptItem__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ProfileActionScriptItem__uget_logUtil(this), jr_concat(jr_str(jls_58cb4dbec905906d), l_label), this, jgetf_CONSTRUCTOR(ProfileActionScriptItem__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__new_2%(p_label%, p_node%)
    Local this%
    ProfileActionScriptItem__clinit()
    this = jnew(jcid_ProfileActionScriptItem, jsize_ProfileActionScriptItem)
    ProfileActionScriptItem__init_2(this, p_label, p_node)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfileActionScriptItem__init_1%(this%, p_label%)
    Local l_label%
    l_label = p_label
    DefaultMutableTreeNode__init_1(this, l_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ProfileActionScriptItem__initFields(this)
    jm_init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ProfileActionScriptItem__uget_logUtil(this), jr_concat(jr_str(jls_58cb4dbec905906d), l_label), this, jgetf_CONSTRUCTOR(ProfileActionScriptItem__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__new_1%(p_label%)
    Local this%
    ProfileActionScriptItem__clinit()
    this = jnew(jcid_ProfileActionScriptItem, jsize_ProfileActionScriptItem)
    ProfileActionScriptItem__init_1(this, p_label)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ProfileActionScriptItem__m_init_0%(this%)
    Local l_jMenuItemEdit%, l_jMenuItemDelete%
    jm_setJPopupMenu_1__hO(this, JPopupMenu__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemEdit = JMenuItem__new_1(ProfileActionScriptItem__uget_EDIT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_jMenuItemDelete = JMenuItem__new_1(ProfileActionScriptItem__uget_DELETE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemEdit, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addActionListener_1__hO(l_jMenuItemDelete, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getJPopupMenu_0(this), l_jMenuItemEdit)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(jm_getJPopupMenu_0(this), l_jMenuItemDelete)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__m_process_1__pO%(this%, p_frame%)
    Local l_frame%
    l_frame = p_frame
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__m_getJPopupMenu_0%(this%)
    Return ProfileActionScriptItem__uget_jPopupMenu(this)
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__m_showDialog_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__m_actionPerformed_1__pO%(this%, p_actionEvent%)
    Local l_actionEvent%
    l_actionEvent = p_actionEvent
    If (jm_compareTo_1__hS(jm_getActionCommand_0(l_actionEvent), ProfileActionScriptItem__sget_EDIT()) = 0) Then
        jm_showDialog_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ProfileActionScriptItem__m_setJPopupMenu_1__pO%(this%, p_jPopupMenu%)
    Local l_jPopupMenu%
    l_jPopupMenu = p_jPopupMenu
    ProfileActionScriptItem__uset_jPopupMenu(this, l_jPopupMenu)
    Return 0
    Return 0
End Function
; jstr jls_1162b85b7b993e2e "Joystick"
; jstr jls_17bd27a5dbf5f650 "New Input"
; jstr jls_58cb4dbec905906d "Label: "
; jstr jls_59491cfe70b9afa8 "Always On/Off"
; jstr jls_7d95fcd80d4d545c "New Output"
; jstr jls_7dce122004969d56 "Edit"
; jstr jls_897356954c2cd3d4 "Key"
; jstr jls_9bc66abb2e837ee2 "New Condition"
; jstr jls_a8d254584564dc79 "Time Interval"
; jstr jls_be53a0541a6d36f6 "Image"
; jstr jls_db3bc9efc6583633 "Color At"
; jstr jls_f2a47c6809d88e17 "Mouse"
; jstr jls_f2a6c498fb90ee34 "Delete"

