; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass SelectionToolFactory extends Object implements GraphicsItemInterfaceFactoryInterface
Global SelectionToolFactory__sinit% = 0
Function SelectionToolFactory__clinit%()
    If (SelectionToolFactory__sinit <> 0) Then
        Return 0
    EndIf
    SelectionToolFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function SelectionToolFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SelectionToolFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SelectionToolFactory__initFields(this)
    Return 0
End Function
Function SelectionToolFactory__new_0%()
    Local this%
    SelectionToolFactory__clinit()
    this = jnew(jcid_SelectionToolFactory, jsize_SelectionToolFactory)
    SelectionToolFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SelectionToolFactory__m_getInstance_1__pO%(this%, p_canvasJPanel%)
    Local l_canvasJPanel%
    l_canvasJPanel = p_canvasJPanel
    Return SelectionTool__new_1(l_canvasJPanel)
    Return 0
    Return 0
End Function

