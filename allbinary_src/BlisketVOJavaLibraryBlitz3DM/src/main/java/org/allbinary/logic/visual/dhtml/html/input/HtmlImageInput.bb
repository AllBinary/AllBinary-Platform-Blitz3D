; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlImageInput extends Object
Global HtmlImageInput__sinit% = 0
Function HtmlImageInput__clinit%()
    If (HtmlImageInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlImageInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlImageInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlImageInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlImageInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlImageInput__new_0%()
    Local this%
    HtmlImageInput__clinit()
    this = jnew(jcid_HtmlImageInput, jsize_HtmlImageInput)
    HtmlImageInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

