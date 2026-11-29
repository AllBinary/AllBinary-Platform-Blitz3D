; jpackage org.allbinary.graphics.paint
; jclass Paintable extends Object implements PaintableInterface
Global Paintable__sinit% = 0
Function Paintable__clinit%()
    If (Paintable__sinit <> 0) Then
        Return 0
    EndIf
    Paintable__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Paintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function Paintable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Paintable__initFields(this)
    Return 0
End Function
Function Paintable__new_0%()
    Local this%
    Paintable__clinit()
    this = jnew(jcid_Paintable, jsize_Paintable)
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Paintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    Return 0
    Return 0
End Function
Function Paintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function Paintable__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function

