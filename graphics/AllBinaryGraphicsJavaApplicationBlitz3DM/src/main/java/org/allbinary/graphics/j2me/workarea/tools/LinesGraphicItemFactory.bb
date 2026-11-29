; jpackage org.allbinary.graphics.j2me.workarea.tools
; jclass LinesGraphicItemFactory extends Object implements GraphicsItemInterfaceFactoryInterface
Global LinesGraphicItemFactory__sinit% = 0
Function LinesGraphicItemFactory__clinit%()
    If (LinesGraphicItemFactory__sinit <> 0) Then
        Return 0
    EndIf
    LinesGraphicItemFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LinesGraphicItemFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function LinesGraphicItemFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LinesGraphicItemFactory__initFields(this)
    Return 0
End Function
Function LinesGraphicItemFactory__new_0%()
    Local this%
    LinesGraphicItemFactory__clinit()
    this = jnew(jcid_LinesGraphicItemFactory, jsize_LinesGraphicItemFactory)
    LinesGraphicItemFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinesGraphicItemFactory__m_getInstance_1__pO%(this%, p_canvasJPanel%)
    Local l_canvasJPanel%
    l_canvasJPanel = p_canvasJPanel
    Return LinesGraphicItem__new_0()
    Return 0
    Return 0
End Function

