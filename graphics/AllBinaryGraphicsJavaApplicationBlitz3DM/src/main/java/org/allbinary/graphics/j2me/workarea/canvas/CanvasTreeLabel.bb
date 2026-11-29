; jpackage org.allbinary.graphics.j2me.workarea.canvas
; jclass CanvasTreeLabel extends Object
; jfield CanvasTreeLabel label
Global CanvasTreeLabel__sinit% = 0
Function CanvasTreeLabel__clinit%()
    If (CanvasTreeLabel__sinit <> 0) Then
        Return 0
    EndIf
    CanvasTreeLabel__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CanvasTreeLabel__initFields%(this%)
    Return 0
    Return 0
End Function
Function CanvasTreeLabel__init_1%(this%, p_str%)
    Local l_str%
    l_str = p_str
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CanvasTreeLabel__initFields(this)
    CanvasTreeLabel__uset_label(this, l_str)
    Return 0
    Return 0
End Function
Function CanvasTreeLabel__new_1%(p_str%)
    Local this%
    CanvasTreeLabel__clinit()
    this = jnew(jcid_CanvasTreeLabel, jsize_CanvasTreeLabel)
    CanvasTreeLabel__init_1(this, p_str)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CanvasTreeLabel__m_toString_0%(this%)
    Return CanvasTreeLabel__uget_label(this)
    Return 0
    Return 0
End Function

