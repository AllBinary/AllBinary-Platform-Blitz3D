; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetasData extends Object
; jfield HtmlMetasData NAME
Global HtmlMetasData__sinit% = 0
Global HtmlMetasData__sv_instance% = 0
Function HtmlMetasData__sget_instance%()
    HtmlMetasData__clinit()
    Return HtmlMetasData__sv_instance
    Return 0
End Function
Function HtmlMetasData__sset_instance%(v%)
    HtmlMetasData__clinit()
    HtmlMetasData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlMetasData__clinit%()
    If (HtmlMetasData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetasData__sinit = 1
    Object__clinit()
    HtmlMetasData__sv_instance = HtmlMetasData__new_0()
    Return 0
    Return 0
End Function
Function HtmlMetasData__initFields%(this%)
    HtmlMetasData__uset_NAME(this, jr_str(jls_3179eee47dca6198))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetasData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetasData__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlMetasData__new_0%()
    Local this%
    HtmlMetasData__clinit()
    this = jnew(jcid_HtmlMetasData, jsize_HtmlMetasData)
    HtmlMetasData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlMetasData__s_getInstance_0%()
    HtmlMetasData__clinit()
    Return HtmlMetasData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_3179eee47dca6198 "HTMLMETAS_NAME"

