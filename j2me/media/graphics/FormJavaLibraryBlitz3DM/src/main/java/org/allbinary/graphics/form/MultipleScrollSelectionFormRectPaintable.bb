; jpackage org.allbinary.graphics.form
; jclass MultipleScrollSelectionFormRectPaintable extends Paintable
; jfield MultipleScrollSelectionFormRectPaintable multipleScrollSelectionForm
Global MultipleScrollSelectionFormRectPaintable__sinit% = 0
Function MultipleScrollSelectionFormRectPaintable__clinit%()
    If (MultipleScrollSelectionFormRectPaintable__sinit <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionFormRectPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormRectPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormRectPaintable__init_1%(this%, p_multipleScrollSelectionForm%)
    Local l_multipleScrollSelectionForm%
    l_multipleScrollSelectionForm = p_multipleScrollSelectionForm
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    MultipleScrollSelectionFormRectPaintable__initFields(this)
    MultipleScrollSelectionFormRectPaintable__uset_multipleScrollSelectionForm(this, l_multipleScrollSelectionForm)
    Return 0
    Return 0
End Function
Function MultipleScrollSelectionFormRectPaintable__new_1%(p_multipleScrollSelectionForm%)
    Local this%
    MultipleScrollSelectionFormRectPaintable__clinit()
    this = jnew(jcid_MultipleScrollSelectionFormRectPaintable, jsize_MultipleScrollSelectionFormRectPaintable)
    MultipleScrollSelectionFormRectPaintable__init_1(this, p_multipleScrollSelectionForm)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MultipleScrollSelectionFormRectPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_fillRect_1__hO__xGraphics(MultipleScrollSelectionFormRectPaintable__uget_multipleScrollSelectionForm(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

