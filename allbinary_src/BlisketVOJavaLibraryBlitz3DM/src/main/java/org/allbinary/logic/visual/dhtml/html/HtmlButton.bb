; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlButton extends Object
Global HtmlButton__sinit% = 0
Function HtmlButton__clinit%()
    If (HtmlButton__sinit <> 0) Then
        Return 0
    EndIf
    HtmlButton__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlButton__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlButton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlButton__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlButton__new_0%()
    Local this%
    HtmlButton__clinit()
    this = jnew(jcid_HtmlButton, jsize_HtmlButton)
    HtmlButton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

