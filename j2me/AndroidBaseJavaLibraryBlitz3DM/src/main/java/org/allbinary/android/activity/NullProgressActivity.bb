; jpackage org.allbinary.android.activity
; jclass NullProgressActivity extends Object implements ProgressActivityInterface
Global NullProgressActivity__sinit% = 0
Global NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY% = 0
Function NullProgressActivity__sget_NULL_PROGRESS_ACTIVITY%()
    NullProgressActivity__clinit()
    Return NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY
    Return 0
End Function
Function NullProgressActivity__sset_NULL_PROGRESS_ACTIVITY%(v%)
    NullProgressActivity__clinit()
    NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY = v
    Return v
    Return 0
End Function
Function NullProgressActivity__clinit%()
    If (NullProgressActivity__sinit <> 0) Then
        Return 0
    EndIf
    NullProgressActivity__sinit = 1
    Object__clinit()
    NullProgressActivity__sv_NULL_PROGRESS_ACTIVITY = NullProgressActivity__new_0()
    Return 0
    Return 0
End Function
Function NullProgressActivity__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullProgressActivity__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullProgressActivity__initFields(this)
    Return 0
End Function
Function NullProgressActivity__new_0%()
    Local this%
    NullProgressActivity__clinit()
    this = jnew(jcid_NullProgressActivity, jsize_NullProgressActivity)
    NullProgressActivity__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullProgressActivity__m_runOnUiThread_1__pO%(this%, p_action%)
    Local l_action%
    l_action = p_action
    Return 0
    Return 0
End Function
Function NullProgressActivity__m_onDismissTitleProgressBar_0%(this%)
    Return 0
    Return 0
End Function
Function NullProgressActivity__m_onShowTitleProgressBar_2__pIZ%(this%, p_value%, p_indeterminate%)
    Local l_value%, l_indeterminate%
    l_value = p_value
    l_indeterminate = p_indeterminate
    Return 0
    Return 0
End Function
Function NullProgressActivity__m_onTitleProgressBarSetProgress_1__pI%(this%, p_value%)
    Local l_value%
    l_value = p_value
    Return 0
    Return 0
End Function

