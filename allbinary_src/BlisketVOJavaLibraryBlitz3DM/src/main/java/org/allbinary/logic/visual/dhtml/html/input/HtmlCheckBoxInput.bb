; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlCheckBoxInput extends Object
Global HtmlCheckBoxInput__sinit% = 0
Function HtmlCheckBoxInput__clinit%()
    If (HtmlCheckBoxInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlCheckBoxInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlCheckBoxInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlCheckBoxInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlCheckBoxInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlCheckBoxInput__new_0%()
    Local this%
    HtmlCheckBoxInput__clinit()
    this = jnew(jcid_HtmlCheckBoxInput, jsize_HtmlCheckBoxInput)
    HtmlCheckBoxInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

