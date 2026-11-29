; jpackage org.allbinary.android.activity
; jclass NullKeyInputViewComposite extends Object implements KeyInputViewCompositeInterface
Global NullKeyInputViewComposite__sinit% = 0
Global NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE% = 0
Function NullKeyInputViewComposite__sget_NULL_KEY_INPUT_VIEW_COMPOSITE%()
    NullKeyInputViewComposite__clinit()
    Return NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE
    Return 0
End Function
Function NullKeyInputViewComposite__sset_NULL_KEY_INPUT_VIEW_COMPOSITE%(v%)
    NullKeyInputViewComposite__clinit()
    NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE = v
    Return v
    Return 0
End Function
Function NullKeyInputViewComposite__clinit%()
    If (NullKeyInputViewComposite__sinit <> 0) Then
        Return 0
    EndIf
    NullKeyInputViewComposite__sinit = 1
    Object__clinit()
    NullKeyInputViewComposite__sv_NULL_KEY_INPUT_VIEW_COMPOSITE = NullKeyInputViewComposite__new_0()
    Return 0
    Return 0
End Function
Function NullKeyInputViewComposite__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullKeyInputViewComposite__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullKeyInputViewComposite__initFields(this)
    Return 0
End Function
Function NullKeyInputViewComposite__new_0%()
    Local this%
    NullKeyInputViewComposite__clinit()
    this = jnew(jcid_NullKeyInputViewComposite, jsize_NullKeyInputViewComposite)
    NullKeyInputViewComposite__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullKeyInputViewComposite__m_setKeyInputView_1__pO%(this%, p_keyInputView%)
    Local l_keyInputView%
    l_keyInputView = p_keyInputView
    Return 0
    Return 0
End Function
Function NullKeyInputViewComposite__m_getRootView_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullKeyInputViewComposite__m_getView_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullKeyInputViewComposite__m_runOnUiThread_1__pO%(this%, p_action%)
    Local l_action%
    l_action = p_action
    Return 0
    Return 0
End Function

