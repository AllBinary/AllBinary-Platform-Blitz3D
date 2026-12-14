; jpackage org.allbinary.graphics.form
; jclass FormPaintable extends Paintable
; jfield FormPaintable form
Global FormPaintable__sinit% = 0
Function FormPaintable__clinit%()
    If (FormPaintable__sinit <> 0) Then
        Return 0
    EndIf
    FormPaintable__sinit = 1
    Paintable__clinit()
    Return 0
    Return 0
End Function
Function FormPaintable__initFields%(this%)
    Return 0
    Return 0
End Function
Function FormPaintable__init_1%(this%, p_form%)
    Local l_form%
    l_form = p_form
    Paintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FormPaintable__initFields(this)
    FormPaintable__uset_form(this, l_form)
    Return 0
    Return 0
End Function
Function FormPaintable__new_1%(p_form%)
    Local this%
    FormPaintable__clinit()
    this = jnew(jcid_FormPaintable, jsize_FormPaintable)
    FormPaintable__init_1(this, p_form)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FormPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_paint_1__hO__xGraphics(FormPaintable__uget_form(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FormPaintable__m_getForm_0%(this%)
    Return FormPaintable__uget_form(this)
    Return 0
    Return 0
End Function

