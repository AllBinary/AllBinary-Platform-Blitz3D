; jpackage org.allbinary.android.input
; jclass VirtualKeyboardFactory extends Object
Global VirtualKeyboardFactory__sinit% = 0
Global VirtualKeyboardFactory__sv_virtualKeyboard% = 0
Function VirtualKeyboardFactory__sget_virtualKeyboard%()
    VirtualKeyboardFactory__clinit()
    Return VirtualKeyboardFactory__sv_virtualKeyboard
    Return 0
End Function
Function VirtualKeyboardFactory__sset_virtualKeyboard%(v%)
    VirtualKeyboardFactory__clinit()
    VirtualKeyboardFactory__sv_virtualKeyboard = v
    Return v
    Return 0
End Function
Function VirtualKeyboardFactory__clinit%()
    If (VirtualKeyboardFactory__sinit <> 0) Then
        Return 0
    EndIf
    VirtualKeyboardFactory__sinit = 1
    Object__clinit()
    VirtualKeyboardFactory__sv_virtualKeyboard = VirtualKeyboard__sget_NULL_VIRTUAL_KEYBOARD()
    Return 0
    Return 0
End Function
Function VirtualKeyboardFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function VirtualKeyboardFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VirtualKeyboardFactory__initFields(this)
    Return 0
End Function
Function VirtualKeyboardFactory__new_0%()
    Local this%
    VirtualKeyboardFactory__clinit()
    this = jnew(jcid_VirtualKeyboardFactory, jsize_VirtualKeyboardFactory)
    VirtualKeyboardFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VirtualKeyboardFactory__s_init_1__pO%(p_activity%)
    Local l_activity%, l_SDK_VERSION%
    VirtualKeyboardFactory__clinit()
    l_activity = p_activity
    l_SDK_VERSION = jm_getVersion_0(AndroidInfoFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_SDK_VERSION <= 2) Then
        VirtualKeyboardFactory__sset_virtualKeyboard(VirtualKeyboardAPI1__new_1(l_activity))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        VirtualKeyboardFactory__sset_virtualKeyboard(VirtualKeyboardAPI3__new_1(l_activity))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function VirtualKeyboardFactory__s_getInstance_0%()
    VirtualKeyboardFactory__clinit()
    Return VirtualKeyboardFactory__sget_virtualKeyboard()
    Return 0
    Return 0
End Function

