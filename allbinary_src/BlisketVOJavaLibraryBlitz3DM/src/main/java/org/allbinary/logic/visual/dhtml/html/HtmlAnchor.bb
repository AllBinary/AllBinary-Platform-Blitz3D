; jpackage org.allbinary.logic.visual.dhtml.html
; jclass HtmlAnchor extends Object
Global HtmlAnchor__sinit% = 0
Function HtmlAnchor__clinit%()
    If (HtmlAnchor__sinit <> 0) Then
        Return 0
    EndIf
    HtmlAnchor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlAnchor__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlAnchor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlAnchor__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlAnchor__new_0%()
    Local this%
    HtmlAnchor__clinit()
    this = jnew(jcid_HtmlAnchor, jsize_HtmlAnchor)
    HtmlAnchor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

