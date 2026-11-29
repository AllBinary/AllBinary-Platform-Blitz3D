; jpackage org.allbinary.graphics
; jclass ResizableEmptyListener extends Object implements ResizableListenerInterface
Global ResizableEmptyListener__sinit% = 0
Function ResizableEmptyListener__clinit%()
    If (ResizableEmptyListener__sinit <> 0) Then
        Return 0
    EndIf
    ResizableEmptyListener__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ResizableEmptyListener__initFields%(this%)
    Return 0
    Return 0
End Function
Function ResizableEmptyListener__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ResizableEmptyListener__initFields(this)
    Return 0
End Function
Function ResizableEmptyListener__new_0%()
    Local this%
    ResizableEmptyListener__clinit()
    this = jnew(jcid_ResizableEmptyListener, jsize_ResizableEmptyListener)
    ResizableEmptyListener__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ResizableEmptyListener__m_onResizable_1__pZ%(this%, p_isResizable%)
    Local l_isResizable%
    l_isResizable = p_isResizable
    Return 0
    Return 0
End Function

