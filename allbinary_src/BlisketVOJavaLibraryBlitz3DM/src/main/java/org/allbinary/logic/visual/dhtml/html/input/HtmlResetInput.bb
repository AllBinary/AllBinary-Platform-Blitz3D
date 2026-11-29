; jpackage org.allbinary.logic.visual.dhtml.html.input
; jclass HtmlResetInput extends Object
Global HtmlResetInput__sinit% = 0
Function HtmlResetInput__clinit%()
    If (HtmlResetInput__sinit <> 0) Then
        Return 0
    EndIf
    HtmlResetInput__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function HtmlResetInput__initFields%(this%)
    Return 0
    Return 0
End Function
Function HtmlResetInput__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlResetInput__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlResetInput__new_0%()
    Local this%
    HtmlResetInput__clinit()
    this = jnew(jcid_HtmlResetInput, jsize_HtmlResetInput)
    HtmlResetInput__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

