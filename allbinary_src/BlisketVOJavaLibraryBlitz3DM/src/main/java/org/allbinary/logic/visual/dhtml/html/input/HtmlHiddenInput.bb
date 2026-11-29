; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlHiddenInput extends Object
Global HtmlHiddenInput__sinit% = 0
Function HtmlHiddenInput__clinit%()
    If (HtmlHiddenInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlHiddenInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlHiddenInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlHiddenInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlHiddenInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlHiddenInput__new_0%()
    Local this%
    HtmlHiddenInput__clinit()
    this = jnew(jcid_HtmlHiddenInput, jsize_HtmlHiddenInput)
    HtmlHiddenInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

