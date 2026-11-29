; jpackage org.allbinary.animation.text
; jclass TextChangeListener extends Object
Global TextChangeListener__sinit% = 0
Global TextChangeListener__sv_instance% = 0
Function TextChangeListener__sget_instance%()
    TextChangeListener__clinit()
    Return TextChangeListener__sv_instance
    Return 0
End Function
Function TextChangeListener__sset_instance%(v%)
    TextChangeListener__clinit()
    TextChangeListener__sv_instance = v
    Return v
    Return 0
End Function
Function TextChangeListener__clinit%()
    If (TextChangeListener__sinit <> 0) Then
        Return 0
    EndIf
    TextChangeListener__sinit = 1
    Object__clinit()
    TextChangeListener__sv_instance = TextChangeListener__new_0()
    Return 0
    Return 0
End Function
Function TextChangeListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function TextChangeListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return TextChangeListener__initFields(this)
    Return 0
End Function
Function TextChangeListener__new_0%()
    Local this%
    TextChangeListener__clinit()
    this = jnew(jcid_TextChangeListener, jsize_TextChangeListener)
    TextChangeListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TextChangeListener__s_getInstance_0%()
    TextChangeListener__clinit()
    Return TextChangeListener__sget_instance()
    Return 0
    Return 0
End Function
Function TextChangeListener__m_onMeasure_0%(this%)
    Return 0
    Return 0
End Function

