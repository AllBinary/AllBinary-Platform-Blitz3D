; jpackage org.allbinary.android.view
; jclass AllBinaryRenderer extends Object
Global AllBinaryRenderer__sinit% = 0
Global AllBinaryRenderer__sv_instance% = 0
Function AllBinaryRenderer__sget_instance%()
    AllBinaryRenderer__clinit()
    Return AllBinaryRenderer__sv_instance
    Return 0
End Function
Function AllBinaryRenderer__sset_instance%(v%)
    AllBinaryRenderer__clinit()
    AllBinaryRenderer__sv_instance = v
    Return v
    Return 0
End Function
Function AllBinaryRenderer__clinit%()
    If (AllBinaryRenderer__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryRenderer__sinit = 1
    Object__clinit()
    AllBinaryRenderer__sv_instance = AllBinaryRenderer__new_0()
    Return 0
    Return 0
End Function
Function AllBinaryRenderer__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryRenderer__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return AllBinaryRenderer__initFields(this)
    Return 0
End Function
Function AllBinaryRenderer__new_0%()
    Local this%
    AllBinaryRenderer__clinit()
    this = jnew(jcid_AllBinaryRenderer, jsize_AllBinaryRenderer)
    AllBinaryRenderer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryRenderer__s_getInstance_0%()
    AllBinaryRenderer__clinit()
    Return AllBinaryRenderer__sget_instance()
    Return 0
    Return 0
End Function
Function AllBinaryRenderer__m_setRunnable_1__pO%(this%, p_runnable%)
    Local l_runnable%
    l_runnable = p_runnable
    Return 0
    Return 0
End Function
Function AllBinaryRenderer__m_clearRunnable_0%(this%)
    Return 0
    Return 0
End Function

